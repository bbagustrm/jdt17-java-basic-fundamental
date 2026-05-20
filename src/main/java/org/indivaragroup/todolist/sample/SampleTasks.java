package org.indivaragroup.todolist.sample;

import org.indivaragroup.todolist.dto.SubtaskDTO;
import org.indivaragroup.todolist.dto.TaskDTO;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SampleTasks {

    private static final String STATUS_OPEN = "Open";
    private static final String STATUS_IN_PROGRESS = "In Progress";
    private static final String STATUS_READY_REVIEW = "Ready Review";
    private static final String STATUS_DONE = "Done";
    private static final String STATUS_CANCELLED = "Cancelled";

    public static TaskDTO[] build() {
        // Subtasks task 1: 2 of 2 done
        List<SubtaskDTO> task1Subtasks = new ArrayList<>();
        task1Subtasks.add(new SubtaskDTO(1, "Subtask 1-1", Boolean.TRUE));
        task1Subtasks.add(new SubtaskDTO(2, "Subtask 1-2", Boolean.TRUE));

        // Subtasks task 2: 1 of 3 done
        List<SubtaskDTO> task2Subtasks = new ArrayList<>();
        task2Subtasks.add(new SubtaskDTO(1, "Subtask 2-1", Boolean.TRUE));
        task2Subtasks.add(new SubtaskDTO(2, "Subtask 2-2", Boolean.FALSE));
        task2Subtasks.add(new SubtaskDTO(3, "Subtask 2-3", Boolean.FALSE));

        // arg constructor: id, project, title, assignee, status, startDate, endDate,
        //                  estimatedHour, actualHour, weight, progressPercent,
        //                  reviewer, reviewerApproved, subtasks
        TaskDTO task1 = new TaskDTO(1, "Project 1", "Task 1", "Andi", STATUS_DONE,
                LocalDate.of(2026, 4, 10), LocalDate.of(2026, 4, 20),
                4, 5, 1, 0, "Citra", Boolean.TRUE, task1Subtasks);

        TaskDTO task2 = new TaskDTO(2, "Project 1", "Task 2", "Budi", STATUS_IN_PROGRESS,
                LocalDate.of(2026, 5, 1), LocalDate.of(2026, 5, 15),
                8, 6, 3, 0, "Citra", Boolean.FALSE, task2Subtasks);

        TaskDTO task3 = new TaskDTO(3, "Project 1", "Task 3", "Andi", STATUS_OPEN,
                LocalDate.of(2026, 5, 5), LocalDate.of(2026, 5, 18),
                2, 0, 1, 0, "Citra", Boolean.FALSE, null);

        TaskDTO task4 = new TaskDTO(4, "Project 2", "Task 4", "Budi", STATUS_READY_REVIEW,
                LocalDate.of(2026, 5, 10), LocalDate.of(2026, 5, 25),
                6, 7, 2, 0, "Dewi", Boolean.FALSE, new ArrayList<>());

        TaskDTO task5 = new TaskDTO(5, "Project 2", "Task 5", "Andi", STATUS_CANCELLED,
                LocalDate.of(2026, 5, 12), LocalDate.of(2026, 6, 1),
                10, 0, 5, 0, "Dewi", Boolean.FALSE, null);

        // Task 6 sengaja Done tapi reviewerApproved = FALSE supaya melanggar Rule 8
        TaskDTO task6 = new TaskDTO(6, "Project 2", "Task 6", "Budi", STATUS_DONE,
                LocalDate.of(2026, 5, 20), LocalDate.of(2026, 6, 10),
                3, 4, 1, 0, "Dewi", Boolean.FALSE, null);

        return new TaskDTO[] { task1, task2, task3, task4, task5, task6 };
    }
}
