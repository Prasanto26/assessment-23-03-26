package com.libraryx.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "authors")
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Author name is required")
    @Column(nullable = false)
    private String name;

    @Column(length = 500)
    private String biography;

    @Column
    private String nationality;

    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Book> books = new ArrayList<>();

    public Long getId()            { return id; }
    public String getName()        { return name; }
    public String getBiography()   { return biography; }
    public String getNationality() { return nationality; }
    public List<Book> getBooks()   { return books; }

    public void setId(Long id)                  { this.id = id; }
    public void setName(String name)            { this.name = name; }
    public void setBiography(String biography)  { this.biography = biography; }
    public void setNationality(String v)        { this.nationality = v; }
    public void setBooks(List<Book> books)      { this.books = books; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final Author a = new Author();
        public Builder name(String v)        { a.name = v;        return this; }
        public Builder biography(String v)   { a.biography = v;   return this; }
        public Builder nationality(String v) { a.nationality = v; return this; }
        public Author build()                { return a; }
    }
}
