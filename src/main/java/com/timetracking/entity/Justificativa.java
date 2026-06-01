package com.timetracking.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.timetracking.enums.TipoJustificativa;
import com.timetracking.entity.Funcionario;

import java.time.LocalDate;

@Entity
@Table(name = "justificativa")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Justificativa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_justificativa")
    private Integer idJustificativa;

    @Column(name = "data_inicio")
    private LocalDate dataInicio;

    @Column(name = "data_fim")
    private LocalDate dataFim;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo")
    private TipoJustificativa tipo;

    @Column(name = "descricao")
    private String descricao;

    @Column(name = "arquivo")
    private String arquivo;

    @ManyToOne
    @JoinColumn(name = "id_funcionario")
    private Funcionario funcionario;
}