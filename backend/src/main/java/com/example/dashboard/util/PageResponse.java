package com.example.dashboard.util;

import java.util.List;

public class PageResponse<T> {

    private final List<T> items;
    private final long totalElements;
    private final int totalPages;
    private final int page;
    private final int size;
    private final String sortBy;
    private final SortDirection direction;

    public PageResponse(List<T> items,
                        long totalElements,
                        int totalPages,
                        int page,
                        int size,
                        String sortBy,
                        SortDirection direction) {
        this.items = items;
        this.totalElements = totalElements;
        this.totalPages = totalPages;
        this.page = page;
        this.size = size;
        this.sortBy = sortBy;
        this.direction = direction;
    }

    public List<T> getItems() {
        return items;
    }

    public long getTotalElements() {
        return totalElements;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public int getPage() {
        return page;
    }

    public int getSize() {
        return size;
    }

    public String getSortBy() {
        return sortBy;
    }

    public SortDirection getDirection() {
        return direction;
    }
}

