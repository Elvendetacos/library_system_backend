package com.testrocket.library_system_rocket.service.impl;

import com.testrocket.library_system_rocket.persistance.model.Book;
import com.testrocket.library_system_rocket.persistance.repository.IBookRepository;
import com.testrocket.library_system_rocket.service.IBookService;
import com.testrocket.library_system_rocket.web.dto.request.BookRequest;
import com.testrocket.library_system_rocket.web.dto.response.BookResponse;
import com.testrocket.library_system_rocket.web.exception.ResourceNotFoundException;
import com.testrocket.library_system_rocket.service.ICategoryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookServiceImpl implements IBookService {
    @Autowired
    private IBookRepository bookRepository;

    @Autowired
    private ICategoryService categoryService;

    @Override
    public int create(BookRequest bookRequest) {
        if (!categoryService.existsById(bookRequest.getCategoryId())) {
            throw new IllegalArgumentException("Categoría inválida con ID: " + bookRequest.getCategoryId());
        }

        Book book = toEntity(bookRequest);
        return bookRepository.save(book);
    }

    @Override
    public BookResponse getById(Long bookId) {
        Book book = bookRepository.findByIdWithCategory(bookId);
        if (book == null) {
            throw ResourceNotFoundException.book(bookId);
        }
        return toResponse(book);
    }

    @Override
    public List<BookResponse> getAll() {
        List<Book> books = bookRepository.findAll();
        return books.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long bookId) {
        Book book = bookRepository.findById(bookId);
        if (book == null) {
            throw ResourceNotFoundException.book(bookId);
        }
        bookRepository.deleteById(bookId);
    }

    @Override
    public List<BookResponse> getByCategoryId(Long categoryId) {
        if (!categoryService.existsById(categoryId)) {
            throw new IllegalArgumentException("Categoría no encontrada con ID: " + categoryId);
        }

        List<Book> books = bookRepository.findByCategoryId(categoryId);
        return books.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public boolean hasAvailableCopies(Long bookId) {
        Book book = bookRepository.findById(bookId);
        if (book == null) {
            throw ResourceNotFoundException.book(bookId);
        }
        return book.getAvailableCopies() > 0;
    }

    private Book toEntity(BookRequest request) {
        Book book = new Book();
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setCategoryId(request.getCategoryId());
        book.setDescription(request.getDescription());
        book.setTotalCopies(request.getTotalCopies());
        book.setAvailableCopies(request.getAvailableCopies());
        book.setPages(request.getPages());
        book.setPublicationDate(request.getPublicationDate());
        return book;
    }

    private BookResponse toResponse(Book book) {
        return BookResponse.builder()
                .bookId(book.getBookId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .categoryId(book.getCategoryId())
                .description(book.getDescription())
                .totalCopies(book.getTotalCopies())
                .availableCopies(book.getAvailableCopies())
                .pages(book.getPages())
                .publicationDate(book.getPublicationDate())
                .build();
    }
}
