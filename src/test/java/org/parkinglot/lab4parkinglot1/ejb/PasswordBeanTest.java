
package org.parkinglot.lab4parkinglot1.ejb;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PasswordBeanTest {

    @Test
    void convertToSha256() {
        // arrange
        PasswordBean passwordBean = new PasswordBean();
        String password = "parola123";

        // act
        String result = passwordBean.convertToSha256(password);

        // assert
        assertEquals(
                "a3a2754f94b4f8c1ca8d29290bc37ba90cedf0e13a9e702a829740835e5ed564",
                result
        );
    }
}
