package com.example.listmanagmentapp.service;

import com.example.listmanagmentapp.config.ConfigurationFileReader;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Comparator;

@Service
public class PDFHandler {

    public PDFHandler() {}

    public String returnPDF() throws IOException {
        Path path = Path.of(ConfigurationFileReader.getPDFsFolderPath());
        Path file = Files.list(path)
                .filter(e -> e.toString().endsWith(".pdf"))
                .max(Comparator.comparingLong(e -> e.toFile().lastModified()))
                .orElseThrow();
        return file.toString();
    }

    public void moveFaultyPDF() throws IOException {
        LocalDate now = LocalDate.now();
        Path path = Path.of(returnPDF());
        Files.move(path, Path.of(ConfigurationFileReader.getFaultyPDFsFolderPath() + now + ".pdf"));
    }

    public void removeUsedPDF() throws IOException {
        Path path = Path.of(returnPDF());
        Files.delete(path);
    }
}
