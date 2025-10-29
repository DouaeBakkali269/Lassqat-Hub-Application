package com.example.backend.services.Impl;

import com.example.backend.dtos.SessionDTO;
import com.example.backend.services.SessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SessionServiceImpl implements SessionService {
    @Override
    public SessionDTO createSession(SessionDTO sessionDTO) {
        return null;
    }

    @Override
    public SessionDTO getSession(String sessionId) {
        return null;
    }

    @Override
    public SessionDTO updateSession(String sessionId, SessionDTO sessionDTO) {
        return null;
    }

    @Override
    public void deleteSession(String sessionId) {

    }
}
