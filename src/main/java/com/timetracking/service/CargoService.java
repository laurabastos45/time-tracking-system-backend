package com.timetracking.service;
import com.timetracking.entity.Cargo;
import com.timetracking.repository.CargoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class CargoService {
    private final CargoRepository cargoRepository;

    public Cargo salvar(Cargo cargo) {
        return cargoRepository.save(cargo);
    }
    public List<Cargo> listarTodos() {
        return cargoRepository.findAll();
    }
    public Cargo buscarPorId(Integer id) {
        return cargoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cargo não encontrado"));
    }
    public Cargo atualizar(Integer id, Cargo cargoAtualizado){
        Cargo cargoExistente = cargoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cargo não encontrado"));

        cargoExistente.setNome(cargoAtualizado.getNome());
        cargoExistente.setDescricao(cargoAtualizado.getDescricao());

        return cargoRepository.save(cargoExistente);
    }
    public Cargo deletar(Integer id) {
        Cargo cargoExistente = cargoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cargo não encontrado"));

         cargoRepository.delete(cargoExistente);
         return cargoExistente;

    }
}
