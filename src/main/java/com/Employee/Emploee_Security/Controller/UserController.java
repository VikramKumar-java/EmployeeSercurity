package com.Employee.Emploee_Security.Controller;

import com.Employee.Emploee_Security.DTO.AuthRequest;
import com.Employee.Emploee_Security.Entity.UserEntity;
import com.Employee.Emploee_Security.Enum.Role;
import com.Employee.Emploee_Security.Repository.UserRepo;
import com.Employee.Emploee_Security.SpringSecurity.JWT_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")

public class UserController {
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JWT_Service jwtService;
    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/encodePassword")
    public void saveUserWithPasswordEcoder(@RequestParam String username,
                                           @RequestParam String password,
                                           @RequestParam Role role) {
        UserEntity userEntity = new UserEntity();
        userEntity.setUsername(username);
        userEntity.setPassword(passwordEncoder.encode(password));
        userEntity.setActive(true);
        userEntity.setRole(role);

        userRepo.save(userEntity);

    }

    @PostMapping("/authenticate")
    public String authenticate(@RequestBody AuthRequest authRequest) {

        Authentication authenticate = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authRequest.getUsername(),
                authRequest.getPassword()));
        if (authenticate.isAuthenticated()) {
            String role = authenticate.getAuthorities()
                    .stream()
                    .filter(authority ->
                            authority.getAuthority().startsWith("ROLE_"))
                    .map(authority ->
                            authority.getAuthority().replace("ROLE_", ""))
                    .findFirst()
                    .orElseThrow(() ->
                            new RuntimeException("Role not found"));
            return jwtService.generateToken(
                    authRequest.getUsername(),
                    role
            );
        }
        return null;
    }
}
