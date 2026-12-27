package com.po.repositories;

import com.model.entity.PoItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PoItemRepository extends JpaRepository<PoItem, Long> {
    @Query("""
            SELECT itm.state, COUNT(itm) from PoItem itm
            WHERE itm.createdAt >= :fromDate GROUP BY itm.state
            """)
    List<Object[]> getItemCountByState(@Param("fromDate") LocalDateTime fromDate);
}
