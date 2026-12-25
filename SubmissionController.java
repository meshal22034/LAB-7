package com.example.LAB7.Controller;

import com.example.LAB7.Api.ApiResponse;
import com.example.LAB7.Modle.Submission;
import com.example.LAB7.Service.SubmissionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/submission")
@RequiredArgsConstructor
    public class SubmissionController {

    private final SubmissionService submissionService;

    @GetMapping("/get")
    public ResponseEntity<?> getSubmissions() {
        return ResponseEntity.status(200).body(submissionService.getSubmissions());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addSubmission(@RequestBody @Valid Submission submission, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        submissionService.addSubmission(submission);
        return ResponseEntity.status(200).body(new ApiResponse("Submission added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateSubmission(@PathVariable String id, @RequestBody @Valid Submission submission, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        boolean isUpdated = submissionService.updateSubmission(id, submission);

        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Submission updated successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Submission not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteSubmission(@PathVariable String id) {
        boolean isDeleted = submissionService.deleteSubmission(id);

        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Submission deleted successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Submission not found"));
    }

    @PutMapping("/grade/{id}/{grade}")
    public ResponseEntity<?> gradeSubmission(@PathVariable String id, @PathVariable int grade) {
        if (grade < 0) {
            return ResponseEntity.status(400).body(new ApiResponse("Grade should be positive or zero"));
        }

        boolean isGraded = submissionService.gradeSubmission(id, grade);

        if (isGraded) {
            return ResponseEntity.status(200).body(new ApiResponse("Submission graded successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Submission not found"));
    }

    @GetMapping("/assignment/{assignmentId}")
    public ResponseEntity<?> getByAssignmentId(@PathVariable String assignmentId) {
        return ResponseEntity.status(200).body(submissionService.getByAssignmentId(assignmentId));
    }

    @GetMapping("/graded")
    public ResponseEntity<?> getGradedSubmissions() {
        return ResponseEntity.status(200).body(submissionService.getGradedSubmissions());
    }

    @GetMapping("/average")
    public ResponseEntity<?> getAverageGrade() {
        return ResponseEntity.status(200).body(submissionService.getAverageGrade());
    }
}