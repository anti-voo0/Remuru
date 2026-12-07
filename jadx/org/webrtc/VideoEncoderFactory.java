package org.webrtc;

/* JADX INFO: loaded from: classes8.dex */
public interface VideoEncoderFactory {

    public interface VideoEncoderSelector {
        @androidx.annotation.q0
        @CalledByNative("VideoEncoderSelector")
        VideoCodecInfo onAvailableBitrate(int i10);

        @CalledByNative("VideoEncoderSelector")
        void onCurrentEncoder(VideoCodecInfo videoCodecInfo);

        @androidx.annotation.q0
        @CalledByNative("VideoEncoderSelector")
        VideoCodecInfo onEncoderBroken();

        @androidx.annotation.q0
        @CalledByNative("VideoEncoderSelector")
        default VideoCodecInfo onResolutionChange(int i10, int i11) {
            return null;
        }
    }

    @androidx.annotation.q0
    @CalledByNative
    VideoEncoder createEncoder(VideoCodecInfo videoCodecInfo);

    @CalledByNative
    default VideoEncoderSelector getEncoderSelector() {
        return null;
    }

    @CalledByNative
    default VideoCodecInfo[] getImplementations() {
        return getSupportedCodecs();
    }

    @CalledByNative
    VideoCodecInfo[] getSupportedCodecs();
}