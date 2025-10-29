package com.example.backend.services;

import com.example.backend.dtos.SessionDTO;

public interface SessionService {
    SessionDTO createSession(SessionDTO sessionDTO);
    SessionDTO getSession(String sessionId);
    SessionDTO updateSession(String sessionId, SessionDTO sessionDTO);
    void deleteSession(String sessionId);
}
