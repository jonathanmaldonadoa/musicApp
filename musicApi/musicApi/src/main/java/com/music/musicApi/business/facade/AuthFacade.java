package com.music.musicApi.business.facade;

import com.music.musicApi.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AuthFacade {
    @Autowired
    private AuthService authService;

    public String login(String username, String password) {
        return authService.authenticate(username, password);
    }
}
