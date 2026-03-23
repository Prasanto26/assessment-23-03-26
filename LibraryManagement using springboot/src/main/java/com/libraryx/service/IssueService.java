package com.libraryx.service;

import com.libraryx.entity.*;
import com.libraryx.repository.BookRepository;
import com.libraryx.repository.IssueRecordRepository;
import com.libraryx.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class IssueService {

    private final IssueRecordRepository issueRecordRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    public IssueService(IssueRecordRepository issueRecordRepository,
                        BookRepository bookRepository,
                        UserRepository userRepository) {
        this.issueRecordRepository = issueRecordRepository;
        this.bookRepository        = bookRepository;
        this.userRepository        = userRepository;
    }

    @Transactional(readOnly = true)
    public List<IssueRecord> findAll()          { return issueRecordRepository.findAllByOrderByIssuedDateDesc(); }

    @Transactional(readOnly = true)
    public List<IssueRecord> findByUser(Long userId) { return issueRecordRepository.findByUserIdOrderByIssuedDateDesc(userId); }

    @Transactional(readOnly = true)
    public List<IssueRecord> findRecent()       { return issueRecordRepository.findTop10ByOrderByIssuedDateDesc(); }

    public IssueRecord issueBook(Long userId, Long bookId) {
        issueRecordRepository.findByUserIdAndStatus(userId, IssueStatus.ISSUED)
                .ifPresent(existing -> {
                    throw new IllegalStateException(
                        "Member already has an issued book: " + existing.getBook().getTitle());
                });

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found"));
        if (book.getAvailableCopies() <= 0)
            throw new IllegalStateException("No copies available for: " + book.getTitle());

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        IssueRecord record = new IssueRecord();
        record.setUser(user);
        record.setBook(book);
        issueRecordRepository.save(record);

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);
        return record;
    }

    public void returnBook(Long recordId) {
        IssueRecord record = issueRecordRepository.findById(recordId)
                .orElseThrow(() -> new IllegalArgumentException("Issue record not found"));

        record.setReturnDate(LocalDateTime.now());
        record.setStatus(IssueStatus.RETURNED);
        issueRecordRepository.save(record);

        Book book = record.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);
    }

    public void syncOverdue() {
        List<IssueRecord> overdue = issueRecordRepository.findOverdue(LocalDateTime.now());
        overdue.forEach(r -> r.setStatus(IssueStatus.OVERDUE));
        issueRecordRepository.saveAll(overdue);
    }

    @Transactional(readOnly = true)
    public long countIssued()  { return issueRecordRepository.countByStatus(IssueStatus.ISSUED); }

    @Transactional(readOnly = true)
    public long countOverdue() { syncOverdue(); return issueRecordRepository.countByStatus(IssueStatus.OVERDUE); }
}
