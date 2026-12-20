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

import com.example.demo2.entity.Carro;
import com.example.demo2.entity.Usuario;
import com.example.demo2.repository.CarroRepository;
import com.example.demo2.repository.UsuarioRepository;

@RestController
@RequestMapping("/carro")
public class CarroService {
	CarroRepository cr;
	UsuarioRepository ur;
	
	public CarroService(CarroRepository cr, UsuarioRepository ur) {
		this.cr = cr;
		this.ur = ur;
	}
	
	@GetMapping(path = "/buscar")
	public List<Carro> buscar() {
		return cr.findAll();
	}
	@GetMapping(path = "/buscar/{placa}")
	public Optional<Carro> buscarPlaca(@PathVariable("placa") String placa) {
		 Optional<Carro> carro = cr.findById(placa);
		 if(carro.isPresent()) {
			 return carro;
		 }
		 return null;
	}
	
	@GetMapping(path = "/usuario/buscar")
	public List<Usuario> buscarUsuario() {
		return ur.findAll();
	}
	
	@PostMapping(path = "/guardar")
	public Carro guardar(@RequestBody Carro carro) {
		return cr.save(carro);
	}
	
	
	@PutMapping(path = "/actualizar/{placa}")
	public ResponseEntity<Carro> actualizar(@PathVariable("placa") String placa, @RequestBody Carro carroDetalles) {
	    Optional<Carro> carroOptional = cr.findById(placa);
	    
	    if(carroOptional.isPresent()) {
	        Carro carroExistente = carroOptional.get();
	        
	        if(carroDetalles.getMarca() != null) {
	            carroExistente.setMarca(carroDetalles.getMarca());
	        }
	        if(carroDetalles.getUsuario() != null) {
	            carroExistente.setUsuario(carroDetalles.getUsuario());
	        }
	        
	        Carro carroActualizado = cr.save(carroExistente);
	        return ResponseEntity.ok(carroActualizado);
	    } else {
	        return ResponseEntity.notFound().build();
	    }
	}
	
	@DeleteMapping(path = "/eliminar/{placa}")
	public void eliminar(@PathVariable("placa") String placa) {
		Optional<Carro> carro = cr.findById(placa);
		if(carro.isPresent()) {
			cr.delete(carro.get());
		}
	}
}
