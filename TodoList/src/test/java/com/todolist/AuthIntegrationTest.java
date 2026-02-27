package com.todolist;


import com.todolist.dto.LoginRequest;
import com.todolist.entity.User;
import com.todolist.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import tools.jackson.databind.ObjectMapper;

import java.net.URI;

import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
@AutoConfigureMockMvc
public class AuthIntegrationTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    UserRepository userRepository;

    @Autowired
    ObjectMapper objectMapper;


    @Test
    void unauthenticatedUserCannotAccessMeEndPoint() throws Exception {
        mockMvc.perform(get("/api/users/me"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void login_createsAuthenticatedSession() throws Exception {

        // arrange
        LoginRequest login = new LoginRequest("tohir1", "123");

        MvcResult result =
                mockMvc.perform(post(URI.create("/auth/login"))
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(login)))
                        .andExpect(status().isOk())
                        .andReturn();

        MockHttpSession session =
                (MockHttpSession) result.getRequest().getSession(false);

        assertNotNull(session);
    }

    @Test
    void authenticatedUser_canAccessMeEndpoint() throws Exception {

        // login
        LoginRequest login = new LoginRequest("tohir1", "123");

        MvcResult loginResult =
                mockMvc.perform(post("/auth/login")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(login))
                        )
                        .andReturn();

        MockHttpSession session =
                (MockHttpSession) loginResult.getRequest().getSession(false);

        // access protected endpoint
        assert session != null;
        mockMvc.perform(get("/api/users/me")
                        .session(session))
                .andExpect(status().isOk());
    }

    @Test
    void userACanNotDeleteAnotherUserTask() throws Exception {

        LoginRequest login = new LoginRequest("tohir1", "123");

        MvcResult loginResult =
                mockMvc.perform(post("/auth/login")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(login)))
                        .andReturn();

        MockHttpSession session =
                (MockHttpSession) loginResult.getRequest().getSession(false);

        // access protected endpoint
        assert session != null;
        mockMvc.perform(delete("/api/users/2")
                        .session(session))
                .andExpect(status().isNotFound());

    }

    @Test
    void userACanNotReadUserBTask() throws Exception {
        LoginRequest login = new LoginRequest("tohir1", "123");

        MvcResult loginResult =
                mockMvc.perform(post("/auth/login")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(login)))
                        .andReturn();


        MockHttpSession session =
                (MockHttpSession) loginResult.getRequest().getSession(false);

        // access protected endpoint
        assert session != null;
        mockMvc.perform(get("/api/users/tasks/2")
                        .session(session))
                .andExpect(status().isNotFound());
    }

    @Test
    void usersOnlySeeTheirOwnTasks() throws Exception {
        LoginRequest login = new LoginRequest("julius", "123");


        MvcResult loginResult =
                mockMvc.perform(post("/auth/login")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(login)))
                        .andReturn();

        MockHttpSession session =
                (MockHttpSession) loginResult.getRequest().getSession(false);

        User userA = userRepository.findByUsername("julius");

        // access protected endpoint
        assert session != null;
        mockMvc.perform(get("/api/users/tasks").session(session))
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.content[*].userId")
                        .value(everyItem(is(userA.getId().intValue()))));
    }

}
