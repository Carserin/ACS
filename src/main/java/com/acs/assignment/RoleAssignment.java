package com.acs.assignment;

import com.acs.model.User;
import com.acs.model.Role;
import com.acs.model.AssignmentMetadata;

public interface RoleAssignment {

    String assignmentId();

    User user();

    Role role();

    AssignmentMetadata metadata();

    boolean isActive();

    String assignmentType();
}
