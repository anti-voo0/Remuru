package org.webrtc;

/* JADX INFO: loaded from: classes8.dex */
public class InitWebRTCCameraEvent {
    private final Type type;

    public enum Type {
        OPEN_SUCCESS,
        OPEN_FAIL,
        OPEN_BY_CACHE,
        OPEN_DISMISS
    }

    public InitWebRTCCameraEvent(Type type) {
        this.type = type;
    }

    public Type getType() {
        return this.type;
    }
}