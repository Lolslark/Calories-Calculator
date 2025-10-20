package org.example.model;

import java.time.LocalDate;

public class StepsRequest {

    private LocalDate date;
    private int stepsCount;
    private Integer userId;


    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public int getStepsCount() { return stepsCount; }
    public void setStepsCount(int stepsCount) { this.stepsCount = stepsCount; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
}
