package com.example.modules.image;

import com.example.service.FileProcessor;
import org.springframework.stereotype.Component;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Arrays;
import java.util.List;

@Component
public class ImageSizeProcessor implements FileProcessor {
    private final List<String> supportedExtensions = Arrays.asList("jpg", "jpeg", "png", "gif", "bmp");

    @Override
    public boolean supports(File file) {
        String extension = getFileExtension(file);
        return file.isFile() && supportedExtensions.contains(extension);
    }

    @Override
    public String getDescription() {
        return "Вывод размера изображения (ширина x высота).";
    }

    @Override
    public void process(File file) {
        try {
            BufferedImage image = ImageIO.read(file);
            if (image != null) {
                System.out.println("Размер изображения: " + image.getWidth() + "x" + image.getHeight() + " пикселей.");
            } else {
                System.err.println("Не удалось прочитать изображение.");
            }
        } catch (Exception e) {
            System.err.println("Ошибка при обработке изображения: " + e.getMessage());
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