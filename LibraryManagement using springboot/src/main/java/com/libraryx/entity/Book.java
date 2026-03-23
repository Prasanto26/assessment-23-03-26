package com.libraryx.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    @Column(nullable = false)
    private String title;

    @Column(unique = true)
    private String isbn;

    @Column
    private String genre;

    @Column(length = 500)
    private String description;

    @Min(value = 1, message = "Must have at least 1 copy")
    @Column(name = "total_copies", nullable = false)
    private int totalCopies;

    @Column(name = "available_copies", nullable = false)
    private int availableCopies;

    @Column(name = "added_at")
    private LocalDateTime addedAt;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "author_id")
    private Author author;

    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<IssueRecord> issueRecords = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        this.addedAt = LocalDateTime.now();
        if (this.availableCopies == 0) this.availableCopies = this.totalCopies;
    }

    public Long getId()                          { return id; }
    public String getTitle()                     { return title; }
    public String getIsbn()                      { return isbn; }
    public String getGenre()                     { return genre; }
    public String getDescription()               { return description; }
    public int getTotalCopies()                  { return totalCopies; }
    public int getAvailableCopies()              { return availableCopies; }
    public LocalDateTime getAddedAt()            { return addedAt; }
    public Author getAuthor()                    { return author; }
    public List<IssueRecord> getIssueRecords()   { return issueRecords; }

    public void setId(Long id)                         { this.id = id; }
    public void setTitle(String title)                 { this.title = title; }
    public void setIsbn(String isbn)                   { this.isbn = isbn; }
    public void setGenre(String genre)                 { this.genre = genre; }
    public void setDescription(String description)     { this.description = description; }
    public void setTotalCopies(int totalCopies)        { this.totalCopies = totalCopies; }
    public void setAvailableCopies(int v)              { this.availableCopies = v; }
    public void setAddedAt(LocalDateTime addedAt)      { this.addedAt = addedAt; }
    public void setAuthor(Author author)               { this.author = author; }
    public void setIssueRecords(List<IssueRecord> v)   { this.issueRecords = v; }

    public String getAuthorName() { return author != null ? author.getName() : "Unknown"; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final Book b = new Book();
        public Builder title(String v)          { b.title = v;          return this; }
        public Builder isbn(String v)           { b.isbn = v;           return this; }
        public Builder genre(String v)          { b.genre = v;          return this; }
        public Builder description(String v)    { b.description = v;    return this; }
        public Builder totalCopies(int v)       { b.totalCopies = v;    return this; }
        public Builder availableCopies(int v)   { b.availableCopies = v; return this; }
        public Builder author(Author v)         { b.author = v;         return this; }
        public Book build()                     { return b; }
    }
}
