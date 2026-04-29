package com.example.crud.service;

import com.example.crud.model.Usuario;
import com.example.crud.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    // Listar todos
    public List<Usuario> listarTodos() {
        return repository.findAll();
    }

    // Buscar por ID
    public Optional<Usuario> buscarPorId(Long id) {
        return repository.findById(id);
    }

    // Criar usuário
    public Usuario criar(Usuario usuario) {
        if (repository.existsByEmail(usuario.getEmail())) {
            throw new RuntimeException("Email já cadastrado: " + usuario.getEmail());
        }
        return repository.save(usuario);
    }

    // Atualizar usuário
    public Usuario atualizar(Long id, Usuario dadosAtualizados) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com id: " + id));

        // Verifica se o novo email já pertence a outro usuário
        if (!usuario.getEmail().equals(dadosAtualizados.getEmail())
                && repository.existsByEmail(dadosAtualizados.getEmail())) {
            throw new RuntimeException("Email já cadastrado: " + dadosAtualizados.getEmail());
        }

        usuario.setNome(dadosAtualizados.getNome());
        usuario.setEmail(dadosAtualizados.getEmail());
        usuario.setSenha(dadosAtualizados.getSenha());

        return repository.save(usuario);
    }

    // Deletar usuário
    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Usuário não encontrado com id: " + id);
        }
        repository.deleteById(id);
    }
}
