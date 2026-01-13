package com.example.dashboard.util;

public enum SortDirection {
    ASC,
    DESC;

    public static SortDirection from(String value) {
        if (value == null) {
            return ASC;
        }
        return "desc".equalsIgnoreCase(value) ? DESC : ASC;
    }
}

