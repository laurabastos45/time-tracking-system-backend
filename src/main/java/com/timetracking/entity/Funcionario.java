package com.timetracking.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name= "funcionario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Funcionario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_funcionario")
    private Integer id;

    @Column(name = "nome", nullable = false, length = 150)
    @NotBlank(message = "Nome é obrigatorio")
    private String nome;

    @Column(name = "cpf", nullable = false, length = 14)
    @NotBlank(message = "CPF é obrigatorio")
    @Size(min = 11, max = 11 , message = "CPF deve ter 11 caracteres")
    private String cpf;

    @Column(name = "matricula", length = 50, unique = true )
    @NotBlank(message = "Matricula é obrigatoria")
    private String matricula;

    @Column(name = "telefone", length = 20)
    @NotBlank(message = "Telefone é obrigatorio")
    private String telefone;

    @Column(name = "email", length = 150)
    @Email(message = "Email inválido")
    @NotBlank(message = "Email é obrigatorio")
    private String email;

    @Column(name = "data_nascimento")
    @NotNull(message = "Data de Nascismento é obrigatorio")
    private LocalDate dataNascimento;

    @Column(name = "data_admissao")
    @NotNull(message = "Data de Admissao é obrigatorio")
    private LocalDate dataAdmissao;

    @Column(name = "data_demissao")
    private LocalDate dataDemissao;

    @ManyToOne
    @NotNull(message = "Empresa é obrigatoria")
    @JoinColumn(name = "id_empresa", nullable = false)
    private Empresa empresa;

    @ManyToOne
    @NotNull(message = "Departamento é obrigatorio")
    @JoinColumn(name = "id_departamento", nullable = false)
    private Departamento departamento;

    @ManyToOne
    @NotNull(message = "Cargo é obrigatorio")
    @JoinColumn(name = "id_cargo", nullable = false)
    private Cargo cargo;




}
