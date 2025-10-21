package com.example.modules.directory;

import com.example.service.FileProcessor;
import org.springframework.stereotype.Component;
import java.io.File;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class DirectorySizeProcessor implements FileProcessor {
    @Override
    public boolean supports(File file) {
        return file.isDirectory();
    }

    @Override
    public String getDescription() {
        return "Подсчет общего размера всех файлов в каталоге (включая подкаталоги).";
    }

    @Override
    public void process(File file) {
        try {
            long size = getDirectorySize(file.toPath());
            System.out.printf("Общий размер каталога: %,d байт (%.2f MB)%n", size, size / (1024.0 * 1024.0));
        } catch (IOException e) {
            System.err.println("Ошибка при подсчете размера каталога: " + e.getMessage());
        }
    }

    private long getDirectorySize(Path path) throws IOException {
        final AtomicLong size = new AtomicLong(0);
        Files.walkFileTree(path, new SimpleFileVisitor<>() {
            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
                size.addAndGet(attrs.size());
                return FileVisitResult.CONTINUE;
            }
        });
        return size.get();
    }
}