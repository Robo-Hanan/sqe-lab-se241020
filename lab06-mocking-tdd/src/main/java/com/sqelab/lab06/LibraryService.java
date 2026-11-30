package com.sqelab.lab06;

public class LibraryService {
    private final BookRepository bookRepo;
    private final FineService fineService;
    private final NotificationService notifier;

    // Dependencies are injected via constructor
    public LibraryService(BookRepository bookRepo, FineService fineService, NotificationService notifier) {
        this.bookRepo = bookRepo;
        this.fineService = fineService;
        this.notifier = notifier;
    }

    public boolean borrowBook(String studentId, String bookId) {
        // Req 1: Check for unpaid fine
        if (fineService.getUnpaidFine(studentId) > 0) {
            throw new IllegalStateException("Unpaid fine");
        }
        
        // Req 2: Check if book is available
        if (!bookRepo.isAvailable(bookId)) {
            return false;
        }
        
        // Req 3: Mark as borrowed and send message
        bookRepo.markBorrowed(bookId, studentId);
        notifier.sendMessage(studentId, "Book " + bookId + " issued");
        return true;
    }
}