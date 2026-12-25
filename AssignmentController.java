package com.example.LAB7.Controller;

import com.example.LAB7.Api.ApiResponse;
import com.example.LAB7.Modle.Assignment;
import com.example.LAB7.Service.AssignmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/assignment")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;

    @GetMapping("/get")
    public ResponseEntity<?> getAssignments() {
        return ResponseEntity.status(200).body(assignmentService.getAssignments());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addAssignment(@RequestBody @Valid Assignment assignment, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        assignmentService.addAssignment(assignment);
        return ResponseEntity.status(200).body(new ApiResponse("Assignment added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateAssignment(@PathVariable String id, @RequestBody @Valid Assignment assignment, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }

        boolean isUpdated = assignmentService.updateAssignment(id, assignment);

        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Assignment updated successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Assignment not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAssignment(@PathVariable String id) {
        boolean isDeleted = assignmentService.deleteAssignment(id);

        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Assignment deleted successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Assignment not found"));
    }

    @PutMapping("/extend/{id}/{days}")
    public ResponseEntity<?> extendDueDate(@PathVariable String id, @PathVariable int days) {
        if (days <= 0) {
            return ResponseEntity.status(400).body(new ApiResponse("Days should be positive"));
        }

        boolean isExtended = assignmentService.extendDueDate(id, days);

        if (isExtended) {
            return ResponseEntity.status(200).body(new ApiResponse("Due date extended successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Assignment not found"));
    }

    @GetMapping("/maxgrade/{maxGrade}")
    public ResponseEntity<?> getByMaxGrade(@PathVariable int maxGrade) {
        return ResponseEntity.status(200).body(assignmentService.getByMaxGrade(maxGrade));
    }

    @GetMapping("/total")
    public ResponseEntity<?> getTotalMaxGrades() {
        return ResponseEntity.status(200).body(assignmentService.getTotalMaxGrades());
    }

    @GetMapping("/today")
    public ResponseEntity<?> getTodayAssignments() {
        return ResponseEntity.status(200).body(assignmentService.getTodayAssignments());
    }
}