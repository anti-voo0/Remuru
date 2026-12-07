package org.webrtc.audio;

/* JADX INFO: loaded from: classes8.dex */
public interface AudioDeviceModule {
    long getNative(long j10);

    void release();

    void setMicrophoneMute(boolean z10);

    default boolean setNoiseSuppressorEnabled(boolean z10) {
        return false;
    }

    default boolean setPreferredMicrophoneFieldDimension(float f10) {
        return false;
    }

    void setSpeakerMute(boolean z10);
}