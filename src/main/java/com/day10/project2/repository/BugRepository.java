package com.day10.project2.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.day10.project2.dto.PriorityCountDTO;
import com.day10.project2.dto.ProjectBugCountDTO;
import com.day10.project2.dto.StatusCountDTO;
import com.day10.project2.entity.Bug;

public interface BugRepository extends JpaRepository<Bug, Long> {

    @Query("""
            SELECT new com.day10.project2.dto.ProjectBugCountDTO(
            b.project.name,
            COUNT(b))
            FROM Bug b
            GROUP BY b.project.name
            """)
    List<ProjectBugCountDTO> getBugCountByProject();

    @Query("""
            SELECT new com.day10.project2.dto.StatusCountDTO(
            b.status,
            COUNT(b))
            FROM Bug b
            GROUP BY b.status
            """)
    List<StatusCountDTO> getBugCountByStatus();

    @Query("""
            SELECT new com.day10.project2.dto.PriorityCountDTO(
            b.priority,
            COUNT(b))
            FROM Bug b
            GROUP BY b.priority
            """)
    List<PriorityCountDTO> getBugCountByPriority();

    @Query("""
            SELECT new com.day10.project2.dto.ProjectBugCountDTO(
            b.project.name,
            COUNT(b))
            FROM Bug b
            GROUP BY b.project.name
            ORDER BY COUNT(b) DESC
            """)
    List<ProjectBugCountDTO> getTopProjects();
}
