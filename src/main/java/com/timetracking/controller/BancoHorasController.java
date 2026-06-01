package com.timetracking.controller;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.timetracking.entity.BancoHoras;
import com.timetracking.service.BancoHorasService;

@RestController
@RequestMapping("/banco-horas")
@RequiredArgsConstructor
public class BancoHorasController {

    private final BancoHorasService service;

    @GetMapping
    public List<BancoHoras> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public BancoHoras buscar(@PathVariable Integer id) {
        return service.buscar(id);
    }

    @PostMapping
    public BancoHoras salvar(@RequestBody BancoHoras banco) {
        return service.salvar(banco);
    }

    @PutMapping("/{id}")
    public BancoHoras atualizar(
            @PathVariable Integer id,
            @RequestBody BancoHoras banco)
    {
        return service.atualizar(id, banco);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id) {
        service.deletar(id);
    }
}