package com.timetracking.service;

import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.timetracking.entity.FuncionarioJornada;
import com.timetracking.repository.FuncionarioJornadaRepository;

@Service
@RequiredArgsConstructor
public class FuncionarioJornadaService {

    private final FuncionarioJornadaRepository repository;

    public List<FuncionarioJornada> listar() {
        return repository.findAll();
    }

    public FuncionarioJornada salvar(FuncionarioJornada jornada) {
        return repository.save(jornada);
    }

    public FuncionarioJornada buscar(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public FuncionarioJornada atualizar
            (Integer id,
            FuncionarioJornada jornada)
    {
        jornada.setIdFuncionarioJornada(id);
        return repository.save(jornada);
    }

    public void deletar(Integer id) {
        repository.deleteById(id);
    }
}