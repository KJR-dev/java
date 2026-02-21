package com.jitendrabuzz.corejava.staticquestion;

public class Video {
    private int videoId, views, likes;
    private static int totalVideos;
    private String title;

    public Video() {
        ++totalVideos;
    }

    public int getVideoId() {
        return videoId;
    }

    public void setVideoId(int videoId) {
        this.videoId = videoId;
    }

    public int getViews() {
        return views;
    }

    public void setViews(int views) {
        this.views = views;
    }

    public int getLikes() {
        return likes;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }

    public static int getTotalVideos() {
        return totalVideos;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
