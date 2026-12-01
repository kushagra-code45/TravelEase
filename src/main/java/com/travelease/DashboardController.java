
package com.travelease;

import com.travelease.entity.User;
import com.travelease.repository.UserRepository;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final UserRepository userRepository;

    public DashboardController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email).orElseThrow();

        model.addAttribute("userName", user.getName());
        model.addAttribute("userEmail", user.getEmail());

        return "dashboard";
    }
}
