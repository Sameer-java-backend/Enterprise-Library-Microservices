package com.enterprise.lending.borrow_service.controller;


import com.enterprise.lending.borrow_service.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/borrow")
public class BorrowController {

    @Autowired
    private BorrowService borrowService;


    @PostMapping("/{bookId}/{userId}")
    public String borrowBook(@PathVariable Long bookId, @PathVariable String userId) {
        return borrowService.borrowBook(bookId, userId);
    }
}
