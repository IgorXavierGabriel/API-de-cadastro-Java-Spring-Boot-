package com.exemplo.cadastro.service;

import com.exemplo.cadastro.dto.CriarUsuarioRequest;
import com.exemplo.cadastro.model.Usuario;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UsuarioService {

    private final Map<Long, Usuario> bancoEmMemoria = new ConcurrentHashMap<>();
    private final AtomicLong geradorId = new AtomicLong(1L);

    public List<Usuario> listarTodos() {
        return new ArrayList<>(bancoEmMemoria.values());
    }

    public Usuario criar(CriarUsuarioRequest request) {
        Long id = geradorId.getAndIncrement();
        Usuario usuario = new Usuario(id, request.getNome(), request.getEmail());
        bancoEmMemoria.put(id, usuario);
        return usuario;
    }

    public boolean deletar(Long id) {
        return bancoEmMemoria.remove(id) != null;
    }
}
