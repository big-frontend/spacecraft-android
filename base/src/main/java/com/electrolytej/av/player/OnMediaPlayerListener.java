package com.electrolytej.av.player;

import android.media.MediaPlayer;

import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;

public abstract class OnMediaPlayerListener {
    @MainThread
    public void onVideoSizeChanged(MediaPlayer mp, int width, int height) {

    }

    @WorkerThread
    public void onBufferingUpdate(MediaPlayer mp, int percent) {

    }

    @MainThread
    abstract public void onPrepared(MediaPlayer mp);

    @MainThread
    abstract public void onFirstFrame(MediaPlayer mp);

    @MainThread
    public void onSeekComplete(MediaPlayer mp) {

    }

    @MainThread
    abstract public void onCompletion(MediaPlayer mp);

}
