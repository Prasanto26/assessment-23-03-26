package com.libraryx.repository;

import com.libraryx.entity.Role;
import com.libraryx.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    List<User> findByRole(Role role);
    List<User> findByRoleNot(Role role);
    boolean existsByEmail(String email);
    long countByRole(Role role);
}
