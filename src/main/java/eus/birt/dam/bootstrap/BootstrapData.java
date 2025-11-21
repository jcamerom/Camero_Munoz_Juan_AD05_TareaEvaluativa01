package eus.birt.dam.bootstrap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import eus.birt.dam.domain.Album;
import eus.birt.dam.domain.Collection;
import eus.birt.dam.repositories.AlbumRepository;
import eus.birt.dam.repositories.CollectionRepository;
import jakarta.transaction.Transactional;

@Component
public class BootstrapData implements CommandLineRunner {
	
	@Autowired
	private AlbumRepository albumRepository;
	
	@Autowired
	private CollectionRepository collectionRepository;
	
	@Transactional
	@Override
	public void run (String... arg0) throws Exception {
		
		Album album1 = new Album("Wilco", "Yankee Hotel Foxtrot", "LP");
		Collection collection1 = new Collection("Nonesuch Records");
		
		album1.setCollection(collection1);
		collection1.getAlbums();
		
		albumRepository.save(album1);
		collectionRepository.save(collection1);
	}

}
