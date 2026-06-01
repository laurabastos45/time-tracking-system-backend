package com.timetracking.controller;


import com.timetracking.dto.FuncionarioRequestDTO;
import com.timetracking.dto.FuncionarioResponseDTO;
import com.timetracking.service.FuncionarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/funcionarios")
@RequiredArgsConstructor
public class FuncionarioController {
    private final FuncionarioService funcionarioService;

    @PostMapping
    public FuncionarioResponseDTO salvar(@RequestBody @Valid FuncionarioRequestDTO dto){
        return funcionarioService.salvar(dto);
    }
    @GetMapping
    public List<FuncionarioResponseDTO> listar(){
        return funcionarioService.listarTodos();
    }
    @GetMapping("/{id}")
    public FuncionarioResponseDTO Buscar(@PathVariable Integer id){
        return funcionarioService.buscarPorId(id);
    }
    @PutMapping("/{id}")
    public FuncionarioResponseDTO atualizar(@PathVariable Integer id , @RequestBody FuncionarioRequestDTO dto){
        return funcionarioService.atualizar(id, dto);
    }
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id){
        funcionarioService.deletar(id);
    }
}
