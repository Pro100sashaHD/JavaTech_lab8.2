package com.example.service;

import java.io.File;

public interface FileProcessor {

    boolean supports(File file);

    String getDescription();

    void process(File file);
}