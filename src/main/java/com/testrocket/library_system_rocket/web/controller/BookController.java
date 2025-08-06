package com.testrocket.library_system_rocket.web.controller;

import com.testrocket.library_system_rocket.service.IBookService;
import com.testrocket.library_system_rocket.web.dto.request.BookRequest;
import com.testrocket.library_system_rocket.web.dto.response.BookResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    @Autowired
    private IBookService bookService;

    @PostMapping("/")
    public int createBook(@RequestBody BookRequest bookRequest) {
        return bookService.create(bookRequest);
    }

    @GetMapping("/{bookId}")
    public BookResponse getBookById(@PathVariable Long bookId) {
        return bookService.getById(bookId);
    }

    @GetMapping("/all")
    public List<BookResponse> getAllBooks() {
        return bookService.getAll();
    }

    @DeleteMapping("/delete/{bookId}")
    public void deleteBook(@PathVariable Long bookId) {
        bookService.delete(bookId);
    }

    @GetMapping("/category/{categoryId}")
    public List<BookResponse> getBooksByCategoryId(@PathVariable Long categoryId) {
        return bookService.getByCategoryId(categoryId);
    }

    @GetMapping("/copies/{bookId}")
    public boolean getBooksByCopies(@PathVariable Long bookId) {
        return bookService.hasAvailableCopies(bookId);
    }
}
