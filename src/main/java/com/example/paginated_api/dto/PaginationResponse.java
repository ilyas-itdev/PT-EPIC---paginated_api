package com.example.paginated_api.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaginationResponse<T> {
    private int page;
    private int size;
    private long totalItems;
    private int totalPages;
    private List<T> data;

}