package com.po.repositories;

import com.model.entity.PoHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PoHistoryRepository extends JpaRepository<PoHistory, Long> {

}
