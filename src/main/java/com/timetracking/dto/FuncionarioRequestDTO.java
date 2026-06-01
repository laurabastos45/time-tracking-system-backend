package com.timetracking.dto;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
public class FuncionarioRequestDTO {
    private String nome;
    private String cpf;
    private String matricula;
    private String telefone;
    private String email;

    private LocalDate dataNascimento;
    private LocalDate dataAdmissao;
    private LocalDate dataDemissao;

    private Integer empresaId;
    private Integer departamentoId;
    private Integer cargoId;
}
