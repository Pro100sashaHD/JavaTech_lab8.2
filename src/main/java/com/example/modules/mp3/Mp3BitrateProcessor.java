package com.example.modules.mp3;

import com.example.service.FileProcessor;
import com.mpatric.mp3agic.Mp3File;
import org.springframework.stereotype.Component;
import java.io.File;

@Component
public class Mp3BitrateProcessor implements FileProcessor {
    @Override
    public boolean supports(File file) {
        return file.isFile() && file.getName().toLowerCase().endsWith(".mp3");
    }

    @Override
    public String getDescription() {
        return "Вывод битрейта и режима битрейта MP3-трека.";
    }

    @Override
    public void process(File file) {
        try {
            Mp3File mp3file = new Mp3File(file);
            System.out.println("Битрейт: " + mp3file.getBitrate() + " kbps " + (mp3file.isVbr() ? "(VBR)" : "(CBR)"));
        } catch (Exception e) {
            System.err.println("Ошибка при чтении битрейта MP3: " + e.getMessage());
        }
    }
}