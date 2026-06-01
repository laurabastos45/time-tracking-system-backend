package com.timetracking.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.timetracking.entity.Justificativa;
import com.timetracking.repository.JustificativaRepository;

@Service
@RequiredArgsConstructor
public class JustificativaService {

    private final JustificativaRepository repository;

    public List<Justificativa> listar() {
        return repository.findAll();
    }

    public Justificativa buscar(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public Justificativa salvar(Justificativa justificativa) {
        return repository.save(justificativa);
    }

    public Justificativa atualizar(
            Integer id,
            Justificativa justificativa)
    {
        justificativa.setIdJustificativa(id);
        return repository.save(justificativa);
    }

    public void deletar(Integer id) {
        repository.deleteById(id);
    }
}