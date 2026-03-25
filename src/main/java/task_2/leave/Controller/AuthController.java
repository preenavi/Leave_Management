package task_2.leave.Controller;

import org.springframework.web.bind.annotation.*;
import task_2.leave.Security.JwtUtil;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public Map<String, String> login(@RequestParam String username,
                                     @RequestParam String password) {

        // 🔥 Dummy login (for now)
        if ("admin".equals(username) && "admin123".equals(password)) {

            String token = JwtUtil.generateToken(username);

            Map<String, String> response = new HashMap<>();
            response.put("token", token);

            return response;
        }

        throw new RuntimeException("Invalid credentials");
    }
}