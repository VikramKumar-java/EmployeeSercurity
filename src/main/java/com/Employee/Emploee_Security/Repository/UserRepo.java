package com.Employee.Emploee_Security.Repository;

import com.Employee.Emploee_Security.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UserRepo extends JpaRepository<UserEntity,Long> {
 Optional<UserEntity> findByUsernameAndActive(String username, boolean active);

}
