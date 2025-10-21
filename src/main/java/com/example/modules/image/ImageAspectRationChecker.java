package com.example.modules.image;

import com.example.service.FileProcessor;
import org.springframework.stereotype.Component;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.AbstractMap.SimpleEntry;

@Component
public class ImageAspectRationChecker implements FileProcessor {

    private final List<String> supportedExtensions = Arrays.asList("jpg", "jpeg", "png", "gif", "bmp");

    private final List<SimpleEntry<String, Double>> STANDARD_RATIOS = Arrays.asList(
            new SimpleEntry<>("16:9 (Широкоэкранный)", 16.0 / 9.0),
            new SimpleEntry<>("4:3 (Традиционный)", 4.0 / 3.0),
            new SimpleEntry<>("3:2 (Фотокамеры)", 3.0 / 2.0),
            new SimpleEntry<>("1:1 (Квадрат)", 1.0 / 1.0),
            new SimpleEntry<>("5:4 (Печать)", 5.0 / 4.0),
            new SimpleEntry<>("21:9 (Ультраширокий)", 21.0 / 9.0)
    );

    @Override
    public boolean supports(File file) {
        String extension = getFileExtension(file);
        return file.isFile() && supportedExtensions.contains(extension);
    }

    @Override
    public String getDescription() {
        return "Определение наиболее близкого стандартного соотношения сторон (например, 16:9, 4:3).";
    }

    @Override
    public void process(File file) {
        try {
            BufferedImage image = ImageIO.read(file);
            if (image == null) {
                System.err.println("Не удалось прочитать изображение.");
                return;
            }

            int width = image.getWidth();
            int height = image.getHeight();

            double actualRatio = (double) width / height;

            String bestMatchRatio = "Неизвестно";
            double minDifference = Double.MAX_VALUE;

            boolean isPortrait = height > width;
            double comparisonRatio = isPortrait ? (double) height / width : actualRatio;

            for (SimpleEntry<String, Double> standard : STANDARD_RATIOS) {
                double difference = Math.abs(comparisonRatio - standard.getValue());

                if (difference < minDifference) {
                    minDifference = difference;

                    if (isPortrait) {
                        bestMatchRatio = standard.getKey().replace("16:9", "9:16")
                                .replace("4:3", "3:4")
                                .replace("3:2", "2:3")
                                .replace("5:4", "4:5")
                                .replace("21:9", "9:21") + " (Вертикальный)";
                    } else {
                        bestMatchRatio = standard.getKey();
                    }
                }
            }

            if (minDifference < 0.05) {
                System.out.printf("Наиболее близкое стандартное соотношение: %s%n", bestMatchRatio);
            } else {
                int gcd = findGCD(width, height);
                System.out.printf("Наиболее близкое стандартное соотношение не найдено. Упрощенное: %d:%d%n", width / gcd, height / gcd);
            }

        } catch (Exception e) {
            System.err.println("Ошибка при определении соотношения сторон: " + e.getMessage());
        }
    }

    private int findGCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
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