package com.example.pdfgenerator.exception;

public class PdfGeneratorException extends RuntimeException {

    public PdfGeneratorException(String message) {
        super(message);
    }

    public PdfGeneratorException(String message, Throwable cause) {
        super(message, cause);
    }
}