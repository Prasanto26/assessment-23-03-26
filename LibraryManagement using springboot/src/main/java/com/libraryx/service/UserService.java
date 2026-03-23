package com.libraryx.service;

import com.libraryx.entity.Role;
import com.libraryx.entity.User;
import com.libraryx.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository  = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional(readOnly = true)
    public List<User> findAllMembers() { return userRepository.findByRoleNot(Role.SUPER_ADMIN); }

    @Transactional(readOnly = true)
    public List<User> findAllUsers()   { return userRepository.findByRole(Role.USER); }

    @Transactional(readOnly = true)
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
    }

    @Transactional(readOnly = true)
    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + email));
    }

    public User createMember(String name, String email, String rawPassword, String phone) {
        if (userRepository.existsByEmail(email))
            throw new IllegalArgumentException("Email already registered: " + email);

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setPhone(phone);
        user.setRole(Role.USER);
        user.setEnabled(true);
        return userRepository.save(user);
    }

    public void toggleEnabled(Long id) {
        User user = findById(id);
        user.setEnabled(!user.isEnabled());
        userRepository.save(user);
    }

    public void delete(Long id) { userRepository.deleteById(id); }

    @Transactional(readOnly = true)
    public long countMembers() { return userRepository.countByRole(Role.USER); }
}
