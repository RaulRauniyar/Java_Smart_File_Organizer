package com.example.smart_file_organizer.FileService;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class FileService {

    private final Path uploadDir = Paths.get("uploads");

    public void saveFile(MultipartFile file) throws IOException {
        String fileName = file.getOriginalFilename();
        String ext = fileName.substring(fileName.lastIndexOf('.') + 1).toLowerCase();

        Path targetDir = getTargetFolder(ext);
        Files.createDirectories(targetDir);
        Files.copy(file.getInputStream(), targetDir.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);
    }

    private Path getTargetFolder(String ext) {
        switch (ext) {
            case "doc":
            case "docx":
                return uploadDir.resolve("docs");
            case "xls":
            case "xlsx":
                return uploadDir.resolve("excel");
            case "pdf":
                return uploadDir.resolve("pdfs");
            case "png":
                return uploadDir.resolve("png");
            default:
                return uploadDir.resolve("others");
        }
    }
}
