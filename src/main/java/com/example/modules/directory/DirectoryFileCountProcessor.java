package com.example.modules.directory;

import com.example.service.FileProcessor;
import org.springframework.stereotype.Component;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

@Component
public class DirectoryFileCountProcessor implements FileProcessor {
    @Override
    public boolean supports(File file) {
        return file.isDirectory();
    }

    @Override
    public String getDescription() {
        return "Подсчет общего количества файлов в каталоге (включая подкаталоги).";
    }

    @Override
    public void process(File file) {
        try (Stream<Path> files = Files.walk(file.toPath())) {
            long count = files.filter(Files::isRegularFile).count();
            System.out.println("Общее количество файлов в каталоге: " + count);
        } catch (IOException e) {
            System.err.println("Ошибка при подсчете файлов в каталоге: " + e.getMessage());
        }
    }
}