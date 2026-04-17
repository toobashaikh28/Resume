package com.example.resumeBuilder.controller;

import com.example.resumeBuilder.model.ApiResponse;
import com.example.resumeBuilder.model.ResumeData;
import com.example.resumeBuilder.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@CrossOrigin(origins = "*")
public class ResumeController {
    
    @Autowired
    private ResumeService resumeService;
    
    @GetMapping("/")
    public String index() {
        return "forward:/index.html";
    }
    
    @PostMapping("/api/resume/generate-pdf")
    public ResponseEntity<byte[]> generatePDF(@RequestBody ResumeData resumeData) {
        try {
            byte[] pdfBytes = resumeService.generatePDF(resumeData);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", "resume.pdf");
            headers.setContentLength(pdfBytes.length);
            
            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @PostMapping("/api/resume/save")
    public ResponseEntity<ApiResponse> saveResume(@RequestBody ResumeData resumeData) {
        // In a real app, save to database
        // For demo, just return success
        return ResponseEntity.ok(new ApiResponse(true, "Resume saved successfully", resumeData));
    }
    
    @GetMapping("/api/resume/template")
    public ResponseEntity<ResumeData> getTemplate() {
        ResumeData template = new ResumeData();
        template.getPersonal().setFullName("John Doe");
        template.getPersonal().setJobTitle("Software Engineer");
        template.getPersonal().setEmail("john.doe@example.com");
        template.getPersonal().setPhone("+1 234 567 890");
        template.getPersonal().setLocation("New York, NY");
        template.setSummary("Experienced software engineer with 5+ years of full-stack development...");
        return ResponseEntity.ok(template);
    }
}