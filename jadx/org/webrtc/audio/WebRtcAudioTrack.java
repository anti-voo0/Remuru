package org.webrtc.audio;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.i1;
import com.sand.airdroid.d;
import com.sand.airdroid.x1;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.log4j.Logger;
import org.webrtc.CalledByNative;
import org.webrtc.ThreadUtils;
import org.webrtc.audio.JavaAudioDeviceModule;

/* JADX INFO: loaded from: classes8.dex */
public class WebRtcAudioTrack {
    private static final int AUDIO_TRACK_START = 0;
    private static final int AUDIO_TRACK_STOP = 1;
    private static final long AUDIO_TRACK_THREAD_JOIN_TIMEOUT_MS = 2000;
    private static final int BITS_PER_SAMPLE = 16;
    private static final int BUFFERS_PER_SECOND = 100;
    private static final int CALLBACK_BUFFER_SIZE_MS = 10;
    private static final int PLAYOUT_RUNNING = 0;
    private static final int POST_WRITE_ACTIVE = 2;
    private static final int STOP_REQUESTED = 3;
    private static final int WRITE_ACTIVE = 1;
    private static volatile boolean speakerMute;

    @q0
    private final AudioAttributes audioAttributes;
    private final AudioManager audioManager;

    @q0
    private JavaAudioDeviceModule.SamplesReadyCallback audioSamplesReadyCallback;

    @q0
    private volatile AudioTrackThread audioThread;

    @q0
    private volatile AudioTrack audioTrack;
    private final Object audioTrackLock;
    private ByteBuffer byteBuffer;
    private final Context context;
    private byte[] emptyBytes;

    @q0
    private final JavaAudioDeviceModule.AudioTrackErrorCallback errorCallback;
    private int initialBufferSizeInFrames;
    private long nativeAudioTrack;

    @q0
    private final JavaAudioDeviceModule.AudioTrackStateCallback stateCallback;
    private final ThreadUtils.ThreadChecker threadChecker;
    private boolean useLowLatency;
    private final VolumeLogger volumeLogger;
    private static final String TAG = "WebRtcAudioTrackExternal";
    private static final Logger logger = Logger.getLogger("WebRtcAudioTrackExternal");
    private static final int DEFAULT_USAGE = getDefaultUsageAttribute();

    private class AudioTrackThread extends Thread {
        private final ByteBuffer audioBuffer;
        private final AudioTrack audioTrack;
        private final LowLatencyAudioBufferManager bufferManager;
        private volatile boolean deliverStopCallbackOnExit;
        private volatile boolean keepAlive;
        private final byte[] muteBuffer;
        private final long nativeAudioTrack;
        private final AtomicInteger playoutState;

        @q0
        private final JavaAudioDeviceModule.SamplesReadyCallback samplesReadyCallback;
        private final AtomicBoolean stopCompleted;
        private volatile boolean stopCompletionRequested;
        private final AtomicBoolean workerStopped;

        public AudioTrackThread(String str, AudioTrack audioTrack, ByteBuffer byteBuffer, byte[] bArr, long j10, @q0 JavaAudioDeviceModule.SamplesReadyCallback samplesReadyCallback) {
            super(str);
            this.keepAlive = true;
            this.stopCompleted = new AtomicBoolean(false);
            this.workerStopped = new AtomicBoolean(false);
            this.playoutState = new AtomicInteger(0);
            this.audioTrack = audioTrack;
            this.audioBuffer = byteBuffer;
            this.muteBuffer = bArr;
            this.nativeAudioTrack = j10;
            this.samplesReadyCallback = samplesReadyCallback;
            this.bufferManager = new LowLatencyAudioBufferManager();
        }

        private void completeStop() {
            synchronized (this) {
                try {
                    if (this.stopCompleted.compareAndSet(false, true)) {
                        try {
                            if (this.deliverStopCallbackOnExit) {
                                WebRtcAudioTrack.this.doAudioTrackStateCallback(1);
                            }
                            synchronized (WebRtcAudioTrack.this.audioTrackLock) {
                                try {
                                    this.audioTrack.release();
                                    if (WebRtcAudioTrack.this.audioThread == this && WebRtcAudioTrack.this.audioTrack == this.audioTrack) {
                                        WebRtcAudioTrack.this.audioThread = null;
                                        WebRtcAudioTrack.this.audioTrack = null;
                                    }
                                } finally {
                                }
                            }
                        } catch (Throwable th) {
                            synchronized (WebRtcAudioTrack.this.audioTrackLock) {
                                try {
                                    this.audioTrack.release();
                                    if (WebRtcAudioTrack.this.audioThread == this && WebRtcAudioTrack.this.audioTrack == this.audioTrack) {
                                        WebRtcAudioTrack.this.audioThread = null;
                                        WebRtcAudioTrack.this.audioTrack = null;
                                    }
                                    throw th;
                                } finally {
                                }
                            }
                        }
                    }
                } finally {
                }
            }
        }

