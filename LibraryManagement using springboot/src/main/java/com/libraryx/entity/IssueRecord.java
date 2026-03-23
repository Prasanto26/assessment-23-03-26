package com.libraryx.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "issue_records")
public class IssueRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @Column(name = "issued_date")
    private LocalDateTime issuedDate;

    @Column(name = "due_date")
    private LocalDateTime dueDate;

    @Column(name = "return_date")
    private LocalDateTime returnDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private IssueStatus status = IssueStatus.ISSUED;

    @PrePersist
    public void prePersist() {
        this.issuedDate = LocalDateTime.now();
        this.dueDate    = this.issuedDate.plusDays(14);
        this.status     = IssueStatus.ISSUED;
    }

    public Long getId()                  { return id; }
    public User getUser()                { return user; }
    public Book getBook()                { return book; }
    public LocalDateTime getIssuedDate() { return issuedDate; }
    public LocalDateTime getDueDate()    { return dueDate; }
    public LocalDateTime getReturnDate() { return returnDate; }
    public IssueStatus getStatus()       { return status; }

    public void setId(Long id)                       { this.id = id; }
    public void setUser(User user)                   { this.user = user; }
    public void setBook(Book book)                   { this.book = book; }
    public void setIssuedDate(LocalDateTime v)       { this.issuedDate = v; }
    public void setDueDate(LocalDateTime v)          { this.dueDate = v; }
    public void setReturnDate(LocalDateTime v)       { this.returnDate = v; }
    public void setStatus(IssueStatus status)        { this.status = status; }

    public boolean isOverdue() {
        return status == IssueStatus.ISSUED && dueDate != null && LocalDateTime.now().isAfter(dueDate);
    }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final IssueRecord r = new IssueRecord();
        public Builder user(User v) { r.user = v; return this; }
        public Builder book(Book v) { r.book = v; return this; }
        public IssueRecord build()  { return r; }
    }
}
