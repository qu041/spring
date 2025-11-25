package com.test.project.model;

import lombok.Data;

@Data
public class BoardDTO {
	
	private String seq;
	private String subject;
	private String content;
	private String regdate;
	private String id;

	private UserDTO udto;
	
}
