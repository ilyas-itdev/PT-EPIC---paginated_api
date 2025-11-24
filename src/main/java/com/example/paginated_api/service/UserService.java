package com.example.paginated_api.service;

import com.example.paginated_api.dto.PaginationResponse;
import com.example.paginated_api.model.User;
import com.example.paginated_api.model.ExternalUsersResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final ExternalUserClient externalUserClient;

    public UserService(ExternalUserClient externalUserClient) {
        this.externalUserClient = externalUserClient;
    }

    public PaginationResponse<User> getUsers(int page, int size, String nameFilter) {
        if (page <= 0 || size <= 0) {
            throw new IllegalArgumentException("page and size must be > 0");
        }

        ExternalUsersResponse ext = externalUserClient.fetchAllUsers();
        if (ext == null || ext.getUsers() == null) {
            throw new RuntimeException("External API returned no data");
        }

        // optional: filter by name
        List<User> all = ext.getUsers();
        if (nameFilter != null && !nameFilter.isBlank()) {
            String q = nameFilter.toLowerCase();
            all = all.stream()
                    .filter(u -> (u.getFirstName() != null && u.getFirstName().toLowerCase().contains(q))
                              || (u.getLastName() != null && u.getLastName().toLowerCase().contains(q)))
                    .collect(Collectors.toList());
        }

        long totalItems = all.size();
        int totalPages = (int) Math.ceil((double) totalItems / size);
        int fromIndex = (page - 1) * size;
        int toIndex = Math.min(fromIndex + size, all.size());

        List<User> data;
        if (fromIndex >= all.size()) {
            data = List.of(); // empty
        } else {
            data = all.subList(fromIndex, toIndex);
        }

        PaginationResponse<User> response = new PaginationResponse<>();
        response.setPage(page);
        response.setSize(size);
        response.setTotalItems(totalItems);
        response.setTotalPages(totalPages);
        response.setData(data);
        return response;
    }
}

