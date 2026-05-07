package com.romero.jarpUsuarios.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.romero.jarpUsuarios.model.Usuario;
import com.romero.jarpUsuarios.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository repo;

    public UsuarioService(UsuarioRepository repo) {
        this.repo = repo;
    }

    public List<Usuario> obtenerTodos() {
        return repo.findAll();
    }

    public void guardar(Usuario p) {
        repo.save(p);
    }
    
    public boolean eliminar(Long id) {

    	Usuario existe = repo.findAll()
                .stream()
                .filter(u -> id.equals(u.getId()))
                .findFirst()
                .orElse(null);

        if (existe != null) {
            repo.delete(id);
            return true;
        }
        return false;
    }
}