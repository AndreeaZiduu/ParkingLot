package org.parkinglot.lab4parkinglot1.ejb;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InvoiceBeanTest {

    @Test
    void getUserIds() {
        // arrange
        InvoiceBean invoiceBean = new InvoiceBean();

        // act
        Set<Long> userIds = invoiceBean.getUserIds();

        // assert
        assertTrue(userIds.isEmpty());
    }

    @Test
    void setUserIds() {
        // arrange
        InvoiceBean invoiceBean = new InvoiceBean();
        Set<Long> userIds = Set.of(1L, 2L, 3L);

        // act
        invoiceBean.setUserIds(userIds);

        // assert
        assertEquals(userIds, invoiceBean.getUserIds());
    }
}