
package service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import entity.User;
import entity.JobApplication;
import entity.ApplicationStatus;
import repository.JobApplicationRepository;

import java.util.List;
import java.util.Optional;

@Service
public class JobApplicationService {

    @Autowired
    private JobApplicationRepository jobRepository;

    public List<JobApplication> getAllApplications(User user) {
        return jobRepository.findByUser(user);
    }

    public Optional<JobApplication> getApplicationById(
            Long id, User user) {

        return jobRepository.findByIdAndUser(id, user);
    }

    public List<JobApplication> getApplicationsByStatus(
            User user, ApplicationStatus status) {

        return jobRepository.findByUserAndStatus(user, status);
    }

    public JobApplication saveApplication(
            JobApplication application, User user) {

        application.setUser(user);
        return jobRepository.save(application);
    }

    public JobApplication updateApplication(
            Long id, JobApplication updated, User user) {

        JobApplication existing = jobRepository
                .findByIdAndUser(id, user)
                .orElseThrow(() ->
                    new IllegalArgumentException("Application not found"));

        existing.setCompanyName(updated.getCompanyName());
        existing.setJobTitle(updated.getJobTitle());
        existing.setLocation(updated.getLocation());
        existing.setJobType(updated.getJobType());
        existing.setApplicationDate(updated.getApplicationDate());
        existing.setApplicationUrl(updated.getApplicationUrl());
        existing.setSalary(updated.getSalary());
        existing.setStatus(updated.getStatus());
        existing.setNotes(updated.getNotes());

        return jobRepository.save(existing);
    }

    public void deleteApplication(Long id, User user) {

        JobApplication application = jobRepository
                .findByIdAndUser(id, user)
                .orElseThrow(() ->
                    new IllegalArgumentException("Application not found"));

        jobRepository.delete(application);
    }
    

    public List<JobApplication> searchApplications(
            User user, String companyName) {

        return jobRepository
                .findByUserAndCompanyNameContainingIgnoreCase(
                    user, companyName);
    }

    
}
