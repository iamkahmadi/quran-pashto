package com.example.quranpashto;

public class Page {
    private int pageNumber;
    private String imageName;

    public Page(int pageNumber, String imageName) {
        this.pageNumber = pageNumber;
        this.imageName = imageName;
    }

    public int getPageNumber() {
        return pageNumber;
    }

    public String getImageName() {
        return imageName;
    }
}
