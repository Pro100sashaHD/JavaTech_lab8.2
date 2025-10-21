package com.example.modules.text;

import com.example.service.FileProcessor;
import org.springframework.stereotype.Component;
import java.io.File;
import java.nio.file.Files;

@Component
public class LineCountProcessor implements FileProcessor {
    @Override
    public boolean supports(File file) {
        return file.isFile() && file.getName().toLowerCase().endsWith(".txt");
    }

    @Override
    public String getDescription() {
        return "Подсчет количества строк в текстовом файле.";
    }

    @Override
    public void process(File file) {
        try {
            long lineCount = Files.lines(file.toPath()).count();
            System.out.println("Количество строк в файле: " + lineCount);
        } catch (Exception e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }
}