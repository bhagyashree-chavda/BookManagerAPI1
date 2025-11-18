package com.example.BookManagerAPI.mapper;

import com.example.BookManagerAPI.dto.BookCreateDTO;
import com.example.BookManagerAPI.dto.BookResponseDTO;
import com.example.BookManagerAPI.dto.BookUpdateDTO;
import com.example.BookManagerAPI.model.Book;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface BookMapper {
    // Entity → ResponseDTO
    BookResponseDTO toResponseDTO(Book book);

    // CreateDTO → Entity
    Book toEntity(BookCreateDTO dto);

    // Update entity from UpdateDTO (partial update)
    void updateEntityFromDTO(BookUpdateDTO dto, @MappingTarget Book book);

    // Optional: map list of entities → list of DTOs
    List<BookResponseDTO> toResponseDTOList(List<Book> books);
}
