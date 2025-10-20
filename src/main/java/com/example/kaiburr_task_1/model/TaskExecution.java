package com.example.kaiburr_task_1.model;

import java.util.Date;

import lombok.Data;

@Data
public class TaskExecution {
    private Date startTime;
    private Date endTime;
    private String output;

    public TaskExecution(Date startTime, Date endTime, String output) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.output = output;
    }
}