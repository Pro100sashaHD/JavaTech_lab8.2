package com.example.modules.mp3;

import com.example.service.FileProcessor;
import com.mpatric.mp3agic.Mp3File;
import org.springframework.stereotype.Component;
import java.io.File;

@Component
public class Mp3DurationProcessor implements FileProcessor {
    @Override
    public boolean supports(File file) {
        return file.isFile() && file.getName().toLowerCase().endsWith(".mp3");
    }

    @Override
    public String getDescription() {
        return "Вывод длительности MP3-трека в секундах.";
    }

    @Override
    public void process(File file) {
        try {
            Mp3File mp3file = new Mp3File(file);
            System.out.println("Длительность: " + mp3file.getLengthInSeconds() + " секунд.");
        } catch (Exception e) {
            System.err.println("Ошибка при чтении длительности MP3: " + e.getMessage());
        }
    }
}