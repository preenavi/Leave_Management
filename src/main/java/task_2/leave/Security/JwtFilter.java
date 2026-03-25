package task_2.leave.Security;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class JwtFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;

        // 🔓 Allow login API
        if (req.getRequestURI().contains("/auth")) {
            chain.doFilter(request, response);
            return;
        }

        String header = req.getHeader("Authorization");

        // 🔐 Check token
        if (header != null && header.startsWith("Bearer ")) {

            String token = header.substring(7);

            try {
                JwtUtil.validateToken(token);
            } catch (Exception e) {
                throw new RuntimeException("Invalid JWT Token");
            }

        } else {
            throw new RuntimeException("Missing Authorization Header");
        }

        chain.doFilter(request, response);
    }
}