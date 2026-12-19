package org.parkinglot.lab4parkinglot1.ejb;

import de.hilling.junit.cdi.CdiTestJunitExtension;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(CdiTestJunitExtension.class)
class UsersBeanTest {

    @Inject
    UsersBean usersBean;

    @Test
    void createUser() {
        // arrange
        String username = "testuser";
        String email = "test@test.com";
        String password = "parola123";

        // act
        usersBean.createUser(
                username,
                email,
                password,
                Collections.emptyList()
        );

        // assert
        assertTrue(
                usersBean.findAllUsers().stream()
                        .anyMatch(user -> user.getUsername().equals(username))
        );
    }
}
