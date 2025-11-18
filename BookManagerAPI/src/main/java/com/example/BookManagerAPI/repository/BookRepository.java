package com.example.BookManagerAPI.repository;

import com.example.BookManagerAPI.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book,Long> {

    // Check if ISBN exists
    boolean existsByIsbn(String isbn);

    // Check if ISBN exists excluding a specific book ID
    boolean existsByIsbnAndIdNot(String isbn, Long id);
}
