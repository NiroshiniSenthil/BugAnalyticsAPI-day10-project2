package com.day10.project2.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.day10.project2.dto.PriorityCountDTO;
import com.day10.project2.dto.ProjectBugCountDTO;
import com.day10.project2.dto.StatusCountDTO;
import com.day10.project2.repository.BugRepository;

@Service
public class AnalyticsService {

    private final BugRepository bugRepository;

    public AnalyticsService(BugRepository bugRepository) {
        this.bugRepository = bugRepository;
    }

    public List<ProjectBugCountDTO> getBugCountByProject() {
        return bugRepository.getBugCountByProject();
    }

    public List<StatusCountDTO> getBugCountByStatus() {
        return bugRepository.getBugCountByStatus();
    }

    public List<PriorityCountDTO> getBugCountByPriority() {
        return bugRepository.getBugCountByPriority();
    }

    public List<ProjectBugCountDTO> getTopProjects() {
        return bugRepository.getTopProjects()
                .stream()
                .limit(3)
                .toList();
    }
}
