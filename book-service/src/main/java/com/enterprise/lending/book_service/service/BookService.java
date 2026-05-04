package com.enterprise.lending.book_service.service;

import com.enterprise.lending.book_service.dto.BookDto;
import com.enterprise.lending.book_service.entity.Book;
import com.enterprise.lending.book_service.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book addBook(BookDto bookDto) {
        Optional<Book> existingBook = bookRepository.findByIsbn(bookDto.getIsbn());
        if (existingBook.isPresent()) {
            throw new RuntimeException("Error: Book Already Available With This ISBN ");
        }
        Book newBook = new Book();
        newBook.setTitle(bookDto.getTitle());
        newBook.setAuthor(bookDto.getAuthor());
        newBook.setIsbn(bookDto.getIsbn());
        newBook.setAvailableCopies(bookDto.getAvailableCopies());

        return bookRepository.save(newBook);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Error: Did not find book!"));
    }

    public Book updateBook(Long id, BookDto updatedBookDto) {
        //Check Book available or not
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Error: Book Not Found !"));

        //if book find then update it
        existingBook.setTitle(updatedBookDto.getTitle());
        existingBook.setAuthor(updatedBookDto.getAuthor());
        existingBook.setAvailableCopies(updatedBookDto.getAvailableCopies());

        // save the updated book
        return bookRepository.save(existingBook);
    }

    public void deleteBook(Long id) {
        // Check book exist or not
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Error: Book not found!"));

        //Delete if found
        bookRepository.delete(existingBook);
    }

    public void reduceStock(Long id) {
        // Repository ke through database se book nikalo
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        // Logic check: Agar copy bachi hai tabhi minus karo
        if (book.getAvailableCopies() > 0) {
            book.setAvailableCopies(book.getAvailableCopies() - 1);
            bookRepository.save(book);
        } else {
            throw new RuntimeException("Book is out of stock!");
        }
    }

}
