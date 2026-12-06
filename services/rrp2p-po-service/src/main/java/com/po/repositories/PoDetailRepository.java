package com.po.repositories;

import com.po.entities.PoDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PoDetailRepository extends JpaRepository<PoDetail, Long> {
    @Query("""
    SELECT p.state, COUNT(p) FROM PoDetail p
    WHERE p.createdAt >= :fromDate GROUP BY p.state""")
    List<Object[]> getPoCountByState(
            @Param("fromDate") LocalDateTime fromDate
    );
}
