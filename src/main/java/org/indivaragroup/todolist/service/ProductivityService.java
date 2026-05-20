package org.indivaragroup.todolist.service;

import org.indivaragroup.todolist.dto.TaskDTO;
import org.indivaragroup.todolist.sample.SampleTasks;

public class ProductivityService {

    static TaskDTO[] sampleTasks = SampleTasks.build();

    public void getVariance() {
        if (sampleTasks == null || sampleTasks.length == 0) {
            System.out.println("No tasks available.");
            return;
        }

        for (TaskDTO task : sampleTasks) {

            // tolak input negatif
            if (task.getActualHour() < 0 || task.getEstimatedHour() < 0) {
                System.out.println(task.getTitle() + " -> Invalid hours");
                continue;
            }

            // hitung variance
            int variance = task.getActualHour() - task.getEstimatedHour();
            String label;
            if (variance == 0) {
                label = "On Estimate";
            } else if (variance > 0) {
                label = "Over Estimate";
            } else {
                label = "Under Estimate";
            }

            System.out.println(task.getTitle() + " -> Variance: " + variance + " (" + label + ")");
        }
    }

    public void getProductivity() {
        if (sampleTasks == null || sampleTasks.length == 0) {
            System.out.println("No tasks available.");
            return;
        }

        for (TaskDTO task : sampleTasks) {

            // tolak input negatif
            if (task.getActualHour() < 0 || task.getEstimatedHour() < 0) {
                System.out.println(task.getTitle() + " -> Invalid input (negative hours)");
                continue;
            }

            // tidak bisa dihitung kalau actualHour 0 (division by zero)
            if (task.getActualHour() == 0) {
                System.out.println(task.getTitle() + " -> Cannot calculate productivity (actualHour is zero)");
                continue;
            }

            int productivity = (task.getEstimatedHour() * 100) / task.getActualHour();
            System.out.println(task.getTitle() + " -> Productivity: " + productivity + "%");
        }
    }
}
