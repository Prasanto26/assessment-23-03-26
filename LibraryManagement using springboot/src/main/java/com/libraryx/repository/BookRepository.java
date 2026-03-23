package com.libraryx.repository;

import com.libraryx.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("""
        SELECT b FROM Book b
        WHERE LOWER(b.title) LIKE LOWER(CONCAT('%',:q,'%'))
           OR LOWER(b.genre) LIKE LOWER(CONCAT('%',:q,'%'))
           OR LOWER(b.author.name) LIKE LOWER(CONCAT('%',:q,'%'))
        ORDER BY b.addedAt DESC
    """)
    List<Book> searchBooks(@Param("q") String query);

    List<Book> findAllByOrderByAddedAtDesc();

    long countByAvailableCopiesGreaterThan(int copies);
}
