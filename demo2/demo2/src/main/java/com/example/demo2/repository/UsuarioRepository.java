package com.example.demo2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo2.entity.Usuario;

@Repository("usuarioRepository")	
public interface UsuarioRepository extends JpaRepository<Usuario, Long>{ //Tipo de la primary key
	
}
