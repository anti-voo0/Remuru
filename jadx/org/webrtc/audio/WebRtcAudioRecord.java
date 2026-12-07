package org.webrtc.audio;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioPlaybackCaptureConfiguration;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import android.media.AudioTimestamp;
import android.os.Process;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.compose.runtime.collection.e;
import com.sand.airdroid.d;
import com.sand.airdroid.h2;
import com.sand.airdroid.i2;
import com.sand.airdroid.x1;
import com.sand.airdroid.y1;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.log4j.Logger;
import org.webrtc.CalledByNative;
import org.webrtc.ThreadUtils;
import org.webrtc.audio.JavaAudioDeviceModule;

/* JADX INFO: loaded from: classes8.dex */
public class WebRtcAudioRecord {
    public static final int AUDIO_RECORD_SOURCE_INTERNAL = 2;
    public static final int AUDIO_RECORD_SOURCE_MIC = 1;
    public static final int AUDIO_RECORD_SOURCE_MIC_AND_INTERNAL = 3;
    public static final int AUDIO_RECORD_SOURCE_NONE = 0;
    private static final int AUDIO_RECORD_START = 0;
    private static final int AUDIO_RECORD_STOP = 1;
    private static final long AUDIO_RECORD_THREAD_JOIN_TIMEOUT_MS = 2000;
    private static final int BUFFERS_PER_SECOND = 100;
    private static final int BUFFER_SIZE_FACTOR = 2;
    private static final int CALLBACK_BUFFER_SIZE_MS = 10;
    private static final int CHECK_REC_STATUS_DELAY_MS = 100;
    public static final int DEFAULT_AUDIO_FORMAT = 2;
    public static final int DEFAULT_AUDIO_SOURCE = 7;
    private static boolean isEnableAudio;
    private static volatile boolean microphoneMute;
    private final int audioFormat;
    private final AudioManager audioManager;

    @q0
    private AudioRecord audioRecordMic;

    @q0
    private AudioRecord audioRecordSystem;

    @q0
    private final JavaAudioDeviceModule.SamplesReadyCallback audioSamplesReadyCallback;
    private final int audioSource;
    private final AtomicReference<Boolean> audioSourceMatchesRecordingSessionRef;

    @q0
    private AudioRecordThread audioThread;

    @q0
    private ByteBuffer byteBuffer;
    private final Context context;
    private final WebRtcAudioEffects effects;
    private byte[] emptyBytes;

    @q0
    private final JavaAudioDeviceModule.AudioRecordErrorCallback errorCallback;
    private final ScheduledExecutorService executor;

    @q0
    private ScheduledFuture<String> future;
    private final boolean isAcousticEchoCancelerSupported;
    private final boolean isNoiseSuppressorSupported;
    private long nativeAudioRecord;

    @q0
    private AudioDeviceInfo preferredDevice;

    @q0
    private final JavaAudioDeviceModule.AudioRecordStateCallback stateCallback;
    private static final String TAG = "WebRtcAudioRecordExternal";
    private static final Logger logger = Logger.getLogger("WebRtcAudioRecordExternal");
    private static final float MIC_GAIN_FACTOR = (float) Math.pow(10.0d, 0.75d);
    private static int mAudioSource = -1;
    private static AudioPlaybackCaptureConfiguration mConfig = null;
    private static int mAudioRecordType = 1;
    private static boolean mDoMicRecord = true;
    private static boolean mDoSystemRecord = false;
    private static final AtomicInteger nextSchedulerId = new AtomicInteger(0);

    private class AudioRecordThread extends Thread {
        private volatile boolean keepAlive;

        public AudioRecordThread(String str) {
            super(str);
            this.keepAlive = true;
        }

