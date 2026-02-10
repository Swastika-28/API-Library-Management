package com.practice.librarymanagement.service;

import com.practice.librarymanagement.dto.BookDto;
import com.practice.librarymanagement.entity.Book;
import com.practice.librarymanagement.repo.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LibraryService {
    @Autowired
    private BookRepo bookRepo;

    public List<BookDto> getBooksByIsbn(String search) {
        List<Book> books = bookRepo.findBooksByIsbnSearch(search);
        List<BookDto> bookDtos = new ArrayList<>();
        for (Book book : books) {
            BookDto bookDto = new BookDto(book.getTitle(), book.getAuthor().getName(), book.getIsbn());
            bookDtos.add(bookDto);
        }
        return bookDtos;
    }

    public Page<BookDto> findAllBooks(int page, int size, String sortBy, String direction) {
        Sort sort = Sort.by(Sort.Direction.fromString(direction), sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);
        return bookRepo.findAll(pageable).map(this::convertToDto);

    }

    private BookDto convertToDto(Book book) {
        BookDto bookDto = new BookDto();
        bookDto.setTitle(book.getTitle());
        bookDto.setIsbn(book.getIsbn());
        bookDto.setAuthorName(book.getAuthor().getName());
        return bookDto;
    }
}
