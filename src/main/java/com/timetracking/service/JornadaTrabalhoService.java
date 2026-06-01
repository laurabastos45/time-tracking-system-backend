package com.timetracking.service;

import com.timetracking.entity.JornadaTrabalho;
import com.timetracking.repository.JornadaTrabalhoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JornadaTrabalhoService {

    private final JornadaTrabalhoRepository repository;

    public List<JornadaTrabalho> listarTodos() {
        return repository.findAll();
    }

    public JornadaTrabalho buscar(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public JornadaTrabalho salvar(JornadaTrabalho jornadaTrabalho) {
        return  repository.save(jornadaTrabalho);
    }

    public JornadaTrabalho atualizar(Integer id, JornadaTrabalho jornadaTrabalho) {
        jornadaTrabalho.setId_jornada(id);
        return repository.save(jornadaTrabalho);
    }

    public void remover(Integer id) {
        repository.deleteById(id);
    }
}
