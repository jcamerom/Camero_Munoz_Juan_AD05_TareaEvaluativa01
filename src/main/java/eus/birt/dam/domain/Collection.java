package eus.birt.dam.domain;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Collection extends BaseEntity {
	
	@Column
	private String company;
	
	@OneToMany(mappedBy = "collection", cascade = CascadeType.REMOVE, orphanRemoval = false)
	List<Album> albums = new ArrayList<>();

	public Collection(String company) {
		super();
		this.company = company;
	}

	@Override
	public String toString() {
		return "Collection [" + super.toString() + ", company=" + company + ", albums=" + albums + "]";
	}
	
}
