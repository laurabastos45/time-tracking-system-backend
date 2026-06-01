package com.timetracking.service;

import java.util.List;
import com.timetracking.repository.BancoHorasRepository;
import com.timetracking.entity.BancoHoras;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BancoHorasService {

    private final BancoHorasRepository repository;

    public List<BancoHoras> listar() {
        return repository.findAll();
    }

    public BancoHoras buscar(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public BancoHoras salvar(BancoHoras banco) {
        return repository.save(banco);
    }

    public BancoHoras atualizar
            (Integer id,
             BancoHoras banco)
    {
        banco.setIdBancoHoras(id);
        return repository.save(banco);
    }

    public void deletar(Integer id) {
        repository.deleteById(id);
    }
}