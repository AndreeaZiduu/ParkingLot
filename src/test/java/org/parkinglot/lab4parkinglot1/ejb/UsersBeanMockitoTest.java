package org.parkinglot.lab4parkinglot1.ejb;

import de.hilling.junit.cdi.CdiTestJunitExtension;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(CdiTestJunitExtension.class)
@ExtendWith(MockitoExtension.class)
class UsersBeanMockitoTest {

    @Mock
    PasswordBean passwordBean;

    @Inject
    UsersBean usersBean;

    @Test
    void createUser() {
        // arrange
        when(passwordBean.convertToSha256("parola123"))
                .thenReturn("hashedPassword");

        // act
        usersBean.createUser(
                "mockuser",
                "mock@test.com",
                "parola123",
                Collections.emptyList()
        );

        // assert
        verify(passwordBean).convertToSha256("parola123");

        assertTrue(
                usersBean.findAllUsers().stream()
                        .anyMatch(user -> user.getUsername().equals("mockuser"))
        );
    }
}