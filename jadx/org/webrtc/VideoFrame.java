package org.webrtc;

import android.graphics.Matrix;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class VideoFrame implements RefCounted {
    private final Buffer buffer;
    private int mDensity;
    private boolean mIsScreenShare;
    private VideoQualityMode mMode;
    private int rotation;
    private final long timestampNs;

    public interface Buffer extends RefCounted {
        @CalledByNative("Buffer")
        Buffer cropAndScale(int i10, int i11, int i12, int i13, int i14, int i15);

        @CalledByNative("Buffer")
        default int getBufferType() {
            return 0;
        }

        @CalledByNative("Buffer")
        int getHeight();

        @CalledByNative("Buffer")
        int getWidth();

        @Override // org.webrtc.RefCounted
        @CalledByNative("Buffer")
        void release();

        @Override // org.webrtc.RefCounted
        @CalledByNative("Buffer")
        void retain();

        @androidx.annotation.q0
        @CalledByNative("Buffer")
        I420Buffer toI420();

        @CalledByNative("Buffer")
        I420Buffer toI420WithoutRetain();
    }

    public interface I420Buffer extends Buffer {
        @Override // org.webrtc.VideoFrame.Buffer
        default int getBufferType() {
            return 1;
        }

        @CalledByNative("I420Buffer")
        ByteBuffer getDataU();

        @CalledByNative("I420Buffer")
        ByteBuffer getDataV();

        @CalledByNative("I420Buffer")
        ByteBuffer getDataY();

        @CalledByNative("I420Buffer")
        int getStrideU();

        @CalledByNative("I420Buffer")
        int getStrideV();

        @CalledByNative("I420Buffer")
        int getStrideY();
    }

    public interface TextureBuffer extends Buffer {

        public enum Type {
            OES(36197),
            RGB(3553);

            private final int glTarget;

            Type(int i10) {
                this.glTarget = i10;
            }

            public int getGlTarget() {
                return this.glTarget;
            }
        }

        default TextureBuffer applyTransformMatrix(Matrix matrix, int i10, int i11) {
            throw new UnsupportedOperationException("Not implemented");
        }

        int getTextureId();

        Matrix getTransformMatrix();

        Type getType();

        default int getUnscaledHeight() {
            return getHeight();
        }

        default int getUnscaledWidth() {
            return getWidth();
        }
    }

    public enum VideoQualityMode {
        MODE_RESOLUTION,
        MODE_AUTO_LIMIT_MIN_LEN,
        MODE_FAST
    }

    @CalledByNative
    public VideoFrame(Buffer buffer, int i10, long j10) {
        if (buffer == null) {
            throw new IllegalArgumentException("buffer not allowed to be null");
        }
        if (i10 % 90 != 0) {
            throw new IllegalArgumentException("rotation must be a multiple of 90");
        }
        this.buffer = buffer;
        this.rotation = i10;
        this.timestampNs = j10;
        this.mMode = VideoQualityMode.MODE_FAST;
    }

    @CalledByNative
    public Buffer getBuffer() {
        return this.buffer;
    }

    public int getDPI() {
        return this.mDensity;
    }

    public int getRotatedHeight() {
        return this.rotation % 180 == 0 ? this.buffer.getHeight() : this.buffer.getWidth();
    }

    public int getRotatedWidth() {
        return this.rotation % 180 == 0 ? this.buffer.getWidth() : this.buffer.getHeight();
    }

    @CalledByNative
    public int getRotation() {
        return this.rotation;
    }

    @CalledByNative
    public long getTimestampNs() {
        return this.timestampNs;
    }

    public VideoQualityMode getVideoMode() {
        return this.mMode;
    }

    public boolean isScreenShare() {
        return this.mIsScreenShare;
    }

    @Override // org.webrtc.RefCounted
    @CalledByNative
    public void release() {
        this.buffer.release();
    }

    @Override // org.webrtc.RefCounted
    public void retain() {
        this.buffer.retain();
    }

    public void setDPI(int i10) {
        this.mDensity = i10;
    }

    public void setIsScreenShare(boolean z10) {
        this.mIsScreenShare = z10;
    }

    public void setRotation(int i10) {
        this.rotation = i10;
    }

    public void setVideoQualityMode(VideoQualityMode videoQualityMode) {
        this.mMode = videoQualityMode;
    }
}