package com.day5;

public class Bug {

    private int bugId;
    private String title;
    private String description;
    private String status;

    public Bug() {
    }

    public Bug(String title, String description, String status) {

        this.title = title;
        this.description = description;
        this.status = status;
    }

    public int getBugId() {
        return bugId;
    }

    public void setBugId(int bugId) {
        this.bugId = bugId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}