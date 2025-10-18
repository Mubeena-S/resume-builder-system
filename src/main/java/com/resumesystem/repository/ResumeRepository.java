package com.resumesystem.repository;

import com.resumesystem.entity.Resume;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResumeRepository extends JpaRepository<Resume, Long> {
    // Find all resumes of a user
    List<Resume> findByUserId(Long userId);
}
