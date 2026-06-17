package ma.ens.security.web;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class TestController {

    @GetMapping("/api/user/profile")
    public Map<String, String> userProfile(Authentication auth) {
        return Map.of(
                "message", "Bienvenue " + auth.getName(),
                "roles", auth.getAuthorities().toString()
        );
    }

    @GetMapping("/api/admin/dashboard")
    public Map<String, String> adminDashboard(Authentication auth) {
        return Map.of(
                "message", "Tableau de bord Admin - " + auth.getName(),
                "status", "OK"
        );
    }
}
