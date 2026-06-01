package com.timetracking.controller;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.timetracking.entity.FechamentoPonto;
import com.timetracking.service.FechamentoPontoService;

@RestController
@RequestMapping("/fechamento-ponto")
@RequiredArgsConstructor
public class FechamentoPontoController {

    private final FechamentoPontoService service;

    @GetMapping
    public List<FechamentoPonto> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public FechamentoPonto buscar(@PathVariable Integer id) {
        return service.buscar(id);
    }

    @PostMapping
    public FechamentoPonto salvar(@RequestBody FechamentoPonto fechamento) {
        return service.salvar(fechamento);
    }

    @PutMapping("/{id}")
    public FechamentoPonto atualizar(
            @PathVariable Integer id,
            @RequestBody FechamentoPonto fechamento)
    {
        return service.atualizar(id, fechamento);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id) {
        service.deletar(id);
    }
}