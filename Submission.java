package com.example.LAB7.Modle;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Submission {
    @NotEmpty(message = "id should not be empty")
    @Size(min = 3, message = "id should be more than 2")
    private String id;

    @NotEmpty(message = "assignmentId should not be empty")
    private String assignmentId;

    @NotEmpty(message = "studentName should not be empty")
    @Size(min = 5, message = "studentName should be more than 4")
    private String studentName;

    @NotNull(message = "submissionDate should not be null")
    @PastOrPresent(message = "submissionDate should be past or present")
    private LocalDate submissionDate;

    @PositiveOrZero(message = "grade should be positive or zero")
    private int grade;

    @NotEmpty(message = "status should not be empty")
    @Pattern(regexp = "^(Submitted|Graded)$",
            message = "status should be Submitted or Graded")
    private String status;

}
