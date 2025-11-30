package com.larkplayer;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.IBinder;
import androidx.annotation.Nullable;

public class MusicPlayerService extends Service implements MediaPlayer.OnPreparedListener {
    private MediaPlayer mediaPlayer;
    
    @Override
    public void onCreate() {
        super.onCreate();
        mediaPlayer = new MediaPlayer();
        mediaPlayer.setOnPreparedListener(this);
    }
    
    @Nullable
    @Override
    public IBinder onBind(Intent intent) { return null; }
    
    public void playSong(String path) {
        try {
            mediaPlayer.reset();
            mediaPlayer.setDataSource(path);
            mediaPlayer.prepareAsync();
        } catch (Exception e) { e.printStackTrace(); }
    }
    
    @Override
    public void onPrepared(MediaPlayer mp) { mediaPlayer.start(); }
}