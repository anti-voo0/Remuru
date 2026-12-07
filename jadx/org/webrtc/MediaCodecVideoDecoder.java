package org.webrtc;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.SystemClock;
import android.view.Surface;
import com.sand.airdroid.i2;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.apache.log4j.Logger;
import org.webrtc.EglBase;
import org.webrtc.VideoFrame;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class MediaCodecVideoDecoder {
    private static final int DEQUEUE_INPUT_TIMEOUT = 500000;
    private static final long MAX_DECODE_TIME_MS = 200;
    private static final int MAX_QUEUED_OUTPUTBUFFERS = 3;
    private static final int MEDIA_CODEC_RELEASE_TIMEOUT_MS = 5000;
    private static int codecErrors;

    @androidx.annotation.q0
    private static EglBase eglBase;

    @androidx.annotation.q0
    private static MediaCodecVideoDecoderErrorCallback errorCallback;

    @androidx.annotation.q0
    private static MediaCodecVideoDecoder runningInstance;
    private int colorFormat;
    private final Queue<TimeStamps> decodeStartTimeMs = new ArrayDeque();
    private final Queue<DecodedOutputBuffer> dequeuedSurfaceOutputBuffers = new ArrayDeque();
    private int droppedFrames;
    private boolean hasDecodedFirstFrame;
    private int height;
    private ByteBuffer[] inputBuffers;

    @androidx.annotation.q0
    private MediaCodec mediaCodec;

    @androidx.annotation.q0
    private Thread mediaCodecThread;
    private ByteBuffer[] outputBuffers;
    private int sliceHeight;
    private int stride;

    @androidx.annotation.q0
    private Surface surface;

    @androidx.annotation.q0
    private TextureListener textureListener;
    private int width;
    private static final String FORMAT_KEY_CROP_TOP = "crop-top";
    private static final String VP9_MIME_TYPE = "video/x-vnd.on2.vp9";
    private static final String supportedExynosH264HighProfileHwCodecPrefix = "OMX.Exynos.";
    private static final String FORMAT_KEY_CROP_BOTTOM = "crop-bottom";
    private static final String FORMAT_KEY_CROP_RIGHT = "crop-right";
    private static final String FORMAT_KEY_CROP_LEFT = "crop-left";
    private static final String supportedQcomH264HighProfileHwCodecPrefix = "OMX.qcom.";
    private static final String FORMAT_KEY_SLICE_HEIGHT = "slice-height";
    private static final String FORMAT_KEY_STRIDE = "stride";
    private static final String TAG = "MediaCodecVideoDecoder";
    private static final String supportedMediaTekH264HighProfileHwCodecPrefix = "OMX.MTK.";
    private static final String H264_MIME_TYPE = "video/avc";
    private static final String VP8_MIME_TYPE = "video/x-vnd.on2.vp8";
    private static final Logger logger = Logger.getLogger("MediaCodecVideoDecoder");
    private static Set<String> hwDecoderDisabledTypes = new HashSet();
    private static final String[] supportedVp9HwCodecPrefixes = {"OMX.qcom.", "OMX.Exynos."};
    private static final int COLOR_QCOM_FORMATYVU420PackedSemiPlanar32m4ka = 2141391873;
    private static final int COLOR_QCOM_FORMATYVU420PackedSemiPlanar16m4ka = 2141391874;
    private static final int COLOR_QCOM_FORMATYVU420PackedSemiPlanar64x32Tile2m8ka = 2141391875;
    private static final int COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m = 2141391876;
    private static final List<Integer> supportedColorList = Arrays.asList(19, 21, 2141391872, Integer.valueOf(COLOR_QCOM_FORMATYVU420PackedSemiPlanar32m4ka), Integer.valueOf(COLOR_QCOM_FORMATYVU420PackedSemiPlanar16m4ka), Integer.valueOf(COLOR_QCOM_FORMATYVU420PackedSemiPlanar64x32Tile2m8ka), Integer.valueOf(COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m));

    private static class DecodedOutputBuffer {
        private final long decodeTimeMs;
        private final long endDecodeTimeMs;
        private final int index;
        private final long ntpTimeStampMs;
        private final int offset;
        private final long presentationTimeStampMs;
        private final int size;
        private final long timeStampMs;

        public DecodedOutputBuffer(int i10, int i11, int i12, long j10, long j11, long j12, long j13, long j14) {
            this.index = i10;
            this.offset = i11;
            this.size = i12;
            this.presentationTimeStampMs = j10;
            this.timeStampMs = j11;
            this.ntpTimeStampMs = j12;
            this.decodeTimeMs = j13;
            this.endDecodeTimeMs = j14;
        }

        @CalledByNative("DecodedOutputBuffer")
        long getDecodeTimeMs() {
            return this.decodeTimeMs;
        }

        @CalledByNative("DecodedOutputBuffer")
        int getIndex() {
            return this.index;
        }

        @CalledByNative("DecodedOutputBuffer")
        long getNtpTimestampMs() {
            return this.ntpTimeStampMs;
        }

        @CalledByNative("DecodedOutputBuffer")
        int getOffset() {
            return this.offset;
        }

        @CalledByNative("DecodedOutputBuffer")
        long getPresentationTimestampMs() {
            return this.presentationTimeStampMs;
        }

        @CalledByNative("DecodedOutputBuffer")
        int getSize() {
            return this.size;
        }

        @CalledByNative("DecodedOutputBuffer")
        long getTimestampMs() {
            return this.timeStampMs;
        }
    }

    private static class DecodedTextureBuffer {
        private final long decodeTimeMs;
        private final long frameDelayMs;
        private final long ntpTimeStampMs;
        private final long presentationTimeStampMs;
        private final long timeStampMs;
        private final VideoFrame.Buffer videoFrameBuffer;

        public DecodedTextureBuffer(VideoFrame.Buffer buffer, long j10, long j11, long j12, long j13, long j14) {
            this.videoFrameBuffer = buffer;
            this.presentationTimeStampMs = j10;
            this.timeStampMs = j11;
            this.ntpTimeStampMs = j12;
            this.decodeTimeMs = j13;
            this.frameDelayMs = j14;
        }

        @CalledByNative("DecodedTextureBuffer")
        long getDecodeTimeMs() {
            return this.decodeTimeMs;
        }

        @CalledByNative("DecodedTextureBuffer")
        long getFrameDelayMs() {
            return this.frameDelayMs;
        }

        @CalledByNative("DecodedTextureBuffer")
        long getNtpTimestampMs() {
            return this.ntpTimeStampMs;
        }

        @CalledByNative("DecodedTextureBuffer")
        long getPresentationTimestampMs() {
            return this.presentationTimeStampMs;
        }

        @CalledByNative("DecodedTextureBuffer")
        long getTimeStampMs() {
            return this.timeStampMs;
        }

        @CalledByNative("DecodedTextureBuffer")
        VideoFrame.Buffer getVideoFrameBuffer() {
            return this.videoFrameBuffer;
        }
    }

    private static class DecoderProperties {
        public final String codecName;
        public final int colorFormat;

        public DecoderProperties(String str, int i10) {
            this.codecName = str;
            this.colorFormat = i10;
        }
    }

    static class HwDecoderFactory implements VideoDecoderFactory {
        private final VideoCodecInfo[] supportedHardwareCodecs = getSupportedHardwareCodecs();

        HwDecoderFactory() {
        }

        private static VideoCodecInfo[] getSupportedHardwareCodecs() {
            ArrayList arrayList = new ArrayList();
            if (MediaCodecVideoDecoder.isVp8HwSupported()) {
                MediaCodecVideoDecoder.logger.debug("VP8 HW Decoder supported.");
                arrayList.add(new VideoCodecInfo("VP8", new HashMap()));
            }
            if (MediaCodecVideoDecoder.isVp9HwSupported()) {
                MediaCodecVideoDecoder.logger.debug("VP9 HW Decoder supported.");
                arrayList.add(new VideoCodecInfo("VP9", new HashMap()));
            }
            if (MediaCodecVideoDecoder.isH264HighProfileHwSupported()) {
                MediaCodecVideoDecoder.logger.debug("H.264 High Profile HW Decoder supported.");
                arrayList.add(H264Utils.DEFAULT_H264_HIGH_PROFILE_CODEC);
            }
            if (MediaCodecVideoDecoder.isH264HwSupported()) {
                MediaCodecVideoDecoder.logger.debug("H.264 HW Decoder supported.");
                arrayList.add(H264Utils.DEFAULT_H264_BASELINE_PROFILE_CODEC);
            }
            return (VideoCodecInfo[]) arrayList.toArray(new VideoCodecInfo[arrayList.size()]);
        }

        private static boolean isCodecSupported(VideoCodecInfo[] videoCodecInfoArr, VideoCodecInfo videoCodecInfo) {
            for (VideoCodecInfo videoCodecInfo2 : videoCodecInfoArr) {
                if (isSameCodec(videoCodecInfo2, videoCodecInfo)) {
                    return true;
                }
            }
            return false;
        }

        private static boolean isSameCodec(VideoCodecInfo videoCodecInfo, VideoCodecInfo videoCodecInfo2) {
            if (!videoCodecInfo.name.equalsIgnoreCase(videoCodecInfo2.name)) {
                return false;
            }
            if (videoCodecInfo.name.equalsIgnoreCase("H264")) {
                return H264Utils.isSameH264Profile(videoCodecInfo.params, videoCodecInfo2.params);
            }
            return true;
        }

        @Override // org.webrtc.VideoDecoderFactory
        @androidx.annotation.q0
        public VideoDecoder createDecoder(final VideoCodecInfo videoCodecInfo) {
            if (!isCodecSupported(this.supportedHardwareCodecs, videoCodecInfo)) {
                i2.a(new StringBuilder("No HW video decoder for codec "), videoCodecInfo.name, MediaCodecVideoDecoder.logger);
                return null;
            }
            MediaCodecVideoDecoder.logger.debug("Create HW video decoder for " + videoCodecInfo.name);
            return new WrappedNativeVideoDecoder() { // from class: org.webrtc.MediaCodecVideoDecoder.HwDecoderFactory.1
                @Override // org.webrtc.WrappedNativeVideoDecoder, org.webrtc.VideoDecoder
                public long createNative(long j10) {
                    return MediaCodecVideoDecoder.nativeCreateDecoder(videoCodecInfo.name, MediaCodecVideoDecoder.useSurface());
                }
            };
        }

        @Override // org.webrtc.VideoDecoderFactory
        public VideoCodecInfo[] getSupportedCodecs() {
            return this.supportedHardwareCodecs;
        }
    }

    public interface MediaCodecVideoDecoderErrorCallback {
        void onMediaCodecVideoDecoderCriticalError(int i10);
    }

    private class TextureListener implements VideoSink {

        @androidx.annotation.q0
        private DecodedOutputBuffer bufferToRender;
        private final Object newFrameLock = new Object();

        @androidx.annotation.q0
        private DecodedTextureBuffer renderedBuffer;
        private final SurfaceTextureHelper surfaceTextureHelper;

        public TextureListener(SurfaceTextureHelper surfaceTextureHelper) {
            this.surfaceTextureHelper = surfaceTextureHelper;
            surfaceTextureHelper.startListening(this);
        }

        public void addBufferToRender(DecodedOutputBuffer decodedOutputBuffer) {
            if (this.bufferToRender == null) {
                this.bufferToRender = decodedOutputBuffer;
            } else {
                MediaCodecVideoDecoder.logger.error("Unexpected addBufferToRender() called while waiting for a texture.");
                throw new IllegalStateException("Waiting for a texture.");
            }
        }

        @androidx.annotation.q0
        public DecodedTextureBuffer dequeueTextureBuffer(int i10) {
            DecodedTextureBuffer decodedTextureBuffer;
            synchronized (this.newFrameLock) {
                if (this.renderedBuffer == null && i10 > 0 && isWaitingForTexture()) {
                    try {
                        this.newFrameLock.wait(i10);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                    decodedTextureBuffer = this.renderedBuffer;
                    this.renderedBuffer = null;
                } else {
                    decodedTextureBuffer = this.renderedBuffer;
                    this.renderedBuffer = null;
                }
            }
            return decodedTextureBuffer;
        }

        public boolean isWaitingForTexture() {
            boolean z10;
            synchronized (this.newFrameLock) {
                z10 = this.bufferToRender != null;
            }
            return z10;
        }

        @Override // org.webrtc.VideoSink
        public void onFrame(VideoFrame videoFrame) {
            synchronized (this.newFrameLock) {
                try {
                    if (this.renderedBuffer != null) {
                        MediaCodecVideoDecoder.logger.error("Unexpected onFrame() called while already holding a texture.");
                        throw new IllegalStateException("Already holding a texture.");
                    }
                    VideoFrame.Buffer buffer = videoFrame.getBuffer();
                    buffer.retain();
                    this.renderedBuffer = new DecodedTextureBuffer(buffer, this.bufferToRender.presentationTimeStampMs, this.bufferToRender.timeStampMs, this.bufferToRender.ntpTimeStampMs, this.bufferToRender.decodeTimeMs, SystemClock.elapsedRealtime() - this.bufferToRender.endDecodeTimeMs);
                    this.bufferToRender = null;
                    this.newFrameLock.notifyAll();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void release() {
            this.surfaceTextureHelper.stopListening();
            synchronized (this.newFrameLock) {
                try {
                    DecodedTextureBuffer decodedTextureBuffer = this.renderedBuffer;
                    if (decodedTextureBuffer != null) {
                        decodedTextureBuffer.getVideoFrameBuffer().release();
                        this.renderedBuffer = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.surfaceTextureHelper.dispose();
        }

        public void setSize(int i10, int i11) {
            this.surfaceTextureHelper.setTextureSize(i10, i11);
        }
    }

    private static class TimeStamps {
        private final long decodeStartTimeMs;
        private final long ntpTimeStampMs;
        private final long timeStampMs;

        public TimeStamps(long j10, long j11, long j12) {
            this.decodeStartTimeMs = j10;
            this.timeStampMs = j11;
            this.ntpTimeStampMs = j12;
        }
    }

    @CalledByNative
    MediaCodecVideoDecoder() {
    }

    private void MaybeRenderDecodedTextureBuffer() {
        if (this.dequeuedSurfaceOutputBuffers.isEmpty() || this.textureListener.isWaitingForTexture()) {
            return;
        }
        DecodedOutputBuffer decodedOutputBufferRemove = this.dequeuedSurfaceOutputBuffers.remove();
        this.textureListener.addBufferToRender(decodedOutputBufferRemove);
        this.mediaCodec.releaseOutputBuffer(decodedOutputBufferRemove.index, true);
    }

    private void checkOnMediaCodecThread() throws IllegalStateException {
        if (this.mediaCodecThread.getId() == Thread.currentThread().getId()) {
            return;
        }
        throw new IllegalStateException("MediaCodecVideoDecoder previously operated on " + this.mediaCodecThread + " but is now called on " + Thread.currentThread());
    }

    public static VideoDecoderFactory createFactory() {
        return new DefaultVideoDecoderFactory(new HwDecoderFactory());
    }

    @CalledByNativeUnchecked
    private int dequeueInputBuffer() {
        checkOnMediaCodecThread();
        try {
            return this.mediaCodec.dequeueInputBuffer(500000L);
        } catch (IllegalStateException e10) {
            logger.error("dequeueIntputBuffer failed", e10);
            return -2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00f4, code lost:
    
        r2 = new java.lang.StringBuilder("Unexpected size change. Configured ");
        r2.append(r22.width);
        r2.append("*");
        androidx.compose.ui.spatial.d.a(r2, r22.height, ". New ", r8, "*");
        r2.append(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0118, code lost:
    
        throw new java.lang.RuntimeException(r2.toString());
     */
    @androidx.annotation.q0
    @CalledByNativeUnchecked
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private DecodedOutputBuffer dequeueOutputBuffer(int i10) {
        long j10;
        int integer;
        int integer2;
        checkOnMediaCodecThread();
        if (this.decodeStartTimeMs.isEmpty()) {
            return null;
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        while (true) {
            int iDequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, TimeUnit.MILLISECONDS.toMicros(i10));
            if (iDequeueOutputBuffer == -3) {
                this.outputBuffers = this.mediaCodec.getOutputBuffers();
                com.sand.airdroid.y1.a(new StringBuilder("Decoder output buffers changed: "), this.outputBuffers.length, logger);
                if (this.hasDecodedFirstFrame) {
                    throw new RuntimeException("Unexpected output buffer change event.");
                }
            } else if (iDequeueOutputBuffer == -2) {
                MediaFormat outputFormat = this.mediaCodec.getOutputFormat();
                Logger logger2 = logger;
                logger2.debug("Decoder format changed: " + outputFormat.toString());
                if (outputFormat.containsKey("crop-left") && outputFormat.containsKey("crop-right") && outputFormat.containsKey("crop-bottom") && outputFormat.containsKey("crop-top")) {
                    integer = (outputFormat.getInteger("crop-right") + 1) - outputFormat.getInteger("crop-left");
                    integer2 = (outputFormat.getInteger("crop-bottom") + 1) - outputFormat.getInteger("crop-top");
                } else {
                    integer = outputFormat.getInteger("width");
                    integer2 = outputFormat.getInteger("height");
                }
                if (this.hasDecodedFirstFrame && (integer != this.width || integer2 != this.height)) {
                    break;
                }
                this.width = integer;
                this.height = integer2;
                TextureListener textureListener = this.textureListener;
                if (textureListener != null) {
                    textureListener.setSize(integer, integer2);
                }
                if (!useSurface() && outputFormat.containsKey("color-format")) {
                    this.colorFormat = outputFormat.getInteger("color-format");
                    logger2.debug("Color: 0x" + Integer.toHexString(this.colorFormat));
                    if (!supportedColorList.contains(Integer.valueOf(this.colorFormat))) {
                        throw new IllegalStateException("Non supported color format: " + this.colorFormat);
                    }
                }
                if (outputFormat.containsKey("stride")) {
                    this.stride = outputFormat.getInteger("stride");
                }
                if (outputFormat.containsKey("slice-height")) {
                    this.sliceHeight = outputFormat.getInteger("slice-height");
                }
                StringBuilder sb2 = new StringBuilder("Frame stride and slice height: ");
                sb2.append(this.stride);
                sb2.append(" x ");
                com.sand.airdroid.y1.a(sb2, this.sliceHeight, logger2);
                this.stride = Math.max(this.width, this.stride);
                this.sliceHeight = Math.max(this.height, this.sliceHeight);
            } else {
                if (iDequeueOutputBuffer == -1) {
                    return null;
                }
                this.hasDecodedFirstFrame = true;
                TimeStamps timeStampsRemove = this.decodeStartTimeMs.remove();
                long jElapsedRealtime = SystemClock.elapsedRealtime() - timeStampsRemove.decodeStartTimeMs;
                if (jElapsedRealtime > MAX_DECODE_TIME_MS) {
                    Logger logger3 = logger;
                    StringBuilder sbA = androidx.compose.runtime.snapshots.p0.a("Very high decode time: ", jElapsedRealtime, "ms. Q size: ");
                    sbA.append(this.decodeStartTimeMs.size());
                    sbA.append(". Might be caused by resuming H264 decoding after a pause.");
                    logger3.error(sbA.toString());
                    j10 = 200;
                } else {
                    j10 = jElapsedRealtime;
                }
                return new DecodedOutputBuffer(iDequeueOutputBuffer, bufferInfo.offset, bufferInfo.size, TimeUnit.MICROSECONDS.toMillis(bufferInfo.presentationTimeUs), timeStampsRemove.timeStampMs, timeStampsRemove.ntpTimeStampMs, j10, SystemClock.elapsedRealtime());
            }
        }
    }

    @androidx.annotation.q0
    @CalledByNativeUnchecked
    private DecodedTextureBuffer dequeueTextureBuffer(int i10) {
        checkOnMediaCodecThread();
        if (!useSurface()) {
            throw new IllegalStateException("dequeueTexture() called for byte buffer decoding.");
        }
        DecodedOutputBuffer decodedOutputBufferDequeueOutputBuffer = dequeueOutputBuffer(i10);
        if (decodedOutputBufferDequeueOutputBuffer != null) {
            this.dequeuedSurfaceOutputBuffers.add(decodedOutputBufferDequeueOutputBuffer);
        }
        MaybeRenderDecodedTextureBuffer();
        DecodedTextureBuffer decodedTextureBufferDequeueTextureBuffer = this.textureListener.dequeueTextureBuffer(i10);
        if (decodedTextureBufferDequeueTextureBuffer != null) {
            MaybeRenderDecodedTextureBuffer();
            return decodedTextureBufferDequeueTextureBuffer;
        }
        if (this.dequeuedSurfaceOutputBuffers.size() < Math.min(3, this.outputBuffers.length) && (i10 <= 0 || this.dequeuedSurfaceOutputBuffers.isEmpty())) {
            return null;
        }
        this.droppedFrames++;
        DecodedOutputBuffer decodedOutputBufferRemove = this.dequeuedSurfaceOutputBuffers.remove();
        if (i10 > 0) {
            logger.warn("Draining decoder. Dropping frame with TS: " + decodedOutputBufferRemove.presentationTimeStampMs + ". Total number of dropped frames: " + this.droppedFrames);
        } else {
            logger.warn("Too many output buffers " + this.dequeuedSurfaceOutputBuffers.size() + ". Dropping frame with TS: " + decodedOutputBufferRemove.presentationTimeStampMs + ". Total number of dropped frames: " + this.droppedFrames);
        }
        this.mediaCodec.releaseOutputBuffer(decodedOutputBufferRemove.index, false);
        return new DecodedTextureBuffer(null, decodedOutputBufferRemove.presentationTimeStampMs, decodedOutputBufferRemove.timeStampMs, decodedOutputBufferRemove.ntpTimeStampMs, decodedOutputBufferRemove.decodeTimeMs, SystemClock.elapsedRealtime() - decodedOutputBufferRemove.endDecodeTimeMs);
    }

    public static void disableH264HwCodec() {
        logger.warn("H.264 decoding is disabled by application.");
        hwDecoderDisabledTypes.add("video/avc");
    }

    public static void disableVp8HwCodec() {
        logger.warn("VP8 decoding is disabled by application.");
        hwDecoderDisabledTypes.add("video/x-vnd.on2.vp8");
    }

    public static void disableVp9HwCodec() {
        logger.warn("VP9 decoding is disabled by application.");
        hwDecoderDisabledTypes.add("video/x-vnd.on2.vp9");
    }

    public static void disposeEglContext() {
        EglBase eglBase2 = eglBase;
        if (eglBase2 != null) {
            eglBase2.release();
            eglBase = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ce, code lost:
    
        continue;
     */
    @androidx.annotation.q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static DecoderProperties findDecoder(String str, String[] strArr) {
        MediaCodecInfo codecInfoAt;
        com.codebutler.android_websockets.b.a("Trying to find HW decoder for mime ", str, logger);
        int i10 = 0;
        while (true) {
            String name = null;
            if (i10 >= MediaCodecList.getCodecCount()) {
                com.codebutler.android_websockets.b.a("No HW decoder found for mime ", str, logger);
                return null;
            }
            try {
                codecInfoAt = MediaCodecList.getCodecInfoAt(i10);
            } catch (IllegalArgumentException e10) {
                logger.error("Cannot retrieve decoder codec info", e10);
                codecInfoAt = null;
            }
            if (codecInfoAt != null && !codecInfoAt.isEncoder()) {
                String[] supportedTypes = codecInfoAt.getSupportedTypes();
                int length = supportedTypes.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        break;
                    }
                    if (supportedTypes[i11].equals(str)) {
                        name = codecInfoAt.getName();
                        break;
                    }
                    i11++;
                }
                if (name == null) {
                    continue;
                } else {
                    logger.debug("Found candidate decoder ".concat(name));
                    int length2 = strArr.length;
                    int i12 = 0;
                    while (true) {
                        if (i12 >= length2) {
                            break;
                        }
                        if (name.startsWith(strArr[i12])) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(str);
                                for (int i13 : capabilitiesForType.colorFormats) {
                                    logger.debug("   Color: 0x" + Integer.toHexString(i13));
                                }
                                Iterator<Integer> it = supportedColorList.iterator();
                                while (it.hasNext()) {
                                    int iIntValue = it.next().intValue();
                                    for (int i14 : capabilitiesForType.colorFormats) {
                                        if (i14 == iIntValue) {
                                            Logger logger2 = logger;
                                            StringBuilder sbA = androidx.appcompat.view.g.a("Found target decoder ", name, ". Color: 0x");
                                            sbA.append(Integer.toHexString(i14));
                                            logger2.debug(sbA.toString());
                                            return new DecoderProperties(name, i14);
                                        }
                                    }
                                }
                            } catch (IllegalArgumentException e11) {
                                logger.error("Cannot retrieve decoder capabilities", e11);
                            }
                        } else {
                            i12++;
                        }
                    }
                }
            }
            i10++;
        }
    }

    @CalledByNativeUnchecked
    private boolean initDecode(int i10, int i11, int i12) {
        String[] strArrSupportedH264HwCodecPrefixes;
        String str;
        SurfaceTextureHelper surfaceTextureHelperCreate;
        if (this.mediaCodecThread != null) {
            throw new RuntimeException("initDecode: Forgot to release()?");
        }
        if (i10 == 1) {
            strArrSupportedH264HwCodecPrefixes = supportedVp8HwCodecPrefixes();
            str = "video/x-vnd.on2.vp8";
        } else if (i10 == 2) {
            strArrSupportedH264HwCodecPrefixes = supportedVp9HwCodecPrefixes;
            str = "video/x-vnd.on2.vp9";
        } else {
            if (i10 != 4) {
                throw new RuntimeException(android.support.v4.media.a.a("initDecode: Non-supported codec ", i10));
            }
            strArrSupportedH264HwCodecPrefixes = supportedH264HwCodecPrefixes();
            str = "video/avc";
        }
        DecoderProperties decoderPropertiesFindDecoder = findDecoder(str, strArrSupportedH264HwCodecPrefixes);
        if (decoderPropertiesFindDecoder == null) {
            throw new RuntimeException(android.support.v4.media.a.a("Cannot find HW decoder for ", i10));
        }
        Logger logger2 = logger;
        StringBuilder sbA = androidx.camera.camera2.internal.i1.a("Java initDecode: ", i10, " : ", i11, " x ");
        sbA.append(i12);
        sbA.append(". Color: 0x");
        sbA.append(Integer.toHexString(decoderPropertiesFindDecoder.colorFormat));
        sbA.append(". Use Surface: ");
        com.sand.airdroid.audio.c.a(sbA, useSurface(), logger2);
        runningInstance = this;
        this.mediaCodecThread = Thread.currentThread();
        try {
            this.width = i11;
            this.height = i12;
            this.stride = i11;
            this.sliceHeight = i12;
            if (useSurface() && (surfaceTextureHelperCreate = SurfaceTextureHelper.create("Decoder SurfaceTextureHelper", eglBase.getEglBaseContext())) != null) {
                TextureListener textureListener = new TextureListener(surfaceTextureHelperCreate);
                this.textureListener = textureListener;
                textureListener.setSize(i11, i12);
                this.surface = new Surface(surfaceTextureHelperCreate.getSurfaceTexture());
            }
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, i11, i12);
            if (!useSurface()) {
                mediaFormatCreateVideoFormat.setInteger("color-format", decoderPropertiesFindDecoder.colorFormat);
            }
            logger2.debug("  Format: " + mediaFormatCreateVideoFormat);
            MediaCodec mediaCodecCreateByCodecName = MediaCodecVideoEncoder.createByCodecName(decoderPropertiesFindDecoder.codecName);
            this.mediaCodec = mediaCodecCreateByCodecName;
            if (mediaCodecCreateByCodecName == null) {
                logger2.error("Can not create media decoder");
                return false;
            }
            mediaCodecCreateByCodecName.configure(mediaFormatCreateVideoFormat, this.surface, (MediaCrypto) null, 0);
            this.mediaCodec.start();
            this.colorFormat = decoderPropertiesFindDecoder.colorFormat;
            this.outputBuffers = this.mediaCodec.getOutputBuffers();
            this.inputBuffers = this.mediaCodec.getInputBuffers();
            this.decodeStartTimeMs.clear();
            this.hasDecodedFirstFrame = false;
            this.dequeuedSurfaceOutputBuffers.clear();
            this.droppedFrames = 0;
            logger2.debug("Input buffers: " + this.inputBuffers.length + ". Output buffers: " + this.outputBuffers.length);
            return true;
        } catch (IllegalStateException e10) {
            logger.error("initDecode failed", e10);
            return false;
        }
    }

    public static boolean isH264HighProfileHwSupported() {
        if (hwDecoderDisabledTypes.contains("video/avc")) {
            return false;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (findDecoder("video/avc", new String[]{"OMX.qcom."}) == null && findDecoder("video/avc", new String[]{"OMX.Exynos."}) == null) {
            return i10 >= 27 && findDecoder("video/avc", new String[]{"OMX.MTK."}) != null;
        }
        return true;
    }

    public static boolean isH264HwSupported() {
        return (hwDecoderDisabledTypes.contains("video/avc") || findDecoder("video/avc", supportedH264HwCodecPrefixes()) == null) ? false : true;
    }

    public static boolean isVp8HwSupported() {
        return (hwDecoderDisabledTypes.contains("video/x-vnd.on2.vp8") || findDecoder("video/x-vnd.on2.vp8", supportedVp8HwCodecPrefixes()) == null) ? false : true;
    }

    public static boolean isVp9HwSupported() {
        return (hwDecoderDisabledTypes.contains("video/x-vnd.on2.vp9") || findDecoder("video/x-vnd.on2.vp9", supportedVp9HwCodecPrefixes) == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeCreateDecoder(String str, boolean z10);

    public static void printStackTrace() {
        Thread thread;
        MediaCodecVideoDecoder mediaCodecVideoDecoder = runningInstance;
        if (mediaCodecVideoDecoder == null || (thread = mediaCodecVideoDecoder.mediaCodecThread) == null) {
            return;
        }
        StackTraceElement[] stackTrace = thread.getStackTrace();
        if (stackTrace.length > 0) {
            logger.debug("MediaCodecVideoDecoder stacks trace:");
            for (StackTraceElement stackTraceElement : stackTrace) {
                logger.debug(stackTraceElement.toString());
            }
        }
    }

    @CalledByNativeUnchecked
    private boolean queueInputBuffer(int i10, int i11, long j10, long j11, long j12) {
        checkOnMediaCodecThread();
        try {
            this.inputBuffers[i10].position(0);
            this.inputBuffers[i10].limit(i11);
            this.decodeStartTimeMs.add(new TimeStamps(SystemClock.elapsedRealtime(), j11, j12));
            this.mediaCodec.queueInputBuffer(i10, 0, i11, j10, 0);
            return true;
        } catch (IllegalStateException e10) {
            logger.error("decode failed", e10);
            return false;
        }
    }

    @CalledByNativeUnchecked
    private void release() {
        Logger logger2 = logger;
        com.sand.airdroid.y1.a(new StringBuilder("Java releaseDecoder. Total number of dropped frames: "), this.droppedFrames, logger2);
        checkOnMediaCodecThread();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        new Thread(new Runnable() { // from class: org.webrtc.MediaCodecVideoDecoder.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    MediaCodecVideoDecoder.logger.debug("Java releaseDecoder on release thread");
                    MediaCodecVideoDecoder.this.mediaCodec.stop();
                    MediaCodecVideoDecoder.this.mediaCodec.release();
                    MediaCodecVideoDecoder.logger.debug("Java releaseDecoder on release thread done");
                } catch (Exception e10) {
                    MediaCodecVideoDecoder.logger.error("Media decoder release failed", e10);
                }
                countDownLatch.countDown();
            }
        }).start();
        if (!ThreadUtils.awaitUninterruptibly(countDownLatch, 5000L)) {
            logger2.error("Media decoder release timeout");
            codecErrors++;
            if (errorCallback != null) {
                logger2.error("Invoke codec error callback. Errors: " + codecErrors);
                errorCallback.onMediaCodecVideoDecoderCriticalError(codecErrors);
            }
        }
        this.mediaCodec = null;
        this.mediaCodecThread = null;
        runningInstance = null;
        if (useSurface()) {
            this.surface.release();
            this.surface = null;
            this.textureListener.release();
        }
        logger2.debug("Java releaseDecoder done");
    }

    @CalledByNativeUnchecked
    private void reset(int i10, int i11) {
        if (this.mediaCodecThread == null || this.mediaCodec == null) {
            throw new RuntimeException("Incorrect reset call for non-initialized decoder.");
        }
        logger.debug("Java reset: " + i10 + " x " + i11);
        this.mediaCodec.flush();
        this.width = i10;
        this.height = i11;
        TextureListener textureListener = this.textureListener;
        if (textureListener != null) {
            textureListener.setSize(i10, i11);
        }
        this.decodeStartTimeMs.clear();
        this.dequeuedSurfaceOutputBuffers.clear();
        this.hasDecodedFirstFrame = false;
        this.droppedFrames = 0;
    }

    @CalledByNativeUnchecked
    private void returnDecodedOutputBuffer(int i10) throws IllegalStateException {
        checkOnMediaCodecThread();
        if (useSurface()) {
            throw new IllegalStateException("returnDecodedOutputBuffer() called for surface decoding.");
        }
        this.mediaCodec.releaseOutputBuffer(i10, false);
    }

    public static void setEglContext(EglBase.Context context) {
        if (eglBase != null) {
            logger.warn("Egl context already set.");
            eglBase.release();
        }
        eglBase = EglBase.create(context);
    }

    public static void setErrorCallback(MediaCodecVideoDecoderErrorCallback mediaCodecVideoDecoderErrorCallback) {
        logger.debug("Set error callback");
        errorCallback = mediaCodecVideoDecoderErrorCallback;
    }

    private static final String[] supportedH264HwCodecPrefixes() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("OMX.qcom.");
        arrayList.add("OMX.Intel.");
        arrayList.add("OMX.Exynos.");
        if (Build.VERSION.SDK_INT >= 27) {
            arrayList.add("OMX.MTK.");
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    private static final String[] supportedVp8HwCodecPrefixes() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("OMX.qcom.");
        arrayList.add("OMX.Nvidia.");
        arrayList.add("OMX.Exynos.");
        arrayList.add("OMX.Intel.");
        arrayList.add("OMX.MTK.");
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    static boolean useSurface() {
        return eglBase != null;
    }

    @CalledByNative
    int getColorFormat() {
        return this.colorFormat;
    }

    @CalledByNative
    int getHeight() {
        return this.height;
    }

    @CalledByNative
    ByteBuffer[] getInputBuffers() {
        return this.inputBuffers;
    }

    @CalledByNative
    ByteBuffer[] getOutputBuffers() {
        return this.outputBuffers;
    }

    @CalledByNative
    int getSliceHeight() {
        return this.sliceHeight;
    }

    @CalledByNative
    int getStride() {
        return this.stride;
    }

    @CalledByNative
    int getWidth() {
        return this.width;
    }
}