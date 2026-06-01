package com.timetracking.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "usuario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Integer id;

    @Column(name= "login", nullable = false, unique = true, length = 50)
    @NotBlank(message = "Login é obrigatorio")
    private String login;

    @Column(name = "senha", nullable = false, length = 255)
    @NotBlank(message = "Senha é obrigatorio")
    private String senha;

    @Column(name = "perfil", nullable = false, length = 50)
    @NotBlank(message = "Perfil é obrigatorio")
    private String perfil;

    @Column(name = "ativo", nullable = false)
    @NotNull(message = "Ativo é obrigatorio")
    private Boolean ativo;

    @OneToOne
    @NotNull(message = "Funcionario é obrigatorio")
    @JoinColumn(name = "id_funcionario")
    private Funcionario funcionario;

}
