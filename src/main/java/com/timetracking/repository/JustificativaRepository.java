package com.timetracking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.timetracking.entity.Justificativa;

public interface JustificativaRepository extends JpaRepository<Justificativa, Integer> {}