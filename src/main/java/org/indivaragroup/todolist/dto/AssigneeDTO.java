package org.indivaragroup.todolist.dto;

import java.util.List;

public class AssigneeDTO {
    String name;
    List<TaskDTO> activeTasks;

    public AssigneeDTO(String name, List<TaskDTO> activeTasks) {
        this.name = name;
        this.activeTasks = activeTasks;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<TaskDTO> getActiveTasks() {
        return activeTasks;
    }

    public void setActiveTasks(List<TaskDTO> activeTasks) {
        this.activeTasks = activeTasks;
    }
}
