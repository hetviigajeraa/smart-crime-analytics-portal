package com.smartcrime.portal.service;

import com.smartcrime.portal.model.Witness;

import java.util.List;

public interface WitnessService {
    List<Witness> getAllWitnesses();
    Witness getWitnessById(String id);
    List<Witness> getWitnessesByCaseId(String caseId);
    Witness createWitness(Witness witness);
    Witness updateWitness(String id, Witness witness);
    void deleteWitness(String id);
}
