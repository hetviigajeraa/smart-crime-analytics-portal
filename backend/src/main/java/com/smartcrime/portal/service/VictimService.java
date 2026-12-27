package com.smartcrime.portal.service;

import com.smartcrime.portal.model.Victim;

import java.util.List;

public interface VictimService {
    List<Victim> getAllVictims();
    Victim getVictimById(String id);
    List<Victim> getVictimsByCaseId(String caseId);
    Victim createVictim(Victim victim);
    Victim updateVictim(String id, Victim victim);
    void deleteVictim(String id);
}
