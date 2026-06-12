package com.mountronics.service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FileUploadService {

	private static final String UPLOAD_DIR="src/main/resources/static/uploads/";
	
	public String uploadFile(MultipartFile file) throws Exception{
		String fileName = UUID.randomUUID()
                         + "_" + file.getOriginalFilename();
		Path path = Paths.get(UPLOAD_DIR, fileName);
		Files.createDirectories(path.getParent());
		Files.write(path,file.getBytes());
		return "/uploads/" + fileName;
	}
}
