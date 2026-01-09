package com.ct.test;

import com.ct.domain.User;
import com.ct.service.AuthService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuthServiceTest {

    @Test
    void registerAndLogin_shouldSucceed() {

        // given
        FakeUserRepository repo = new FakeUserRepository();
        AuthService authService = new AuthService(repo);

        // when
        authService.register(
                "algert",
                "algert@test.com",
                "prova123"
        );

        User logged = authService.login("algert", "prova123");

        // then
        assertNotNull(logged);
        assertEquals("algert", logged.getUsername());
    }

    @Test
    void login_withWrongPassword_shouldFail() {

        FakeUserRepository repo = new FakeUserRepository();
        AuthService authService = new AuthService(repo);

        authService.register(
                "algert",
                "algert@test.com",
                "prova123"
        );

        User logged = authService.login("algert", "wrong");

        assertNull(logged);
    }
}
