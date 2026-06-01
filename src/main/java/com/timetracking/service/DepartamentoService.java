package com.timetracking.service;

import com.timetracking.entity.Departamento;
import com.timetracking.repository.DepartamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartamentoService {

    private final DepartamentoRepository departamentoRepository;

    public Departamento salvar(Departamento departamento){
        return departamentoRepository.save(departamento);
    }
    public List<Departamento> listarTodos(){
        return departamentoRepository.findAll();
    }
    public Departamento buscarPorId(Integer id){
        return departamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Departamento não encontrado"));
    }
    public Departamento atualizar(Integer id, Departamento departamentoAtualizado){
         Departamento departamento = buscarPorId(id);

         departamento.setNome(departamentoAtualizado.getNome());
         departamento.setEmpresa(departamentoAtualizado.getEmpresa());

         return departamentoRepository.save(departamento);
    }
    public void deletar(Integer id){
        Departamento departamento = buscarPorId(id);
        departamentoRepository.deleteById(id);
    }

}
