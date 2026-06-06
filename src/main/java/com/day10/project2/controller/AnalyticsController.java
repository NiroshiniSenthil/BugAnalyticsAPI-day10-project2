package com.day10.project2.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.day10.project2.dto.PriorityCountDTO;
import com.day10.project2.dto.ProjectBugCountDTO;
import com.day10.project2.dto.StatusCountDTO;
import com.day10.project2.service.AnalyticsService;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping("/bugs-by-project")
    public List<ProjectBugCountDTO> getBugsByProject() {
        return analyticsService.getBugCountByProject();
    }

    @GetMapping("/bugs-by-status")
    public List<StatusCountDTO> getBugsByStatus() {
        return analyticsService.getBugCountByStatus();
    }

    @GetMapping("/bugs-by-priority")
    public List<PriorityCountDTO> getBugsByPriority() {
        return analyticsService.getBugCountByPriority();
    }

    @GetMapping("/top-projects")
    public List<ProjectBugCountDTO> getTopProjects() {
        return analyticsService.getTopProjects();
    }
}