package com.timetracking.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "jornada_trabalho")
@Getter
@Setter
public class JornadaTrabalho {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_jornada")
    private Integer id_jornada;

    @Column(name = "descricao")
    private String descricao;

    @Column(name = "hora_entrada")
    private LocalDate horaEntrada;

    @Column(name = "hora_saida")
    private LocalDate horaSaida;

    @Column(name = "intervalo_inicio")
    private LocalDate intervaloInicio;

    @Column(name = "intervalo_fim")
    private LocalDate intervaloFim;

    @Column(name = "carga_horaria_diaria")
    private Double cargaHorariaDiaria;
}
