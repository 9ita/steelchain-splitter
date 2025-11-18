package com.example.steelchain.model;

public class FieldParseResult {
    private final int index;
    private final FieldSpec spec;
    private final String value;
    private final boolean truncated;
    private final String message;

    public FieldParseResult(int index, FieldSpec spec, String value, boolean truncated, String message) {
        this.index = index;
        this.spec = spec;
        this.value = value;
        this.truncated = truncated;
        this.message = message;
    }

    public int getIndex() {
        return index;
    }

    public FieldSpec getSpec() {
        return spec;
    }

    public String getValue() {
        return value;
    }

    public boolean isTruncated() {
        return truncated;
    }

    public String getMessage() {
        return message;
    }
}
