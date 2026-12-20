package Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ClaseOscar.User;

@Repository
public interface UserJpaRepository extends JpaRepository<User, Long>{
	
	List<User> findByName(String name);
}
