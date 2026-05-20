package org.indivaragroup.todolist.dto;

import java.time.LocalDate;
import java.util.List;

public class TaskDTO {
    int id;
    String projectName;
    String title;
    String assignee;
    String status;
    LocalDate startDate;
    LocalDate endDate;
    int estimatedHour;
    int actualHour;
    int weight;
    int progressPercent;
    String reviewer;
    Boolean reviewerApproved;
    List<SubtaskDTO> subtasks;

    public TaskDTO(int id, String projectName, String title, String assignee, String status, LocalDate startDate, LocalDate endDate, int estimatedHour, int actualHour, int weight, int progressPercent, String reviewer, Boolean reviewerApproved, List<SubtaskDTO> subtasks) {
        this.id = id;
        this.projectName = projectName;
        this.title = title;
        this.assignee = assignee;
        this.status = status;
        this.startDate = startDate;
        this.endDate = endDate;
        this.estimatedHour = estimatedHour;
        this.actualHour = actualHour;
        this.weight = weight;
        this.progressPercent = progressPercent;
        this.reviewer = reviewer;
        this.reviewerApproved = reviewerApproved;
        this.subtasks = subtasks;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAssignee() {
        return assignee;
    }

    public void setAssignee(String assignee) {
        this.assignee = assignee;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public int getEstimatedHour() {
        return estimatedHour;
    }

    public void setEstimatedHour(int estimatedHour) {
        this.estimatedHour = estimatedHour;
    }

    public int getActualHour() {
        return actualHour;
    }

    public void setActualHour(int actualHour) {
        this.actualHour = actualHour;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public int getProgressPercent() {
        return progressPercent;
    }

    public void setProgressPercent(int progressPercent) {
        this.progressPercent = progressPercent;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public Boolean getReviewerApproved() {
        return reviewerApproved;
    }

    public void setReviewerApproved(Boolean reviewerApproved) {
        this.reviewerApproved = reviewerApproved;
    }

    public List<SubtaskDTO> getSubtasks() {
        return subtasks;
    }

    public void setSubtasks(List<SubtaskDTO> subtasks) {
        this.subtasks = subtasks;
    }

}
