package com.acs.model;

public record Permission(String name, String resource, String description) {

    public Permission {
        if (name == null || resource == null || description == null)
            throw new IllegalArgumentException("Fields cannot be null");

        name = name.toUpperCase();

        if (name.contains(" "))
            throw new IllegalArgumentException("Permission name cannot contain spaces");

        resource = resource.toLowerCase();

        if (description.isBlank())
            throw new IllegalArgumentException("Description cannot be empty");
    }

    public String format() {
        return name + " on " + resource + ": " + description;
    }

    public boolean matches(String namePattern, String resourcePattern) {
        return name.contains(namePattern.toUpperCase()) &&
                resource.contains(resourcePattern.toLowerCase());
    }
}
