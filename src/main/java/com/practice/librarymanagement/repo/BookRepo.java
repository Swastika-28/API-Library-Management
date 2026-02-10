package com.practice.librarymanagement.repo;

import com.practice.librarymanagement.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookRepo extends JpaRepository<Book, Long> {
    @Query("SELECT b FROM Book b WHERE b.isbn LIKE %:search%")
    public List<Book> findBooksByIsbnSearch(@Param("search") String suffix);


}
