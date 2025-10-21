package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

@Service
public class FileProcessingService {

    private final List<FileProcessor> processors;

    @Autowired
    public FileProcessingService(List<FileProcessor> processors) {
        this.processors = processors;
    }

    public void processFile(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            System.err.println("Ошибка: Файл или каталог не найден: " + filePath);
            return;
        }

        List<FileProcessor> supportedProcessors = processors.stream()
                .filter(p -> p.supports(file))
                .collect(Collectors.toList());

        if (supportedProcessors.isEmpty()) {
            System.out.println("Не найдено подходящих модулей для обработки файла: " + file.getName());
            return;
        }

        System.out.println("Найдены следующие функции для обработки файла '" + file.getName() + "':");
        for (int i = 0; i < supportedProcessors.size(); i++) {
            System.out.println((i + 1) + ". " + supportedProcessors.get(i).getDescription());
        }

        System.out.print("Выберите номер функции: ");
        Scanner scanner = new Scanner(System.in);
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            if (choice > 0 && choice <= supportedProcessors.size()) {
                supportedProcessors.get(choice - 1).process(file);
            } else {
                System.err.println("Неверный выбор.");
            }
        } catch (NumberFormatException e) {
            System.err.println("Ошибка: введите число.");
        }
    }
}