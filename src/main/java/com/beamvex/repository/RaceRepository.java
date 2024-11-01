package com.beamvex.repository;

import com.beamvex.model.Race;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.List;

public interface RaceRepository extends JpaRepository<Race, String> {

    // Custom finder method to retrieve races after a specific date
    List<Race> findByDateAfterOrderByDateDesc(Date date);

}
