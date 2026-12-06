package com.example.demo.util;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

import org.springframework.web.multipart.MultipartFile;

public class FileStorageUtil {

    private static final String BASE_DIR = "uploads";

    public static String saveFile(MultipartFile file, String subDir) throws IOException {
        if (file == null || file.isEmpty()) return null;

        File dir = new File(BASE_DIR + "/" + subDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        File destination = new File(dir, fileName);

        file.transferTo(destination);

        return subDir + "/" + fileName; // relative path
    }
}
