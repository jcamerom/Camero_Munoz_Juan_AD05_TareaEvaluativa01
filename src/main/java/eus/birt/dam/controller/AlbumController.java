package eus.birt.dam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import eus.birt.dam.domain.Album;
import eus.birt.dam.domain.Collection;
import eus.birt.dam.repositories.AlbumRepository;
import eus.birt.dam.repositories.CollectionRepository;

@Controller
public class AlbumController {
	
	@Autowired
	private AlbumRepository albumRepository;
	
	@Autowired
	private CollectionRepository collectionRepository;
	
	@GetMapping("/albums")
	public String getAlbums(Model model) {
		
		model.addAttribute("albums", albumRepository.findAll());
		
		return "albums/listAlbums";
	}
	
	@GetMapping("albums/new")
	public String initCreationForm(Model model) {
		
		Album album = new Album();
		album.setCollection(new Collection()); // Para evitar nulos
		model.addAttribute("album", album);

		return "albums/albumsForm";
	}
	
	@PostMapping("albums/new/submit")
	public String submitCreatingForm(@ModelAttribute Album album) {
		
	    // Obtener el nombre de la compañía escrita por el usuario
	    String companyName = album.getCollection().getCompany().trim();

	    // Verificar si ya existe una compañía con ese nombre
	    Collection company = collectionRepository
	            .findByCompanyIgnoreCase(companyName)
	            .orElseGet(() -> {
	                // Si no existe → crearla
	                Collection newCompany = new Collection();
	                newCompany.setCompany(companyName);
	                return collectionRepository.save(newCompany);
	            });

	    // Asignar al álbum la compañía real (existente o recién creada)
	    album.setCollection(company);

	    // Guardar el álbum
	    albumRepository.save(album);
		
		return "redirect:/albums";
	}
	
	@GetMapping("albums/edit/{id}")
	public String initEditForm(@PathVariable("id") int id, Model model) {
		
		model.addAttribute("album", albumRepository.findById(id));
		model.addAttribute("collections", collectionRepository.findAll());
		
		return "albums/albumsForm";
	}
	
	@GetMapping("albums/delete/{id}")
	public String initDelete(@PathVariable ("id") int id) {
		
		albumRepository.deleteById(id);
		
		return "redirect:/albums";
	}
	
	@GetMapping("/albums/companies")
	public String listAlbumsByCompany(@RequestParam(required = false) String company, Model model) {
	    // Obtener todas las compañías para el select
	    List<Collection> collections = collectionRepository.findAll();
	    model.addAttribute("companies", collections);

	    if (company != null && !company.isEmpty()) {
	        // Filtrar álbumes solo si se seleccionó compañía
	        List<Album> albums = albumRepository.findByCollection_CompanyIgnoreCase(company);
	        model.addAttribute("albums", albums);
	        model.addAttribute("companyName", company);
	    }

	    return "albums/listAlbumsByCompany"; // misma vista
	}

}
