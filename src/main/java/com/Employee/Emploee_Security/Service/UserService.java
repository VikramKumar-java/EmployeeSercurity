package com.Employee.Emploee_Security.Service;

import com.Employee.Emploee_Security.Entity.UserEntity;
import com.Employee.Emploee_Security.Repository.UserRepo;
import org.apache.catalina.LifecycleState;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
@Service
public class UserService implements UserDetailsService {
    @Autowired
    private UserRepo userRepo;

    public UserEntity getUserBYUsername(String username) {
        Optional<UserEntity> optionalUser =
                userRepo.findByUsernameAndActive(username, true);

        UserEntity user = optionalUser.orElseThrow(
                () -> new UsernameNotFoundException(
                        "User not found with username: " + username
                )
        );
        return user;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user = getUserBYUsername(username);

        List<SimpleGrantedAuthority> authorities = new ArrayList<>();
        authorities.add(
                new SimpleGrantedAuthority("ROLE_" + user.getRole().name())
        );
        user.getRole().getPermessions().forEach(permessions ->
                authorities.add(new SimpleGrantedAuthority(permessions.name())));
        return User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .authorities(authorities)
                .build();
    }
}
