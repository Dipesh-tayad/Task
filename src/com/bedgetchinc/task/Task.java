package com.bedgetchinc.task;

class Task
{
    int taskId;
    String taskName;
    int durationInHours;

    public Task(int taskId, String taskName, int durationInHours)
    {
        this.taskId = taskId;
        this.taskName = taskName;
        this.durationInHours = durationInHours;
    }
   
    @Override
    public String toString() {
        return taskName + " (" + durationInHours + " hrs)";
    }

}