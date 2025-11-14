package com.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

class Song {
    private String title;
    private String artist;
    private int duration;
    private String genre;
    
    public Song(String title, String artist, int duration, String genre) {
        if (duration <= 0) {
            //argoman namotabar
            throw new IllegalArgumentException("Duration must be positive");
        }
        
        this.title = title;
        this.artist = artist;
        this.duration = duration;
        this.genre = genre;
    }
    //format time
    public String getFormattedDuration() {
        int minutes = duration / 60;
        int seconds = duration % 60;
        return String.format("%d:%02d", minutes, seconds);
    }
    //moshakhsat ahang
    public String getSongInfo() {
        return String.format("Title: %s | Artist: %s | Duration: %s | Genre: %s", 
                           title, artist, getFormattedDuration(), genre);
    }
    
    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public int getDuration() { return duration; }
    public String getGenre() { return genre; }
}

class Playlist {
    private String name;
    private ArrayList<Song> songs;
    private String createdBy;
    
    public Playlist(String name, String createdBy) {
        this.name = name;
        this.createdBy = createdBy;
        this.songs = new ArrayList<>();
    }
    
    public void addSong(Song song) {
        songs.add(song);
    }
    
    public boolean removeSong(String title) {
        return songs.removeIf(song -> song.getTitle().equalsIgnoreCase(title));
    }
    
    public int getTotalDuration() {
        return songs.stream().mapToInt(Song::getDuration).sum();
    }
    
    public String getFormattedTotalDuration() {
        int totalSeconds = getTotalDuration();
        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;
        //agar saat dast form list ro taghir bede
        if (hours > 0) {
            return String.format("%d:%02d:%02d", hours, minutes, seconds);
        } else {
            return String.format("%d:%02d", minutes, seconds);
        }
    }
    
    public List<Song> findSongsByArtist(String artist) {
        List<Song> result = new ArrayList<>();
        for (Song song : songs) {
            if (song.getArtist().equalsIgnoreCase(artist)) {
                result.add(song);
            }
        }
        return result;
    }
    //jabeja kardan shanse
    public void shuffle() {
        Collections.shuffle(songs);
    }
    
    public String getPlaylistInfo() {
        return String.format("Playlist: %s | Created by: %s | Total Songs: %d | Total Duration: %s", 
                           name, createdBy, songs.size(), getFormattedTotalDuration());
    }
    
    public double getAverageSongDuration() {
        if (songs.isEmpty()) return 0;
        return (double) getTotalDuration() / songs.size();
    }
    
    public Song getLongestSong() {
        if (songs.isEmpty()) return null;
        
        Song longest = songs.get(0);
        for (Song song : songs) {
            if (song.getDuration() > longest.getDuration()) {
                longest = song;
            }
        }
        return longest;
    }
    
    public Song getShortestSong() {
        if (songs.isEmpty()) return null;
        
        Song shortest = songs.get(0);
        for (Song song : songs) {
            if (song.getDuration() < shortest.getDuration()) {
                shortest = song;
            }
        }
        return shortest;
    }
    
    public String getName() { return name; }
    public ArrayList<Song> getSongs() { return new ArrayList<>(songs); }
    public String getCreatedBy() { return createdBy; }
}

public class MusicPlaylistSystem {
    public static void main(String[] args) {
        System.out.println("Music Playlist System Demo");
        System.out.println("==========================");
        
        Song song1 = new Song("Bohemian Rhapsody", "Queen", 354, "Rock");
        Song song2 = new Song("Blinding Lights", "The Weeknd", 200, "Pop");
        Song song3 = new Song("Shape of You", "Ed Sheeran", 233, "Pop");
        Song song4 = new Song("Hotel California", "Eagles", 391, "Rock");
        
        Playlist myPlaylist = new Playlist("My Favorites", "User123");
        
        myPlaylist.addSong(song1);
        myPlaylist.addSong(song2);
        myPlaylist.addSong(song3);
        myPlaylist.addSong(song4);
        
        System.out.println(myPlaylist.getPlaylistInfo());
        System.out.println();
        
        System.out.println("All Songs:");
        for (Song song : myPlaylist.getSongs()) {
            System.out.println(" - " + song.getSongInfo());
        }
        System.out.println();
        
        System.out.println("Songs by Queen:");
        List<Song> queenSongs = myPlaylist.findSongsByArtist("Queen");
        for (Song song : queenSongs) {
            System.out.println(" - " + song.getSongInfo());
        }
        System.out.println();
        
        System.out.println("Playlist Statistics:");
        System.out.println("Average Duration: " + String.format("%.2f", myPlaylist.getAverageSongDuration()) + " seconds");
        
        Song longest = myPlaylist.getLongestSong();
        Song shortest = myPlaylist.getShortestSong();
        
        System.out.println("Longest Song: " + longest.getSongInfo());
        System.out.println("Shortest Song: " + shortest.getSongInfo());
        System.out.println();
        
        myPlaylist.shuffle();
        System.out.println("After Shuffle:");
        for (Song song : myPlaylist.getSongs()) {
            System.out.println(" - " + song.getTitle());
        }
        System.out.println();
        
        myPlaylist.removeSong("Shape of You");
        System.out.println("After removing 'Shape of You':");
        System.out.println(myPlaylist.getPlaylistInfo());
    }
}