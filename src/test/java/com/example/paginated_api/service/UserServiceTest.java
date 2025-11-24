package com.example.paginated_api.service;

import com.example.paginated_api.dto.PaginationResponse;
import com.example.paginated_api.model.ExternalUsersResponse;
import com.example.paginated_api.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {

    @Mock
    private ExternalUserClient externalUserClient;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    private List<User> sampleUsers(int count) {
        List<User> list = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            list.add(new User(i, "User" + i, "Test", 20, "u"+i+"@mail.com"));
        }
        return list;
    }

    @Test
    void testPaginationWorks() {
        ExternalUsersResponse ext = new ExternalUsersResponse(sampleUsers(100), 100, 0, 100);
        when(externalUserClient.fetchAllUsers()).thenReturn(ext);

        PaginationResponse<User> res = userService.getUsers(1, 10, null);

        assertEquals(1, res.getPage());
        assertEquals(10, res.getSize());
        assertEquals(100, res.getTotalItems());
        assertEquals(10, res.getTotalPages());
        assertEquals(10, res.getData().size());
    }

    @Test
    void testInvalidParams() {
        assertThrows(IllegalArgumentException.class, () -> userService.getUsers(0, 10, null));
        assertThrows(IllegalArgumentException.class, () -> userService.getUsers(1, 0, null));
    }
}