package org.parkinglot.lab4parkinglot1.ejb;

import de.hilling.junit.cdi.CdiTestJunitExtension;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(CdiTestJunitExtension.class)
class CarsBeanTest {

    @Inject
    CarsBean carsBean;

    @Inject
    UsersBean usersBean;

    @Test
    void createCar() {
        // arrange
        usersBean.createUser(
                "carowner",
                "owner@test.com",
                "parola123",
                Collections.emptyList()
        );

        Long userId = usersBean.findAllUsers().stream()
                .filter(user -> user.getUsername().equals("carowner"))
                .findFirst()
                .orElseThrow()
                .getId();

        String licensePlate = "SB01ABC";
        String parkingSpot = "Spot 1";

        // act
        carsBean.createCar(licensePlate, parkingSpot, userId);

        // assert
        assertTrue(
                carsBean.findAllCars().stream()
                        .anyMatch(car -> car.getLicensePlate().equals(licensePlate))
        );
    }
}