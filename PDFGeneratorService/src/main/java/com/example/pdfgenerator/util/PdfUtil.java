package com.example.pdfgenerator.util;

import com.example.pdfgenerator.exception.PdfGeneratorException;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;

import java.io.ByteArrayOutputStream;

public class PdfUtil {

    public static byte[] generatePdf(String html) {
        try {
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

            PdfRendererBuilder builder = new PdfRendererBuilder();
            builder.useFastMode();
            builder.withHtmlContent(html, null);
            builder.toStream(outputStream);
            builder.run();

            return outputStream.toByteArray();

        } catch (Exception e) {
            throw new PdfGeneratorException("PDF generation failed", e);
        }
    }
}