package com.example.modules.text;

import com.example.service.FileProcessor;
import org.springframework.stereotype.Component;
import java.io.File;
import java.nio.file.Files;

@Component
public class ReverseTextProcessor implements FileProcessor {
    @Override
    public boolean supports(File file) {
        return file.isFile() && file.getName().toLowerCase().endsWith(".txt");
    }

    @Override
    public String getDescription() {
        return "Вывод содержимого текстового файла в обратном порядке.";
    }

    @Override
    public void process(File file) {
        try {
            String content = Files.readString(file.toPath());
            String reversedContent = new StringBuilder(content).reverse().toString();
            System.out.println("Содержимое файла в обратном порядке:");
            System.out.println(reversedContent);
        } catch (Exception e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }
}