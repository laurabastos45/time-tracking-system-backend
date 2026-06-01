package com.timetracking.dto;

import lombok.Data;

@Data
public class UsuarioDTO {

    private String login;
    private String senha;
    private String perfil;
    private Boolean ativo;

    private Integer funcionarioId;
}
