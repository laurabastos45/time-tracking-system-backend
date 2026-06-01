package com.timetracking.service;


import com.timetracking.dto.UsuarioDTO;
import com.timetracking.entity.Funcionario;
import com.timetracking.entity.Usuario;
import com.timetracking.repository.FuncionarioRepository;
import com.timetracking.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final FuncionarioRepository funcionarioRepository;
    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public Usuario salvar(UsuarioDTO dto){
        Funcionario funcionario = funcionarioRepository.findById(dto.getFuncionarioId())
                .orElseThrow(() -> new RuntimeException("Funcionario nao encontrado"));

        Usuario usu = new Usuario();

        usu.setLogin(dto.getLogin());
        usu.setSenha(passwordEncoder.encode(dto.getSenha()));
        usu.setPerfil(dto.getPerfil());
        usu.setAtivo(dto.getAtivo());

        usu.setFuncionario(funcionario);
        return usuarioRepository.save(usu);
    }
    public List<Usuario> listarTodos(){
        return usuarioRepository.findAll();
    }
    public Usuario buscarPorId(Integer id){
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario nao encontrado"));
    }
    public Usuario atualizar(Integer id, UsuarioDTO dto){
        Usuario usuarioExistente = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario nao encontrado"));

        Funcionario funcionarioExistente = funcionarioRepository.findById(dto.getFuncionarioId())
                .orElseThrow(() -> new RuntimeException("Funcionario nao encontrado"));

        usuarioExistente.setLogin(dto.getLogin());
        if (dto.getSenha() != null && !dto.getSenha().isBlank()) {
            usuarioExistente.setSenha(passwordEncoder.encode(dto.getSenha()));
        }
        usuarioExistente.setAtivo(dto.getAtivo());
        usuarioExistente.setPerfil(dto.getPerfil());
        usuarioExistente.setFuncionario(funcionarioExistente);

        return usuarioRepository.save(usuarioExistente);
    }
    public void deletar(Integer id){

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario nao encontrado"));
        usuarioRepository.delete(usuario);
    }


}
