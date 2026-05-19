package com.winter.jisu.files;

import java.io.File;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class FileManager {
	
	public String fileSave (MultipartFile mf, String path) throws Expetion {
		
		File file = new File(path);
		
		if(!file.exists()) {
			file.mkdirs();
		}
	}

}
