package com.kelbytes.bookwise;

public class Book {
    private String summary;
    private long totalCopies;
    private String author;
    private long availableCopies;
    private long rating;
    private String description;
    private String title;
    private String coverUrl;
    private String createdAt;
    private String coverColor;
    private String videoUrl;
    private String genre;
    private String id;

    public String getSummary() { return summary; }
    public void setSummary(String value) { this.summary = value; }

    public long getTotalCopies() { return totalCopies; }
    public void setTotalCopies(long value) { this.totalCopies = value; }

    public String getAuthor() { return author; }
    public void setAuthor(String value) { this.author = value; }

    public long getAvailableCopies() { return availableCopies; }
    public void setAvailableCopies(long value) { this.availableCopies = value; }

    public long getRating() { return rating; }
    public void setRating(long value) { this.rating = value; }

    public String getDescription() { return description; }
    public void setDescription(String value) { this.description = value; }

    public String getTitle() { return title; }
    public void setTitle(String value) { this.title = value; }

    public String getCoverUrl() { return coverUrl; }
    public void setCoverUrl(String value) { this.coverUrl = value; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String value) { this.createdAt = value; }

    public String getCoverColor() { return coverColor; }
    public void setCoverColor(String value) { this.coverColor = value; }

    public String getVideoUrl() { return videoUrl; }
    public void setVideoUrl(String value) { this.videoUrl = value; }

    public String getGenre() { return genre; }
    public void setGenre(String value) { this.genre = value; }

    public String getId() { return id; }
    public void setId(String value) { this.id = value; }
}
