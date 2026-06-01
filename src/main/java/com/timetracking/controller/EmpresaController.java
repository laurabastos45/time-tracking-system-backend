package com.timetracking.controller;

import com.timetracking.entity.Empresa;
import com.timetracking.service.EmpresaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/empresas")
@RequiredArgsConstructor
public class EmpresaController {
    private final EmpresaService empresaService;

    @PostMapping
    public Empresa salvar(@RequestBody @Valid  Empresa empresa){
        return empresaService.salvar(empresa);
    }
    @GetMapping
    public List<Empresa> listarTodos(){
        return empresaService.listarTodos();
    }
    @GetMapping("/{id}")
    public Empresa buscarPorId(@PathVariable Integer id){
        return empresaService.buscarPorId(id);
    }
    @PutMapping("/{id}")
    public Empresa atualizar(@PathVariable Integer id, @RequestBody Empresa empresa){
        return empresaService.atualizar(id, empresa);
    }
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id){
        empresaService.deletar(id);
    }

}
