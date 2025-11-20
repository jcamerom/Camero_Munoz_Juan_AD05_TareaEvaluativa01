package eus.birt.dam.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import eus.birt.dam.domain.Album;

public interface AlbumRepository extends JpaRepository<Album, Integer>{
	
	List<Album> findByCollection_CompanyIgnoreCase(String company);

}
