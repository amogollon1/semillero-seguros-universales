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

import com.example.demo2.entity.Factura;
import com.example.demo2.repository.FacturaRepository;

@RestController
@RequestMapping("/factura")
public class FacturaService {
	FacturaRepository fr;
	
	public FacturaService(FacturaRepository fr) {
		this.fr = fr;
	}
	
	@GetMapping(path = "/buscar")
	public List<Factura> buscar() {
		return fr.findAll();
	}
	
	@PostMapping(path = "/guardar")
	public Factura guardar(@RequestBody Factura factura) {
		return fr.save(factura);
	}
	
	@PutMapping(path = "/actualizar/{id}")
	public ResponseEntity<Factura> actualizar(@PathVariable("id") Long id, @RequestBody Factura facturaDetalles) {
	    Optional<Factura> facturaOptional = fr.findById(id);
	    
	    if(facturaOptional.isPresent()) {
	        Factura facturaExistente = facturaOptional.get();
	        
	        if(facturaDetalles.getMonto() != null) {
	            facturaExistente.setMonto(facturaDetalles.getMonto());
	        }
	        if(facturaDetalles.getFechaPago() != null) {
	            facturaExistente.setFechaPago(facturaDetalles.getFechaPago());
	        }
	        if(facturaDetalles.getServicio() != null) {
	            facturaExistente.setServicio(facturaDetalles.getServicio());
	        }
	        
	        Factura facturaActualizada = fr.save(facturaExistente);
	        return ResponseEntity.ok(facturaActualizada);
	    } else {
	        return ResponseEntity.notFound().build();
	    }
	}
	
	@DeleteMapping(path = "/eliminar/{id}")
	public void eliminar(@PathVariable("id") long id) {
		Optional<Factura> factura = fr.findById(id);
		if(factura.isPresent()) {
			fr.delete(factura.get());
		}
	}
}
