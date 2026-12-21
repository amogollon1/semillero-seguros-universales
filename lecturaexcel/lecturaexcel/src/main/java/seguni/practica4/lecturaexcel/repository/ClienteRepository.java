package seguni.practica4.lecturaexcel.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import seguni.practica4.lecturaexcel.entity.Cliente;

@Repository("clienteRepository")
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
	
	public List<Cliente> findByNit(String nit);
	
	public List<Cliente> findByDpi(String dpi);
}