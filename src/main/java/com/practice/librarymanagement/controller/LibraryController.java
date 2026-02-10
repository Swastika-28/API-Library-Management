package com.practice.librarymanagement.controller;


import com.practice.librarymanagement.dto.BookDto;
import com.practice.librarymanagement.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class LibraryController {
    private final LibraryService libraryService;

    @Autowired
    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }


    @GetMapping("/search")
    public ResponseEntity<List<BookDto>> searchByIsbn(@RequestParam String search) {
        List<BookDto> bookDtos = libraryService.getBooksByIsbn(search);
        if (bookDtos.isEmpty()) {
            return ResponseEntity.noContent().build();
        } else {
            HttpHeaders httpHeaders = new HttpHeaders();
            httpHeaders.add("X-Total-Count", String.valueOf(bookDtos.size()));
            return new ResponseEntity<>(bookDtos, httpHeaders, HttpStatus.OK);
        }
    }

    @GetMapping("/getAllBooks")
    public ResponseEntity<Page<BookDto>> getAllBooks(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size, @RequestParam(defaultValue = "title") String sortBy, @RequestParam(defaultValue = "asc") String direction) {
        Page<BookDto> bookDtos = libraryService.findAllBooks(page, size, sortBy, direction);
        return ResponseEntity.ok(bookDtos);
    }
}
