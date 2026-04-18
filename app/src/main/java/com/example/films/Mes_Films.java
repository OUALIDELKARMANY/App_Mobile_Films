package com.example.films;

import android.content.Intent;

public class Mes_Films {

    private String Name;
    private String Date;
    private Integer Image;

    public Mes_Films(String name, String date, Integer image) {
        Name = name;
        Date = date;
        Image = image;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getDate() {
        return Date;
    }

    public void setDate(String date) {
        Date = date;
    }

    public Integer getImage() {
        return Image;
    }

    public void setImage(Integer image) {
        Image = image;
    }
}
