package org.webrtc;

import org.apache.log4j.Logger;
import org.webrtc.VideoFrame;

/* JADX INFO: loaded from: classes8.dex */
public interface VideoProcessor extends CapturerObserver {
    public static final Logger logger = Logger.getLogger("VideoProcessor");

    public static class FrameAdaptationParameters {
        public final int cropHeight;
        public final int cropWidth;
        public final int cropX;
        public final int cropY;
        public final boolean drop;
        public int scaleHeight;
        public int scaleWidth;
        public final long timestampNs;

        public FrameAdaptationParameters(int i10, int i11, int i12, int i13, int i14, int i15, long j10, boolean z10) {
            this.cropX = i10;
            this.cropY = i11;
            this.cropWidth = i12;
            this.cropHeight = i13;
            this.scaleWidth = i14;
            this.scaleHeight = i15;
            this.timestampNs = j10;
            this.drop = z10;
        }
    }

    @androidx.annotation.q0
    static VideoFrame applyFrameAdaptationParameters(VideoFrame videoFrame, FrameAdaptationParameters frameAdaptationParameters) {
        if (frameAdaptationParameters.drop) {
            return null;
        }
        if (videoFrame.isScreenShare()) {
            if (videoFrame.getVideoMode() == VideoFrame.VideoQualityMode.MODE_RESOLUTION) {
                if (videoFrame.getRotation() == 0 || videoFrame.getRotation() == 180) {
                    frameAdaptationParameters.scaleWidth = videoFrame.getRotatedWidth();
                    frameAdaptationParameters.scaleHeight = videoFrame.getRotatedHeight();
                } else {
                    frameAdaptationParameters.scaleWidth = videoFrame.getRotatedHeight();
                    frameAdaptationParameters.scaleHeight = videoFrame.getRotatedWidth();
                }
            } else if (videoFrame.getVideoMode() == VideoFrame.VideoQualityMode.MODE_AUTO_LIMIT_MIN_LEN) {
                int i10 = (videoFrame.getDPI() <= 0 || videoFrame.getDPI() > 160) ? (videoFrame.getDPI() <= 160 || videoFrame.getDPI() > 320) ? (videoFrame.getDPI() <= 320 || videoFrame.getDPI() > 480) ? 360 : 480 : 640 : 800;
                int i11 = frameAdaptationParameters.scaleWidth;
                int i12 = frameAdaptationParameters.scaleHeight;
                if (i11 <= i12) {
                    i12 = i11;
                }
                if (i12 < i10) {
                    float f10 = i10 / i12;
                    frameAdaptationParameters.scaleWidth = Math.round(i11 * f10);
                    int iRound = Math.round(frameAdaptationParameters.scaleHeight * f10);
                    frameAdaptationParameters.scaleHeight = iRound;
                    int i13 = frameAdaptationParameters.scaleWidth;
                    if (i13 % 2 != 0) {
                        frameAdaptationParameters.scaleWidth = i13 + 1;
                    }
                    if (iRound % 2 != 0) {
                        frameAdaptationParameters.scaleHeight = iRound + 1;
                    }
                    Logger logger2 = logger;
                    StringBuilder sb2 = new StringBuilder("after scaleWidth ");
                    sb2.append(frameAdaptationParameters.scaleWidth);
                    sb2.append(" scaleHeight ");
                    com.sand.airdroid.y1.a(sb2, frameAdaptationParameters.scaleHeight, logger2);
                }
            }
        }
        return new VideoFrame(videoFrame.getBuffer().cropAndScale(frameAdaptationParameters.cropX, frameAdaptationParameters.cropY, frameAdaptationParameters.cropWidth, frameAdaptationParameters.cropHeight, frameAdaptationParameters.scaleWidth, frameAdaptationParameters.scaleHeight), videoFrame.getRotation(), frameAdaptationParameters.timestampNs);
    }

    default void onFrameCaptured(VideoFrame videoFrame, FrameAdaptationParameters frameAdaptationParameters) {
        VideoFrame videoFrameApplyFrameAdaptationParameters = applyFrameAdaptationParameters(videoFrame, frameAdaptationParameters);
        if (videoFrameApplyFrameAdaptationParameters != null) {
            onFrameCaptured(videoFrameApplyFrameAdaptationParameters);
            videoFrameApplyFrameAdaptationParameters.release();
        }
    }

    void setSink(@androidx.annotation.q0 VideoSink videoSink);
}