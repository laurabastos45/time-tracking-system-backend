package com.timetracking.controller;


import com.timetracking.entity.Departamento;
import com.timetracking.service.DepartamentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departamentos")
@RequiredArgsConstructor
public class DepartamentoController {

    private final DepartamentoService departamentoService;

    @PostMapping
    public Departamento salvar(@RequestBody @Valid Departamento departamento){
        return departamentoService.salvar(departamento);
    }
    @GetMapping
    public List<Departamento> listarTodos(){
        return departamentoService.listarTodos();
    }
    @GetMapping("/{id}")
    public Departamento buscarPorId(@PathVariable Integer id){
        return departamentoService.buscarPorId(id);
    }
    @PutMapping("/{id}")
    public Departamento atualizar(@PathVariable Integer id, @RequestBody Departamento departamento){
        return departamentoService.atualizar(id, departamento);
    }
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id){
        departamentoService.deletar(id);
    }

}
