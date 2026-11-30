package com.sqelab.lab06;

import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

class ReturnBookServiceTest {

    private BookRepository bookRepo;
    private FineService fineService;
    private NotificationService notifier;
    private ReturnBookService service;

    @BeforeEach
    void setUp() {
        bookRepo = mock(BookRepository.class);
        fineService = mock(FineService.class);
        notifier = mock(NotificationService.class);
        service = new ReturnBookService(bookRepo, fineService, notifier);
    }

    // Test 1
    @Test
    void returnBookOnTime() {
        service.returnBook("S1", "B1", 0);
        
        verify(bookRepo).markReturned("B1");
        verifyNoInteractions(fineService, notifier); 
    }

    // Test 2
    @Test
    void returnBookLate() {
        service.returnBook("S1", "B1", 5);
        
        verify(bookRepo).markReturned("B1");
        verify(fineService).addFine("S1", 50); // 5 days * 10 = 50
        verify(notifier).sendMessage("S1", "You have a fine of Rs. 50");
    }

    // Test 3
    @Test
    void returnBookNegativeDaysThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.returnBook("S1", "B1", -1);
        });
        
        verifyNoInteractions(bookRepo, fineService, notifier);
    }

    // Test 4
    @Test
    void returnBookOneDayLate() {
        service.returnBook("S1", "B1", 1);
        
        verify(bookRepo).markReturned("B1");
        verify(fineService).addFine("S1", 10); // 1 day * 10 = 10
        verify(notifier).sendMessage("S1", "You have a fine of Rs. 10");
    }
}