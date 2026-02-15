package com.acs;

import com.acs.model.User;
import com.acs.model.Permission;

public class Main {
    public static void main(String[] args) {
        try {
            // Тест User
            User user = User.validate("john_doe", "John Doe", "john@example.com");
            System.out.println(user.format());

            // Тест Permission
            Permission perm = new Permission("read", "users", "Can read user data");
            System.out.println(perm.format());

        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}