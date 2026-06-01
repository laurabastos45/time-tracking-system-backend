package com.timetracking.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.timetracking.entity.RegistroPonto;
import com.timetracking.repository.RegistroPontoRepository;

@Service
@RequiredArgsConstructor
public class RegistroPontoService {

    private final RegistroPontoRepository repository;

    public List<RegistroPonto> listar() {
        return repository.findAll();
    }

    public RegistroPonto buscar(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public RegistroPonto salvar(RegistroPonto registro) {
        return repository.save(registro);
    }

    public RegistroPonto atualizar(
            Integer id,
            RegistroPonto registro)
    {
        registro.setIdRegistro(id);
        return repository.save(registro);
    }

    public void deletar(Integer id) {
        repository.deleteById(id);
    }
}