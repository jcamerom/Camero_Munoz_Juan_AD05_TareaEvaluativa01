package eus.birt.dam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import eus.birt.dam.domain.Album;
import eus.birt.dam.repositories.AlbumRepository;

@Controller
public class AlbumController {
	
	@Autowired
	private AlbumRepository albumRepository;
	
	@GetMapping("/albums")
	public String getAlbums(Model model) {
		
		model.addAttribute("albums", albumRepository.findAll());
		
		return "albums/listAlbums";
	}
	
	@GetMapping("albums/new")
	public String initCreationForm(Model model) {
		
		Album album = new Album();
		model.addAttribute("album", album);
		
		return "albums/albumsForm";
	}
	
	@PostMapping("albums/new/submit")
	public String submitCreatingForm(@ModelAttribute Album album) {
		
		albumRepository.save(album);
		
		return "redirect:/albums";
	}
	
	@GetMapping("albums/edit/{id}")
	public String initEditForm(@PathVariable("id") int id, Model model) {
		
		model.addAttribute("album", albumRepository.findById(id));
		
		return "albums/albumsForm";
	}
	
	@GetMapping("albums/delete/{id}")
	public String initDelete(@PathVariable ("id") int id) {
		
		albumRepository.deleteById(id);
		
		return "redirect:/albums";
	}

}
