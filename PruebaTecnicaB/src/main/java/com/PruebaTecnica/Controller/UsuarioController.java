package com.PruebaTecnica.Controller;

import com.PruebaTecnica.modelo.Usuario;
import com.PruebaTecnica.Repositorio.UsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepositorio repositorio;

    // Obtener todos
    @GetMapping
    public List<Usuario> obtenerUsuarios() {
        return repositorio.findAll();
    }

    // Crear usuario
    @PostMapping
    public Usuario crearUsuario(@RequestBody Usuario usuario) {
        return repositorio.save(usuario);
    }

    // Actualizar
    @PutMapping("/{id}")
    public Usuario actualizarUsuario(@PathVariable Integer id, @RequestBody Usuario usuario) {
        usuario.setId(id);
        return repositorio.save(usuario);
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public String eliminarUsuario(@PathVariable Integer id) {
        repositorio.deleteById(id);
        return "Usuario eliminado correctamente";
    }
}