package com.example.resumeBuilder.service;

import com.example.resumeBuilder.model.ResumeData;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class ResumeService {
    
    public byte[] generatePDF(ResumeData resumeData) throws Exception {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document document = new Document(PageSize.A4);
        PdfWriter.getInstance(document, out);
        document.open();
        
        // Title - Name
        Font titleFont = new Font(Font.FontFamily.HELVETICA, 24, Font.BOLD);
        Paragraph name = new Paragraph(resumeData.getPersonal().getFullName(), titleFont);
        name.setAlignment(Element.ALIGN_CENTER);
        document.add(name);
        
        // Job Title
        Font jobFont = new Font(Font.FontFamily.HELVETICA, 14, Font.NORMAL, BaseColor.BLUE);
        Paragraph jobTitle = new Paragraph(resumeData.getPersonal().getJobTitle(), jobFont);
        jobTitle.setAlignment(Element.ALIGN_CENTER);
        document.add(jobTitle);
        
        document.add(new Paragraph(" "));
        
        // Contact Info
        Font contactFont = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL);
        Paragraph contact = new Paragraph(
            resumeData.getPersonal().getEmail() + " | " + 
            resumeData.getPersonal().getPhone() + " | " + 
            resumeData.getPersonal().getLocation(),
            contactFont
        );
        contact.setAlignment(Element.ALIGN_CENTER);
        document.add(contact);
        document.add(new Paragraph(" "));
        
        // Summary
        Font sectionFont = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);
        Paragraph summaryTitle = new Paragraph("PROFESSIONAL SUMMARY", sectionFont);
        document.add(summaryTitle);
        document.add(new Paragraph(resumeData.getSummary(), contactFont));
        document.add(new Paragraph(" "));
        
        // Work Experience
        Paragraph expTitle = new Paragraph("WORK EXPERIENCE", sectionFont);
        document.add(expTitle);
        
        for (var exp : resumeData.getExperiences()) {
            Paragraph expHeader = new Paragraph(exp.getTitle() + " - " + exp.getOrganization(), 
                new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD));
            document.add(expHeader);
            document.add(new Paragraph(exp.getDescription(), contactFont));
            document.add(new Paragraph(" "));
        }
        
        // Education
        Paragraph eduTitle = new Paragraph("EDUCATION", sectionFont);
        document.add(eduTitle);
        
        for (var edu : resumeData.getEducations()) {
            Paragraph eduHeader = new Paragraph(edu.getDegree(), 
                new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD));
            document.add(eduHeader);
            document.add(new Paragraph(edu.getInstitution() + (edu.getYear() != null ? " - " + edu.getYear() : ""), contactFont));
            document.add(new Paragraph(" "));
        }
        
        // Skills
        Paragraph skillsTitle = new Paragraph("SKILLS", sectionFont);
        document.add(skillsTitle);
        
        StringBuilder skillsBuilder = new StringBuilder();
        List<String> skills = resumeData.getSkills();
        for (int i = 0; i < skills.size(); i++) {
            skillsBuilder.append("• ").append(skills.get(i));
            if (i < skills.size() - 1) skillsBuilder.append("   ");
        }
        document.add(new Paragraph(skillsBuilder.toString(), contactFont));
        
        document.close();
        return out.toByteArray();
    }
}
