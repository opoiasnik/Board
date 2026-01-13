package com.example.dashboard.util;

public class PageRequest {

    private final int page;
    private final int size;
    private final String sortBy;
    private final SortDirection direction;

    private PageRequest(int page, int size, String sortBy, SortDirection direction) {
        this.page = Math.max(page, 0);
        this.size = size <= 0 ? 20 : size;
        this.sortBy = sortBy;
        this.direction = direction == null ? SortDirection.ASC : direction;
    }

    public static PageRequest of(int page, int size, String sortBy, String direction) {
        SortDirection dir = SortDirection.from(direction);
        return new PageRequest(page, size, sortBy, dir);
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

