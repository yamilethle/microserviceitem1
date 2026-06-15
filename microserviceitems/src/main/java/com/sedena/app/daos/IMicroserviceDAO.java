package com.sedena.app.daos;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.sedena.app.entities.product;

public interface IMicroserviceDAO extends CrudRepository<product, Long> {
	
	@Query("SELECT u FROM product u WHERE u.name=:name")
	Optional<product> searchByName(@Param("name") String name); 
	
	@Query("SELECT u FROM product u WHERE u.id=:id")
	Optional<product> searchById(@Param("id") long id);

}
