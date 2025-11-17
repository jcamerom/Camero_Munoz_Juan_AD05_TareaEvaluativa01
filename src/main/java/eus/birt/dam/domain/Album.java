package eus.birt.dam.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Album extends BaseEntity{

	@Column
	private String band;
	
	@Column
	private String title;
	
	@Column
	private String format;

	public Album(String band, String title, String format) {
		super();
		this.band = band;
		this.title = title;
		this.format = format;
	}

	@ManyToOne
	@JoinColumn (name="collection_id")
	private Collection collection;

	@Override
	public String toString() {
		return "Album [" + super.toString() + ", band=" + band + ", title=" + title + ", format=" + format + "]";
	}

}
