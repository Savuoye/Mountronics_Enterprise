package com.mountronics.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="gallery_images")
public class GalleryImage {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String imageTitle;
	private String imageUrl;
	
	@Column(length=1000)
	private String description;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getImageTitle() {
		return imageTitle;
	}

	public void setImageTitle(String imageTitle) {
		this.imageTitle = imageTitle;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public GalleryImage(Long id, String imageTitle, String imageUrl, String description) {
		super();
		this.id = id;
		this.imageTitle = imageTitle;
		this.imageUrl = imageUrl;
		this.description = description;
	}

	@Override
	public String toString() {
		return "GalleryImage [id=" + id + ", imageTitle=" + imageTitle + ", imageUrl=" + imageUrl + ", description="
				+ description + "]";
	}
	
}
