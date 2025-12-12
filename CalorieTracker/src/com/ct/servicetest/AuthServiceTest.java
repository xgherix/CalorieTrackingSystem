package com.ct.servicetest;

import com.ct.domain.User;
import com.ct.repository.UserRepository;
import com.ct.service.AuthService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AuthServiceTest {

    @Test
    void testRegisterAndLogin() throws Exception {
        // Krijojmë një UserRepository bosh për testim
        UserRepository repo = new UserRepository();
        AuthService auth = new AuthService(repo);

        // Krijojmë një përdorues të ri
        User u = new User();
        u.setUsername("algert");
        u.setEmail("algert@test.com");

        // Regjistrojmë përdoruesin me një fjalëkalim
        auth.register(u, "prova123");

        // Provojmë login me kredencialet e sakta
        User logged = auth.login("algert", "prova123");

        // Kontrollojmë që login ka sukses
        assertNotNull(logged, "Login duhet të kthejë një përdorues");
        assertEquals("algert", logged.getUsername(), "Username duhet të jetë i njëjtë");
    }
}
