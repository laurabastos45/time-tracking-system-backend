package com.timetracking.controller;

import com.timetracking.dto.UsuarioDTO;
import com.timetracking.entity.Usuario;
import com.timetracking.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {
    private final UsuarioService  usuarioService;

    @PostMapping
    public Usuario salvar(@RequestBody @Valid UsuarioDTO dto) {
        return usuarioService.salvar(dto);
    }
    @GetMapping
    public List<Usuario> listarTodos() {
        return usuarioService.listarTodos();
    }
    @GetMapping("/{id}")
    public Usuario buscarPorId(@PathVariable Integer id) {
        return usuarioService.buscarPorId(id);
    }
    @PutMapping("/{id}")
    public Usuario atualizar( @PathVariable Integer id, @RequestBody UsuarioDTO dto) {
        return usuarioService.atualizar(id, dto);
    }
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id) {
        usuarioService.deletar(id);
    }



}
