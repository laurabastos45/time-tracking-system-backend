package com.timetracking.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.timetracking.entity.Funcionario;
import com.timetracking.entity.JornadaTrabalho;

import java.time.LocalDate;

@Entity
@Table(name = "funcionario_jornada")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FuncionarioJornada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_funcionario_jornada")
    private Integer idFuncionarioJornada;

    @Column(name = "data_inicio")
    private LocalDate dataInicio;

    @Column(name = "data_fim")
    private LocalDate dataFim;

    @ManyToOne
    @JoinColumn(name = "id_funcionario")
    private Funcionario funcionario;

    @ManyToOne
    @JoinColumn(name = "id_jornada")
    private JornadaTrabalho jornada;

}
