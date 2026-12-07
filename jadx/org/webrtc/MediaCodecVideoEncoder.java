package org.webrtc;

import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.view.Surface;
import androidx.camera.camera2.internal.o3;
import com.sand.airdroid.i2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.apache.log4j.Logger;
import org.webrtc.EglBase;
import org.webrtc.EglBase14;
import org.webrtc.VideoFrame;

/* JADX INFO: loaded from: classes8.dex */
@TargetApi(19)
@Deprecated
public class MediaCodecVideoEncoder {
    private static final int BITRATE_ADJUSTMENT_FPS = 30;
    private static final double BITRATE_CORRECTION_MAX_SCALE = 4.0d;
    private static final double BITRATE_CORRECTION_SEC = 3.0d;
    private static final int BITRATE_CORRECTION_STEPS = 20;
    private static final int COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m = 2141391876;
    private static final int DEQUEUE_TIMEOUT = 0;
    private static final String[] H264_HW_EXCEPTION_MODELS;
    private static final int MAXIMUM_INITIAL_FPS = 30;
    private static final int MEDIA_CODEC_RELEASE_TIMEOUT_MS = 5000;
    private static final long QCOM_VP8_KEY_FRAME_INTERVAL_ANDROID_L_MS = 15000;
    private static final long QCOM_VP8_KEY_FRAME_INTERVAL_ANDROID_M_MS = 20000;
    private static final long QCOM_VP8_KEY_FRAME_INTERVAL_ANDROID_N_MS = 15000;
    private static final int VIDEO_AVCLevel3 = 256;
    private static final int VIDEO_AVCProfileHigh = 8;
    private static final int VIDEO_ControlRateConstant = 2;
    private static int codecErrors;

    @androidx.annotation.q0
    private static MediaCodecVideoEncoderErrorCallback errorCallback;
    private static final MediaCodecProperties exynosH264HighProfileHwProperties;
    private static final MediaCodecProperties exynosH264HwProperties;
    private static final MediaCodecProperties exynosVp8HwProperties;
    private static final MediaCodecProperties exynosVp9HwProperties;
    private static final MediaCodecProperties[] h264HighProfileHwList;
    private static final MediaCodecProperties intelVp8HwProperties;
    private static final MediaCodecProperties mediatekH264HwProperties;
    private static final MediaCodecProperties qcomH264HwProperties;
    private static final MediaCodecProperties qcomVp8HwProperties;
    private static final MediaCodecProperties qcomVp9HwProperties;

    @androidx.annotation.q0
    private static MediaCodecVideoEncoder runningInstance;

    @androidx.annotation.q0
    private static EglBase staticEglBase;
    private static final int[] supportedColorList;
    private static final int[] supportedSurfaceColorList;
    private static final MediaCodecProperties[] vp9HwList;
    private double bitrateAccumulator;
    private double bitrateAccumulatorMax;
    private int bitrateAdjustmentScaleExp;
    private BitrateAdjustmentType bitrateAdjustmentType = BitrateAdjustmentType.NO_ADJUSTMENT;
    private double bitrateObservationTimeMs;
    private int colorFormat;

    @androidx.annotation.q0
    private ByteBuffer configData;

    @androidx.annotation.q0
    private GlRectDrawer drawer;

    @androidx.annotation.q0
    private EglBase14 eglBase;
    private long forcedKeyFrameMs;
    private int height;

    @androidx.annotation.q0
    private Surface inputSurface;
    private long lastKeyFrameMs;

    @androidx.annotation.q0
    private MediaCodec mediaCodec;

    @androidx.annotation.q0
    private Thread mediaCodecThread;
    private ByteBuffer[] outputBuffers;
    private int profile;
    private int targetBitrateBps;
    private int targetFps;
    private int type;
    private int width;
    private static final String VP9_MIME_TYPE = "video/x-vnd.on2.vp9";
    private static final String TAG = "MediaCodecVideoEncoder";
    private static final String H264_MIME_TYPE = "video/avc";
    private static final String VP8_MIME_TYPE = "video/x-vnd.on2.vp8";
    private static final Logger logger = Logger.getLogger("MediaCodecVideoEncoder");
    private static Set<String> hwEncoderDisabledTypes = new HashSet();

    /* JADX INFO: renamed from: org.webrtc.MediaCodecVideoEncoder$1CaughtException, reason: invalid class name */
    class C1CaughtException {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Exception f118020e;

        C1CaughtException() {
        }
    }

    public enum BitrateAdjustmentType {
        NO_ADJUSTMENT,
        FRAMERATE_ADJUSTMENT,
        DYNAMIC_ADJUSTMENT
    }

    public static class EncoderProperties {
        public final BitrateAdjustmentType bitrateAdjustmentType;
        public final String codecName;
        public final int colorFormat;

        public EncoderProperties(String str, int i10, BitrateAdjustmentType bitrateAdjustmentType) {
            this.codecName = str;
            this.colorFormat = i10;
            this.bitrateAdjustmentType = bitrateAdjustmentType;
        }
    }

    public enum H264Profile {
        CONSTRAINED_BASELINE(0),
        BASELINE(1),
        MAIN(2),
        CONSTRAINED_HIGH(3),
        HIGH(4);

        private final int value;

        H264Profile(int i10) {
            this.value = i10;
        }

