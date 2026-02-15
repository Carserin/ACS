package com.acs.model;

import java.util.regex.Pattern;

public record User(String username, String fullName, String email) {

    private static final Pattern USERNAME_PATTERN =
            Pattern.compile("^[a-zA-Z0-9_]{3,20}$");

    public static User validate(String username, String fullName, String email) {

        if (username == null || fullName == null || email == null)
            throw new IllegalArgumentException("Fields cannot be null");

        if (!USERNAME_PATTERN.matcher(username).matches())
            throw new IllegalArgumentException("Invalid username format");

        if (fullName.isBlank())
            throw new IllegalArgumentException("Full name cannot be empty");

        if (!email.contains("@") || !email.substring(email.indexOf("@")).contains("."))
            throw new IllegalArgumentException("Invalid email format");

        return new User(username, fullName, email);
    }

    public String format() {
        return username + " (" + fullName + ") <" + email + ">";
    }
}
