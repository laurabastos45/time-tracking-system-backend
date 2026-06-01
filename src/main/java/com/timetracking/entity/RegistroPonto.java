package com.timetracking.entity;

import com.timetracking.enums.OrigemRegistro;
import com.timetracking.enums.TipoRegistro;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import com.timetracking.entity.Funcionario;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "registro_ponto")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegistroPonto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_registro")
    private Integer idRegistro;

    @Column(name = "data_registro")
    private LocalDate dataRegistro;

    @Column(name = "hora_registro")
    private LocalTime horaRegistro;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo")
    private TipoRegistro tipo;

    @Enumerated(EnumType.STRING)
    @Column(name = "origem")
    private OrigemRegistro origem;

    @Column(name = "ip_registro")
    private String ipRegistro;

    @ManyToOne
    @JoinColumn(name = "id_funcionario")
    private Funcionario funcionario;
}