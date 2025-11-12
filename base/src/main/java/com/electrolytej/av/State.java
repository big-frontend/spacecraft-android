package com.electrolytej.av;

public enum State {
    IDLE,
    INITIALIZED,
    PREPARING,
    PREPARED,//prepared
    PLAYING,//start
    //    STARTED,//start
    PAUSED,//pause
    STOPPED,//stop
    PLAYBACK_COMPLETED,
    END,
    ERROR

}
