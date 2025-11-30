package com.larkplayer.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.larkplayer.R;

public class LyricsFragment extends Fragment {
    private TextView lyricsView;
    
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_lyrics, container, false);
        lyricsView = view.findViewById(R.id.lyrics_text);
        loadLyrics("/storage/emulated/0/Music/song.lrc");
        return view;
    }
    
    private void loadLyrics(String path) {
        // Parse LRC file and sync with playback position
        lyricsView.setText("Lyrics loaded from: " + path);
    }
}