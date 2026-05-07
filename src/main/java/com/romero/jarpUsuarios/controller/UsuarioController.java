package com.romero.jarpUsuarios.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.romero.jarpUsuarios.model.Usuario;
import com.romero.jarpUsuarios.service.UsuarioService;

@RestController
@RequestMapping("/users")
public class UsuarioController {

 private final UsuarioService service;

 public UsuarioController(UsuarioService service) {
     this.service = service;
 }

 @GetMapping
 public List<Usuario> listar() {
     return service.obtenerTodos();
 }

 @PostMapping
 public String guardar(@RequestBody Usuario p) {
     service.guardar(p);
     return "Usuario creado";
 }

 
 @DeleteMapping("/{id}")
 public String eliminar(@PathVariable Long id) {
     return service.eliminar(id)
             ? "Usuario eliminado"
             : "Usuario no encontrado";
 }
}