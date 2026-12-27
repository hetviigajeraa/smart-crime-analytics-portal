package com.smartcrime.portal.service;

import com.smartcrime.portal.model.InvestigationNote;

import java.util.List;

public interface InvestigationNoteService {
    List<InvestigationNote> getAllNotes();
    InvestigationNote getNoteById(String id);
    List<InvestigationNote> getNotesByCaseId(String caseId);
    InvestigationNote createNote(InvestigationNote note);
    InvestigationNote updateNote(String id, InvestigationNote note);
    void deleteNote(String id);
}
