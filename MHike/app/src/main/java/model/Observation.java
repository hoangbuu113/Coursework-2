package com.example.mhike.model;

public class Observation {

    private long id;
    private long hikeId;
    private String title;
    private String time;
    private String comments;

    public Observation() {
    }

    public Observation(long id,
                       long hikeId,
                       String title,
                       String time,
                       String comments) {

        this.id = id;
        this.hikeId = hikeId;
        this.title = title;
        this.time = time;
        this.comments = comments;
    }

    // Constructor dùng khi thêm mới (id = 0)
    public Observation(long hikeId,
                       String title,
                       String time,
                       String comments) {
        this.hikeId = hikeId;
        this.title = title;
        this.time = time;
        this.comments = comments;
    }

    // ========== GETTERS & SETTERS ==========

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getHikeId() {
        return hikeId;
    }

    public void setHikeId(long hikeId) {
        this.hikeId = hikeId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }
}
