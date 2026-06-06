package com.day10.project2.dto;



public class PriorityCountDTO {

    private String priority;
    private Long count;

    public PriorityCountDTO(String priority, Long count) {
        this.priority = priority;
        this.count = count;
    }

    public String getPriority() {
        return priority;
    }

    public Long getCount() {
        return count;
    }
}
