package com.example.modules.text;

import com.example.service.FileProcessor;
import org.springframework.stereotype.Component;
import java.io.File;
import java.nio.file.Files;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class CharacterFrequencyProcessor implements FileProcessor {
    @Override
    public boolean supports(File file) {
        return file.isFile() && file.getName().toLowerCase().endsWith(".txt");
    }

    @Override
    public String getDescription() {
        return "Подсчет частоты вхождения каждого символа в текстовом файле.";
    }

    @Override
    public void process(File file) {
        try {
            String content = Files.readString(file.toPath());
            content.chars()
                    .mapToObj(c -> (char) c)
                    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                    .entrySet().stream()
                    .sorted(Map.Entry.comparingByKey())
                    .forEach(entry -> System.out.println("'" + entry.getKey() + "': " + entry.getValue()));
        } catch (Exception e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }
}