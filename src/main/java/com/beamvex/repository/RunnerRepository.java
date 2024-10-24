package com.beamvex.repository;

import com.beamvex.model.Runner;
import com.beamvex.model.RunnerId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RunnerRepository extends JpaRepository<Runner, RunnerId> {
}
