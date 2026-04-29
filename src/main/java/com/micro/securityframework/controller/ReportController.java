package com.micro.securityframework.controller;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.micro.securityframework.service.ResultService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReportController {

    @Autowired
    private ResultService resultService;

    @GetMapping("/reports")
    public String reports(Model model) {
        model.addAttribute("results", resultService.getAllResults());
        return "reports";
    }


    @GetMapping("/reports/pdf")
    public void pdf(HttpServletResponse response) throws Exception {

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition",
                "attachment; filename=report.pdf");

        Document document = new Document();
        PdfWriter.getInstance(document,
                response.getOutputStream());

        document.open();

        document.add(new Paragraph(
                "Cloud Security Testing Report"));

        document.add(new Paragraph("Generated Successfully"));

        document.close();
    }
}