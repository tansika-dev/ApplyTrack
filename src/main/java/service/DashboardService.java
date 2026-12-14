
package service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dto.DashboardDTO;
import entity.User;
import entity.ApplicationStatus;
import repository.JobApplicationRepository;

@Service
public class DashboardService {

    @Autowired
    private JobApplicationRepository jobRepository;

    public DashboardDTO getDashboard(User user) {

        DashboardDTO dashboard = new DashboardDTO();

        dashboard.setTotalApplications(
            jobRepository.countByUser(user)
        );

        dashboard.setApplied(
            jobRepository.countByUserAndStatus(
                user, ApplicationStatus.APPLIED)
        );

        dashboard.setShortlisted(
            jobRepository.countByUserAndStatus(
                user, ApplicationStatus.SHORTLISTED)
        );

        dashboard.setInterviews(
            jobRepository.countByUserAndStatus(
                user, ApplicationStatus.INTERVIEW_SCHEDULED)
        );

        dashboard.setSelected(
            jobRepository.countByUserAndStatus(
                user, ApplicationStatus.SELECTED)
        );

        dashboard.setRejected(
            jobRepository.countByUserAndStatus(
                user, ApplicationStatus.REJECTED)
        );

        return dashboard;
    }
}