        public int getValue() {
            return this.value;
        }
    }

    static class HwEncoderFactory implements VideoEncoderFactory {
        private final VideoCodecInfo[] supportedHardwareCodecs = getSupportedHardwareCodecs();

        HwEncoderFactory() {
        }

        private static VideoCodecInfo[] getSupportedHardwareCodecs() {
            ArrayList arrayList = new ArrayList();
            if (MediaCodecVideoEncoder.isVp8HwSupported()) {
                MediaCodecVideoEncoder.logger.debug("VP8 HW Encoder supported.");
                arrayList.add(new VideoCodecInfo("VP8", new HashMap()));
            }
            if (MediaCodecVideoEncoder.isVp9HwSupported()) {
                MediaCodecVideoEncoder.logger.debug("VP9 HW Encoder supported.");
                arrayList.add(new VideoCodecInfo("VP9", new HashMap()));
            }
            if (MediaCodecVideoDecoder.isH264HighProfileHwSupported()) {
                MediaCodecVideoEncoder.logger.debug("H.264 High Profile HW Encoder supported.");
                arrayList.add(H264Utils.DEFAULT_H264_HIGH_PROFILE_CODEC);
            }
            if (MediaCodecVideoEncoder.isH264HwSupported()) {
                MediaCodecVideoEncoder.logger.debug("H.264 HW Encoder supported.");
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

        @Override // org.webrtc.VideoEncoderFactory
        @androidx.annotation.q0
        public VideoEncoder createEncoder(final VideoCodecInfo videoCodecInfo) {
            if (!isCodecSupported(this.supportedHardwareCodecs, videoCodecInfo)) {
                i2.a(new StringBuilder("No HW video encoder for codec "), videoCodecInfo.name, MediaCodecVideoEncoder.logger);
                return null;
            }
            MediaCodecVideoEncoder.logger.debug("Create HW video encoder for " + videoCodecInfo.name);
            return new WrappedNativeVideoEncoder() { // from class: org.webrtc.MediaCodecVideoEncoder.HwEncoderFactory.1
                @Override // org.webrtc.WrappedNativeVideoEncoder, org.webrtc.VideoEncoder
                public long createNative(long j10) {
                    return MediaCodecVideoEncoder.nativeCreateEncoder(videoCodecInfo, MediaCodecVideoEncoder.staticEglBase instanceof EglBase14);
                }

                @Override // org.webrtc.WrappedNativeVideoEncoder, org.webrtc.VideoEncoder
                public boolean isHardwareEncoder() {
                    return true;
                }
            };
        }

        @Override // org.webrtc.VideoEncoderFactory
        public VideoCodecInfo[] getSupportedCodecs() {
            return this.supportedHardwareCodecs;
        }
    }

    private static class MediaCodecProperties {
        public final BitrateAdjustmentType bitrateAdjustmentType;
        public final String codecPrefix;
        public final int minSdk;

        MediaCodecProperties(String str, int i10, BitrateAdjustmentType bitrateAdjustmentType) {
            this.codecPrefix = str;
            this.minSdk = i10;
            this.bitrateAdjustmentType = bitrateAdjustmentType;
        }
    }

    public interface MediaCodecVideoEncoderErrorCallback {
        void onMediaCodecVideoEncoderCriticalError(int i10);
    }

    static class OutputBufferInfo {
        public final ByteBuffer buffer;
        public final int index;
        public final boolean isKeyFrame;
        public final long presentationTimestampUs;

        public OutputBufferInfo(int i10, ByteBuffer byteBuffer, boolean z10, long j10) {
            this.index = i10;
            this.buffer = byteBuffer;
            this.isKeyFrame = z10;
            this.presentationTimestampUs = j10;
        }

        @CalledByNative("OutputBufferInfo")
        ByteBuffer getBuffer() {
            return this.buffer;
        }

        @CalledByNative("OutputBufferInfo")
        int getIndex() {
            return this.index;
        }

        @CalledByNative("OutputBufferInfo")
        long getPresentationTimestampUs() {
            return this.presentationTimestampUs;
        }

        @CalledByNative("OutputBufferInfo")
        boolean isKeyFrame() {
            return this.isKeyFrame;
        }
    }

    static {
        BitrateAdjustmentType bitrateAdjustmentType = BitrateAdjustmentType.NO_ADJUSTMENT;
        qcomVp8HwProperties = new MediaCodecProperties("OMX.qcom.", 19, bitrateAdjustmentType);
        exynosVp8HwProperties = new MediaCodecProperties("OMX.Exynos.", 23, BitrateAdjustmentType.DYNAMIC_ADJUSTMENT);
        intelVp8HwProperties = new MediaCodecProperties("OMX.Intel.", 21, bitrateAdjustmentType);
        MediaCodecProperties mediaCodecProperties = new MediaCodecProperties("OMX.qcom.", 24, bitrateAdjustmentType);
        qcomVp9HwProperties = mediaCodecProperties;
        BitrateAdjustmentType bitrateAdjustmentType2 = BitrateAdjustmentType.FRAMERATE_ADJUSTMENT;
        MediaCodecProperties mediaCodecProperties2 = new MediaCodecProperties("OMX.Exynos.", 24, bitrateAdjustmentType2);
        exynosVp9HwProperties = mediaCodecProperties2;
        vp9HwList = new MediaCodecProperties[]{mediaCodecProperties, mediaCodecProperties2};
        qcomH264HwProperties = new MediaCodecProperties("OMX.qcom.", 19, bitrateAdjustmentType);
        exynosH264HwProperties = new MediaCodecProperties("OMX.Exynos.", 21, bitrateAdjustmentType2);
        mediatekH264HwProperties = new MediaCodecProperties("OMX.MTK.", 27, bitrateAdjustmentType2);
        MediaCodecProperties mediaCodecProperties3 = new MediaCodecProperties("OMX.Exynos.", 23, bitrateAdjustmentType2);
        exynosH264HighProfileHwProperties = mediaCodecProperties3;
        h264HighProfileHwList = new MediaCodecProperties[]{mediaCodecProperties3};
        H264_HW_EXCEPTION_MODELS = new String[]{"SAMSUNG-SGH-I337", "Nexus 7", "Nexus 4"};
        supportedColorList = new int[]{19, 21, 2141391872, COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m};
        supportedSurfaceColorList = new int[]{2130708361};
    }

    @CalledByNative
    MediaCodecVideoEncoder() {
    }

    private void checkOnMediaCodecThread() {
        if (this.mediaCodecThread.getId() == Thread.currentThread().getId()) {
            return;
        }
        throw new RuntimeException("MediaCodecVideoEncoder previously operated on " + this.mediaCodecThread + " but is now called on " + Thread.currentThread());
    }

    @androidx.annotation.q0
    static MediaCodec createByCodecName(String str) {
        try {
            return MediaCodec.createByCodecName(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static VideoEncoderFactory createFactory() {
        return new DefaultVideoEncoderFactory(new HwEncoderFactory());
    }

    public static void disableH264HwCodec() {
        logger.warn("H.264 encoding is disabled by application.");
        hwEncoderDisabledTypes.add("video/avc");
    }

    public static void disableVp8HwCodec() {
        logger.warn("VP8 encoding is disabled by application.");
        hwEncoderDisabledTypes.add("video/x-vnd.on2.vp8");
    }

    public static void disableVp9HwCodec() {
        logger.warn("VP9 encoding is disabled by application.");
        hwEncoderDisabledTypes.add("video/x-vnd.on2.vp9");
    }

    public static void disposeEglContext() {
        EglBase eglBase = staticEglBase;
        if (eglBase != null) {
            eglBase.release();
            staticEglBase = null;
        }
    }

    @androidx.annotation.q0
    private static EncoderProperties findHwEncoder(String str, MediaCodecProperties[] mediaCodecPropertiesArr, int[] iArr) {
        MediaCodecInfo codecInfoAt;
        String name;
        boolean z10;
        if (str.equals("video/avc")) {
            List listAsList = Arrays.asList(H264_HW_EXCEPTION_MODELS);
            String str2 = Build.MODEL;
            if (listAsList.contains(str2)) {
                logger.warn("Model: " + str2 + " has black listed H.264 encoder.");
                return null;
            }
        }
        for (int i10 = 0; i10 < MediaCodecList.getCodecCount(); i10++) {
            try {
                codecInfoAt = MediaCodecList.getCodecInfoAt(i10);
            } catch (IllegalArgumentException e10) {
                logger.error("Cannot retrieve encoder codec info", e10);
                codecInfoAt = null;
            }
            if (codecInfoAt != null && codecInfoAt.isEncoder()) {
                String[] supportedTypes = codecInfoAt.getSupportedTypes();
                int length = supportedTypes.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        name = null;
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
                    logger.debug("Found candidate encoder ".concat(name));
                    BitrateAdjustmentType bitrateAdjustmentType = BitrateAdjustmentType.NO_ADJUSTMENT;
                    int length2 = mediaCodecPropertiesArr.length;
                    int i12 = 0;
                    while (true) {
                        if (i12 >= length2) {
                            z10 = false;
                            break;
                        }
                        MediaCodecProperties mediaCodecProperties = mediaCodecPropertiesArr[i12];
                        if (name.startsWith(mediaCodecProperties.codecPrefix)) {
                            int i13 = Build.VERSION.SDK_INT;
                            if (i13 < mediaCodecProperties.minSdk) {
                                logger.debug("Codec " + name + " is disabled due to SDK version " + i13);
                            } else {
                                BitrateAdjustmentType bitrateAdjustmentType2 = mediaCodecProperties.bitrateAdjustmentType;
                                if (bitrateAdjustmentType2 != BitrateAdjustmentType.NO_ADJUSTMENT) {
                                    logger.debug("Codec " + name + " requires bitrate adjustment: " + bitrateAdjustmentType2);
                                    bitrateAdjustmentType = bitrateAdjustmentType2;
                                }
                                z10 = true;
                            }
                        }
                        i12++;
                    }
                    if (z10) {
                        try {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(str);
                            for (int i14 : capabilitiesForType.colorFormats) {
                                logger.debug("   Color: 0x" + Integer.toHexString(i14));
                            }
                            for (int i15 : iArr) {
                                for (int i16 : capabilitiesForType.colorFormats) {
                                    if (i16 == i15) {
                                        Logger logger2 = logger;
                                        StringBuilder sbA = androidx.constraintlayout.core.parser.b.a("Found target encoder for mime ", str, " : ", name, ". Color: 0x");
                                        sbA.append(Integer.toHexString(i16));
                                        sbA.append(". Bitrate adjustment: ");
                                        sbA.append(bitrateAdjustmentType);
                                        logger2.debug(sbA.toString());
                                        return new EncoderProperties(name, i16, bitrateAdjustmentType);
                                    }
                                }
                            }
                        } catch (IllegalArgumentException e11) {
                            logger.error("Cannot retrieve encoder capabilities", e11);
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    private double getBitrateScale(int i10) {
        return Math.pow(BITRATE_CORRECTION_MAX_SCALE, ((double) i10) / 20.0d);
    }

    @androidx.annotation.q0
    static EglBase.Context getEglContext() {
        EglBase eglBase = staticEglBase;
        if (eglBase == null) {
            return null;
        }
        return eglBase.getEglBaseContext();
    }

    private static final MediaCodecProperties[] h264HwList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(qcomH264HwProperties);
        arrayList.add(exynosH264HwProperties);
        arrayList.add(mediatekH264HwProperties);
        return (MediaCodecProperties[]) arrayList.toArray(new MediaCodecProperties[arrayList.size()]);
    }

    public static boolean isH264HighProfileHwSupported() {
        return (hwEncoderDisabledTypes.contains("video/avc") || findHwEncoder("video/avc", h264HighProfileHwList, supportedColorList) == null) ? false : true;
    }

    public static boolean isH264HwSupported() {
        return (hwEncoderDisabledTypes.contains("video/avc") || findHwEncoder("video/avc", h264HwList(), supportedColorList) == null) ? false : true;
    }

    public static boolean isH264HwSupportedUsingTextures() {
        return (hwEncoderDisabledTypes.contains("video/avc") || findHwEncoder("video/avc", h264HwList(), supportedSurfaceColorList) == null) ? false : true;
    }

    @CalledByNative
    static boolean isTextureBuffer(VideoFrame.Buffer buffer) {
        return buffer instanceof VideoFrame.TextureBuffer;
    }

    public static boolean isVp8HwSupported() {
        return (hwEncoderDisabledTypes.contains("video/x-vnd.on2.vp8") || findHwEncoder("video/x-vnd.on2.vp8", vp8HwList(), supportedColorList) == null) ? false : true;
    }

    public static boolean isVp8HwSupportedUsingTextures() {
        return (hwEncoderDisabledTypes.contains("video/x-vnd.on2.vp8") || findHwEncoder("video/x-vnd.on2.vp8", vp8HwList(), supportedSurfaceColorList) == null) ? false : true;
    }

    public static boolean isVp9HwSupported() {
        return (hwEncoderDisabledTypes.contains("video/x-vnd.on2.vp9") || findHwEncoder("video/x-vnd.on2.vp9", vp9HwList, supportedColorList) == null) ? false : true;
    }

    public static boolean isVp9HwSupportedUsingTextures() {
        return (hwEncoderDisabledTypes.contains("video/x-vnd.on2.vp9") || findHwEncoder("video/x-vnd.on2.vp9", vp9HwList, supportedSurfaceColorList) == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeCreateEncoder(VideoCodecInfo videoCodecInfo, boolean z10);

    private static native void nativeFillInputBuffer(long j10, int i10, ByteBuffer byteBuffer, int i11, ByteBuffer byteBuffer2, int i12, ByteBuffer byteBuffer3, int i13);

    public static void printStackTrace() {
        Thread thread;
        MediaCodecVideoEncoder mediaCodecVideoEncoder = runningInstance;
        if (mediaCodecVideoEncoder == null || (thread = mediaCodecVideoEncoder.mediaCodecThread) == null) {
            return;
        }
        StackTraceElement[] stackTrace = thread.getStackTrace();
        if (stackTrace.length > 0) {
            logger.debug("MediaCodecVideoEncoder stacks trace:");
            for (StackTraceElement stackTraceElement : stackTrace) {
                logger.debug(stackTraceElement.toString());
            }
        }
    }

    private void reportEncodedFrame(int i10) {
        int i11 = this.targetFps;
        if (i11 == 0 || this.bitrateAdjustmentType != BitrateAdjustmentType.DYNAMIC_ADJUSTMENT) {
            return;
        }
        double d10 = (((double) i10) - (((double) this.targetBitrateBps) / (((double) i11) * 8.0d))) + this.bitrateAccumulator;
        this.bitrateAccumulator = d10;
        this.bitrateObservationTimeMs = (1000.0d / ((double) i11)) + this.bitrateObservationTimeMs;
        double d11 = this.bitrateAccumulatorMax * 3.0d;
        double dMin = Math.min(d10, d11);
        this.bitrateAccumulator = dMin;
        this.bitrateAccumulator = Math.max(dMin, -d11);
        if (this.bitrateObservationTimeMs > 3000.0d) {
            Logger logger2 = logger;
            StringBuilder sb2 = new StringBuilder("Acc: ");
            sb2.append((int) this.bitrateAccumulator);
            sb2.append(". Max: ");
            sb2.append((int) this.bitrateAccumulatorMax);
            sb2.append(". ExpScale: ");
            com.sand.airdroid.y1.a(sb2, this.bitrateAdjustmentScaleExp, logger2);
            double d12 = this.bitrateAccumulator;
            double d13 = this.bitrateAccumulatorMax;
            if (d12 <= d13) {
                if (d12 < (-d13)) {
                    this.bitrateAdjustmentScaleExp += (int) (((-d12) / d13) + 0.5d);
                    this.bitrateAccumulator = -d13;
                }
                this.bitrateObservationTimeMs = 0.0d;
            }
            this.bitrateAdjustmentScaleExp -= (int) ((d12 / d13) + 0.5d);
            this.bitrateAccumulator = d13;
            int iMin = Math.min(this.bitrateAdjustmentScaleExp, 20);
            this.bitrateAdjustmentScaleExp = iMin;
            this.bitrateAdjustmentScaleExp = Math.max(iMin, -20);
            logger2.debug("Adjusting bitrate scale to " + this.bitrateAdjustmentScaleExp + ". Value: " + getBitrateScale(this.bitrateAdjustmentScaleExp));
            setRates(this.targetBitrateBps / 1000, this.targetFps);
            this.bitrateObservationTimeMs = 0.0d;
        }
    }

    public static void setEglContext(EglBase.Context context) {
        if (staticEglBase != null) {
            logger.warn("Egl context already set.");
            staticEglBase.release();
        }
        staticEglBase = EglBase.create(context);
    }

    public static void setErrorCallback(MediaCodecVideoEncoderErrorCallback mediaCodecVideoEncoderErrorCallback) {
        logger.debug("Set error callback");
        errorCallback = mediaCodecVideoEncoderErrorCallback;
    }

    @CalledByNativeUnchecked
    private boolean setRates(int i10, int i11) {
        checkOnMediaCodecThread();
        int bitrateScale = i10 * 1000;
        BitrateAdjustmentType bitrateAdjustmentType = this.bitrateAdjustmentType;
        BitrateAdjustmentType bitrateAdjustmentType2 = BitrateAdjustmentType.DYNAMIC_ADJUSTMENT;
        if (bitrateAdjustmentType == bitrateAdjustmentType2) {
            double d10 = bitrateScale;
            this.bitrateAccumulatorMax = d10 / 8.0d;
            int i12 = this.targetBitrateBps;
            if (i12 > 0 && bitrateScale < i12) {
                this.bitrateAccumulator = (this.bitrateAccumulator * d10) / ((double) i12);
            }
        }
        this.targetBitrateBps = bitrateScale;
        this.targetFps = i11;
        if (bitrateAdjustmentType == BitrateAdjustmentType.FRAMERATE_ADJUSTMENT && i11 > 0) {
            bitrateScale = (i10 * 30000) / i11;
            Logger logger2 = logger;
            StringBuilder sbA = o3.a("setRates: ", i10, " -> ");
            sbA.append(bitrateScale / 1000);
            sbA.append(" kbps. Fps: ");
            com.sand.airdroid.y1.a(sbA, this.targetFps, logger2);
        } else if (bitrateAdjustmentType == bitrateAdjustmentType2) {
            Logger logger3 = logger;
            StringBuilder sbA2 = o3.a("setRates: ", i10, " kbps. Fps: ");
            sbA2.append(this.targetFps);
            sbA2.append(". ExpScale: ");
            com.sand.airdroid.y1.a(sbA2, this.bitrateAdjustmentScaleExp, logger3);
            int i13 = this.bitrateAdjustmentScaleExp;
            if (i13 != 0) {
                bitrateScale = (int) (((double) bitrateScale) * getBitrateScale(i13));
            }
        } else {
            com.sand.airdroid.y1.a(o3.a("setRates: ", i10, " kbps. Fps: "), this.targetFps, logger);
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("video-bitrate", bitrateScale);
            this.mediaCodec.setParameters(bundle);
            return true;
        } catch (IllegalStateException e10) {
            logger.error("setRates failed", e10);
            return false;
        }
    }

    @androidx.annotation.q0
    public static EncoderProperties vp8HwEncoderProperties() {
        if (hwEncoderDisabledTypes.contains("video/x-vnd.on2.vp8")) {
            return null;
        }
        return findHwEncoder("video/x-vnd.on2.vp8", vp8HwList(), supportedColorList);
    }

    private static MediaCodecProperties[] vp8HwList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(qcomVp8HwProperties);
        arrayList.add(exynosVp8HwProperties);
        arrayList.add(intelVp8HwProperties);
        return (MediaCodecProperties[]) arrayList.toArray(new MediaCodecProperties[arrayList.size()]);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void checkKeyFrameRequired(boolean z10, long j10) {
        boolean z11;
        long j11 = (j10 + 500) / 1000;
        if (this.lastKeyFrameMs < 0) {
            this.lastKeyFrameMs = j11;
        }
        if (!z10) {
            long j12 = this.forcedKeyFrameMs;
            z11 = j12 > 0 && j11 > this.lastKeyFrameMs + j12;
        }
        if (z10 || z11) {
            if (z10) {
                logger.debug("Sync frame request");
            } else {
                logger.debug("Sync frame forced");
            }
            Bundle bundle = new Bundle();
            bundle.putInt("request-sync", 0);
            this.mediaCodec.setParameters(bundle);
            this.lastKeyFrameMs = j11;
        }
    }

    @CalledByNativeUnchecked
    int dequeueInputBuffer() {
        checkOnMediaCodecThread();
        try {
            return this.mediaCodec.dequeueInputBuffer(0L);
        } catch (IllegalStateException e10) {
            logger.error("dequeueIntputBuffer failed", e10);
            return -2;
        }
    }

    @androidx.annotation.q0
    @CalledByNativeUnchecked
    OutputBufferInfo dequeueOutputBuffer() {
        checkOnMediaCodecThread();
        try {
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            int iDequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer >= 0 && (bufferInfo.flags & 2) != 0) {
                logger.debug("Config frame generated. Offset: " + bufferInfo.offset + ". Size: " + bufferInfo.size);
                this.configData = ByteBuffer.allocateDirect(bufferInfo.size);
                this.outputBuffers[iDequeueOutputBuffer].position(bufferInfo.offset);
                this.outputBuffers[iDequeueOutputBuffer].limit(bufferInfo.offset + bufferInfo.size);
                this.configData.put(this.outputBuffers[iDequeueOutputBuffer]);
                String str = "";
                int i10 = 0;
                while (true) {
                    int i11 = bufferInfo.size;
                    if (i11 >= 8) {
                        i11 = 8;
                    }
                    if (i10 >= i11) {
                        break;
                    }
                    str = str + Integer.toHexString(this.configData.get(i10) & 255) + " ";
                    i10++;
                }
                logger.debug(str);
                this.mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                iDequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            }
            if (iDequeueOutputBuffer < 0) {
                if (iDequeueOutputBuffer == -3) {
                    this.outputBuffers = this.mediaCodec.getOutputBuffers();
                    return dequeueOutputBuffer();
                }
                if (iDequeueOutputBuffer == -2) {
                    return dequeueOutputBuffer();
                }
                if (iDequeueOutputBuffer == -1) {
                    return null;
                }
                throw new RuntimeException("dequeueOutputBuffer: " + iDequeueOutputBuffer);
            }
            ByteBuffer byteBufferDuplicate = this.outputBuffers[iDequeueOutputBuffer].duplicate();
            byteBufferDuplicate.position(bufferInfo.offset);
            byteBufferDuplicate.limit(bufferInfo.offset + bufferInfo.size);
            reportEncodedFrame(bufferInfo.size);
            boolean z10 = true;
            if ((bufferInfo.flags & 1) == 0) {
                z10 = false;
            }
            if (z10) {
                logger.debug("Sync frame generated");
            }
            if (!z10 || this.type != 4) {
                return new OutputBufferInfo(iDequeueOutputBuffer, byteBufferDuplicate.slice(), z10, bufferInfo.presentationTimeUs);
            }
            logger.debug("Appending config frame of size " + this.configData.capacity() + " to output buffer with offset " + bufferInfo.offset + ", size " + bufferInfo.size);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.configData.capacity() + bufferInfo.size);
            this.configData.rewind();
            byteBufferAllocateDirect.put(this.configData);
            byteBufferAllocateDirect.put(byteBufferDuplicate);
            byteBufferAllocateDirect.position(0);
            return new OutputBufferInfo(iDequeueOutputBuffer, byteBufferAllocateDirect, z10, bufferInfo.presentationTimeUs);
        } catch (IllegalStateException e10) {
            logger.error("dequeueOutputBuffer failed", e10);
            return new OutputBufferInfo(-1, null, false, -1L);
        }
    }

    @CalledByNativeUnchecked
    boolean encodeBuffer(boolean z10, int i10, int i11, long j10) {
        checkOnMediaCodecThread();
        try {
            checkKeyFrameRequired(z10, j10);
            this.mediaCodec.queueInputBuffer(i10, 0, i11, j10, 0);
            return true;
        } catch (IllegalStateException e10) {
            logger.error("encodeBuffer failed", e10);
            return false;
        }
    }

    @CalledByNativeUnchecked
    boolean encodeFrame(long j10, boolean z10, VideoFrame videoFrame, int i10, long j11) {
        checkOnMediaCodecThread();
        try {
            checkKeyFrameRequired(z10, j11);
            VideoFrame.Buffer buffer = videoFrame.getBuffer();
            if (buffer instanceof VideoFrame.TextureBuffer) {
                this.eglBase.makeCurrent();
                GLES20.glClear(16384);
                GlRectDrawer glRectDrawer = this.drawer;
                Matrix matrix = new Matrix();
                int i11 = this.width;
                int i12 = this.height;
                VideoFrameDrawer.drawTexture(glRectDrawer, (VideoFrame.TextureBuffer) buffer, matrix, i11, i12, 0, 0, i11, i12);
                this.eglBase.swapBuffers(TimeUnit.MICROSECONDS.toNanos(j11));
            } else {
                VideoFrame.I420Buffer i420 = buffer.toI420();
                int i13 = (this.height + 1) / 2;
                ByteBuffer dataY = i420.getDataY();
                ByteBuffer dataU = i420.getDataU();
                ByteBuffer dataV = i420.getDataV();
                int strideY = i420.getStrideY();
                int strideU = i420.getStrideU();
                int strideV = i420.getStrideV();
                if (dataY.capacity() < this.height * strideY) {
                    throw new RuntimeException("Y-plane buffer size too small.");
                }
                if (dataU.capacity() < strideU * i13) {
                    throw new RuntimeException("U-plane buffer size too small.");
                }
                if (dataV.capacity() < i13 * strideV) {
                    throw new RuntimeException("V-plane buffer size too small.");
                }
                nativeFillInputBuffer(j10, i10, dataY, strideY, dataU, strideU, dataV, strideV);
                i420.release();
                this.mediaCodec.queueInputBuffer(i10, 0, ((this.width * this.height) * 3) / 2, j11, 0);
            }
            return true;
        } catch (RuntimeException e10) {
            logger.error("encodeFrame failed", e10);
            return false;
        }
    }

    @CalledByNative
    int getColorFormat() {
        return this.colorFormat;
    }

    @CalledByNativeUnchecked
    ByteBuffer[] getInputBuffers() {
        ByteBuffer[] inputBuffers = this.mediaCodec.getInputBuffers();
        com.sand.airdroid.y1.a(new StringBuilder("Input buffers: "), inputBuffers.length, logger);
        return inputBuffers;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d8  */
    @CalledByNativeUnchecked
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    boolean initEncode(int i10, int i11, int i12, int i13, int i14, int i15, boolean z10) {
        boolean z11;
        int i16;
        boolean z12;
        EncoderProperties encoderPropertiesFindHwEncoder;
        String str;
        Logger logger2 = logger;
        StringBuilder sbA = androidx.camera.camera2.internal.i1.a("Java initEncode: ", i10, ". Profile: ", i11, " : ");
        androidx.compose.ui.spatial.d.a(sbA, i12, " x ", i13, ". @ ");
        androidx.compose.ui.spatial.d.a(sbA, i14, " kbps. Fps: ", i15, ". Encode from texture : ");
        com.sand.airdroid.audio.c.a(sbA, z10, logger2);
        this.profile = i11;
        this.width = i12;
        this.height = i13;
        if (this.mediaCodecThread != null) {
            throw new RuntimeException("Forgot to release()?");
        }
        if (i10 == 1) {
            str = "video/x-vnd.on2.vp8";
            encoderPropertiesFindHwEncoder = findHwEncoder("video/x-vnd.on2.vp8", vp8HwList(), z10 ? supportedSurfaceColorList : supportedColorList);
        } else {
            if (i10 != 2) {
                if (i10 != 4) {
                    throw new RuntimeException(android.support.v4.media.a.a("initEncode: Non-supported codec ", i10));
                }
                EncoderProperties encoderPropertiesFindHwEncoder2 = findHwEncoder("video/avc", h264HwList(), z10 ? supportedSurfaceColorList : supportedColorList);
                if (i11 == H264Profile.CONSTRAINED_HIGH.getValue()) {
                    if (findHwEncoder("video/avc", h264HighProfileHwList, z10 ? supportedSurfaceColorList : supportedColorList) != null) {
                        logger2.debug("High profile H.264 encoder supported.");
                        z11 = true;
                        i16 = 20;
                        z12 = z11;
                        encoderPropertiesFindHwEncoder = encoderPropertiesFindHwEncoder2;
                        str = "video/avc";
                    } else {
                        logger2.debug("High profile H.264 encoder requested, but not supported. Use baseline.");
                        z11 = false;
                        i16 = 20;
                        z12 = z11;
                        encoderPropertiesFindHwEncoder = encoderPropertiesFindHwEncoder2;
                        str = "video/avc";
                    }
                } else {
                    z11 = false;
                    i16 = 20;
                    z12 = z11;
                    encoderPropertiesFindHwEncoder = encoderPropertiesFindHwEncoder2;
                    str = "video/avc";
                }
                if (encoderPropertiesFindHwEncoder != null) {
                    throw new RuntimeException(android.support.v4.media.a.a("Can not find HW encoder for ", i10));
                }
                runningInstance = this;
                this.colorFormat = encoderPropertiesFindHwEncoder.colorFormat;
                BitrateAdjustmentType bitrateAdjustmentType = encoderPropertiesFindHwEncoder.bitrateAdjustmentType;
                this.bitrateAdjustmentType = bitrateAdjustmentType;
                int iMin = bitrateAdjustmentType != BitrateAdjustmentType.FRAMERATE_ADJUSTMENT ? Math.min(i15, 30) : 30;
                this.forcedKeyFrameMs = 0L;
                this.lastKeyFrameMs = -1L;
                if (i10 == 1 && encoderPropertiesFindHwEncoder.codecName.startsWith(qcomVp8HwProperties.codecPrefix)) {
                    this.forcedKeyFrameMs = 15000L;
                }
                logger2.debug("Color format: " + this.colorFormat + ". Bitrate adjustment: " + this.bitrateAdjustmentType + ". Key frame interval: " + this.forcedKeyFrameMs + " . Initial fps: " + iMin);
                int i17 = i14 * 1000;
                this.targetBitrateBps = i17;
                this.targetFps = iMin;
                this.bitrateAccumulatorMax = ((double) i17) / 8.0d;
                this.bitrateAccumulator = 0.0d;
                this.bitrateObservationTimeMs = 0.0d;
                this.bitrateAdjustmentScaleExp = 0;
                this.mediaCodecThread = Thread.currentThread();
                try {
                    MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, i12, i13);
                    mediaFormatCreateVideoFormat.setInteger("bitrate", this.targetBitrateBps);
                    mediaFormatCreateVideoFormat.setInteger("bitrate-mode", 2);
                    mediaFormatCreateVideoFormat.setInteger("color-format", encoderPropertiesFindHwEncoder.colorFormat);
                    mediaFormatCreateVideoFormat.setInteger("frame-rate", this.targetFps);
                    mediaFormatCreateVideoFormat.setInteger("i-frame-interval", i16);
                    if (z12) {
                        mediaFormatCreateVideoFormat.setInteger("profile", 8);
                        mediaFormatCreateVideoFormat.setInteger("level", 256);
                    }
                    logger2.debug("  Format: " + mediaFormatCreateVideoFormat);
                    MediaCodec mediaCodecCreateByCodecName = createByCodecName(encoderPropertiesFindHwEncoder.codecName);
                    this.mediaCodec = mediaCodecCreateByCodecName;
                    this.type = i10;
                    if (mediaCodecCreateByCodecName == null) {
                        logger2.error("Can not create media encoder");
                        release();
                        return false;
                    }
                    mediaCodecCreateByCodecName.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                    if (z10) {
                        this.eglBase = EglBase.createEgl14((EglBase14.Context) getEglContext(), EglBase.CONFIG_RECORDABLE);
                        Surface surfaceCreateInputSurface = this.mediaCodec.createInputSurface();
                        this.inputSurface = surfaceCreateInputSurface;
                        this.eglBase.createSurface(surfaceCreateInputSurface);
                        this.drawer = new GlRectDrawer();
                    }
                    this.mediaCodec.start();
                    this.outputBuffers = this.mediaCodec.getOutputBuffers();
                    logger2.debug("Output buffers: " + this.outputBuffers.length);
                    return true;
                } catch (IllegalStateException e10) {
                    logger.error("initEncode failed", e10);
                    release();
                    return false;
                }
            }
            encoderPropertiesFindHwEncoder = findHwEncoder("video/x-vnd.on2.vp9", vp9HwList, z10 ? supportedSurfaceColorList : supportedColorList);
            str = "video/x-vnd.on2.vp9";
        }
        z12 = false;
        i16 = 100;
        if (encoderPropertiesFindHwEncoder != null) {
        }
    }

    @CalledByNativeUnchecked
    void release() {
        Logger logger2 = logger;
        logger2.debug("Java releaseEncoder");
        checkOnMediaCodecThread();
        final C1CaughtException c1CaughtException = new C1CaughtException();
        boolean z10 = false;
        if (this.mediaCodec != null) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new Runnable() { // from class: org.webrtc.MediaCodecVideoEncoder.1
                @Override // java.lang.Runnable
                public void run() {
                    MediaCodecVideoEncoder.logger.debug("Java releaseEncoder on release thread");
                    try {
                        MediaCodecVideoEncoder.this.mediaCodec.stop();
                    } catch (Exception e10) {
                        MediaCodecVideoEncoder.logger.error("Media encoder stop failed", e10);
                    }
                    try {
                        MediaCodecVideoEncoder.this.mediaCodec.release();
                    } catch (Exception e11) {
                        MediaCodecVideoEncoder.logger.error("Media encoder release failed", e11);
                        c1CaughtException.f118020e = e11;
                    }
                    MediaCodecVideoEncoder.logger.debug("Java releaseEncoder on release thread done");
                    countDownLatch.countDown();
                }
            }).start();
            if (!ThreadUtils.awaitUninterruptibly(countDownLatch, 5000L)) {
                logger2.error("Media encoder release timeout");
                z10 = true;
            }
            this.mediaCodec = null;
        }
        this.mediaCodecThread = null;
        GlRectDrawer glRectDrawer = this.drawer;
        if (glRectDrawer != null) {
            glRectDrawer.release();
            this.drawer = null;
        }
        EglBase14 eglBase14 = this.eglBase;
        if (eglBase14 != null) {
            eglBase14.release();
            this.eglBase = null;
        }
        Surface surface = this.inputSurface;
        if (surface != null) {
            surface.release();
            this.inputSurface = null;
        }
        runningInstance = null;
        if (!z10) {
            if (c1CaughtException.f118020e == null) {
                logger2.debug("Java releaseEncoder done");
                return;
            } else {
                RuntimeException runtimeException = new RuntimeException(c1CaughtException.f118020e);
                runtimeException.setStackTrace(ThreadUtils.concatStackTraces(c1CaughtException.f118020e.getStackTrace(), runtimeException.getStackTrace()));
                throw runtimeException;
            }
        }
        codecErrors++;
        if (errorCallback != null) {
            logger2.error("Invoke codec error callback. Errors: " + codecErrors);
            errorCallback.onMediaCodecVideoEncoderCriticalError(codecErrors);
        }
        throw new RuntimeException("Media encoder release timeout.");
    }

    @CalledByNativeUnchecked
    boolean releaseOutputBuffer(int i10) {
        checkOnMediaCodecThread();
        try {
            this.mediaCodec.releaseOutputBuffer(i10, false);
            return true;
        } catch (IllegalStateException e10) {
            logger.error("releaseOutputBuffer failed", e10);
            return false;
        }
    }
}