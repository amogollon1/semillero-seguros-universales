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

import com.example.demo2.entity.Trabajador;
import com.example.demo2.repository.TrabajadorRepository;

@RestController
@RequestMapping("/trabajador")
public class TrabajadorService {
	
	TrabajadorRepository tr;
	
	public TrabajadorService(TrabajadorRepository tr) {
		this.tr = tr;
	}
	
	@GetMapping(path = "/buscar")
	public List<Trabajador> buscar() {
		return tr.findAll();
	}
	
	@PostMapping(path = "/guardar")
	public Trabajador guardar(@RequestBody Trabajador trabajador) {
		return tr.save(trabajador);
	}
	
	@PutMapping(path = "/actualizar/{id}")
	public ResponseEntity<Trabajador> actualizar(@PathVariable("id") Long id, @RequestBody Trabajador trabajadorDetalles) {
		Optional<Trabajador> trabajadorOptional = tr.findById(id);
		
		if(trabajadorOptional.isPresent()) {
			Trabajador trabajadorExistente = trabajadorOptional.get();
			
			if(trabajadorDetalles.getNombre() != null) {
				trabajadorExistente.setNombre(trabajadorDetalles.getNombre());
			}
			if(trabajadorDetalles.getEspecialidad() != null) {
				trabajadorExistente.setEspecialidad(trabajadorDetalles.getEspecialidad());
			}
			if(trabajadorDetalles.getServicio() != null) {
				trabajadorExistente.setServicio(trabajadorDetalles.getServicio());
			}
			
			Trabajador trabajadorActualizado = tr.save(trabajadorExistente);
			return ResponseEntity.ok(trabajadorActualizado);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping(path = "/eliminar/{id}")
	public void eliminar(@PathVariable("id") long id) {
		Optional<Trabajador> trabajador = tr.findById(id);
		if(trabajador.isPresent()) {
			tr.delete(trabajador.get());
		}
	}

}