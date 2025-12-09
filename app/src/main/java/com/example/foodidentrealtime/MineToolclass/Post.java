package com.example.foodidentrealtime.MineToolclass;


import java.io.Serializable;

public class Post implements Serializable {
    private String content;
    private String imageUri;

    public Post(String content, String imageUri) {
        this.content = content;
        this.imageUri = imageUri;
    }

    public String getContent() {
        return content;
    }

    public String getImageUri() {
        return imageUri;
    }
}

