package com.timetracking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.timetracking.entity.FechamentoPonto;

public interface FechamentoPontoRepository extends JpaRepository<FechamentoPonto, Integer> {}