        private int writeBytes(AudioTrack audioTrack, ByteBuffer byteBuffer, int i10) {
            return audioTrack.write(byteBuffer, i10, 0);
        }

        public void completeStopWhenWorkerStops(boolean z10) {
            if (z10) {
                this.deliverStopCallbackOnExit = true;
            }
            this.stopCompletionRequested = true;
            if (this.workerStopped.get()) {
                completeStop();
            }
        }

        public boolean isStopCompleted() {
            return this.stopCompleted.get();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                Process.setThreadPriority(-19);
                WebRtcAudioTrack.logger.debug("AudioTrackThread" + WebRtcAudioUtils.getThreadInfo());
                WebRtcAudioTrack.this.doAudioTrackStateCallback(0);
                if (!this.keepAlive) {
                    this.workerStopped.set(true);
                    if (this.stopCompletionRequested) {
                        completeStop();
                        return;
                    }
                    return;
                }
                WebRtcAudioTrack.assertTrue(this.audioTrack.getPlayState() == 3);
                int iCapacity = this.audioBuffer.capacity();
                while (this.keepAlive) {
                    WebRtcAudioTrack.nativeGetPlayoutData(this.nativeAudioTrack, iCapacity);
                    if (this.keepAlive) {
                        WebRtcAudioTrack.assertTrue(iCapacity <= this.audioBuffer.remaining());
                        if (WebRtcAudioTrack.speakerMute) {
                            this.audioBuffer.clear();
                            this.audioBuffer.put(this.muteBuffer);
                            this.audioBuffer.position(0);
                        }
                        if (!this.playoutState.compareAndSet(0, 1)) {
                            break;
                        }
                        int iWriteBytes = writeBytes(this.audioTrack, this.audioBuffer, iCapacity);
                        if (iWriteBytes != iCapacity) {
                            WebRtcAudioTrack.logger.debug("AudioTrack.write played invalid number of bytes: " + iWriteBytes);
                            if (iWriteBytes < 0) {
                                this.keepAlive = false;
                                this.playoutState.set(3);
                                WebRtcAudioTrack.this.reportWebRtcAudioTrackError("AudioTrack.write failed: " + iWriteBytes);
                            }
                        }
                        if (!this.keepAlive || !this.playoutState.compareAndSet(1, 2)) {
                            break;
                        }
                        try {
                            if (WebRtcAudioTrack.this.useLowLatency) {
                                this.bufferManager.maybeAdjustBufferSize(this.audioTrack);
                            }
                            if (this.samplesReadyCallback != null) {
                                this.samplesReadyCallback.onWebRtcAudioRecordSamplesReady(new JavaAudioDeviceModule.AudioSamples(this.audioTrack.getAudioFormat(), this.audioTrack.getChannelCount(), this.audioTrack.getSampleRate(), Arrays.copyOfRange(this.audioBuffer.array(), this.audioBuffer.arrayOffset(), this.audioBuffer.capacity() + this.audioBuffer.arrayOffset())));
                            }
                            this.audioBuffer.rewind();
                            if (!this.playoutState.compareAndSet(2, 0)) {
                                this.keepAlive = false;
                            }
                        } catch (Throwable th) {
                            if (!this.playoutState.compareAndSet(2, 0)) {
                                this.keepAlive = false;
                            }
                            throw th;
                        }
                    }
                }
            } finally {
                this.workerStopped.set(true);
                if (this.stopCompletionRequested) {
                    completeStop();
                }
            }
        }

