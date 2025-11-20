package eus.birt.dam.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import eus.birt.dam.domain.Collection;

public interface CollectionRepository extends JpaRepository<Collection, Integer> {
	
	Optional<Collection> findByCompanyIgnoreCase(String company);

}
