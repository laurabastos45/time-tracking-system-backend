package com.timetracking.controller;

import com.timetracking.entity.RegistroPonto;
import com.timetracking.service.RegistroPontoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/registro-ponto")
@RequiredArgsConstructor
public class RegistroPontoController {

    private final RegistroPontoService service;

    @GetMapping
    public List<RegistroPonto> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public RegistroPonto buscar(@PathVariable Integer id) {
        return service.buscar(id);
    }

    @PostMapping
    public RegistroPonto salvar(@RequestBody RegistroPonto registro) {
        return service.salvar(registro);
    }

    @PutMapping("/{id}")
    public RegistroPonto atualizar(
        @PathVariable Integer id,
        @RequestBody RegistroPonto registro) {
            return service.atualizar(id, registro);
        }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id) {
        service.deletar(id);
    }
}