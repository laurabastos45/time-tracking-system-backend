package com.timetracking.controller;

import com.timetracking.entity.JornadaTrabalho;
import com.timetracking.service.JornadaTrabalhoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@RequiredArgsConstructor

public class JornadaTrabalhoController {

    private final JornadaTrabalhoService service;

    @GetMapping
    public List<JornadaTrabalho> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public JornadaTrabalho buscar(@PathVariable Integer id) {
        return service.buscar(id);
    }

    @PostMapping
    public JornadaTrabalho salvar(@RequestBody JornadaTrabalho jornadaTrabalho) {
        return service.salvar(jornadaTrabalho);
    }

    @PutMapping("/{id}")
    public JornadaTrabalho atualizar
            (@PathVariable Integer id,
             @RequestBody JornadaTrabalho jornadaTrabalho)
    {
        return service.atualizar(id, jornadaTrabalho);
    }

    @DeleteMapping("/{id}")
    public void remover(@PathVariable Integer id) {
        service.remover(id);
    }
}
