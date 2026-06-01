package com.timetracking.repository;

import com.timetracking.entity.BancoHoras;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BancoHorasRepository extends JpaRepository<BancoHoras, Integer> {}