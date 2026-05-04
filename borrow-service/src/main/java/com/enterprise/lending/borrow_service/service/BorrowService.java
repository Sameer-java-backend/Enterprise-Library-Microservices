package com.enterprise.lending.borrow_service.service;


import com.enterprise.lending.borrow_service.client.BookServiceClient;
import com.enterprise.lending.borrow_service.entity.BorrowRecord;
import com.enterprise.lending.borrow_service.repository.BorrowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class BorrowService {

    @Autowired
    private BorrowRepository borrowRepository;

    @Autowired
    private BookServiceClient bookServiceClient;

    public String borrowBook(Long bookId, String userId) {
        try {

            Object book = bookServiceClient.getBookById(bookId);


            BorrowRecord record = new BorrowRecord(bookId, userId, LocalDate.now());
            record.setReturnDate(LocalDate.now().plusDays(14));
            borrowRepository.save(record);
            bookServiceClient.reduceBookStock(bookId);

            return "Success! Book ID " + bookId + " udhaar de di gayi hai user: " + userId + " ko.";

        } catch (Exception e) {
            return "Failed! Book ID " + bookId + " library me available nahi hai.";
        }
    }
}
