package com.example.recyclerview;

public class ProgrammingLanguage {
    String name;
    String description;
    int image; // Resource ID của hình ảnh

    public ProgrammingLanguage(String name, String description, int image) {
        this.name = name;
        this.description = description;
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getImage() {
        return image;
    }
}