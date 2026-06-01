package com.timetracking.service;


import com.timetracking.dto.FuncionarioRequestDTO;
import com.timetracking.dto.FuncionarioResponseDTO;
import com.timetracking.entity.Cargo;
import com.timetracking.entity.Departamento;
import com.timetracking.entity.Empresa;
import com.timetracking.entity.Funcionario;

import com.timetracking.repository.CargoRepository;
import com.timetracking.repository.DepartamentoRepository;
import com.timetracking.repository.EmpresaRepository;
import com.timetracking.repository.FuncionarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FuncionarioService {
    private final DepartamentoRepository departamentoRepository;
    private final CargoRepository cargoRepository;
    private final EmpresaRepository empresaRepository;
    private final FuncionarioRepository funcionarioRepository;

    public FuncionarioResponseDTO salvar(FuncionarioRequestDTO dto) {
      Cargo cargo = cargoRepository.findById(dto.getCargoId())
              .orElseThrow(() -> new RuntimeException(" Cargo nao encontrado"));

      Empresa empresa = empresaRepository.findById(dto.getEmpresaId())
                .orElseThrow(() -> new RuntimeException(" Empresa nao encontrado"));

      Departamento departamento = departamentoRepository.findById(dto.getDepartamentoId())
              .orElseThrow(() -> new RuntimeException(" Departamento nao encontrado"));

      Funcionario func =  new Funcionario();

        func.setCpf(dto.getCpf());
        func.setNome(dto.getNome());
        func.setMatricula(dto.getMatricula());
        func.setTelefone(dto.getTelefone());
        func.setEmail(dto.getEmail());
        func.setDataAdmissao(dto.getDataAdmissao());
        func.setDataNascimento(dto.getDataNascimento());

        func.setEmpresa(empresa);
        func.setDepartamento(departamento);
        func.setCargo(cargo);

        Funcionario salvo = funcionarioRepository.save(func);
        return toResponseDTO(salvo);

    }
    public List<FuncionarioResponseDTO> listarTodos(){
        return funcionarioRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }
    public FuncionarioResponseDTO buscarPorId(Integer id) {
        Funcionario func = funcionarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Funcionario não encontrado"));

        return toResponseDTO(func);
    }
    public FuncionarioResponseDTO atualizar(Integer id, FuncionarioRequestDTO dto) {
        Funcionario funcionarioAtualizado= funcionarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Funcionario não encontrado"));

        Empresa empresa = empresaRepository.findById(dto.getEmpresaId())
                .orElseThrow(() -> new RuntimeException(" Empresa nao encontrada"));

        Departamento departamento = departamentoRepository.findById(dto.getDepartamentoId())
                .orElseThrow(() ->  new RuntimeException("Departamento nao encontrado"));

        Cargo cargo = cargoRepository.findById(dto.getCargoId())
                .orElseThrow(() -> new RuntimeException("Cargo não encontrado"));

        funcionarioAtualizado.setNome(dto.getNome());
        funcionarioAtualizado.setCpf(dto.getCpf());
        funcionarioAtualizado.setMatricula(dto.getMatricula());
        funcionarioAtualizado.setTelefone(dto.getTelefone());
        funcionarioAtualizado.setEmail(dto.getEmail());
        funcionarioAtualizado.setDataAdmissao(dto.getDataAdmissao());
        funcionarioAtualizado.setDataNascimento(dto.getDataNascimento());

        funcionarioAtualizado.setEmpresa(empresa);
        funcionarioAtualizado.setDepartamento(departamento);
        funcionarioAtualizado.setCargo(cargo);

        Funcionario atualizado = funcionarioRepository.save(funcionarioAtualizado);
        return toResponseDTO(atualizado);

    }
    public void deletar(Integer id) {
        Funcionario funcionario = funcionarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cargo não encontrado"));

        funcionarioRepository.delete(funcionario);
    }
    private FuncionarioResponseDTO toResponseDTO(Funcionario func) {

        FuncionarioResponseDTO dto = new FuncionarioResponseDTO();

        dto.setId(func.getId());
        dto.setNome(func.getNome());
        dto.setCpf(func.getCpf());
        dto.setEmail(func.getEmail());

        dto.setEmpresaNome(func.getEmpresa().getNome());
        dto.setDepartamentoNome(func.getDepartamento().getNome());
        dto.setCargoNome(func.getCargo().getNome());

        return dto;
    }

}
