# Smart Crime Analytics Portal

[![checks](https://github.com/hetviigajeraa/smart-crime-analytics-portal/actions/workflows/checks.yml/badge.svg)](https://github.com/hetviigajeraa/smart-crime-analytics-portal/actions/workflows/checks.yml)

**[Open the live demo](https://hetviigajeraa.github.io/smart-crime-analytics-portal/)**. All people, cases and figures in it are fictional.

A case-management and analytics portal for a police department: FIRs, crime records, suspects, evidence, hotspots and reports, with a different view for each of five roles.

![Analytics dashboard](docs/screenshots/dashboard.webp)

## The problem

One case is spread across an FIR register, a suspect file, an evidence log and an investigator's notes. When those live apart, it is hard to see that two cases share a suspect or a vehicle, and hard to show who handled a piece of evidence.

## The approach

The portal keeps those records together, links them by case, and shows each role only the modules it needs. Evidence files are hashed in the browser so a later change can be detected, and every item keeps a custody log.

## Features

| Module | What it does |
|---|---|
| **Analytics and hotspots** | Case totals, trends and a Leaflet map of incidents by sector |
| **FIR register** | File, search and update FIRs, with version history |
| **Crime records and suspects** | Linked records with modus operandi, associates and known vehicles |
| **Evidence vault** | SHA-256 hash of the uploaded file (Web Crypto), re-verification and a chain-of-custody log |
| **Investigation board** | Cases by status, with a timeline of notes |
| **Victims and witnesses** | Statements linked to a case |
| **IP and log tools** | IP lookup on a map, and log-text analysis |
| **Reports** | PDF export with jsPDF |
| **Users and audit** | User roster and an audit log |

| Hotspot map | Evidence vault |
|---|---|
| ![Hotspot map](docs/screenshots/hotspot-map.webp) | ![Evidence vault](docs/screenshots/evidence.webp) |
| **FIR register** | **Investigation board** |
| ![FIR register](docs/screenshots/fir-management.webp) | ![Investigation board](docs/screenshots/investigation.webp) |

## What is real and what is simulated

This is an academic project. All people, cases and figures are fictional sample data.

| Part | Status |
|---|---|
| Records, search, role-based views, PDF export | Working |
| SHA-256 evidence hashing | Working, in the browser |
| Database storage | Works through Supabase when configured. Otherwise the app runs on built-in sample data |
| Sign-in | **Demo only.** You pick a role; no password is checked |
| Pattern scan | **Simulated.** The match score and the matches it returns are fixed, not computed |
| Trend figures on the dashboard cards | Sample text |
| Spring Boot API | A separate implementation of the same domain. The web app does not call it, and it has **no authentication** |

## Architecture

```mermaid
flowchart LR
  UI[React app] --> RBAC[Role permissions]
  RBAC --> SVC[Data service]
  SVC -->|configured| SB[(Supabase PostgreSQL<br/>row level security)]
  SVC -->|not configured| SEED[Built-in sample data]
  API[Spring Boot REST API] --> PG[(PostgreSQL)]
```

The database has 11 tables: `users`, `firs`, `crime_records`, `criminal_profiles`, `evidence_items`, `victims`, `witnesses`, `investigation_notes`, `pattern_alerts`, `audit_logs` and `hotspot_sectors`. [`supabase/schema.sql`](supabase/schema.sql) creates them with row level security policies per role.

## Tech stack

| Layer | Technology |
|---|---|
| Web | React 19, TypeScript, Vite 6, Tailwind CSS 4, Recharts, React Leaflet, Motion, jsPDF |
| Data | Supabase (PostgreSQL, row level security) |
| API | Java 21, Spring Boot 3.2, Spring Data JPA, PostgreSQL, Maven |

## Run it

**Web app** (Node.js 20 or newer). It works straight away on sample data.

```bash
npm install
npm run dev        # http://localhost:3000
```

**With a database (optional).** Run `supabase/schema.sql` in the Supabase SQL editor, then copy `.env.example` to `.env`:

| Variable | Purpose |
|---|---|
| `VITE_SUPABASE_URL` | Project URL |
| `VITE_SUPABASE_PUBLISHABLE_KEY` | Publishable (anon) key. Never the service-role key |

**REST API (optional).** See [backend/README.md](backend/README.md).

## Structure

```
src/
  components/   one folder per module
  services/     Supabase calls and mapping
  data/         sample data
  utils/        role permissions, hashing, PDF export
supabase/       database schema and policies
backend/        Spring Boot REST API
```

## Next steps

- Real sign-in with Supabase Auth, so the database policies apply to a verified user
- Compute pattern matches from shared suspects, vehicles, places and times
- Add authentication to the Spring Boot API and connect the web app to it
- Automated tests

## Author

**Hetvi Gajera** · [Portfolio](https://hetvi-gajera.vercel.app/) · [LinkedIn](https://www.linkedin.com/in/hetvi-gajera-687953258/) · [GitHub](https://github.com/hetviigajeraa)

Related team repository: [Jhanviraiii/Enterprise-Java1](https://github.com/Jhanviraiii/Enterprise-Java1)
