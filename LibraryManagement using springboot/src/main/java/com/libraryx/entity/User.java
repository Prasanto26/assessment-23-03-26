package com.libraryx.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Column(nullable = false)
    private String name;

    @Email(message = "Invalid email")
    @NotBlank(message = "Email is required")
    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role = Role.USER;

    @Column(name = "phone")
    private String phone;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "enabled")
    private boolean enabled = true;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<IssueRecord> issueRecords = new ArrayList<>();

    @PrePersist
    public void prePersist() { this.createdAt = LocalDateTime.now(); }

    public Long getId()                        { return id; }
    public String getName()                    { return name; }
    public String getEmail()                   { return email; }
    public String getPassword()                { return password; }
    public Role getRole()                      { return role; }
    public String getPhone()                   { return phone; }
    public LocalDateTime getCreatedAt()        { return createdAt; }
    public boolean isEnabled()                 { return enabled; }
    public List<IssueRecord> getIssueRecords() { return issueRecords; }

    public void setId(Long id)                             { this.id = id; }
    public void setName(String name)                       { this.name = name; }
    public void setEmail(String email)                     { this.email = email; }
    public void setPassword(String password)               { this.password = password; }
    public void setRole(Role role)                         { this.role = role; }
    public void setPhone(String phone)                     { this.phone = phone; }
    public void setCreatedAt(LocalDateTime v)              { this.createdAt = v; }
    public void setEnabled(boolean enabled)                { this.enabled = enabled; }
    public void setIssueRecords(List<IssueRecord> records) { this.issueRecords = records; }

    public boolean isAdmin()      { return role == Role.ADMIN || role == Role.SUPER_ADMIN; }
    public boolean isSuperAdmin() { return role == Role.SUPER_ADMIN; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final User u = new User();
        public Builder name(String v)     { u.name = v;     return this; }
        public Builder email(String v)    { u.email = v;    return this; }
        public Builder password(String v) { u.password = v; return this; }
        public Builder role(Role v)       { u.role = v;     return this; }
        public Builder phone(String v)    { u.phone = v;    return this; }
        public Builder enabled(boolean v) { u.enabled = v;  return this; }
        public User build()               { return u; }
    }
}
