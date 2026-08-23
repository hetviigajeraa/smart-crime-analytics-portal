package com.smartcrime.portal.service;

import com.smartcrime.portal.model.PatternAlert;

import java.util.List;

public interface PatternAlertService {
    List<PatternAlert> getAllAlerts();
    PatternAlert getAlertById(String id);
    List<PatternAlert> getAlertsByStatus(String status);
    PatternAlert createAlert(PatternAlert alert);
    PatternAlert updateAlertStatus(String id, String status);
}
