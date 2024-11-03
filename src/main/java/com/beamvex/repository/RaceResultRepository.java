package com.beamvex.repository;

import com.beamvex.model.RaceResult;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.List;

public interface RaceResultRepository extends JpaRepository<RaceResult, String> {

    // Custom finder method to retrieve races after a specific date
    Page<RaceResult> findByDateAfterOrderByDateDesc(Date date, Pageable pageable);

    List<RaceResult> findByDateAfterOrderByDateDesc(Date date);

    List<RaceResult> findByDateAfterOrderByDateAsc(Date date);

}
