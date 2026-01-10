package com.ct.test;

import com.ct.domain.User;
import com.ct.service.AuthService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuthServiceTest {

    private AuthService authService;

    @BeforeEach
    void setUp() {
        FakeUserRepository repo = new FakeUserRepository();
        authService = new AuthService(repo);

        authService.register(
                "adiol",
                "adiol@test.com",
                "prova123"
        );
    }

    @Test
    void registerAndLogin_shouldSucceed() {
        // when
        User logged = authService.login("adiol", "prova123");

        // then
        assertNotNull(logged);
        assertEquals("adiol", logged.getUsername());
    }

    @Test
    void login_withWrongPassword_shouldFail() {
        // when
        User logged = authService.login("adiol", "wrong");

        // then
        assertNull(logged);
    }
}