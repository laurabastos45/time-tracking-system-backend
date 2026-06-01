package com.timetracking.service;

import com.timetracking.entity.Empresa;
import com.timetracking.repository.EmpresaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmpresaService {

    private final EmpresaRepository empresaRepository;

    public Empresa salvar(Empresa empresa){
        return empresaRepository.save(empresa);
    }
    public List<Empresa> listarTodos(){
        return empresaRepository.findAll();
    }
    public Empresa buscarPorId(Integer id){
        return empresaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empresa não encontrada"));
    }
    public Empresa atualizar(Integer id, Empresa empresaAtualizada){
        Empresa empresa = buscarPorId(id);

        empresa.setNome(empresaAtualizada.getNome());
        empresa.setCnpj(empresaAtualizada.getCnpj());

       return empresaRepository.save(empresa);
    }
    public void deletar(Integer id){
        Empresa empresa = buscarPorId(id);
        empresaRepository.deleteById(id);
    }

}
