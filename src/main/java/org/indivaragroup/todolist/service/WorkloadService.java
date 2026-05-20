package org.indivaragroup.todolist.service;

import org.indivaragroup.todolist.dto.TaskDTO;
import org.indivaragroup.todolist.sample.SampleTasks;

import java.util.ArrayList;
import java.util.List;

public class WorkloadService {

    private static final String STATUS_OPEN = "Open";
    private static final String STATUS_IN_PROGRESS = "In Progress";
    private static final String STATUS_READY_REVIEW = "Ready Review";

    // Rule 7: kapasitas mingguan per assignee (jam). Disetel rendah untuk demo.
    private static final int WEEKLY_CAPACITY_HOURS = 10;

    static TaskDTO[] sampleTasks = SampleTasks.build();

    public void getAssigneeWorkload() {
        if (sampleTasks == null || sampleTasks.length == 0) {
            System.out.println("No tasks available.");
            return;
        }

        List<String> assignees = collectAssignees();

        for (String name : assignees) {
            int total = sumActiveHours(name);
            System.out.println(name + " -> Workload: " + total + " hour(s)");
        }
    }

    /**
     * Rule 7: Assignee tidak boleh punya workload melebihi kapasitas mingguan.
     * Cetak status OK / OVER CAPACITY untuk tiap assignee.
     */
    public void getCapacityWarning() {
        if (sampleTasks == null || sampleTasks.length == 0) {
            System.out.println("No tasks available.");
            return;
        }

        List<String> assignees = collectAssignees();

        for (String name : assignees) {
            int total = sumActiveHours(name);
            int over = total - WEEKLY_CAPACITY_HOURS;
            if (over > 0) {
                System.out.println(name + " -> OVER CAPACITY: " + total + "/" + WEEKLY_CAPACITY_HOURS + " hour(s) (excess " + over + " hour(s))");
            } else {
                System.out.println(name + " -> OK: " + total + "/" + WEEKLY_CAPACITY_HOURS + " hour(s)");
            }
        }
    }

    // -------- helper --------

    private List<String> collectAssignees() {
        List<String> assignees = new ArrayList<>();
        for (TaskDTO task : sampleTasks) {
            String assignee = task.getAssignee();
            if (assignee == null || assignee.trim().isEmpty()) {
                continue;
            }
            if (!assignees.contains(assignee)) {
                assignees.add(assignee);
            }
        }
        return assignees;
    }

    private int sumActiveHours(String name) {
        int total = 0;
        for (TaskDTO task : sampleTasks) {
            if (!name.equals(task.getAssignee())) {
                continue;
            }
            String status = task.getStatus();
            if (STATUS_OPEN.equals(status)
                    || STATUS_IN_PROGRESS.equals(status)
                    || STATUS_READY_REVIEW.equals(status)) {
                total += task.getEstimatedHour();
            }
        }
        return total;
    }
}
