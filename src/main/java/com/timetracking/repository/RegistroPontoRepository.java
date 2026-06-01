package com.timetracking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.timetracking.entity.RegistroPonto;

public interface RegistroPontoRepository extends JpaRepository<RegistroPonto, Integer> {}