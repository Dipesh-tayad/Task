package com.bedgetchinc.task;

import java.util.ArrayList;
import java.util.List;

public class Employee {
    int employeeId;
    String name;
    int availableHours;
    List<Task> assignedTasks = new ArrayList<>();

    public Employee(int employeeId, String name, int availableHours) {
        this.employeeId = employeeId;
        this.name = name;
        this.availableHours = availableHours;
    }

    public int getRemainingHours() {
        int used = assignedTasks.stream().mapToInt(t -> t.durationInHours).sum();
        return availableHours - used;
    }

    public void assignTask(Task task) {
        assignedTasks.add(task);
    }
}
