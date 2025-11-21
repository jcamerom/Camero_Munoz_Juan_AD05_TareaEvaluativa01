package eus.birt.dam.controller;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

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
	
	// Endpoint para seleccionar todos los discos guardados
	@GetMapping("/albums")
	public String getAlbums(Model model) {
		
		model.addAttribute("albums", albumRepository.findAll());
		
		return "albums/listAlbums";
	}
	
	// Endpoint para crear los objetos necesarios para el formulario de nuevo album
	@GetMapping("albums/new")
	public String initCreationForm(Model model) {
		
		Album album = new Album();
		// Para evitar nulos se añade una collection siempre
		album.setCollection(new Collection()); 
		model.addAttribute("album", album);

		return "albums/albumsForm";
	}
	
	// Endpoint para tomar los datos del formulario y almacenar los datos del nuevo album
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
	
	// Endpoint para editar los datos de un registro de album
	@GetMapping("albums/edit/{id}")
	public String initEditForm(@PathVariable("id") int id, Model model) {
		
		model.addAttribute("album", albumRepository.findById(id));
		model.addAttribute("collections", collectionRepository.findAll());
		
		return "albums/albumsForm";
	}
	
	// Endpoint para eliminar un registro de album
	@GetMapping("albums/delete/{id}")
	public String initDelete(@PathVariable ("id") int id) {
		
		albumRepository.deleteById(id);
		
		return "redirect:/albums";
	}
	
	// Endpoint para listar los albums de una compañía
	@GetMapping("/albums/companies")
	public String listAlbumsByCompany(@RequestParam(required = false) String company, Model model) {
	    // Obtener todas las compañías para el select
	    List<Collection> collections = collectionRepository.findAll();
	    model.addAttribute("companies", collections);
	    
	 // Guardamos el valor en el modelo para Thymeleaf
	    model.addAttribute("company", company);

	    if (company != null && !company.isEmpty()) {
	        // Filtrar álbumes solo si se seleccionó compañía
	        List<Album> albums = albumRepository.findByCollection_CompanyIgnoreCase(company);
	        model.addAttribute("albums", albums);
	        model.addAttribute("companyName", company);
	    }

	    return "albums/listAlbumsByCompany"; // misma vista
	}
	
	// Endpoint para borrar todos los albumes de una compañia
	@PostMapping("/albums/deleteCompany")
	public String deleteCompany(@RequestParam String company, RedirectAttributes redirectAttrs) {

	    // Buscar la colección por nombre (ignorando mayúsculas/minúsculas)
	    Optional<Collection> optCollection = collectionRepository.findByCompanyIgnoreCase(company);

	    if (Objects.isNull(optCollection)) {
	        redirectAttrs.addFlashAttribute("error", "La compañía '" + company + "' no existe.");
	        return "redirect:/albums/companies";
	    }

	    // Gracias a CascadeType.REMOVE, esto borrará también todos los álbumes asociados
	    collectionRepository.delete(optCollection.get());

	    redirectAttrs.addFlashAttribute("success", 
	        "Compañía '" + company + "' eliminada junto con todos sus discos.");

	    return "redirect:/albums/companies";
	}
}
