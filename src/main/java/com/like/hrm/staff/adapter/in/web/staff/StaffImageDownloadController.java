package com.like.hrm.staff.adapter.in.web.staff;

import jakarta.servlet.http.HttpServletResponse;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

import org.jmolecules.architecture.hexagonal.PrimaryAdapter;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;

import com.like.hrm.staff.adapter.out.db.staff.querydsl.StaffQueryQuerydsl;
import com.like.system.file.adapter.out.file.FileConverterUtil;

@PrimaryAdapter
@Controller
public class StaffImageDownloadController {
		
	StaffQueryQuerydsl query;
				
	public StaffImageDownloadController(StaffQueryQuerydsl query) {		
		this.query = query;
	}
	
	@GetMapping("/api/hrm/staff/downloadimage")
	public void downloadStaffImage(String staffId,HttpServletResponse response) throws Exception {
		StaffSelectDTO dto = query.select(Long.parseLong(staffId));
		
		File file = new File(dto.getImagePath());
		
		this.setResponse(response, file.length(), dto.getStaffNo(), "application/octet-stream");
		
		try (OutputStream os = response.getOutputStream()) {			
			FileConverterUtil.fileToStream(file, os);			
		} catch (IOException e1) {		
			e1.printStackTrace();
		}			
	}
	
	public HttpServletResponse setResponse(HttpServletResponse response, long fileSize, String fileName, String mimeType) {
		// get MIME type of the file		
		if (StringUtils.hasText(mimeType)) {
			// set to binary type if MIME mapping not found
			mimeType = "application/octet-stream";	         
		}
		
		// set content attributes for the response
		response.setContentType(mimeType);
		response.setContentLengthLong(fileSize);
		response.setCharacterEncoding("UTF-8");
		
		// set headers for the response
		String headerFileName = "";
		try {
			headerFileName = new String(fileName.getBytes("EUC-KR"), "8859_1");			
		} catch (UnsupportedEncodingException e) {			
			e.printStackTrace();
		}				
		
		String headerKey = "Content-Disposition";
		String headerValue = String.format("attachment;filename=\"%s\"", headerFileName);
		
		response.setHeader(headerKey, headerValue);
		response.setHeader("Cache-Control", "must-revalidate, post-check=0, pre-check=0");	
		
		return response;
	}
}
