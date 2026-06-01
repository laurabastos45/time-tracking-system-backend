package com.timetracking.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.timetracking.enums.StatusFechamento;
import com.timetracking.entity.Funcionario;

import java.time.LocalDate;

@Entity
@Table(name = "fechamento_ponto")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FechamentoPonto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_fechamento")
    private Integer idFechamento;

    private LocalDate data;

    @Column(name = "horas_trabalhadas")
    private Double horasTrabalhadas;

    @Column(name = "horas_extras")
    private Double horasExtras;

    @Column(name = "horas_falta")
    private Double horasFalta;

    @Enumerated(EnumType.STRING)
    @Column(name="status")
    private StatusFechamento status;

    @ManyToOne
    @JoinColumn(name = "id_funcionario")
    private Funcionario funcionario;

}