package com.example.websaga.utils;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;

import java.io.FileOutputStream;
import java.util.List;

public class PdfGeneratorUtil {

    public static String generateQP(
            String fileName,
            String header,
            List<String> questions) {

        String path = "generated-qps/" + fileName;

        try {
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream(path));
            document.open();

            Font titleFont = new Font(Font.HELVETICA, 16, Font.BOLD);
            document.add(new Paragraph(header, titleFont));
            document.add(new Paragraph("\n"));

            int qNo = 1;
            for (String q : questions) {
                document.add(new Paragraph(qNo++ + ". " + q));
                document.add(new Paragraph("\n"));
            }

            document.close();
        } catch (Exception e) {
            throw new RuntimeException("PDF generation failed");
        }

        return path;
    }
}