        /* JADX WARN: Removed duplicated region for block: B:94:0x01dd A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:98:0x00ff A[SYNTHETIC] */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            int i10;
            ByteBuffer byteBufferAllocateDirect;
            int i11;
            int i12;
            int i13;
            Process.setThreadPriority(-19);
            WebRtcAudioRecord.logger.debug("AudioRecordThread" + WebRtcAudioUtils.getThreadInfo());
            WebRtcAudioRecord.this.doAudioRecordStateCallback(0);
            System.nanoTime();
            AudioTimestamp audioTimestamp = new AudioTimestamp();
            while (this.keepAlive) {
                ByteBuffer byteBufferAllocateDirect2 = null;
                if (!WebRtcAudioRecord.mDoMicRecord || WebRtcAudioRecord.this.audioRecordMic == null) {
                    i10 = 0;
                    byteBufferAllocateDirect = null;
                } else {
                    byteBufferAllocateDirect = ByteBuffer.allocateDirect(WebRtcAudioRecord.this.byteBuffer.capacity());
                    i10 = WebRtcAudioRecord.this.audioRecordMic.read(byteBufferAllocateDirect, byteBufferAllocateDirect.capacity());
                    if (WebRtcAudioRecord.microphoneMute) {
                        byteBufferAllocateDirect.clear();
                        byteBufferAllocateDirect.put(WebRtcAudioRecord.this.emptyBytes);
                    }
                }
                if (!WebRtcAudioRecord.mDoSystemRecord || WebRtcAudioRecord.this.audioRecordSystem == null) {
                    i11 = 0;
                } else {
                    byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(WebRtcAudioRecord.this.byteBuffer.capacity());
                    i11 = WebRtcAudioRecord.this.audioRecordSystem.read(byteBufferAllocateDirect2, byteBufferAllocateDirect2.capacity());
                }
                if (i10 == -3 || i11 == -3) {
                    i12 = -3;
                    if (i12 == WebRtcAudioRecord.this.byteBuffer.capacity()) {
                        if (WebRtcAudioRecord.mDoMicRecord && WebRtcAudioRecord.mDoSystemRecord) {
                            if (byteBufferAllocateDirect2 != null) {
                                WebRtcAudioRecord.this.byteBuffer.clear();
                                WebRtcAudioRecord.this.byteBuffer.put(WebRtcAudioRecord.this.getMixByteBuffer(byteBufferAllocateDirect, byteBufferAllocateDirect2));
                            }
                        } else if (WebRtcAudioRecord.mDoMicRecord) {
                            if (byteBufferAllocateDirect != null) {
                                WebRtcAudioRecord.this.byteBuffer.clear();
                                WebRtcAudioRecord.this.byteBuffer.put(byteBufferAllocateDirect);
                            }
                        } else if (WebRtcAudioRecord.mDoSystemRecord && byteBufferAllocateDirect2 != null) {
                            WebRtcAudioRecord.this.byteBuffer.clear();
                            WebRtcAudioRecord.this.byteBuffer.put(byteBufferAllocateDirect2);
                        }
                        AudioRecord audioRecord = WebRtcAudioRecord.this.audioRecordMic != null ? WebRtcAudioRecord.this.audioRecordMic : WebRtcAudioRecord.this.audioRecordSystem;
                        if (audioRecord != null) {
                            if (this.keepAlive) {
                                long j10 = audioRecord.getTimestamp(audioTimestamp, 0) == 0 ? audioTimestamp.nanoTime : 0L;
                                WebRtcAudioRecord webRtcAudioRecord = WebRtcAudioRecord.this;
                                webRtcAudioRecord.nativeDataIsRecorded(webRtcAudioRecord.nativeAudioRecord, i12, j10);
                            }
                            if (WebRtcAudioRecord.this.audioSamplesReadyCallback != null) {
                                WebRtcAudioRecord.this.audioSamplesReadyCallback.onWebRtcAudioRecordSamplesReady(new JavaAudioDeviceModule.AudioSamples(audioRecord.getAudioFormat(), audioRecord.getChannelCount(), audioRecord.getSampleRate(), Arrays.copyOfRange(WebRtcAudioRecord.this.byteBuffer.array(), WebRtcAudioRecord.this.byteBuffer.arrayOffset(), WebRtcAudioRecord.this.byteBuffer.arrayOffset() + WebRtcAudioRecord.this.byteBuffer.capacity())));
                            }
                        }
                    } else {
                        String strA = android.support.v4.media.a.a("AudioRecord.read failed: ", i12);
                        WebRtcAudioRecord.logger.error(strA);
                        if (i12 == -3) {
                            this.keepAlive = false;
                            WebRtcAudioRecord.this.reportWebRtcAudioRecordError(strA);
                        }
                    }
                } else if (WebRtcAudioRecord.mDoMicRecord && WebRtcAudioRecord.mDoSystemRecord) {
                    i13 = i10 != i11 ? -3 : i10;
                    if (i13 == -3) {
                        Logger logger = WebRtcAudioRecord.logger;
                        StringBuilder sb2 = new StringBuilder("AudioRecordThread: keepAlive: ");
                        sb2.append(this.keepAlive);
                        sb2.append(", isEnableAudio: ");
                        sb2.append(WebRtcAudioRecord.isEnableAudio);
                        sb2.append(", bytesReadMic: ");
                        sb2.append(i10);
                        sb2.append(", bytesReadSystem: ");
                        y1.a(sb2, i11, logger);
                        if (!this.keepAlive || !WebRtcAudioRecord.isEnableAudio) {
                        }
                    }
                    i12 = i13;
                    if (i12 == WebRtcAudioRecord.this.byteBuffer.capacity()) {
                    }
                } else {
                    i13 = i10 + i11;
                    i12 = i13;
                    if (i12 == WebRtcAudioRecord.this.byteBuffer.capacity()) {
                    }
                }
            }
            try {
                if (WebRtcAudioRecord.this.audioRecordMic != null) {
                    WebRtcAudioRecord.this.audioRecordMic.stop();
                    WebRtcAudioRecord.this.doAudioRecordStateCallback(1);
                }
                if (WebRtcAudioRecord.this.audioRecordSystem != null) {
                    WebRtcAudioRecord.this.audioRecordSystem.stop();
                    WebRtcAudioRecord.this.doAudioRecordStateCallback(1);
                }
            } catch (IllegalStateException e10) {
                WebRtcAudioRecord.logger.error("AudioRecord.stop failed: " + e10.getMessage());
            }
        }

