package com.timetracking.controller;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.timetracking.entity.FuncionarioJornada;
import com.timetracking.service.FuncionarioJornadaService;

@RestController
@RequestMapping("/funcionario-jornada")
@RequiredArgsConstructor
public class FuncionarioJornadaController {

    private final FuncionarioJornadaService service;

    @GetMapping
    public List<FuncionarioJornada> listar() {
        return service.listar();
    }

    @PostMapping
    public FuncionarioJornada salvar(@RequestBody FuncionarioJornada jornada) {
        return service.salvar(jornada);
    }

    @GetMapping("/{id}")
    public FuncionarioJornada buscar(@PathVariable Integer id) {
        return service.buscar(id);
    }

    @PutMapping("/{id}")
    public FuncionarioJornada atualizar(
            @PathVariable Integer id,
            @RequestBody FuncionarioJornada jornada)
    {
        return service.atualizar(id, jornada);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id) {
        service.deletar(id);
    }
}