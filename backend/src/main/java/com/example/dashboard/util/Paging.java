package com.example.dashboard.util;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public final class Paging {

    private Paging() {
    }

    public static <T> PageResponse<T> from(List<T> source,
                                           PageRequest request,
                                           Comparator<T> comparator) {
        if (source == null || source.isEmpty()) {
            return new PageResponse<>(
                    List.of(),
                    0,
                    0,
                    request.getPage(),
                    request.getSize(),
                    request.getSortBy(),
                    request.getDirection()
            );
        }

        Comparator<T> effectiveComparator = comparator;
        if (request.getDirection() == SortDirection.DESC) {
            effectiveComparator = comparator.reversed();
        }

        List<T> sorted = source.stream()
                .sorted(effectiveComparator)
                .collect(Collectors.toList());

        int fromIndex = request.getPage() * request.getSize();
        if (fromIndex >= sorted.size()) {
            return new PageResponse<>(
                    List.of(),
                    sorted.size(),
                    calculateTotalPages(sorted.size(), request.getSize()),
                    request.getPage(),
                    request.getSize(),
                    request.getSortBy(),
                    request.getDirection()
            );
        }

        int toIndex = Math.min(fromIndex + request.getSize(), sorted.size());
        List<T> pageContent = sorted.subList(fromIndex, toIndex);

        return new PageResponse<>(
                pageContent,
                sorted.size(),
                calculateTotalPages(sorted.size(), request.getSize()),
                request.getPage(),
                request.getSize(),
                request.getSortBy(),
                request.getDirection()
        );
    }

    private static int calculateTotalPages(long totalElements, int pageSize) {
        if (pageSize <= 0) {
            return 1;
        }
        return (int) ((totalElements + pageSize - 1) / pageSize);
    }
}

