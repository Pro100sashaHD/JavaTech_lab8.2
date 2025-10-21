package com.example.modules.mp3;

import com.example.service.FileProcessor;
import com.mpatric.mp3agic.ID3v1;
import com.mpatric.mp3agic.ID3v2;
import com.mpatric.mp3agic.Mp3File;
import org.springframework.stereotype.Component;
import java.io.File;

@Component
public class Mp3TitleProcessor implements FileProcessor {
    @Override
    public boolean supports(File file) {
        return file.isFile() && file.getName().toLowerCase().endsWith(".mp3");
    }

    @Override
    public String getDescription() {
        return "Вывод названия трека из MP3-тегов.";
    }

    @Override
    public void process(File file) {
        try {
            Mp3File mp3file = new Mp3File(file);
            String title = "Название не найдено";
            if (mp3file.hasId3v2Tag()) {
                ID3v2 id3v2Tag = mp3file.getId3v2Tag();
                title = id3v2Tag.getTitle();
            } else if (mp3file.hasId3v1Tag()) {
                ID3v1 id3v1Tag = mp3file.getId3v1Tag();
                title = id3v1Tag.getTitle();
            }
            System.out.println("Название трека: " + (title != null ? title : "не указано"));
        } catch (Exception e) {
            System.err.println("Ошибка при чтении MP3 тегов: " + e.getMessage());
        }
    }
}