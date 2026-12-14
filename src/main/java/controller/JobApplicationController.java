
package controller;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import dto.JobApplicationDTO;
import dto.JobApplicationResponseDTO;
import entity.User;
import entity.JobApplication;
import service.UserService;
import service.JobApplicationService;
import entity.ApplicationStatus;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class JobApplicationController {

    @Autowired
    private JobApplicationService jobService;

    @Autowired
    private UserService userService;

    private User getLoggedInUser(Authentication authentication) {
        return userService.findByEmail(authentication.getName())
                .orElseThrow(() ->
                    new IllegalArgumentException("User not found"));
    }

    private JobApplicationResponseDTO convertToDTO(
            JobApplication application) {

        JobApplicationResponseDTO dto =
                new JobApplicationResponseDTO();

        dto.setId(application.getId());
        dto.setCompanyName(application.getCompanyName());
        dto.setJobTitle(application.getJobTitle());
        dto.setLocation(application.getLocation());
        dto.setJobType(application.getJobType());
        dto.setApplicationDate(application.getApplicationDate());
        dto.setApplicationUrl(application.getApplicationUrl());
        dto.setSalary(application.getSalary());
        dto.setStatus(application.getStatus().name());
        dto.setNotes(application.getNotes());

        return dto;
    }

    @PostMapping
    public ResponseEntity<JobApplicationResponseDTO> addApplication(
    		@Valid @RequestBody JobApplicationDTO dto,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        JobApplication application = new JobApplication();

        application.setCompanyName(dto.getCompanyName());
        application.setJobTitle(dto.getJobTitle());
        application.setLocation(dto.getLocation());
        application.setJobType(dto.getJobType());
        application.setApplicationDate(dto.getApplicationDate());
        application.setApplicationUrl(dto.getApplicationUrl());
        application.setSalary(dto.getSalary());
        application.setStatus(
            entity.ApplicationStatus.valueOf(dto.getStatus().toUpperCase())
        );
        application.setNotes(dto.getNotes());

        JobApplication saved =
                jobService.saveApplication(application, user);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(convertToDTO(saved));
    }

    @GetMapping
    public ResponseEntity<List<JobApplicationResponseDTO>> getApplications(
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        List<JobApplicationResponseDTO> result =
                jobService.getAllApplications(user)
                .stream()
                .map(this::convertToDTO)
                .toList();

        return ResponseEntity.ok(result);
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobApplicationResponseDTO> updateApplication(
            @PathVariable Long id,
            @Valid @RequestBody JobApplicationDTO dto,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        JobApplication updated = new JobApplication();

        updated.setCompanyName(dto.getCompanyName());
        updated.setJobTitle(dto.getJobTitle());
        updated.setLocation(dto.getLocation());
        updated.setJobType(dto.getJobType());
        updated.setApplicationDate(dto.getApplicationDate());
        updated.setApplicationUrl(dto.getApplicationUrl());
        updated.setSalary(dto.getSalary());
        updated.setStatus(
            entity.ApplicationStatus.valueOf(dto.getStatus().toUpperCase())
        );
        updated.setNotes(dto.getNotes());

        JobApplication result =
                jobService.updateApplication(id, updated, user);

        return ResponseEntity.ok(convertToDTO(result));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteApplication(
            @PathVariable Long id,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        jobService.deleteApplication(id, user);

        return ResponseEntity.ok("Application deleted successfully!");
    }
    

    @GetMapping("/status/{status}")
    public ResponseEntity<List<JobApplicationResponseDTO>> getByStatus(
            @PathVariable ApplicationStatus status,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        List<JobApplicationResponseDTO> result =
                jobService.getApplicationsByStatus(user, status)
                .stream()
                .map(this::convertToDTO)
                .toList();

        return ResponseEntity.ok(result);
    }

    @GetMapping("/search")
    public ResponseEntity<List<JobApplicationResponseDTO>> searchApplications(
            @RequestParam String company,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        List<JobApplicationResponseDTO> result =
                jobService.searchApplications(user, company)
                .stream()
                .map(this::convertToDTO)
                .toList();

        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobApplicationResponseDTO> getApplicationById(
            @PathVariable Long id,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        JobApplication application = jobService
                .getApplicationById(id, user)
                .orElseThrow(() ->
                    new IllegalArgumentException("Application not found"));

        return ResponseEntity.ok(convertToDTO(application));
    }

    
}
