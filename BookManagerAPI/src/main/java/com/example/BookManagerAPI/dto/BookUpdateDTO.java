package com.example.BookManagerAPI.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookUpdateDTO {
    @Size(min = 2, max = 255, message = "Title must be between 2 and 255 characters")
    private String title;

    @Pattern(regexp = "^[0-9]{13}$", message = "ISBN must be exactly 13 digits")
    private String isbn;

    @Size(max = 100, message = "Author name must be at most 100 characters")
    private String author;
}
