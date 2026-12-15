package com.fsd.conflict_system;

import com.fsd.conflict_system.enums.Role;
import com.fsd.conflict_system.model.User;
import com.fsd.conflict_system.repository.UserRepository;
import com.fsd.conflict_system.security.CustomUserDetailsService;
import com.fsd.conflict_system.security.JwtService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// Client mistakes must not be reported as 500. The user repository is mocked, so no MongoDB is needed.
@SpringBootTest
@AutoConfigureMockMvc
class ErrorStatusTests {

    @Autowired
    MockMvc mvc;

    @Autowired
    JwtService jwtService;

    @Autowired
    CustomUserDetailsService userDetailsService;

    @MockitoBean
    UserRepository userRepository;

    String token;

    @BeforeEach
    void loginAsUser() {

        when(userRepository.findByEmailIgnoreCase("user@test.local"))
                .thenReturn(Optional.of(new User(
                        "user", "user@test.local", "hash", Role.USER)));

        token = jwtService.generateToken(
                userDetailsService.loadUserByUsername("user@test.local"));
    }

    void expect(int code, MockHttpServletRequestBuilder request) throws Exception {

        mvc.perform(request.header("Authorization", "Bearer " + token))
                .andExpect(status().is(code));
    }

    @Test
    void missingTokenIs401() throws Exception {

        mvc.perform(get("/api/records")).andExpect(status().isUnauthorized());
    }

    @Test
    void userOnAdminEndpointsIs403() throws Exception {

        expect(403, get("/api/admin/conflicts"));
        expect(403, delete("/api/records/1"));
    }

    @Test
    void badRequestsKeepTheirOwnStatus() throws Exception {

        expect(400, post("/api/records").contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"t\",\"description\":\"d\",\"status\":\"DONE\"}"));
        expect(415, post("/api/records").contentType(MediaType.TEXT_PLAIN).content("x"));
        expect(405, patch("/api/records/1"));
        expect(404, get("/api/nothing"));
    }
}
