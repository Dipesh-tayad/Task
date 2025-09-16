package com.bedgetchinc.task;

import java.util.Arrays;
import java.util.List;

public class TaskAssignment {

    public static void main(String[] args) 
    {
        List<Task> tasks = Arrays.asList(
            new Task(1, "Database Cleanup", 3),
            new Task(2, "UI Bug Fix", 2),
            new Task(3, "API Integration", 4),
            new Task(4, "Write Test Cases", 1)
        );

        List<Employee> employees = Arrays.asList(
            new Employee(101, "Ramesh", 7),
            new Employee(102, "Priya", 6)
        );

        tasks.sort((a, b) -> b.durationInHours - a.durationInHours);

        for (Task task : tasks) 
        {
            Employee bestFit = null;
            int minLeftover = Integer.MAX_VALUE;

            for (Employee emp : employees) {
                int remaining = emp.getRemainingHours();
                if (remaining >= task.durationInHours)
                {
                    int leftover = remaining - task.durationInHours;
                    if (leftover < minLeftover)
                    {
                        minLeftover = leftover;
                        bestFit = emp;
                    }
                }
            }

            if (bestFit != null)
            {
                bestFit.assignTask(task);
            }
        }

        for (Employee emp : employees)
        {
            System.out.println("Employee: " + emp.name + " (" + emp.availableHours + " hrs available)");
            System.out.print("→ Assigned: ");
            if (emp.assignedTasks.isEmpty()) {
                System.out.println("No tasks assigned");
            } else {
                System.out.println(String.join(", ",
                    emp.assignedTasks.stream().map(Task::toString).toArray(String[]::new))
                );
            }
            System.out.println("→ Remaining Hours: " + emp.getRemainingHours());
            System.out.println();
        }
    }
}