package com.timetracking.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.timetracking.entity.FechamentoPonto;
import com.timetracking.repository.FechamentoPontoRepository;

@Service
@RequiredArgsConstructor
public class FechamentoPontoService {

    private final FechamentoPontoRepository repository;

    public List<FechamentoPonto> listar() {
        return repository.findAll();
    }

    public FechamentoPonto buscar(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public FechamentoPonto salvar(FechamentoPonto fechamento) {
        return repository.save(fechamento);
    }

    public FechamentoPonto atualizar
            (Integer id,
             FechamentoPonto fechamento)
    {
        fechamento.setIdFechamento(id);
        return repository.save(fechamento);
    }

    public void deletar(Integer id) {
        repository.deleteById(id);
    }
}