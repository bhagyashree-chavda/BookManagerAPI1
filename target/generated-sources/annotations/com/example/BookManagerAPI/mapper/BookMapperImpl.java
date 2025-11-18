package com.example.BookManagerAPI.mapper;

import com.example.BookManagerAPI.dto.BookCreateDTO;
import com.example.BookManagerAPI.dto.BookResponseDTO;
import com.example.BookManagerAPI.dto.BookUpdateDTO;
import com.example.BookManagerAPI.model.Book;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-18T14:29:04+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Microsoft)"
)
@Component
public class BookMapperImpl implements BookMapper {

    @Override
    public BookResponseDTO toResponseDTO(Book book) {
        if ( book == null ) {
            return null;
        }

        BookResponseDTO bookResponseDTO = new BookResponseDTO();

        return bookResponseDTO;
    }

    @Override
    public Book toEntity(BookCreateDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Book.BookBuilder book = Book.builder();

        book.title( dto.getTitle() );
        book.isbn( dto.getIsbn() );

        return book.build();
    }

    @Override
    public void updateEntityFromDTO(BookUpdateDTO dto, Book book) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getTitle() != null ) {
            book.setTitle( dto.getTitle() );
        }
        if ( dto.getIsbn() != null ) {
            book.setIsbn( dto.getIsbn() );
        }
    }

    @Override
    public List<BookResponseDTO> toResponseDTOList(List<Book> books) {
        if ( books == null ) {
            return null;
        }

        List<BookResponseDTO> list = new ArrayList<BookResponseDTO>( books.size() );
        for ( Book book : books ) {
            list.add( toResponseDTO( book ) );
        }

        return list;
    }
}
