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

import com.example.demo2.entity.Servicio;
import com.example.demo2.repository.ServicioRepository;

@RestController
@RequestMapping("/servicio")
public class ServicioService {
	ServicioRepository sr;
	
	public ServicioService(ServicioRepository sr) {
		this.sr =sr;
	}
	
	@GetMapping(path = "/buscar")
	public List<Servicio> buscar() {
		return sr.findAll();
	}
	
	@PostMapping(path = "/guardar")
	public Servicio guardar(@RequestBody Servicio servicio) {
		return sr.save(servicio);
	}
	
	@PutMapping(path = "/actualizar/{id}")
	public ResponseEntity<Servicio> actualizar(@PathVariable("id") Long id, @RequestBody Servicio servicioDetalles) {
	    Optional<Servicio> servicioOptional = sr.findById(id);
	    
	    if(servicioOptional.isPresent()) {
	        Servicio servicioExistente = servicioOptional.get();
	        
	        if(servicioDetalles.getDescripcion() != null) {
	            servicioExistente.setDescripcion(servicioDetalles.getDescripcion());
	        }
	        if(servicioDetalles.getFechaEntrada() != null) {
	            servicioExistente.setFechaEntrada(servicioDetalles.getFechaEntrada());
	        }
	        if(servicioDetalles.getFechaSalida() != null) {
	            servicioExistente.setFechaSalida(servicioDetalles.getFechaSalida());
	        }
	        if(servicioDetalles.getFactura() != null) {
	            servicioExistente.setFactura(servicioDetalles.getFactura());
	        }
	        if(servicioDetalles.getTrabajadores() != null) {
	            servicioExistente.setTrabajadores(servicioDetalles.getTrabajadores());
	        }
	        
	        Servicio servicioActualizado = sr.save(servicioExistente);
	        return ResponseEntity.ok(servicioActualizado);
	    } else {
	        return ResponseEntity.notFound().build();
	    }
	}
	
	
	@DeleteMapping(path = "/eliminar/{numeroServicio}")
	public void eliminar(@PathVariable("numeroServicio") long numeroServicio) {
		Optional<Servicio> servicio = sr.findById(numeroServicio);
		if(servicio.isPresent()) {
			sr.delete(servicio.get());
		}
	}
}
