package org.indivaragroup.todolist.dto;

public class ProjectProgressDTO {
    String projectName;
    int totalWeight;
    int progressPercent;

    public ProjectProgressDTO(String projectName, int totalWeight, int progressPercent) {
        this.projectName = projectName;
        this.totalWeight = totalWeight;
        this.progressPercent = progressPercent;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public int getTotalWeight() {
        return totalWeight;
    }

    public void setTotalWeight(int totalWeight) {
        this.totalWeight = totalWeight;
    }

    public int getProgressPercent() {
        return progressPercent;
    }

    public void setProgressPercent(int progressPercent) {
        this.progressPercent = progressPercent;
    }
}
