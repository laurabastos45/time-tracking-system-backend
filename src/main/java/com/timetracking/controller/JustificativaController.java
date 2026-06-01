package com.timetracking.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.timetracking.entity.Justificativa;
import com.timetracking.service.JustificativaService;

@RestController
@RequestMapping("/justificativa")
@RequiredArgsConstructor
public class JustificativaController {

    private final JustificativaService service;

    @GetMapping
    public List<Justificativa> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Justificativa buscar(@PathVariable Integer id) {
        return service.buscar(id);
    }

    @PostMapping
    public Justificativa salvar(@RequestBody Justificativa justificativa) {
        return service.salvar(justificativa);
    }

    @PutMapping("/{id}")
    public Justificativa atualizar(
            @PathVariable Integer id,
            @RequestBody Justificativa justificativa)
    {
        return service.atualizar(id, justificativa);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id) {
        service.deletar(id);
    }
}