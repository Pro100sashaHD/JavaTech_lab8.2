package com.example.modules.directory;

import com.example.service.FileProcessor;
import org.springframework.stereotype.Component;
import java.io.File;
import java.util.Objects;

@Component
public class DirectoryListProcessor implements FileProcessor {
    @Override
    public boolean supports(File file) {
        return file.isDirectory();
    }

    @Override
    public String getDescription() {
        return "Вывод списка файлов и подкаталогов в каталоге.";
    }

    @Override
    public void process(File file) {
        System.out.println("Содержимое каталога '" + file.getName() + "':");
        File[] files = file.listFiles();
        if (files != null) {
            for (File entry : files) {
                System.out.println(entry.getName() + (entry.isDirectory() ? "/" : ""));
            }
        }
    }
}