package com.example.demo2.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo2.entity.Usuario;
import com.example.demo2.repository.UsuarioRepository;

@RestController
@RequestMapping("/usuario")
public class UsuarioService {
	UsuarioRepository ur;
	
	public UsuarioService(UsuarioRepository ur) {
		this.ur = ur;
	}
	
	@GetMapping(path = "/buscar")
	public List<Usuario> buscar() {
		return ur.findAll();
	}
	
	@PostMapping(path = "/guardar")
	public Usuario guardar(@RequestBody Usuario usuario) {
		return ur.save(usuario);
	}
	
	
	@PutMapping(path = "/actualizar/{id}")
	public ResponseEntity<Usuario> actualizar(@PathVariable("id") Long id, @RequestBody Usuario usuarioDetalles) {
	    Optional<Usuario> usuarioOptional = ur.findById(id);
	    
	    if(usuarioOptional.isPresent()) {
	        Usuario usuarioExistente = usuarioOptional.get();
	        
	        if(usuarioDetalles.getNombre() != null) {
	            usuarioExistente.setNombre(usuarioDetalles.getNombre());
	        }
	        if(usuarioDetalles.getCorreo() != null) {
	            usuarioExistente.setCorreo(usuarioDetalles.getCorreo());
	        }
	        if(usuarioDetalles.getUserPassword() != null) {
	            usuarioExistente.setUserPassword(usuarioDetalles.getUserPassword());
	        }
	        if(usuarioDetalles.getCarros() != null) {
	            usuarioExistente.setCarros(usuarioDetalles.getCarros());
	        }
	        
	        Usuario usuarioActualizado = ur.save(usuarioExistente);
	        return ResponseEntity.ok(usuarioActualizado);
	    } else {
	        return ResponseEntity.notFound().build();
	    }
	}
	
	@DeleteMapping(path = "/eliminar/{id}")
	public void eliminar(@PathVariable("id") long id) {
		Optional<Usuario> usuario = ur.findById(id);
		if(usuario.isPresent()) {
			ur.delete(usuario.get());
		}
	}
}
