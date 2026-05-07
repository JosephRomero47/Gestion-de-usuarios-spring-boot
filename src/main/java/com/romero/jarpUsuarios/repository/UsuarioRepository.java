package com.romero.jarpUsuarios.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.romero.jarpUsuarios.model.Usuario;

@Repository
public class UsuarioRepository {

    private List<Usuario> database = new ArrayList<>();
    
    public UsuarioRepository() {
        if (database.isEmpty()) {

        	Usuario obj = new Usuario(111L, "Pepe", "Pepe@gmail.com", 19);
        	Usuario obj1 = new Usuario(222L, "Ana", "Ana@gmail.com", 21);
        	Usuario obj2 = new Usuario(333L, "Andres", "Andres@gmail.com", 18);
        	Usuario obj3 = new Usuario(444L, "Cristian", "cristian@gmail.com", 22);

            database.add(obj);
            database.add(obj1);
            database.add(obj2);
            database.add(obj3);

            System.out.println("crea obj");
        }
    }
    
    public List<Usuario> findAll() {
        return database;
    }

    public void save(Usuario p) {
        database.add(p);
    }
    
    public void delete(Long id) {
        database.removeIf(u -> u.getId().equals(id));
    }
}
