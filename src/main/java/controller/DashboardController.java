
package controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import dto.DashboardDTO;
import entity.User;
import service.UserService;
import service.DashboardService;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<DashboardDTO> getDashboard(
            Authentication authentication) {

        User user = userService.findByEmail(authentication.getName())
                .orElseThrow(() ->
                    new IllegalArgumentException("User not found"));

        DashboardDTO dashboard =
                dashboardService.getDashboard(user);

        return ResponseEntity.ok(dashboard);
    }
}
