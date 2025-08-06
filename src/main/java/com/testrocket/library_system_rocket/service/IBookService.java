package com.testrocket.library_system_rocket.service;

import com.testrocket.library_system_rocket.web.dto.request.BookRequest;
import com.testrocket.library_system_rocket.web.dto.response.BookResponse;

import java.util.List;

public interface IBookService {
    int create(BookRequest bookRequest);
    BookResponse getById(Long bookId);
    List<BookResponse> getAll();
    void delete(Long bookId);
    List<BookResponse> getByCategoryId(Long categoryId);
    boolean hasAvailableCopies(Long bookId);
}
