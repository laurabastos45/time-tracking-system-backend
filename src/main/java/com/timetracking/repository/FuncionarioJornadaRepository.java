package com.timetracking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.timetracking.entity.FuncionarioJornada;

public interface FuncionarioJornadaRepository extends JpaRepository<FuncionarioJornada, Integer> {}