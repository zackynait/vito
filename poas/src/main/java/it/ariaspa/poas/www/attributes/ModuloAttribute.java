package it.ariaspa.poas.www.attributes;

import java.io.Serializable;

import org.springframework.web.multipart.MultipartFile;

public class ModuloAttribute implements Serializable {
	private static final long serialVersionUID = -7561408028123648761L;

	private String key;
	private MultipartFile file;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public MultipartFile getFile() {
		return file;
	}
	
	public void setFile(MultipartFile file) {
		this.file = file;
	}
}