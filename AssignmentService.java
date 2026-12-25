package com.example.LAB7.Service;

import com.example.LAB7.Modle.Assignment;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class AssignmentService {
    ArrayList<Assignment> assignments = new ArrayList<>();

    public ArrayList<Assignment> getAssignments() {
        return assignments;
    }
    public void addAssignment(Assignment assignment) {
        assignments.add(assignment);
    }
    public boolean updateAssignment(String id, Assignment assignment) {
        for (Assignment a : assignments) {
            if (a.getId().equalsIgnoreCase(id)) {
                assignments.set(assignments.indexOf(a), assignment);
                return true;
            }
        }
        return false;
    }
    public boolean deleteAssignment(String id) {
        for (Assignment a : assignments) {
            if (a.getId().equalsIgnoreCase(id)) {
                assignments.remove(a);
                return true;
            }
        }
        return false;
    }
    public boolean extendDueDate(String id, int days) {
        for (Assignment a : assignments) {
            if (a.getId().equalsIgnoreCase(id)) {
                a.setDueDate(a.getDueDate().plusDays(days));
                return true;
            }
        }
        return false;
    }
    public ArrayList<Assignment> getByMaxGrade(int maxGrade) {
        ArrayList<Assignment> result = new ArrayList<>();

        for (Assignment a : assignments) {
            if (a.getMaxGrade() > maxGrade) {
                result.add(a);
            }
        }
        return result;
    }
    public int getTotalMaxGrades() {
        int sum = 0;

        for (Assignment a : assignments) {
            sum = sum + a.getMaxGrade();
        }
        return sum;
    }
    public ArrayList<Assignment> getTodayAssignments() {
        ArrayList<Assignment> result = new ArrayList<>();
        for (Assignment a : assignments) {
            if (a.getDueDate().equals(LocalDate.now())) {
                result.add(a);
            }
        }
        return result;
    }

}
