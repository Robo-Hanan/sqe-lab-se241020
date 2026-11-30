package com.sqelab.lab06;

public class ReturnBookService {
    private final BookRepository bookRepo;
    private final FineService fineService;
    private final NotificationService notifier;

    public ReturnBookService(BookRepository bookRepo, FineService fineService, NotificationService notifier) {
        this.bookRepo = bookRepo;
        this.fineService = fineService;
        this.notifier = notifier;
    }

    public void returnBook(String studentId, String bookId, int daysLate) {
        // Rule: Negative days late is not valid
        if (daysLate < 0) {
            throw new IllegalArgumentException("Days late cannot be negative");
        }

        // Always mark the book as returned
        bookRepo.markReturned(bookId);

        // If late, calculate fine, record it, and send a message
        if (daysLate > 0) {
            int fineAmount = daysLate * 10;
            fineService.addFine(studentId, fineAmount);
            notifier.sendMessage(studentId, "You have a fine of Rs. " + fineAmount);
        }
    }
}