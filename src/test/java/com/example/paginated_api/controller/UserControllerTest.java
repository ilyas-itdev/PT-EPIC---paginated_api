package com.example.paginated_api.controller;

import com.example.paginated_api.service.UserService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.mockito.Mockito.*;

import com.example.paginated_api.dto.PaginationResponse;
import com.example.paginated_api.model.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.*;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @Test
    void testControllerReturnsValidResponse() throws Exception {
        PaginationResponse<User> mockResponse =
                new PaginationResponse<>(1, 5, 100, 20, List.of(
                        new User(1, "Foo", "Bar", 20, "foo@mail.com")
                ));

        when(userService.getUsers(1, 5, null)).thenReturn(mockResponse);

        mockMvc.perform(get("/api/users?page=1&size=5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.page").value(1))
                .andExpect(jsonPath("$.data").isArray());
    }
}