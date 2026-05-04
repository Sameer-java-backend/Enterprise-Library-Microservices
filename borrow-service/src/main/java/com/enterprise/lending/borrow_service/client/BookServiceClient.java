package com.enterprise.lending.borrow_service.client;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(name = "BOOK-SERVICE")
public interface BookServiceClient {

    
    @GetMapping("/api/books/{id}")
    Object getBookById(@PathVariable("id") Long id);

    @PutMapping("/api/books/{id}/reduce-stock")
    void reduceBookStock(@PathVariable("id") Long id);

}
