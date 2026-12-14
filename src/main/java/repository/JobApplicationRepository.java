
package repository;

import org.springframework.data.jpa.repository.JpaRepository;

import entity.JobApplication;
import entity.User;
import entity.ApplicationStatus;

import java.util.List;
import java.util.Optional;

public interface JobApplicationRepository
        extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByUser(User user);

    List<JobApplication> findByUserAndStatus(
            User user, ApplicationStatus status);

    List<JobApplication> findByUserAndCompanyNameContainingIgnoreCase(
            User user, String companyName);

    Optional<JobApplication> findByIdAndUser(
            Long id, User user);

    long countByUser(User user);

    long countByUserAndStatus(User user, ApplicationStatus status);

    
}
