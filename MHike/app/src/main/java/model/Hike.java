package com.example.mhike.model;

public class Hike {

    private long id;
    private String name;
    private String location;
    private String date;
    private boolean parking;
    private double lengthKm;
    private String difficulty;
    private String description;
    private int maxHikers;
    private boolean hasViewpoint;

    public Hike() {
    }

    public Hike(long id,
                String name,
                String location,
                String date,
                boolean parking,
                double lengthKm,
                String difficulty,
                String description,
                int maxHikers,
                boolean hasViewpoint) {

        this.id = id;
        this.name = name;
        this.location = location;
        this.date = date;
        this.parking = parking;
        this.lengthKm = lengthKm;
        this.difficulty = difficulty;
        this.description = description;
        this.maxHikers = maxHikers;
        this.hasViewpoint = hasViewpoint;
    }

    // ===== GETTERS & SETTERS =====

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public boolean isParking() {
        return parking;
    }

    public void setParking(boolean parking) {
        this.parking = parking;
    }

    public double getLengthKm() {
        return lengthKm;
    }

    public void setLengthKm(double lengthKm) {
        this.lengthKm = lengthKm;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getMaxHikers() {
        return maxHikers;
    }

    public void setMaxHikers(int maxHikers) {
        this.maxHikers = maxHikers;
    }

    public boolean isHasViewpoint() {
        return hasViewpoint;
    }

    public void setHasViewpoint(boolean hasViewpoint) {
        this.hasViewpoint = hasViewpoint;
    }
}
