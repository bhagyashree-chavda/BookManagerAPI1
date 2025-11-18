package com.example.BookManagerAPI.service;

import com.example.BookManagerAPI.dto.BookCreateDTO;
import com.example.BookManagerAPI.dto.BookResponseDTO;
import com.example.BookManagerAPI.dto.BookUpdateDTO;
import com.example.BookManagerAPI.exception.BookNotFoundException;
import com.example.BookManagerAPI.exception.DuplicateIsbnException;
import com.example.BookManagerAPI.mapper.BookMapper;
import com.example.BookManagerAPI.model.Book;
import com.example.BookManagerAPI.repository.BookRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.cache.annotation.Cacheable;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class BookService implements  IBookService  {
    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    // Create book
    @Transactional
    @Override
    public BookResponseDTO createBook(BookCreateDTO dto) {
        log.info("Creating book with ISBN: {}", dto.getIsbn());
        checkDuplicateIsbn(dto.getIsbn(), null);

        Book book = bookMapper.toEntity(dto);
        Book savedBook = bookRepository.save(book);
        return bookMapper.toResponseDTO(savedBook);
    }

    // Get book by ID with caching
    @Transactional(readOnly = true)
    @Cacheable(value = "books", key = "#id")
    @Override
    public BookResponseDTO getBookById(Long id) {
        log.info("Fetching book by ID: {}", id);
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book with ID " + id + " not found"));
        return bookMapper.toResponseDTO(book); // map inside transaction
    }

    // Get all books (paginated)
    @Transactional(readOnly = true)
    @Override
    public Page<BookResponseDTO> getAllBooks(Pageable pageable) {
        log.info("Fetching all books with pagination: page={}, size={}", pageable.getPageNumber(), pageable.getPageSize());
        return bookRepository.findAll(pageable)
                .map(bookMapper::toResponseDTO);
    }

    // Update book
    @Transactional
    @Override
    public BookResponseDTO updateBook(Long id, BookUpdateDTO dto) {
        log.info("Updating book ID: {}", id);

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book with ID " + id + " not found"));

        checkDuplicateIsbn(dto.getIsbn(), id);

        // Partial update via MapStruct
        bookMapper.updateEntityFromDTO(dto, book);

        Book updatedBook = bookRepository.save(book);
        return bookMapper.toResponseDTO(updatedBook);
    }

    // Delete book
    @Transactional
    @Override
    public void deleteBook(Long id) {
        log.info("Deleting book ID: {}", id);
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book with ID " + id + " not found"));
        bookRepository.delete(book);
    }

    // Centralized duplicate ISBN check
    private void checkDuplicateIsbn(String isbn, Long excludeId) {
        if (isbn != null) {
            boolean exists = (excludeId == null)
                    ? bookRepository.existsByIsbn(isbn)
                    : bookRepository.existsByIsbnAndIdNot(isbn, excludeId);

            if (exists) {
                log.warn("Duplicate ISBN detected: {}", isbn);
                throw new DuplicateIsbnException("Book with ISBN " + isbn + " already exists");
            }
        }
    }

}
