package com.example.LAB7.Service;

import com.example.LAB7.Modle.Submission;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class SubmissionService {
    ArrayList<Submission> submissions = new ArrayList<>();

    public ArrayList<Submission> getSubmissions() {
        return submissions;
    }
    public void addSubmission(Submission submission) {
        submissions.add(submission);
    }

    public boolean updateSubmission(String id, Submission submission) {
        for (int i = 0; i < submissions.size(); i++) {
            if (submissions.get(i).getId().equalsIgnoreCase(id)) {
                submissions.set(i, submission);
                return true;
            }
        }
        return false;
    }

    public boolean deleteSubmission(String id) {
        for (Submission submission : submissions) {
            if (submission.getId().equalsIgnoreCase(id)) {
                submissions.remove(submission);
                return true;
            }
        }
        return false;
    }
    public boolean gradeSubmission(String id, int grade) {
        for (Submission submission : submissions) {
            if (submission.getId().equalsIgnoreCase(id)) {
                submission.setGrade(grade);
                submission.setStatus("Graded");
                return true;
            }
        }
        return false;
    }
    public ArrayList<Submission> getByAssignmentId(String assignmentId) {
        ArrayList<Submission> result = new ArrayList<>();

        for (Submission submission : submissions) {
            if (submission.getAssignmentId().equalsIgnoreCase(assignmentId)) {
                result.add(submission);
            }
        }
        return result;
    }
    public ArrayList<Submission> getGradedSubmissions() {
        ArrayList<Submission> result = new ArrayList<>();

        for (Submission submission : submissions) {
            if (submission.getStatus().equalsIgnoreCase("Graded")) {
                result.add(submission);
            }
        }
        return result;
    }
    public double getAverageGrade() {
        double sum = 0;
        int count = 0;
        for (Submission submission : submissions) {
            if (submission.getStatus().equalsIgnoreCase("Graded")) {
                sum = sum + submission.getGrade();
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return sum / count;
    }
}

