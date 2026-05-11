package com.example.ch32;
public class NotFoundException extends ApiException {
    public NotFoundException(String resource, String id) {
        super(404, "not_found", resource + " not found: " + id);
    }
}
