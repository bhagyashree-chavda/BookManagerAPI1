package com.example.BookManagerAPI.service;

import com.example.BookManagerAPI.dto.BookCreateDTO;
import com.example.BookManagerAPI.dto.BookResponseDTO;
import com.example.BookManagerAPI.dto.BookUpdateDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface IBookService {
    BookResponseDTO createBook(BookCreateDTO dto);

    BookResponseDTO getBookById(Long id);

    Page<BookResponseDTO> getAllBooks(Pageable pageable);

    BookResponseDTO updateBook(Long id, BookUpdateDTO dto);

    void deleteBook(Long id);
}