        public void stopThread() {
            WebRtcAudioTrack.logger.debug("stopThread");
            this.keepAlive = false;
            this.playoutState.set(3);
        }
    }

    @CalledByNative
    WebRtcAudioTrack(Context context, AudioManager audioManager) {
        this(context, audioManager, (AudioAttributes) null, (JavaAudioDeviceModule.AudioTrackErrorCallback) null, (JavaAudioDeviceModule.AudioTrackStateCallback) null, false, true);
    }

    @CalledByNative
    private int GetPlayoutUnderrunCount() {
        synchronized (this.audioTrackLock) {
            try {
                AudioTrack audioTrack = this.audioTrack;
                if (audioTrack == null) {
                    return -1;
                }
                return audioTrack.getUnderrunCount();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @TargetApi(29)
    private static AudioAttributes.Builder applyAttributesOnQOrHigher(AudioAttributes.Builder builder, AudioAttributes audioAttributes) {
        return builder.setAllowedCapturePolicy(audioAttributes.getAllowedCapturePolicy());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void assertTrue(boolean z10) {
        if (!z10) {
            throw new AssertionError("Expected condition to be true");
        }
    }

    private int channelCountToConfiguration(int i10) {
        return i10 == 1 ? 4 : 12;
    }

    @TargetApi(21)
    private static AudioTrack createAudioTrackOnLollipopOrHigher(int i10, int i11, int i12, @q0 AudioAttributes audioAttributes) {
        logger.debug("createAudioTrackOnLollipopOrHigher");
        logNativeOutputSampleRate(i10);
        return new AudioTrack(getAudioAttributes(audioAttributes), new AudioFormat.Builder().setEncoding(2).setSampleRate(i10).setChannelMask(i11).build(), i12, 1, 0);
    }

    private static AudioTrack createAudioTrackOnLowerThanLollipop(int i10, int i11, int i12) {
        return new AudioTrack(0, i10, i11, 2, i12, 1);
    }

    @TargetApi(26)
    private static AudioTrack createAudioTrackOnOreoOrHigher(int i10, int i11, int i12, @q0 AudioAttributes audioAttributes) {
        logger.debug("createAudioTrackOnOreoOrHigher");
        logNativeOutputSampleRate(i10);
        return new AudioTrack.Builder().setAudioAttributes(getAudioAttributes(audioAttributes)).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(i10).setChannelMask(i11).build()).setBufferSizeInBytes(i12).setPerformanceMode(1).setTransferMode(1).setSessionId(0).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doAudioTrackStateCallback(int i10) {
        Logger logger2 = logger;
        x1.a("doAudioTrackStateCallback: ", i10, logger2);
        JavaAudioDeviceModule.AudioTrackStateCallback audioTrackStateCallback = this.stateCallback;
        if (audioTrackStateCallback != null) {
            if (i10 == 0) {
                audioTrackStateCallback.onWebRtcAudioTrackStart();
            } else if (i10 == 1) {
                audioTrackStateCallback.onWebRtcAudioTrackStop();
            } else {
                logger2.error("Invalid audio state");
            }
        }
    }

    private static AudioAttributes getAudioAttributes(@q0 AudioAttributes audioAttributes) {
        AudioAttributes.Builder contentType = new AudioAttributes.Builder().setUsage(DEFAULT_USAGE).setContentType(1);
        if (audioAttributes != null) {
            if (audioAttributes.getUsage() != 0) {
                contentType.setUsage(audioAttributes.getUsage());
            }
            if (audioAttributes.getContentType() != 0) {
                contentType.setContentType(audioAttributes.getContentType());
            }
            contentType.setFlags(audioAttributes.getFlags());
            if (Build.VERSION.SDK_INT >= 29) {
                contentType = applyAttributesOnQOrHigher(contentType, audioAttributes);
            }
        }
        return contentType.build();
    }

    @CalledByNative
    private int getBufferSizeInFrames() {
        int bufferSizeInFrames;
        synchronized (this.audioTrackLock) {
            AudioTrack audioTrack = this.audioTrack;
            bufferSizeInFrames = audioTrack == null ? -1 : audioTrack.getBufferSizeInFrames();
        }
        return bufferSizeInFrames;
    }

    private static int getDefaultUsageAttribute() {
        return 2;
    }

    @CalledByNative
    private int getInitialBufferSizeInFrames() {
        return this.initialBufferSizeInFrames;
    }

    @CalledByNative
    private int getStreamMaxVolume() {
        this.threadChecker.checkIsOnValidThread();
        logger.debug("getStreamMaxVolume");
        return this.audioManager.getStreamMaxVolume(0);
    }

    @CalledByNative
    private int getStreamVolume() {
        this.threadChecker.checkIsOnValidThread();
        logger.debug("getStreamVolume");
        return this.audioManager.getStreamVolume(0);
    }

    @CalledByNative
    private int initPlayout(int i10, int i11, double d10) {
        boolean z10;
        boolean z11;
        this.threadChecker.checkIsOnValidThread();
        Logger logger2 = logger;
        StringBuilder sbA = i1.a("initPlayout(sampleRate=", i10, ", channels=", i11, ", bufferSizeFactor=");
        sbA.append(d10);
        sbA.append(")");
        logger2.debug(sbA.toString());
        synchronized (this.audioTrackLock) {
            try {
                z10 = true;
                z11 = (this.audioTrack == null && this.audioThread == null) ? false : true;
            } finally {
            }
        }
        if (z11) {
            reportWebRtcAudioTrackInitError("Conflict with existing AudioTrack.");
            return -1;
        }
        this.byteBuffer = ByteBuffer.allocateDirect((i10 / 100) * i11 * 2);
        logger2.debug("byteBuffer.capacity: " + this.byteBuffer.capacity());
        this.emptyBytes = new byte[this.byteBuffer.capacity()];
        nativeCacheDirectBufferAddress(this.nativeAudioTrack, this.byteBuffer);
        int iChannelCountToConfiguration = channelCountToConfiguration(i11);
        int minBufferSize = (int) (((double) AudioTrack.getMinBufferSize(i10, iChannelCountToConfiguration, 2)) * d10);
        x1.a("minBufferSizeInBytes: ", minBufferSize, logger2);
        if (minBufferSize < this.byteBuffer.capacity()) {
            reportWebRtcAudioTrackInitError("AudioTrack.getMinBufferSize returns an invalid value.");
            return -1;
        }
        if (d10 > 1.0d) {
            this.useLowLatency = false;
        }
        try {
            AudioTrack audioTrackCreateAudioTrackOnOreoOrHigher = this.useLowLatency ? createAudioTrackOnOreoOrHigher(i10, iChannelCountToConfiguration, minBufferSize, this.audioAttributes) : createAudioTrackOnLollipopOrHigher(i10, iChannelCountToConfiguration, minBufferSize, this.audioAttributes);
            if (audioTrackCreateAudioTrackOnOreoOrHigher == null || audioTrackCreateAudioTrackOnOreoOrHigher.getState() != 1) {
                reportWebRtcAudioTrackInitError("Initialization of audio track failed.");
                if (audioTrackCreateAudioTrackOnOreoOrHigher != null) {
                    audioTrackCreateAudioTrackOnOreoOrHigher.release();
                }
                return -1;
            }
            synchronized (this.audioTrackLock) {
                try {
                    if (this.audioTrack == null && this.audioThread == null) {
                        this.audioTrack = audioTrackCreateAudioTrackOnOreoOrHigher;
                        z10 = false;
                    } else {
                        audioTrackCreateAudioTrackOnOreoOrHigher.release();
                    }
                } finally {
                }
            }
            if (z10) {
                reportWebRtcAudioTrackInitError("Conflict with existing AudioTrack.");
                return -1;
            }
            this.initialBufferSizeInFrames = this.audioTrack.getBufferSizeInFrames();
            logMainParameters();
            logMainParametersExtended();
            return minBufferSize;
        } catch (IllegalArgumentException e10) {
            reportWebRtcAudioTrackInitError(e10.getMessage());
            return -1;
        }
    }

    private boolean isVolumeFixed() {
        return this.audioManager.isVolumeFixed();
    }

    private void logBufferCapacityInFrames() {
        logger.debug("AudioTrack: buffer capacity in frames: " + this.audioTrack.getBufferCapacityInFrames());
    }

    private void logBufferSizeInFrames() {
        logger.debug("AudioTrack: buffer size in frames: " + this.audioTrack.getBufferSizeInFrames());
    }

    private void logMainParameters() {
        logger.debug("AudioTrack: session ID: " + this.audioTrack.getAudioSessionId() + ", channels: " + this.audioTrack.getChannelCount() + ", sample rate: " + this.audioTrack.getSampleRate() + ", max gain: " + AudioTrack.getMaxVolume());
    }

    private void logMainParametersExtended() {
        logBufferSizeInFrames();
        logBufferCapacityInFrames();
    }

    private static void logNativeOutputSampleRate(int i10) {
        int nativeOutputSampleRate = AudioTrack.getNativeOutputSampleRate(0);
        Logger logger2 = logger;
        x1.a("nativeOutputSampleRate: ", nativeOutputSampleRate, logger2);
        if (i10 != nativeOutputSampleRate) {
            logger2.warn("Unable to use fast mode since requested sample rate is not native");
        }
    }

    private void logUnderrunCount(AudioTrack audioTrack) {
        logger.debug("underrun count: " + audioTrack.getUnderrunCount());
    }

    private static native void nativeCacheDirectBufferAddress(long j10, ByteBuffer byteBuffer);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeGetPlayoutData(long j10, int i10);

    private void releaseAudioResources() {
        logger.debug("releaseAudioResources");
        synchronized (this.audioTrackLock) {
            try {
                if (this.audioTrack != null) {
                    this.audioTrack.release();
                    this.audioTrack = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportWebRtcAudioTrackError(String str) {
        d.a("Run-time playback error: ", str, logger);
        WebRtcAudioUtils.logAudioState("WebRtcAudioTrackExternal", this.context, this.audioManager);
        JavaAudioDeviceModule.AudioTrackErrorCallback audioTrackErrorCallback = this.errorCallback;
        if (audioTrackErrorCallback != null) {
            audioTrackErrorCallback.onWebRtcAudioTrackError(str);
        }
    }

    private void reportWebRtcAudioTrackInitError(String str) {
        d.a("Init playout error: ", str, logger);
        WebRtcAudioUtils.logAudioState("WebRtcAudioTrackExternal", this.context, this.audioManager);
        JavaAudioDeviceModule.AudioTrackErrorCallback audioTrackErrorCallback = this.errorCallback;
        if (audioTrackErrorCallback != null) {
            audioTrackErrorCallback.onWebRtcAudioTrackInitError(str);
        }
    }

    private void reportWebRtcAudioTrackStartError(JavaAudioDeviceModule.AudioTrackStartErrorCode audioTrackStartErrorCode, String str) {
        logger.error("Start playout error: " + audioTrackStartErrorCode + ". " + str);
        WebRtcAudioUtils.logAudioState("WebRtcAudioTrackExternal", this.context, this.audioManager);
        JavaAudioDeviceModule.AudioTrackErrorCallback audioTrackErrorCallback = this.errorCallback;
        if (audioTrackErrorCallback != null) {
            audioTrackErrorCallback.onWebRtcAudioTrackStartError(audioTrackStartErrorCode, str);
        }
    }

    public static void setSpeakerMute(boolean z10) {
        logger.warn("setSpeakerMute(" + z10 + ")");
        speakerMute = z10;
    }

    @CalledByNative
    private boolean setStreamVolume(int i10) {
        this.threadChecker.checkIsOnValidThread();
        Logger logger2 = logger;
        logger2.debug("setStreamVolume(" + i10 + ")");
        if (isVolumeFixed()) {
            logger2.error("The device implements a fixed volume policy.");
            return false;
        }
        this.audioManager.setStreamVolume(0, i10, 0);
        return true;
    }

    @CalledByNative
    private boolean startPlayout() throws Throwable {
        String str;
        JavaAudioDeviceModule.AudioTrackStartErrorCode audioTrackStartErrorCode;
        this.threadChecker.checkIsOnValidThread();
        VolumeLogger volumeLogger = this.volumeLogger;
        if (volumeLogger != null) {
            volumeLogger.start();
        }
        logger.debug("startPlayout");
        synchronized (this.audioTrackLock) {
            try {
                try {
                    AudioTrack audioTrack = this.audioTrack;
                    assertTrue(audioTrack != null);
                    assertTrue(this.audioThread == null);
                    try {
                        audioTrack.play();
                        audioTrackStartErrorCode = null;
                        str = null;
                    } catch (IllegalStateException e10) {
                        JavaAudioDeviceModule.AudioTrackStartErrorCode audioTrackStartErrorCode2 = JavaAudioDeviceModule.AudioTrackStartErrorCode.AUDIO_TRACK_START_EXCEPTION;
                        String str2 = "AudioTrack.play failed: " + e10.getMessage();
                        releaseAudioResources();
                        str = str2;
                        audioTrackStartErrorCode = audioTrackStartErrorCode2;
                    }
                    if (audioTrackStartErrorCode == null && audioTrack.getPlayState() != 3) {
                        audioTrackStartErrorCode = JavaAudioDeviceModule.AudioTrackStartErrorCode.AUDIO_TRACK_START_STATE_MISMATCH;
                        str = "AudioTrack.play failed - incorrect state :" + audioTrack.getPlayState();
                        releaseAudioResources();
                    }
                    if (audioTrackStartErrorCode != null) {
                        reportWebRtcAudioTrackStartError(audioTrackStartErrorCode, str);
                        return false;
                    }
                    this.audioThread = new AudioTrackThread("AudioTrackJavaThread", audioTrack, this.byteBuffer, this.emptyBytes, this.nativeAudioTrack, this.audioSamplesReadyCallback);
                    this.audioThread.start();
                    return true;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @CalledByNative
    private boolean stopPlayout() {
        AudioTrackThread audioTrackThread;
        boolean z10;
        this.threadChecker.checkIsOnValidThread();
        VolumeLogger volumeLogger = this.volumeLogger;
        if (volumeLogger != null) {
            volumeLogger.stop();
        }
        Logger logger2 = logger;
        logger2.debug("stopPlayout");
        synchronized (this.audioTrackLock) {
            audioTrackThread = this.audioThread;
        }
        if (audioTrackThread == null) {
            logger2.warn("stopPlayout called without an active AudioTrackThread.");
            return true;
        }
        synchronized (audioTrackThread) {
            try {
                if (audioTrackThread.isStopCompleted()) {
                    return true;
                }
                logUnderrunCount(audioTrackThread.audioTrack);
                audioTrackThread.stopThread();
                logger2.debug("Stopping the AudioTrackThread...");
                audioTrackThread.interrupt();
                if (!ThreadUtils.joinUninterruptibly(audioTrackThread, 2000L)) {
                    logger2.error("Join of AudioTrackThread timed out.");
                    WebRtcAudioUtils.logAudioState("WebRtcAudioTrackExternal", this.context, this.audioManager);
                }
                logger2.debug("AudioTrackThread has now been stopped.");
                synchronized (audioTrackThread) {
                    try {
                        if (audioTrackThread.isStopCompleted()) {
                            return true;
                        }
                        logger2.debug("Calling AudioTrack.stop...");
                        try {
                            audioTrackThread.audioTrack.stop();
                            logger2.debug("AudioTrack.stop is done.");
                            z10 = true;
                        } catch (IllegalStateException e10) {
                            logger.error("AudioTrack.stop failed: " + e10.getMessage());
                            z10 = false;
                        }
                        audioTrackThread.completeStopWhenWorkerStops(z10);
                        return true;
                    } finally {
                    }
                }
            } finally {
            }
        }
    }

    @CalledByNative
    public void setNativeAudioTrack(long j10) {
        this.nativeAudioTrack = j10;
    }

    WebRtcAudioTrack(Context context, AudioManager audioManager, @q0 AudioAttributes audioAttributes, @q0 JavaAudioDeviceModule.AudioTrackErrorCallback audioTrackErrorCallback, @q0 JavaAudioDeviceModule.AudioTrackStateCallback audioTrackStateCallback, boolean z10, boolean z11) {
        ThreadUtils.ThreadChecker threadChecker = new ThreadUtils.ThreadChecker();
        this.threadChecker = threadChecker;
        this.audioTrackLock = new Object();
        this.audioSamplesReadyCallback = null;
        threadChecker.detachThread();
        this.context = context;
        this.audioManager = audioManager;
        this.audioAttributes = audioAttributes;
        this.errorCallback = audioTrackErrorCallback;
        this.stateCallback = audioTrackStateCallback;
        this.volumeLogger = z11 ? new VolumeLogger(audioManager) : null;
        this.useLowLatency = z10;
        logger.debug("ctor" + WebRtcAudioUtils.getThreadInfo());
    }

    WebRtcAudioTrack(Context context, AudioManager audioManager, @q0 AudioAttributes audioAttributes, @q0 JavaAudioDeviceModule.AudioTrackErrorCallback audioTrackErrorCallback, @q0 JavaAudioDeviceModule.AudioTrackStateCallback audioTrackStateCallback, boolean z10, @q0 JavaAudioDeviceModule.SamplesReadyCallback samplesReadyCallback) {
        ThreadUtils.ThreadChecker threadChecker = new ThreadUtils.ThreadChecker();
        this.threadChecker = threadChecker;
        this.audioTrackLock = new Object();
        this.audioSamplesReadyCallback = null;
        threadChecker.detachThread();
        this.context = context;
        this.audioManager = audioManager;
        this.audioAttributes = audioAttributes;
        this.errorCallback = audioTrackErrorCallback;
        this.stateCallback = audioTrackStateCallback;
        this.audioSamplesReadyCallback = samplesReadyCallback;
        this.volumeLogger = new VolumeLogger(audioManager);
        this.useLowLatency = z10;
        logger.debug("ctor" + WebRtcAudioUtils.getThreadInfo());
    }
}