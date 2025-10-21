package com.example.modules.image;

import com.drew.imaging.ImageMetadataReader;
import com.drew.metadata.Directory;
import com.drew.metadata.Metadata;
import com.drew.metadata.Tag;
import com.example.service.FileProcessor;
import org.springframework.stereotype.Component;
import java.io.File;
import java.util.Arrays;
import java.util.List;

@Component
public class ExifInfoProcessor implements FileProcessor {
    private final List<String> supportedExtensions = Arrays.asList("jpg", "jpeg");

    @Override
    public boolean supports(File file) {
        String extension = getFileExtension(file);
        return file.isFile() && supportedExtensions.contains(extension);
    }

    @Override
    public String getDescription() {
        return "Вывод EXIF информации из изображения.";
    }

    @Override
    public void process(File file) {
        try {
            Metadata metadata = ImageMetadataReader.readMetadata(file);
            System.out.println("EXIF информация для файла: " + file.getName());
            for (Directory directory : metadata.getDirectories()) {
                System.out.println("--- " + directory.getName() + " ---");
                for (Tag tag : directory.getTags()) {
                    System.out.println(tag);
                }
            }
        } catch (Exception e) {
            System.err.println("Ошибка при чтении EXIF данных: " + e.getMessage());
        }
    }

    private String getFileExtension(File file) {
        String name = file.getName();
        int lastIndexOf = name.lastIndexOf(".");
        if (lastIndexOf == -1) {
            return "";
        }
        return name.substring(lastIndexOf + 1).toLowerCase();
    }
}