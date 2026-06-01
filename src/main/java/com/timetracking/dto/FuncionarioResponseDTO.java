package com.timetracking.dto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FuncionarioResponseDTO {

    private Integer id;
    private String nome;
    private String cpf;
    private String email;

    private String empresaNome;
    private String departamentoNome;
    private String cargoNome;

}
