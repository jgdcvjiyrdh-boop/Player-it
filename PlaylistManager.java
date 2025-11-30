package com.larkplayer;

import java.util.ArrayList;
import java.util.List;

public class PlaylistManager {
    private List<String> playlist = new ArrayList<>();
    
    public void addSong(String songPath) { playlist.add(songPath); }
    public void savePlaylist(String name) {
        // Save to /storage/emulated/0/Music/Playlists/name.m3u
    }
    public List<String> getPlaylists() { return playlist; }
}