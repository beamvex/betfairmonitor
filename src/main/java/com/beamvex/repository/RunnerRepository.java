package com.beamvex.repository;

import com.beamvex.model.Runner;
import com.beamvex.model.RunnerId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RunnerRepository extends JpaRepository<Runner, RunnerId> {
    List<Runner> findByUrl(String url);
}
