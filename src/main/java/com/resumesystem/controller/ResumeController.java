package com.resumesystem.controller;

import com.resumesystem.dto.ResumeDTO;
import com.resumesystem.entity.Project;
import com.resumesystem.entity.Resume;
import com.resumesystem.entity.User;
import com.resumesystem.service.ResumeService;
import com.resumesystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/resumes")
public class ResumeController {

    @Autowired
    private ResumeService resumeService;

    @Autowired
    private UserService userService;

    // ===========================
    // Create a new Resume
    // ===========================
    @PostMapping("/create")
    public ResponseEntity<Resume> createResume(@RequestBody ResumeDTO resumeDTO, Authentication authentication) {
        String email = authentication.getName();
        User user = userService.getUserByEmail(email).orElse(null);
        if (user == null) return ResponseEntity.status(404).build();

        Resume resume = new Resume();
        resume.setTitle(resumeDTO.getTitle());
        resume.setSummary(resumeDTO.getSummary());
        resume.setUser(user);

        if (resumeDTO.getProjects() != null) {
            List<Project> projects = resumeDTO.getProjects().stream().map(dto -> {
                Project p = new Project();
                p.setProjectName(dto.getProjectName());
                p.setDescription(dto.getDescription());
                p.setResume(resume);
                return p;
            }).collect(Collectors.toList());
            resume.setProjects(projects);
        }

        Resume savedResume = resumeService.saveResume(resume);
        return ResponseEntity.ok(savedResume);
    }

    // ===========================
    // Get all resumes of logged-in user
    // ===========================
    @GetMapping("/user/resumes")
    public ResponseEntity<List<Resume>> getResumesOfAuthenticatedUser(Authentication authentication) {
        String email = authentication.getName();
        User user = userService.getUserByEmail(email).orElse(null);
        if (user == null) return ResponseEntity.status(404).build();

        List<Resume> resumes = resumeService.getAllResumes(user.getId());
        return ResponseEntity.ok(resumes);
    }

    // ===========================
    // Get Resume by ID
    // ===========================
    @GetMapping("/{resumeId}")
    public ResponseEntity<Resume> getResumeById(@PathVariable Long resumeId, Authentication authentication) {
        Resume resume = resumeService.getResumeById(resumeId);
        if (resume == null) return ResponseEntity.notFound().build();

        String email = authentication.getName();
        if (!resume.getUser().getEmail().equals(email)) return ResponseEntity.status(403).build();

        return ResponseEntity.ok(resume);
    }

    // ===========================
    // Update Resume by ID
    // ===========================
    @PutMapping("/{resumeId}")
    public ResponseEntity<Resume> updateResume(@PathVariable Long resumeId,
                                               @RequestBody ResumeDTO resumeDTO,
                                               Authentication authentication) {
        Resume existingResume = resumeService.getResumeById(resumeId);
        if (existingResume == null) return ResponseEntity.notFound().build();

        String email = authentication.getName();
        if (!existingResume.getUser().getEmail().equals(email)) return ResponseEntity.status(403).build();

        existingResume.setTitle(resumeDTO.getTitle());
        existingResume.setSummary(resumeDTO.getSummary());

        // ===========================
        // Orphan removal safe update
        // ===========================
        if (existingResume.getProjects() != null) {
            List<Project> oldProjects = List.copyOf(existingResume.getProjects());
            oldProjects.forEach(p -> {
                existingResume.getProjects().remove(p);
                p.setResume(null);  // detach project
            });
        }

        if (resumeDTO.getProjects() != null) {
            List<Project> newProjects = resumeDTO.getProjects().stream().map(dto -> {
                Project p = new Project();
                p.setProjectName(dto.getProjectName());
                p.setDescription(dto.getDescription());
                p.setResume(existingResume);
                return p;
            }).collect(Collectors.toList());
            existingResume.getProjects().addAll(newProjects);
        }

        Resume updatedResume = resumeService.saveResume(existingResume);
        return ResponseEntity.ok(updatedResume);
    }

    // ===========================
    // Delete Resume by ID
    // ===========================
    @DeleteMapping("/{resumeId}")
    public ResponseEntity<Void> deleteResume(@PathVariable Long resumeId, Authentication authentication) {
        Resume existingResume = resumeService.getResumeById(resumeId);
        if (existingResume == null) return ResponseEntity.notFound().build();

        String email = authentication.getName();
        if (!existingResume.getUser().getEmail().equals(email)) return ResponseEntity.status(403).build();

        resumeService.deleteResume(resumeId);
        return ResponseEntity.noContent().build();
    }
}
