package com.resumesystem.service;

import com.resumesystem.entity.Resume;
import com.resumesystem.repository.ResumeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResumeService {

    @Autowired
    private ResumeRepository resumeRepository;

    // Save or create resume
    public Resume saveResume(Resume resume) {
        return resumeRepository.save(resume);
    }

    // Get all resumes of a user
    public List<Resume> getAllResumes(Long userId) {
        return resumeRepository.findByUserId(userId);
    }

    // Get resume by ID
    public Resume getResumeById(Long id) {
        Optional<Resume> resume = resumeRepository.findById(id);
        return resume.orElse(null);
    }

    // Delete resume by ID
    public boolean deleteResume(Long id) {
        if (resumeRepository.existsById(id)) {
            resumeRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
