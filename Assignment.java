package com.example.LAB7.Modle;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Assignment {
    @NotEmpty(message = "id should not be empty")
    @Size(min = 3, message = "id should be more than 2")
    private String id;

    @NotEmpty(message = "title should not be empty")
    @Size(min = 5, message = "title should be more than 4")
    private String title;

    @NotEmpty(message = "description should not be empty")
    @Size(min = 16, message = "description should be more than 15")
    private String description;

    @NotNull(message = "dueDate should not be null")
    @FutureOrPresent(message = "dueDate should be present or future")
    private LocalDate dueDate;

    @Positive(message = "maxGrade should be positive")
    private int maxGrade;


}