        public void stopThread() {
            WebRtcAudioRecord.logger.debug("stopThread");
            this.keepAlive = false;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @CalledByNative
    WebRtcAudioRecord(Context context, AudioManager audioManager) {
        ScheduledExecutorService scheduledExecutorServiceNewDefaultScheduler = newDefaultScheduler();
        int i10 = mAudioSource;
        this(context, scheduledExecutorServiceNewDefaultScheduler, audioManager, i10 < 0 ? 7 : i10, 2, null, null, null, WebRtcAudioEffects.isAcousticEchoCancelerSupported(), WebRtcAudioEffects.isNoiseSuppressorSupported());
    }

    private static void assertTrue(boolean z10) {
        if (!z10) {
            throw new AssertionError("Expected condition to be true");
        }
    }

    private static String audioStateToString(int i10) {
        return i10 != 0 ? i10 != 1 ? "INVALID" : "STOP" : "START";
    }

    private int channelCountToConfiguration(int i10) {
        return i10 == 1 ? 16 : 12;
    }

    @TargetApi(24)
    private static boolean checkDeviceMatch(AudioDeviceInfo audioDeviceInfo, AudioDeviceInfo audioDeviceInfo2) {
        return audioDeviceInfo.getId() == audioDeviceInfo2.getId() && audioDeviceInfo.getType() == audioDeviceInfo2.getType();
    }

    private static AudioRecord createAudioRecordForSystem(int i10, int i11, int i12, int i13) {
        logger.debug("createAudioRecordForSystem");
        return new AudioRecord.Builder().setAudioFormat(new AudioFormat.Builder().setEncoding(i12).setSampleRate(i10).setChannelMask(i11).build()).setBufferSizeInBytes(i13).setAudioPlaybackCaptureConfig(mConfig).build();
    }

    private static AudioRecord createAudioRecordOnLowerThanM(int i10, int i11, int i12, int i13, int i14) {
        logger.debug("createAudioRecordOnLowerThanM");
        return new AudioRecord(i10, i11, i12, i13, i14);
    }

    @TargetApi(23)
    private static AudioRecord createAudioRecordOnMOrHigher(int i10, int i11, int i12, int i13, int i14) {
        logger.debug("createAudioRecordOnMOrHigher");
        return new AudioRecord.Builder().setAudioSource(i10).setAudioFormat(new AudioFormat.Builder().setEncoding(i13).setSampleRate(i11).setChannelMask(i12).build()).setBufferSizeInBytes(i14).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doAudioRecordStateCallback(int i10) {
        Logger logger2 = logger;
        i2.a(new StringBuilder("doAudioRecordStateCallback: "), audioStateToString(i10), logger2);
        JavaAudioDeviceModule.AudioRecordStateCallback audioRecordStateCallback = this.stateCallback;
        if (audioRecordStateCallback != null) {
            if (i10 == 0) {
                audioRecordStateCallback.onWebRtcAudioRecordStart();
            } else if (i10 == 1) {
                audioRecordStateCallback.onWebRtcAudioRecordStop();
            } else {
                logger2.error("Invalid audio state");
            }
        }
    }

    @CalledByNative
    private boolean enableBuiltInAEC(boolean z10) {
        logger.debug("enableBuiltInAEC(" + z10 + ")");
        return this.effects.setAEC(z10);
    }

    @CalledByNative
    private boolean enableBuiltInNS(boolean z10) {
        logger.debug("enableBuiltInNS(" + z10 + ")");
        return this.effects.setNS(z10);
    }

    public static int getAudioSource() {
        y1.a(new StringBuilder("getAudioSource "), mAudioSource, logger);
        return mAudioSource;
    }

    private static int getBytesPerSample(int i10) {
        int i11 = 1;
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                i11 = 4;
                if (i10 != 4) {
                    if (i10 != 13) {
                        throw new IllegalArgumentException(android.support.v4.media.a.a("Bad audio format ", i10));
                    }
                }
            }
            return i11;
        }
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer getMixByteBuffer(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        int iCapacity = this.byteBuffer.capacity();
        byte[] bArr = new byte[iCapacity];
        for (int i10 = 0; i10 < iCapacity; i10 += 2) {
            int iMin = Math.min(Math.max((int) (Math.min(Math.max(byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getShort() * MIC_GAIN_FACTOR, -32768.0f), 32767.0f) + byteBuffer2.order(r3).getShort()), -32768), 32767);
            bArr[i10] = (byte) (iMin & 255);
            bArr[i10 + 1] = (byte) ((iMin >> 8) & 255);
        }
        return ByteBuffer.wrap(bArr);
    }

    @CalledByNative
    private int initRecording(int i10, int i11) {
        if (!isEnableAudio) {
            logger.debug("should not enable");
            return -1;
        }
        Logger logger2 = logger;
        logger2.debug(e.a("initRecording(sampleRate=", i10, ", channels=", i11, ")"));
        if (this.audioRecordMic != null && this.audioRecordSystem != null) {
            reportWebRtcAudioRecordInitError("InitRecording called twice without StopRecording.");
            return -1;
        }
        int i12 = i10 / 100;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(getBytesPerSample(this.audioFormat) * i11 * i12);
        this.byteBuffer = byteBufferAllocateDirect;
        if (!byteBufferAllocateDirect.hasArray()) {
            reportWebRtcAudioRecordInitError("ByteBuffer does not have backing array.");
            return -1;
        }
        logger2.debug("byteBuffer.capacity: " + this.byteBuffer.capacity());
        this.emptyBytes = new byte[this.byteBuffer.capacity()];
        nativeCacheDirectBufferAddress(this.nativeAudioRecord, this.byteBuffer);
        int iChannelCountToConfiguration = channelCountToConfiguration(i11);
        int minBufferSize = AudioRecord.getMinBufferSize(i10, iChannelCountToConfiguration, this.audioFormat);
        if (minBufferSize == -1 || minBufferSize == -2) {
            reportWebRtcAudioRecordInitError(android.support.v4.media.a.a("AudioRecord.getMinBufferSize failed: ", minBufferSize));
            return -1;
        }
        logger2.debug("AudioRecord.getMinBufferSize: " + minBufferSize);
        int iMax = Math.max(minBufferSize * 2, this.byteBuffer.capacity());
        x1.a("bufferSizeInBytes: ", iMax, logger2);
        try {
            logger2.debug("initRecording: type:" + mAudioRecordType);
            if (mDoMicRecord) {
                this.audioRecordMic = createAudioRecordOnMOrHigher(this.audioSource, i10, iChannelCountToConfiguration, this.audioFormat, iMax);
                this.audioSourceMatchesRecordingSessionRef.set(null);
                AudioDeviceInfo audioDeviceInfo = this.preferredDevice;
                if (audioDeviceInfo != null) {
                    setPreferredDevice(audioDeviceInfo);
                }
            }
            if (mDoSystemRecord && mConfig != null) {
                this.audioRecordSystem = createAudioRecordForSystem(i10, iChannelCountToConfiguration, this.audioFormat, iMax);
            }
            boolean z10 = false;
            boolean z11 = mDoMicRecord && postInitForAudioRecord(this.audioRecordMic);
            if (mDoSystemRecord && postInitForAudioRecord(this.audioRecordSystem)) {
                z10 = true;
            }
            if (mDoMicRecord && mDoSystemRecord) {
                if (z11 && z10) {
                    return i12;
                }
            } else if (z11 || z10) {
                return i12;
            }
            return -1;
        } catch (IllegalArgumentException e10) {
            e = e10;
            reportWebRtcAudioRecordInitError(e.getMessage());
            releaseAudioResources();
            return -1;
        } catch (UnsupportedOperationException e11) {
            e = e11;
            reportWebRtcAudioRecordInitError(e.getMessage());
            releaseAudioResources();
            return -1;
        }
    }

    public static boolean isAudioEnable() {
        com.sand.airdroid.audio.c.a(new StringBuilder("isAudioEnable "), isEnableAudio, logger);
        return isEnableAudio;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$scheduleLogRecordingConfigurationsTask$0(AudioRecord audioRecord) throws Exception {
        if (this.audioRecordMic == audioRecord || this.audioRecordSystem == audioRecord) {
            logRecordingConfigurations(audioRecord, true);
            return "Scheduled task is done";
        }
        logger.debug("audio record has changed");
        return "Scheduled task is done";
    }

    @TargetApi(24)
    private static boolean logActiveRecordingConfigs(int i10, List<AudioRecordingConfiguration> list) {
        assertTrue(!list.isEmpty());
        logger.debug("AudioRecordingConfigurations: ");
        for (AudioRecordingConfiguration audioRecordingConfiguration : list) {
            StringBuilder sb2 = new StringBuilder("  client audio source=");
            sb2.append(WebRtcAudioUtils.audioSourceToString(audioRecordingConfiguration.getClientAudioSource()));
            sb2.append(", client session id=");
            sb2.append(audioRecordingConfiguration.getClientAudioSessionId());
            sb2.append(" (");
            sb2.append(i10);
            sb2.append(")\n  Device AudioFormat: channel count=");
            AudioFormat format = audioRecordingConfiguration.getFormat();
            sb2.append(format.getChannelCount());
            sb2.append(", channel index mask=");
            sb2.append(format.getChannelIndexMask());
            sb2.append(", channel mask=");
            sb2.append(WebRtcAudioUtils.channelMaskToString(format.getChannelMask()));
            sb2.append(", encoding=");
            sb2.append(WebRtcAudioUtils.audioEncodingToString(format.getEncoding()));
            sb2.append(", sample rate=");
            sb2.append(format.getSampleRate());
            sb2.append("\n  Client AudioFormat: channel count=");
            AudioFormat clientFormat = audioRecordingConfiguration.getClientFormat();
            sb2.append(clientFormat.getChannelCount());
            sb2.append(", channel index mask=");
            sb2.append(clientFormat.getChannelIndexMask());
            sb2.append(", channel mask=");
            sb2.append(WebRtcAudioUtils.channelMaskToString(clientFormat.getChannelMask()));
            sb2.append(", encoding=");
            sb2.append(WebRtcAudioUtils.audioEncodingToString(clientFormat.getEncoding()));
            sb2.append(", sample rate=");
            sb2.append(clientFormat.getSampleRate());
            sb2.append("\n");
            AudioDeviceInfo audioDevice = audioRecordingConfiguration.getAudioDevice();
            if (audioDevice != null) {
                assertTrue(audioDevice.isSource());
                sb2.append("  AudioDevice: type=");
                sb2.append(WebRtcAudioUtils.deviceTypeToString(audioDevice.getType()));
                sb2.append(", id=");
                sb2.append(audioDevice.getId());
            }
            logger.debug(sb2.toString());
        }
        return true;
    }

    private void logMainParameters(AudioRecord audioRecord) {
        logger.debug("AudioRecord: session ID: " + audioRecord.getAudioSessionId() + ", channels: " + audioRecord.getChannelCount() + ", sample rate: " + audioRecord.getSampleRate());
    }

    @TargetApi(23)
    private void logMainParametersExtended(AudioRecord audioRecord) {
        logger.debug("AudioRecord: buffer size in frames: " + audioRecord.getBufferSizeInFrames());
    }

    @TargetApi(24)
    private int logRecordingConfigurations(AudioRecord audioRecord, boolean z10) {
        if (audioRecord == null) {
            return 0;
        }
        List<AudioRecordingConfiguration> activeRecordingConfigurations = this.audioManager.getActiveRecordingConfigurations();
        int size = activeRecordingConfigurations.size();
        x1.a("Number of active recording sessions: ", size, logger);
        if (size > 0) {
            logActiveRecordingConfigs(audioRecord.getAudioSessionId(), activeRecordingConfigurations);
            if (z10) {
                this.audioSourceMatchesRecordingSessionRef.set(Boolean.valueOf(verifyAudioConfig(audioRecord.getAudioSource(), audioRecord.getAudioSessionId(), audioRecord.getFormat(), audioRecord.getRoutedDevice(), activeRecordingConfigurations)));
            }
        }
        return size;
    }

    private native void nativeCacheDirectBufferAddress(long j10, ByteBuffer byteBuffer);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeDataIsRecorded(long j10, int i10, long j11);

    static ScheduledExecutorService newDefaultScheduler() {
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        return Executors.newScheduledThreadPool(0, new ThreadFactory() { // from class: org.webrtc.audio.WebRtcAudioRecord.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
                threadNewThread.setName(String.format("WebRtcAudioRecordScheduler-%s-%s", Integer.valueOf(WebRtcAudioRecord.nextSchedulerId.getAndIncrement()), Integer.valueOf(atomicInteger.getAndIncrement())));
                return threadNewThread;
            }
        });
    }

    private boolean postInitForAudioRecord(AudioRecord audioRecord) {
        if (audioRecord == null || audioRecord.getState() != 1) {
            reportWebRtcAudioRecordInitError("Creation or initialization of audio recorder failed.");
            releaseAudioResources();
            return false;
        }
        if (audioRecord == this.audioRecordMic) {
            this.effects.enable(audioRecord.getAudioSessionId());
        }
        logMainParameters(audioRecord);
        logMainParametersExtended(audioRecord);
        int iLogRecordingConfigurations = logRecordingConfigurations(audioRecord, false);
        if (iLogRecordingConfigurations != 0) {
            logger.warn("Potential microphone conflict. Active sessions: " + iLogRecordingConfigurations);
        }
        return true;
    }

    private void releaseAudioResources() {
        logger.debug("releaseAudioResources");
        AudioRecord audioRecord = this.audioRecordMic;
        if (audioRecord != null) {
            audioRecord.release();
            this.audioRecordMic = null;
        }
        AudioRecord audioRecord2 = this.audioRecordSystem;
        if (audioRecord2 != null) {
            audioRecord2.release();
            this.audioRecordSystem = null;
        }
        this.audioSourceMatchesRecordingSessionRef.set(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportWebRtcAudioRecordError(String str) {
        d.a("Run-time recording error: ", str, logger);
        WebRtcAudioUtils.logAudioState("WebRtcAudioRecordExternal", this.context, this.audioManager);
        JavaAudioDeviceModule.AudioRecordErrorCallback audioRecordErrorCallback = this.errorCallback;
        if (audioRecordErrorCallback != null) {
            audioRecordErrorCallback.onWebRtcAudioRecordError(str);
        }
    }

    private void reportWebRtcAudioRecordInitError(String str) {
        d.a("Init recording error: ", str, logger);
        AudioRecord audioRecord = this.audioRecordMic;
        if (audioRecord == null) {
            audioRecord = this.audioRecordSystem;
        }
        WebRtcAudioUtils.logAudioState("WebRtcAudioRecordExternal", this.context, this.audioManager);
        logRecordingConfigurations(audioRecord, false);
        JavaAudioDeviceModule.AudioRecordErrorCallback audioRecordErrorCallback = this.errorCallback;
        if (audioRecordErrorCallback != null) {
            audioRecordErrorCallback.onWebRtcAudioRecordInitError(str);
        }
    }

    private void reportWebRtcAudioRecordStartError(JavaAudioDeviceModule.AudioRecordStartErrorCode audioRecordStartErrorCode, String str) {
        logger.error("Start recording error: " + audioRecordStartErrorCode + ". " + str);
        AudioRecord audioRecord = this.audioRecordMic;
        if (audioRecord == null) {
            audioRecord = this.audioRecordSystem;
        }
        WebRtcAudioUtils.logAudioState("WebRtcAudioRecordExternal", this.context, this.audioManager);
        logRecordingConfigurations(audioRecord, false);
        JavaAudioDeviceModule.AudioRecordErrorCallback audioRecordErrorCallback = this.errorCallback;
        if (audioRecordErrorCallback != null) {
            audioRecordErrorCallback.onWebRtcAudioRecordStartError(audioRecordStartErrorCode, str);
        }
    }

    private void scheduleLogRecordingConfigurationsTask(final AudioRecord audioRecord) {
        logger.debug("scheduleLogRecordingConfigurationsTask");
        Callable callable = new Callable() { // from class: org.webrtc.audio.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f118027a.lambda$scheduleLogRecordingConfigurationsTask$0(audioRecord);
            }
        };
        ScheduledFuture<String> scheduledFuture = this.future;
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            this.future.cancel(true);
        }
        this.future = this.executor.schedule(callable, 100L, TimeUnit.MILLISECONDS);
    }

    public static void setAudioEnable(boolean z10) {
        h2.a("isEnableAudio ", z10, logger);
        isEnableAudio = z10;
    }

    public static void setAudioPlaybackCaptureConfiguration(AudioPlaybackCaptureConfiguration audioPlaybackCaptureConfiguration) {
        logger.debug("setAudioPlaybackCaptureConfiguration");
        mConfig = audioPlaybackCaptureConfiguration;
    }

    public static void setAudioRecordType(int i10) {
        x1.a("setAudioRecordType: type:", i10, logger);
        mAudioRecordType = i10;
        mDoMicRecord = i10 == 1 || i10 == 3;
        mDoSystemRecord = i10 == 2 || i10 == 3;
    }

    public static void setAudioSource(int i10) {
        x1.a("setAudioSource ", i10, logger);
        mAudioSource = i10;
    }

    public static void setMicrophoneMute(boolean z10) {
        logger.warn("setMicrophoneMute(" + z10 + ")");
        microphoneMute = z10;
    }

    @CalledByNative
    private boolean startRecording() {
        logger.debug("startRecording");
        assertTrue((this.audioRecordMic == null && this.audioRecordSystem == null) ? false : true);
        assertTrue(this.audioThread == null);
        try {
            if (mDoMicRecord) {
                this.audioRecordMic.startRecording();
            }
            if (mDoSystemRecord) {
                this.audioRecordSystem.startRecording();
            }
            if (mDoMicRecord && this.audioRecordMic.getRecordingState() != 3) {
                reportWebRtcAudioRecordStartError(JavaAudioDeviceModule.AudioRecordStartErrorCode.AUDIO_RECORD_START_STATE_MISMATCH, "AudioRecord.startRecording failed - incorrect state: " + this.audioRecordMic.getRecordingState());
                return false;
            }
            if (mDoSystemRecord && this.audioRecordSystem.getRecordingState() != 3) {
                reportWebRtcAudioRecordStartError(JavaAudioDeviceModule.AudioRecordStartErrorCode.AUDIO_RECORD_START_STATE_MISMATCH, "AudioRecord.startRecording failed - incorrect state: " + this.audioRecordSystem.getRecordingState());
                return false;
            }
            AudioRecordThread audioRecordThread = new AudioRecordThread("AudioRecordJavaThread");
            this.audioThread = audioRecordThread;
            audioRecordThread.start();
            if (mDoMicRecord) {
                scheduleLogRecordingConfigurationsTask(this.audioRecordMic);
            }
            if (mDoSystemRecord) {
                scheduleLogRecordingConfigurationsTask(this.audioRecordSystem);
            }
            return true;
        } catch (IllegalStateException e10) {
            reportWebRtcAudioRecordStartError(JavaAudioDeviceModule.AudioRecordStartErrorCode.AUDIO_RECORD_START_EXCEPTION, "AudioRecord.startRecording failed: " + e10.getMessage());
            return false;
        }
    }

    @CalledByNative
    private boolean stopRecording() {
        Logger logger2 = logger;
        logger2.debug("stopRecording");
        assertTrue(this.audioThread != null);
        ScheduledFuture<String> scheduledFuture = this.future;
        if (scheduledFuture != null) {
            if (!scheduledFuture.isDone()) {
                this.future.cancel(true);
            }
            this.future = null;
        }
        this.audioThread.stopThread();
        if (!ThreadUtils.joinUninterruptibly(this.audioThread, 2000L)) {
            logger2.error("Join of AudioRecordJavaThread timed out");
            WebRtcAudioUtils.logAudioState("WebRtcAudioRecordExternal", this.context, this.audioManager);
        }
        this.audioThread = null;
        isEnableAudio = false;
        this.effects.release();
        releaseAudioResources();
        return true;
    }

    @TargetApi(24)
    private static boolean verifyAudioConfig(int i10, int i11, AudioFormat audioFormat, AudioDeviceInfo audioDeviceInfo, List<AudioRecordingConfiguration> list) {
        assertTrue(!list.isEmpty());
        for (AudioRecordingConfiguration audioRecordingConfiguration : list) {
            AudioDeviceInfo audioDevice = audioRecordingConfiguration.getAudioDevice();
            if (audioDevice != null && audioRecordingConfiguration.getClientAudioSource() == i10 && audioRecordingConfiguration.getClientAudioSessionId() == i11 && audioRecordingConfiguration.getClientFormat().getEncoding() == audioFormat.getEncoding() && audioRecordingConfiguration.getClientFormat().getSampleRate() == audioFormat.getSampleRate() && audioRecordingConfiguration.getClientFormat().getChannelMask() == audioFormat.getChannelMask() && audioRecordingConfiguration.getClientFormat().getChannelIndexMask() == audioFormat.getChannelIndexMask() && audioRecordingConfiguration.getFormat().getEncoding() != 0 && audioRecordingConfiguration.getFormat().getSampleRate() > 0 && (audioRecordingConfiguration.getFormat().getChannelMask() != 0 || audioRecordingConfiguration.getFormat().getChannelIndexMask() != 0)) {
                if (checkDeviceMatch(audioDevice, audioDeviceInfo)) {
                    logger.debug("verifyAudioConfig: PASS");
                    return true;
                }
            }
        }
        logger.error("verifyAudioConfig: FAILED");
        return false;
    }

    @CalledByNative
    boolean isAcousticEchoCancelerSupported() {
        return this.isAcousticEchoCancelerSupported;
    }

    @CalledByNative
    boolean isAudioConfigVerified() {
        return this.audioSourceMatchesRecordingSessionRef.get() != null;
    }

    @CalledByNative
    boolean isAudioSourceMatchingRecordingSession() {
        Boolean bool = this.audioSourceMatchesRecordingSessionRef.get();
        if (bool != null) {
            return bool.booleanValue();
        }
        logger.warn("Audio configuration has not yet been verified");
        return false;
    }

    @CalledByNative
    boolean isNoiseSuppressorSupported() {
        return this.isNoiseSuppressorSupported;
    }

    @CalledByNative
    public void setNativeAudioRecord(long j10) {
        this.nativeAudioRecord = j10;
    }

    public boolean setNoiseSuppressorEnabled(boolean z10) {
        if (!WebRtcAudioEffects.isNoiseSuppressorSupported()) {
            logger.error("Noise suppressor is not supported.");
            return false;
        }
        logger.debug("SetNoiseSuppressorEnabled(" + z10 + ")");
        return this.effects.toggleNS(z10);
    }

    @TargetApi(23)
    @x0(23)
    void setPreferredDevice(@q0 AudioDeviceInfo audioDeviceInfo) {
        Logger logger2 = logger;
        StringBuilder sb2 = new StringBuilder("setPreferredDevice ");
        sb2.append(audioDeviceInfo != null ? Integer.valueOf(audioDeviceInfo.getId()) : null);
        logger2.debug(sb2.toString());
        this.preferredDevice = audioDeviceInfo;
        AudioRecord audioRecord = this.audioRecordMic;
        if (audioRecord == null || audioRecord.setPreferredDevice(audioDeviceInfo)) {
            return;
        }
        logger2.debug("setPreferredDevice failed");
    }

    public WebRtcAudioRecord(Context context, ScheduledExecutorService scheduledExecutorService, AudioManager audioManager, int i10, int i11, @q0 JavaAudioDeviceModule.AudioRecordErrorCallback audioRecordErrorCallback, @q0 JavaAudioDeviceModule.AudioRecordStateCallback audioRecordStateCallback, @q0 JavaAudioDeviceModule.SamplesReadyCallback samplesReadyCallback, boolean z10, boolean z11) {
        this.effects = new WebRtcAudioEffects();
        this.audioSourceMatchesRecordingSessionRef = new AtomicReference<>();
        if (z10 && !WebRtcAudioEffects.isAcousticEchoCancelerSupported()) {
            throw new IllegalArgumentException("HW AEC not supported");
        }
        if (z11 && !WebRtcAudioEffects.isNoiseSuppressorSupported()) {
            throw new IllegalArgumentException("HW NS not supported");
        }
        this.context = context;
        this.executor = scheduledExecutorService;
        this.audioManager = audioManager;
        this.audioSource = i10;
        this.audioFormat = i11;
        this.errorCallback = audioRecordErrorCallback;
        this.stateCallback = audioRecordStateCallback;
        this.audioSamplesReadyCallback = samplesReadyCallback;
        this.isAcousticEchoCancelerSupported = z10;
        this.isNoiseSuppressorSupported = z11;
        logger.debug("ctor " + WebRtcAudioUtils.getThreadInfo() + " audioSource " + i10);
    }
}