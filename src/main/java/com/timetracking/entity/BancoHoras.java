package com.timetracking.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.timetracking.entity.Funcionario;

import java.time.LocalDate;

@Entity
@Table(name = "banco_horas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BancoHoras {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_banco_horas")
    private Integer idBancoHoras;

    @Column(name = "data")
    private LocalDate data;

    @Column(name = "horas_credito")
    private Double horasCredito;

    @Column(name = "horas_debito")
    private Double horasDebito;

    @Column(name = "descricao")
    private String descricao;

    @ManyToOne
    @JoinColumn(name = "id_funcionario")
    private Funcionario funcionario;
}