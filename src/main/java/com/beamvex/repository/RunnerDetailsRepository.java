package com.beamvex.repository;

import com.beamvex.model.RunnerDetails;
import com.beamvex.model.RunnerDetailsId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RunnerDetailsRepository extends JpaRepository<RunnerDetails, RunnerDetailsId> {
    // Additional custom query methods can be added here if needed
}