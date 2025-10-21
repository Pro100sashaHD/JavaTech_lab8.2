package com.example;

import com.example.service.FileProcessingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FileProcessorApplication implements CommandLineRunner {

    @Autowired
    private FileProcessingService fileProcessingService;

    public static void main(String[] args) {
        SpringApplication.run(FileProcessorApplication.class, args);
    }

    @Override
    public void run(String... args) {
        if (args.length == 0) {
            System.err.println("Ошибка: Укажите имя файла в качестве аргумента командной строки.");
            return;
        }
        fileProcessingService.processFile(args[0]);
    }
}