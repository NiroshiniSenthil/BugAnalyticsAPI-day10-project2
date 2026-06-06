package com.day10.project2.dto;

public class ProjectBugCountDTO {

    private String projectName;
    private Long bugCount;

    public ProjectBugCountDTO(String projectName, Long bugCount) {
        this.projectName = projectName;
        this.bugCount = bugCount;
    }

    public String getProjectName() {
        return projectName;
    }

    public Long getBugCount() {
        return bugCount;
    }
    
}