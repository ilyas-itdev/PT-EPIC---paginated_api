package com.example.paginated_api.controller;

import com.example.paginated_api.dto.PaginationResponse;
import com.example.paginated_api.model.User;
import com.example.paginated_api.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService) { this.userService = userService; }

    @GetMapping
    public ResponseEntity<PaginationResponse<User>> getUsers(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String name
    ) {
        if (page <= 0 || size <= 0) {
            throw new IllegalArgumentException("page and size must be greater than 0");
        }
        PaginationResponse<User> resp = userService.getUsers(page, size, name);
        return ResponseEntity.ok(resp);
    }
}

