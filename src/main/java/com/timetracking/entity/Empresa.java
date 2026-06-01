package com.timetracking.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "empresa")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Empresa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_empresa")
    private Integer id;

    @Column(name = "nome", nullable = false,length = 150)
    @NotBlank(message = "Nome é obrigatorio")
    private String nome;

    @Column(name = "cnpj", nullable = false, length = 20, unique = true)
    @NotBlank(message = "CNPJ é obrigatorio")
    private String cnpj;

}
