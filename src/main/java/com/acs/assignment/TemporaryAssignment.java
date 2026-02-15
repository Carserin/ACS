package com.acs.assignment;

import com.acs.model.User;
import com.acs.model.Role;
import com.acs.model.AssignmentMetadata;
import java.time.LocalDateTime;

public class TemporaryAssignment extends AbstractRoleAssignment {

    private String expiresAt;
    private boolean autoRenew;

    public TemporaryAssignment(User user, Role role,
                               AssignmentMetadata metadata,
                               String expiresAt,
                               boolean autoRenew) {
        super(user, role, metadata);
        this.expiresAt = expiresAt;
        this.autoRenew = autoRenew;
    }

    @Override
    public boolean isActive() {
        return !isExpired();
    }

    public boolean isExpired() {
        return LocalDateTime.now()
                .isAfter(LocalDateTime.parse(expiresAt));
    }

    public void extend(String newExpirationDate) {
        this.expiresAt = newExpirationDate;
    }

    @Override
    public String assignmentType() {
        return "TEMPORARY";
    }
}
