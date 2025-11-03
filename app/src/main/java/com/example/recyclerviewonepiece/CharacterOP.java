package com.example.recyclerviewonepiece;

public class CharacterOP {
    private String name;
    private String title;
    private String bounty;
    private int imageRes;

    public CharacterOP(String name, String title, String bounty, int imageRes) {
        this.name = name;
        this.title = title;
        this.bounty = bounty;
        this.imageRes = imageRes;
    }

    public String getName() { return name; }
    public String getTitle() { return title; }
    public String getBounty() { return bounty; }
    public int getImageRes() { return imageRes; }
}

