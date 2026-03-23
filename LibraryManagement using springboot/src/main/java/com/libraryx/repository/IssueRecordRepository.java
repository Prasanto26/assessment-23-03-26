package com.libraryx.repository;

import com.libraryx.entity.IssueRecord;
import com.libraryx.entity.IssueStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface IssueRecordRepository extends JpaRepository<IssueRecord, Long> {

    List<IssueRecord> findAllByOrderByIssuedDateDesc();

    List<IssueRecord> findByUserIdOrderByIssuedDateDesc(Long userId);

    Optional<IssueRecord> findByUserIdAndStatus(Long userId, IssueStatus status);

    long countByStatus(IssueStatus status);

    @Query("""
        SELECT i FROM IssueRecord i
        WHERE i.status = 'ISSUED'
          AND i.dueDate < :now
    """)
    List<IssueRecord> findOverdue(@Param("now") LocalDateTime now);

    List<IssueRecord> findTop10ByOrderByIssuedDateDesc();
}
