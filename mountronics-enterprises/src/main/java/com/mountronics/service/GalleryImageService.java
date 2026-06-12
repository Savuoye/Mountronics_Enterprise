package com.mountronics.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mountronics.entity.GalleryImage;
import com.mountronics.repository.GalleryImageRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GalleryImageService {

	private final GalleryImageRepository repository = null;
	
	public GalleryImage saveImage(GalleryImage image) {
		return repository.save(image);
	}
	
	public List<GalleryImage> getAllImages(){
		return repository.findAll();
	}
	
	public void deleteImage(Long id) {
		repository.deleteById(id);
	}
}
