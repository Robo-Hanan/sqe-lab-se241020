package com.sqelab.lab06;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class LibraryServiceTest {

    // 1. Create the fake objects (Mocks)
    private BookRepository bookRepo;
    private FineService fineService;
    private NotificationService notifier;
    
    // The actual class we are testing
    private LibraryService service;

    @BeforeEach
    void setUp() {
        bookRepo = mock(BookRepository.class);
        fineService = mock(FineService.class);
        notifier = mock(NotificationService.class);
        
        service = new LibraryService(bookRepo, fineService, notifier);
    }

    // TEST 1
    @Test
    void studentWithUnpaidFineCannotBorrow() {
        when(fineService.getUnpaidFine("S1001")).thenReturn(500);

        assertThrows(IllegalStateException.class, () -> {
            service.borrowBook("S1001", "B101");
        });

        // Mock Check
        verifyNoInteractions(bookRepo, notifier);
    }

    // Req 2
    @Test
    void unavailableBookReturnsFalse() {
        when(fineService.getUnpaidFine("S1001")).thenReturn(0);
        when(bookRepo.isAvailable("B101")).thenReturn(false);

        // Act
        boolean result = service.borrowBook("S1001", "B101");

        // Assert
        assertFalse(result);
        
        // Mock Check
        verify(bookRepo, never()).markBorrowed(anyString(), anyString());
        
        // Mock Check
        verifyNoInteractions(notifier);
    }

    // Req 3
    @Test
    void successfulBorrowMarksBookAndSendsMessage() {
        when(fineService.getUnpaidFine("S1001")).thenReturn(0);
        when(bookRepo.isAvailable("B101")).thenReturn(true);

        // Act
        boolean result = service.borrowBook("S1001", "B101");

        // Assert
        assertTrue(result);

        // Mock Check
        verify(bookRepo).markBorrowed("B101", "S1001");
        verify(notifier).sendMessage("S1001", "Book B101 issued");
    }
}