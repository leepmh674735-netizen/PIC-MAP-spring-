package com.winter.jisu.files;

import java.io.File;
import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class FileManager {
	
	public String fileSave (MultipartFile mf, String path) throws Exception{
		
File file = new File(path);
		
		if(!file.exists()) {
			file.mkdirs();
		}
		
		String fileName = UUID.randomUUID().toString();
		
		String oriName = mf.getOriginalFilename();
		fileName = fileName + "_^@@^_" + oriName; 
		
		//3. HDD에 파일 저장
		File f = new File(file, fileName);
		mf.transferTo(f);
		
		return fileName;
		
}
}

