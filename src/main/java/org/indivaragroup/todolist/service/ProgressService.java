package org.indivaragroup.todolist.service;

import org.indivaragroup.todolist.dto.ProjectProgressDTO;
import org.indivaragroup.todolist.dto.SubtaskDTO;
import org.indivaragroup.todolist.dto.TaskDTO;
import org.indivaragroup.todolist.sample.SampleTasks;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProgressService {

    private static final String STATUS_OPEN = "Open";
    private static final String STATUS_IN_PROGRESS = "In Progress";
    private static final String STATUS_READY_REVIEW = "Ready Review";
    private static final String STATUS_DONE = "Done";
    private static final String STATUS_CANCELLED = "Cancelled";

    static TaskDTO[] sampleTasks = SampleTasks.build();

    private static int statusPercentage(String status) {
        if (STATUS_OPEN.equals(status)) {
            return 0;
        }
        if (STATUS_IN_PROGRESS.equals(status)) {
            return 50;
        }
        if (STATUS_READY_REVIEW.equals(status)) {
            return 80;
        }
        if (STATUS_DONE.equals(status)) {
            return 100;
        }
        return 0;
    }

    public void getProgressByStatus() {
        for (TaskDTO task : sampleTasks) {
            String title = task.getTitle();
            String status = task.getStatus();

            // Rule 3: Cancelled tidak dihitung sebagai progress
            if (STATUS_CANCELLED.equals(status)) {
                System.out.println(title + " -> Excluded from progress (Cancelled)");
                continue;
            }

            // status dikenal -> cetak persen
            if (STATUS_OPEN.equals(status)
                    || STATUS_IN_PROGRESS.equals(status)
                    || STATUS_READY_REVIEW.equals(status)
                    || STATUS_DONE.equals(status)) {
                System.out.println(title + " -> Progress: " + statusPercentage(status) + "%");
                continue;
            }

            // status tidak dikenal (null/blank/typo)
            System.out.println(title + " -> Unknown status");
        }
    }

    public void getProgressBySubtask() {
        for (TaskDTO task : sampleTasks) {
            String title = task.getTitle();
            List<SubtaskDTO> subtasks = task.getSubtasks();

            // validate
            if (subtasks == null || subtasks.isEmpty()) {
                System.out.println(title + " -> No Subtasks");
                continue;
            }

            // hitung banyak subTask done
            int total = subtasks.size();
            int done = 0;
            for (SubtaskDTO subtask : subtasks) {
                Boolean isDone = subtask.getIsDone();
                if (isDone == Boolean.TRUE) {
                    done++;
                }
            }

            // hitung percentage done
            int percent = (done * 100) / total;
            if (percent < 0) {
                percent = 0;
            } else if (percent > 100) {
                percent = 100;
            }

            System.out.println(title + " -> Subtask Progress: " + percent + "%");
        }
    }

    public void getProjectProgress() {

        // ambil project
        List<String> projectNames = new ArrayList<>();
        for (TaskDTO task : sampleTasks) {
            String projectName = task.getProjectName();
            if (!projectNames.contains(projectName)) {
                projectNames.add(projectName);
            }
        }

        for (String projectName : projectNames) {
            int weightedSum = 0;
            int totalWeight = 0;

            // hitung weight
            for (TaskDTO task : sampleTasks) {
                if (!projectName.equals(task.getProjectName())) {
                    continue;
                }
                if (STATUS_CANCELLED.equals(task.getStatus())) {
                    continue;
                }
                weightedSum += task.getWeight() * statusPercentage(task.getStatus());
                totalWeight += task.getWeight();
            }

            if (totalWeight == 0) {
                System.out.println(projectName + " -> 0");
                continue;
            }

            // percentage progress
            int progress = (int) Math.round((double) weightedSum / totalWeight);
            if (progress < 0) {
                progress = 0;
            } else if (progress > 100) {
                progress = 100;
            }

            ProjectProgressDTO dto = new ProjectProgressDTO(projectName, totalWeight, progress);
            System.out.println(dto.getProjectName() + " | totalWeight=" + dto.getTotalWeight() + " | progress=" + dto.getProgressPercent() + "%");
        }
    }

    /**
     * Rule 6: Jika task melewati due date dan belum Done, status SLA = Overdue.
     * Cancelled di-skip karena tidak dihitung dalam progress (Rule 3).
     */
    public void getOverdueTasks() {
        LocalDate today = LocalDate.now();

        for (TaskDTO task : sampleTasks) {
            String title = task.getTitle();
            String status = task.getStatus();
            LocalDate end = task.getEndDate();

            if (STATUS_CANCELLED.equals(status)) {
                System.out.println(title + " -> SLA: N/A (Cancelled)");
                continue;
            }
            if (STATUS_DONE.equals(status)) {
                System.out.println(title + " -> SLA: On Time (Done)");
                continue;
            }
            if (end == null) {
                System.out.println(title + " -> SLA: N/A (no due date)");
                continue;
            }

            if (end.isBefore(today)) {
                long daysLate = today.toEpochDay() - end.toEpochDay();
                System.out.println(title + " -> SLA: Overdue (due " + end + ", " + daysLate + " day(s) late)");
            } else {
                long daysLeft = end.toEpochDay() - today.toEpochDay();
                System.out.println(title + " -> SLA: On Track (due " + end + ", " + daysLeft + " day(s) left)");
            }
        }
    }

    /**
     * Rule 8: Reviewer wajib approve sebelum task masuk Done.
     * Cetak warning untuk task ber-status Done yang reviewerApproved bukan TRUE.
     */
    public void getApprovalCheck() {
        for (TaskDTO task : sampleTasks) {
            if (!STATUS_DONE.equals(task.getStatus())) {
                continue;
            }
            Boolean approved = task.getReviewerApproved();
            String reviewer = task.getReviewer() == null ? "(no reviewer)" : task.getReviewer();
            if (approved != null && approved == Boolean.TRUE) {
                System.out.println(task.getTitle() + " -> Approval OK (reviewer: " + reviewer + ")");
            } else {
                System.out.println(task.getTitle() + " -> VIOLATION: Done without reviewer approval (reviewer: " + reviewer + ")");
            }
        }
    }
}
