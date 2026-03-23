package com.libraryx.service;

import com.libraryx.entity.Author;
import com.libraryx.entity.Book;
import com.libraryx.repository.AuthorRepository;
import com.libraryx.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository  = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Transactional(readOnly = true)
    public List<Book> findAll() {
        return bookRepository.findAllByOrderByAddedAtDesc();
    }

    @Transactional(readOnly = true)
    public Book findById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<Book> search(String query) {
        if (query == null || query.isBlank()) return findAll();
        return bookRepository.searchBooks(query.trim());
    }

    public Book save(String title, String isbn, String genre, String description,
                     int totalCopies, String authorName) {

        Author author = authorRepository.findByNameIgnoreCase(authorName)
                .orElseGet(() -> {
                    Author a = new Author();
                    a.setName(authorName);
                    return authorRepository.save(a);
                });

        Book book = new Book();
        book.setTitle(title);
        book.setIsbn(isbn);
        book.setGenre(genre);
        book.setDescription(description);
        book.setTotalCopies(totalCopies);
        book.setAvailableCopies(totalCopies);
        book.setAuthor(author);
        return bookRepository.save(book);
    }

    public void delete(Long id) { bookRepository.deleteById(id); }

    @Transactional(readOnly = true)
    public long countAll()       { return bookRepository.count(); }

    @Transactional(readOnly = true)
    public long countAvailable() { return bookRepository.countByAvailableCopiesGreaterThan(0); }
}
