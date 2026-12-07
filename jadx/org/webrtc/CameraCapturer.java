package org.webrtc;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.os.Looper;
import android.util.Range;
import com.sand.airdroid.i2;
import java.util.Arrays;
import org.apache.log4j.Logger;
import org.webrtc.CameraSession;
import org.webrtc.CameraVideoCapturer;

/* JADX INFO: loaded from: classes8.dex */
@androidx.camera.camera2.interop.n
abstract class CameraCapturer implements CameraVideoCapturer {
    private static final int MAX_OPEN_CAMERA_ATTEMPTS = 3;
    private static final int OPEN_CAMERA_DELAY_MS = 500;
    private static final int OPEN_CAMERA_TIMEOUT = 10000;
    private static final String TAG = "CameraCapturer";
    private static final Logger logger = Logger.getLogger("CameraCapturer");
    private Context applicationContext;
    private final CameraEnumerator cameraEnumerator;
    private String cameraName;

    @androidx.annotation.q0
    private CameraVideoCapturer.CameraStatistics cameraStatistics;

    @androidx.annotation.q0
    private Handler cameraThreadHandler;

    @androidx.annotation.q0
    private CameraCaptureSession.CaptureCallback captureCallback;

    @androidx.annotation.q0
    private Handler captureHandler;

    @androidx.annotation.q0
    private CameraCaptureSession captureSession;
    private CapturerObserver capturerObserver;

    @androidx.annotation.q0
    private CameraSession currentSession;

    @androidx.annotation.q0
    private final CameraVideoCapturer.CameraEventsHandler eventsHandler;
    private boolean firstFrameObserved;
    private int framerate;
    private int height;
    private boolean mIsPause;
    private boolean mIsSupportSwithcAllCamera;
    private int openAttemptsRemaining;

    @androidx.annotation.q0
    private CaptureRequest.Builder preCaptureRequestBuilder;
    private boolean sessionOpening;

    @androidx.annotation.q0
    private SurfaceTextureHelper surfaceHelper;

    @androidx.annotation.q0
    private CameraVideoCapturer.CameraSwitchHandler switchEventsHandler;
    private final Handler uiThreadHandler;
    private int width;
    private final boolean enableSmoothFlashSwitch = true;
    private boolean hasCacheOpeningEvent = false;

    @androidx.annotation.q0
    private final CameraSession.CreateSessionCallback createSessionCallback = new CameraSession.CreateSessionCallback() { // from class: org.webrtc.CameraCapturer.1
        @Override // org.webrtc.CameraSession.CreateSessionCallback
        public void onCaptureSessionConfigured(CameraCaptureSession cameraCaptureSession, CaptureRequest.Builder builder, CameraCaptureSession.CaptureCallback captureCallback, Handler handler) {
            CameraCapturer.this.captureSession = cameraCaptureSession;
            CameraCapturer.this.preCaptureRequestBuilder = builder;
            CameraCapturer.this.captureCallback = captureCallback;
            CameraCapturer.this.captureHandler = handler;
        }

        @Override // org.webrtc.CameraSession.CreateSessionCallback
        public void onDone(CameraSession cameraSession) {
            CameraCapturer.this.checkIsOnCameraThread();
            CameraCapturer.logger.debug("Create session done. Switch state: " + CameraCapturer.this.switchState);
            CameraCapturer.this.uiThreadHandler.removeCallbacks(CameraCapturer.this.openCameraTimeoutRunnable);
            synchronized (CameraCapturer.this.stateLock) {
                try {
                    CameraCapturer.this.capturerObserver.onCapturerStarted(true);
                    CameraCapturer.this.sessionOpening = false;
                    CameraCapturer.this.currentSession = cameraSession;
                    CameraCapturer.this.cameraStatistics = new CameraVideoCapturer.CameraStatistics(CameraCapturer.this.surfaceHelper, CameraCapturer.this.eventsHandler);
                    CameraCapturer.this.firstFrameObserved = false;
                    CameraCapturer.this.stateLock.notifyAll();
                    if (CameraCapturer.this.switchState == SwitchState.IN_PROGRESS) {
                        CameraCapturer.this.switchState = SwitchState.IDLE;
                        if (CameraCapturer.this.switchEventsHandler != null) {
                            CameraCapturer.this.switchEventsHandler.onCameraSwitchDone(CameraCapturer.this.cameraEnumerator.isFrontFacing(CameraCapturer.this.cameraName));
                            CameraCapturer.this.switchEventsHandler = null;
                        }
                    } else if (CameraCapturer.this.switchState == SwitchState.PENDING) {
                        CameraCapturer.this.switchState = SwitchState.IDLE;
                        CameraCapturer cameraCapturer = CameraCapturer.this;
                        cameraCapturer.switchCameraInternal(cameraCapturer.switchEventsHandler);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // org.webrtc.CameraSession.CreateSessionCallback
        public void onFailure(CameraSession.FailureType failureType, String str) {
            CameraCapturer.this.checkIsOnCameraThread();
            CameraCapturer.this.uiThreadHandler.removeCallbacks(CameraCapturer.this.openCameraTimeoutRunnable);
            synchronized (CameraCapturer.this.stateLock) {
                try {
                    CameraCapturer.this.capturerObserver.onCapturerStarted(false);
                    CameraCapturer cameraCapturer = CameraCapturer.this;
                    cameraCapturer.openAttemptsRemaining--;
                    if (CameraCapturer.this.openAttemptsRemaining <= 0) {
                        CameraCapturer.logger.warn("Opening camera failed, passing: " + str);
                        CameraCapturer.this.sessionOpening = false;
                        CameraCapturer.this.stateLock.notifyAll();
                        SwitchState switchState = CameraCapturer.this.switchState;
                        SwitchState switchState2 = SwitchState.IDLE;
                        if (switchState != switchState2) {
                            if (CameraCapturer.this.switchEventsHandler != null) {
                                CameraCapturer.this.switchEventsHandler.onCameraSwitchError(str);
                                CameraCapturer.this.switchEventsHandler = null;
                            }
                            CameraCapturer.this.switchState = switchState2;
                        }
                        if (failureType == CameraSession.FailureType.DISCONNECTED) {
                            CameraCapturer.this.eventsHandler.onCameraDisconnected();
                        } else {
                            CameraCapturer.this.eventsHandler.onCameraError(str);
                        }
                    } else {
                        CameraCapturer.logger.warn("Opening camera failed, retry: " + str);
                        CameraCapturer.this.createSessionInternal(500, false);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    @androidx.annotation.q0
    private final CameraSession.Events cameraSessionEventsHandler = new CameraSession.Events() { // from class: org.webrtc.CameraCapturer.2
        @Override // org.webrtc.CameraSession.Events
        public void onCameraClosed(CameraSession cameraSession) {
            CameraCapturer.logger.debug("onCameraClosed: currentSession: " + CameraCapturer.this.currentSession + ", session: " + cameraSession + ", switchState: " + CameraCapturer.this.switchState);
            CameraCapturer.this.checkIsOnCameraThread();
            synchronized (CameraCapturer.this.stateLock) {
                try {
                    if (cameraSession != CameraCapturer.this.currentSession && CameraCapturer.this.currentSession != null) {
                        CameraCapturer.logger.debug("onCameraClosed from another session.");
                        return;
                    }
                    CameraCapturer.this.eventsHandler.onCameraClosed();
                    if (CameraCapturer.this.isCamera2() && CameraCapturer.this.hasCacheOpeningEvent) {
                        CameraCapturer.this.hasCacheOpeningEvent = false;
                        CameraCapturer.this.eventsHandler.onCameraOpening(CameraCapturer.this.cameraName);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // org.webrtc.CameraSession.Events
        public void onCameraDisconnected(CameraSession cameraSession) {
            CameraCapturer.this.checkIsOnCameraThread();
            synchronized (CameraCapturer.this.stateLock) {
                try {
                    if (cameraSession != CameraCapturer.this.currentSession) {
                        CameraCapturer.logger.warn("onCameraDisconnected from another session.");
                    } else {
                        CameraCapturer.this.eventsHandler.onCameraDisconnected();
                        CameraCapturer.this.stopCapture();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // org.webrtc.CameraSession.Events
        public void onCameraError(CameraSession cameraSession, String str) {
            CameraCapturer.this.checkIsOnCameraThread();
            synchronized (CameraCapturer.this.stateLock) {
                try {
                    if (cameraSession == CameraCapturer.this.currentSession) {
                        CameraCapturer.this.eventsHandler.onCameraError(str);
                        CameraCapturer.this.stopCapture();
                    } else {
                        CameraCapturer.logger.warn("onCameraError from another session: " + str);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // org.webrtc.CameraSession.Events
        public void onCameraOpening() {
            CameraCapturer.logger.debug("onCameraOpening: currentSession: " + CameraCapturer.this.currentSession + ", switchState: " + CameraCapturer.this.switchState);
            CameraCapturer.this.checkIsOnCameraThread();
            synchronized (CameraCapturer.this.stateLock) {
                try {
                    if (CameraCapturer.this.currentSession != null) {
                        CameraCapturer.logger.warn("onCameraOpening while session was open.");
                        return;
                    }
                    if (CameraCapturer.this.isCamera2()) {
                        CameraCapturer.this.hasCacheOpeningEvent = true;
                    } else {
                        CameraCapturer.this.eventsHandler.onCameraOpening(CameraCapturer.this.cameraName);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // org.webrtc.CameraSession.Events
        public void onFrameCaptured(CameraSession cameraSession, VideoFrame videoFrame) {
            CameraCapturer.this.checkIsOnCameraThread();
            synchronized (CameraCapturer.this.stateLock) {
                try {
                    if (cameraSession != CameraCapturer.this.currentSession) {
                        CameraCapturer.logger.warn("onFrameCaptured from another session.");
                        return;
                    }
                    if (!CameraCapturer.this.firstFrameObserved) {
                        CameraCapturer.this.eventsHandler.onFirstFrameAvailable();
                        CameraCapturer.this.firstFrameObserved = true;
                    }
                    CameraCapturer.this.cameraStatistics.addFrame();
                    if (CameraCapturer.this.mIsPause) {
                        return;
                    }
                    CameraCapturer.this.capturerObserver.onFrameCaptured(videoFrame);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };
    private final Runnable openCameraTimeoutRunnable = new Runnable() { // from class: org.webrtc.CameraCapturer.3
        @Override // java.lang.Runnable
        public void run() {
            CameraCapturer.this.eventsHandler.onCameraError("Camera failed to start within timeout.");
        }
    };
    private final Object stateLock = new Object();
    private SwitchState switchState = SwitchState.IDLE;

    enum SwitchState {
        IDLE,
        PENDING,
        IN_PROGRESS
    }

    public CameraCapturer(String str, @androidx.annotation.q0 CameraVideoCapturer.CameraEventsHandler cameraEventsHandler, CameraEnumerator cameraEnumerator) {
        this.eventsHandler = cameraEventsHandler == null ? new CameraVideoCapturer.CameraEventsHandler() { // from class: org.webrtc.CameraCapturer.4
            @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
            public void onCameraClosed() {
            }

            @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
            public void onCameraDisconnected() {
            }

            @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
            public void onCameraError(String str2) {
            }

            @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
            public void onCameraFreezed(String str2) {
            }

            @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
            public void onCameraOpening(String str2) {
            }

            @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
            public void onFirstFrameAvailable() {
            }
        } : cameraEventsHandler;
        this.cameraEnumerator = cameraEnumerator;
        this.cameraName = str;
        this.uiThreadHandler = new Handler(Looper.getMainLooper());
        String[] deviceNames = cameraEnumerator.getDeviceNames();
        if (deviceNames.length == 0) {
            throw new RuntimeException("No cameras attached.");
        }
        if (!Arrays.asList(deviceNames).contains(this.cameraName)) {
            throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("Camera name "), this.cameraName, " does not match any known camera device."));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkIsOnCameraThread() {
        if (Thread.currentThread() == this.cameraThreadHandler.getLooper().getThread()) {
            return;
        }
        logger.error("Check is on camera thread failed.");
        throw new RuntimeException("Not on camera thread.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createSessionInternal(int i10, final boolean z10) {
        this.uiThreadHandler.postDelayed(this.openCameraTimeoutRunnable, i10 + 10000);
        this.cameraThreadHandler.postDelayed(new Runnable() { // from class: org.webrtc.CameraCapturer.5
            @Override // java.lang.Runnable
            public void run() {
                CameraCapturer cameraCapturer = CameraCapturer.this;
                cameraCapturer.createCameraSession(cameraCapturer.createSessionCallback, CameraCapturer.this.cameraSessionEventsHandler, CameraCapturer.this.applicationContext, CameraCapturer.this.surfaceHelper, CameraCapturer.this.cameraName, CameraCapturer.this.width, CameraCapturer.this.height, CameraCapturer.this.framerate, z10);
            }
        }, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isCamera2() {
        return this instanceof Camera2Capturer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isCameraX() {
        return this instanceof CameraXCapturer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openCamera2FlashSmoothly(boolean z10) {
        CaptureRequest.Builder builder;
        synchronized (this.stateLock) {
            if (this.captureSession != null && (builder = this.preCaptureRequestBuilder) != null && this.captureCallback != null && this.captureHandler != null) {
                builder.set(CaptureRequest.FLASH_MODE, Integer.valueOf(z10 ? 2 : 0));
                try {
                    this.captureSession.setRepeatingRequest(this.preCaptureRequestBuilder.build(), this.captureCallback, this.captureHandler);
                } catch (CameraAccessException e10) {
                    logger.error("Failed to start capture request. " + e10);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openCameraFlashInternal(@androidx.annotation.q0 CameraVideoCapturer.CameraSwitchHandler cameraSwitchHandler, boolean z10) {
        Logger logger2 = logger;
        logger2.debug("openCameraFlashLight Start");
        synchronized (this.stateLock) {
            try {
                if (this.switchState != SwitchState.IDLE) {
                    reportCameraSwitchError("Camera switch already in progress.", cameraSwitchHandler);
                    return;
                }
                boolean z11 = this.sessionOpening;
                if (!z11 && this.currentSession == null) {
                    reportCameraSwitchError("openCameraFlashLight: camera is not running.", cameraSwitchHandler);
                    return;
                }
                this.switchEventsHandler = cameraSwitchHandler;
                if (z11) {
                    this.switchState = SwitchState.PENDING;
                    return;
                }
                this.switchState = SwitchState.IN_PROGRESS;
                logger2.debug("openCameraFlashLight: Stopping session");
                this.cameraStatistics.release();
                this.cameraStatistics = null;
                final CameraSession cameraSession = this.currentSession;
                this.cameraThreadHandler.post(new Runnable() { // from class: org.webrtc.CameraCapturer.9
                    @Override // java.lang.Runnable
                    public void run() {
                        cameraSession.stop();
                    }
                });
                this.currentSession = null;
                this.sessionOpening = true;
                this.openAttemptsRemaining = 1;
                createSessionInternal(0, z10);
                logger2.debug("openCameraFlashLight done");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void reportCameraSwitchError(String str, @androidx.annotation.q0 CameraVideoCapturer.CameraSwitchHandler cameraSwitchHandler) {
        logger.error(str);
        if (cameraSwitchHandler != null) {
            cameraSwitchHandler.onCameraSwitchError(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchCameraInternal(@androidx.annotation.q0 CameraVideoCapturer.CameraSwitchHandler cameraSwitchHandler) {
        Logger logger2 = logger;
        logger2.debug("switchCamera internal");
        String[] deviceNames = this.cameraEnumerator.getDeviceNames();
        i2.a(new StringBuilder("switchCameraInternal: deviceNames: "), Arrays.toString(deviceNames), logger2);
        if (deviceNames.length < 2) {
            if (cameraSwitchHandler != null) {
                cameraSwitchHandler.onCameraSwitchError("No camera to switch to.");
                return;
            }
            return;
        }
        synchronized (this.stateLock) {
            try {
                if (this.switchState != SwitchState.IDLE) {
                    reportCameraSwitchError("Camera switch already in progress.", cameraSwitchHandler);
                    return;
                }
                boolean z10 = this.sessionOpening;
                if (!z10 && this.currentSession == null) {
                    reportCameraSwitchError("switchCamera: camera is not running.", cameraSwitchHandler);
                    return;
                }
                this.switchEventsHandler = cameraSwitchHandler;
                if (z10) {
                    this.switchState = SwitchState.PENDING;
                    return;
                }
                this.switchState = SwitchState.IN_PROGRESS;
                logger2.debug("switchCamera: Stopping session");
                this.cameraStatistics.release();
                this.cameraStatistics = null;
                final CameraSession cameraSession = this.currentSession;
                this.cameraThreadHandler.post(new Runnable() { // from class: org.webrtc.CameraCapturer.10
                    @Override // java.lang.Runnable
                    public void run() {
                        cameraSession.stop();
                    }
                });
                this.currentSession = null;
                int iIndexOf = Arrays.asList(deviceNames).indexOf(this.cameraName);
                logger2.debug("cameraNameIndex " + iIndexOf);
                if (this.mIsSupportSwithcAllCamera) {
                    this.cameraName = deviceNames[(iIndexOf + 1) % deviceNames.length];
                } else if (isCameraX()) {
                    boolean zIsFrontFacing = this.cameraEnumerator.isFrontFacing(this.cameraName);
                    logger2.debug("switchCameraInternal: isCameraX, isCurrentCameraFrontFacing: " + zIsFrontFacing);
                    int length = deviceNames.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            break;
                        }
                        String str = deviceNames[i10];
                        if (zIsFrontFacing != this.cameraEnumerator.isFrontFacing(str)) {
                            this.cameraName = str;
                            break;
                        }
                        i10++;
                    }
                } else if (iIndexOf == 0) {
                    this.cameraName = deviceNames[1];
                } else {
                    this.cameraName = deviceNames[0];
                }
                Logger logger3 = logger;
                logger3.info("cameraName " + this.cameraName);
                this.sessionOpening = true;
                this.openAttemptsRemaining = 1;
                createSessionInternal(0, false);
                logger3.debug("switchCamera done");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean IsSupportSwithcAllCamera() {
        return this.mIsSupportSwithcAllCamera;
    }

    @Override // org.webrtc.VideoCapturer
    public void changeCaptureFormat(int i10, int i11, int i12) {
        com.sand.airdroid.y1.a(androidx.camera.camera2.internal.i1.a("changeCaptureFormat: ", i10, "x", i11, "@"), i12, logger);
        synchronized (this.stateLock) {
            stopCapture();
            startCapture(i10, i11, i12);
        }
    }

    protected abstract void createCameraSession(CameraSession.CreateSessionCallback createSessionCallback, CameraSession.Events events, Context context, SurfaceTextureHelper surfaceTextureHelper, String str, int i10, int i11, int i12, boolean z10);

    @Override // org.webrtc.VideoCapturer
    public void dispose() {
        logger.debug("dispose");
        stopCapture();
    }

    protected String getCameraName() {
        String str;
        synchronized (this.stateLock) {
            str = this.cameraName;
        }
        return str;
    }

    @Override // org.webrtc.CameraVideoCapturer
    public int getExposureIndex() {
        return 0;
    }

    @Override // org.webrtc.CameraVideoCapturer
    public Range<Integer> getExposureRange() {
        return Range.create(0, 0);
    }

    @Override // org.webrtc.CameraVideoCapturer
    public float getZoomRatio() {
        return 0.0f;
    }

    @Override // org.webrtc.VideoCapturer
    public void initialize(@androidx.annotation.q0 SurfaceTextureHelper surfaceTextureHelper, Context context, CapturerObserver capturerObserver) {
        this.applicationContext = context;
        this.capturerObserver = capturerObserver;
        this.surfaceHelper = surfaceTextureHelper;
        this.cameraThreadHandler = surfaceTextureHelper == null ? null : surfaceTextureHelper.getHandler();
    }

    @Override // org.webrtc.VideoCapturer
    public boolean isScreencast() {
        return false;
    }

    @Override // org.webrtc.CameraVideoCapturer
    public void openCameraFlashLight(final CameraVideoCapturer.CameraSwitchHandler cameraSwitchHandler, final boolean z10) {
        logger.debug("openCameraFlashLight");
        this.cameraThreadHandler.post(new Runnable() { // from class: org.webrtc.CameraCapturer.8
            @Override // java.lang.Runnable
            public void run() {
                if (CameraCapturer.this.isCamera2()) {
                    CameraCapturer.this.openCamera2FlashSmoothly(z10);
                    CameraCapturer.this.eventsHandler.onCameraOpening(CameraCapturer.this.cameraName);
                } else if (CameraCapturer.this.isCameraX()) {
                    CameraCapturer.this.eventsHandler.onCameraOpening(CameraCapturer.this.cameraName);
                } else {
                    CameraCapturer.this.openCameraFlashInternal(cameraSwitchHandler, z10);
                }
            }
        });
    }

    @Override // org.webrtc.VideoCapturer
    public void pauseCapture(boolean z10) {
        this.mIsPause = z10;
    }

    public void printStackTrace() {
        Handler handler = this.cameraThreadHandler;
        Thread thread = handler != null ? handler.getLooper().getThread() : null;
        if (thread != null) {
            StackTraceElement[] stackTrace = thread.getStackTrace();
            if (stackTrace.length > 0) {
                logger.debug("CameraCapturer stack trace:");
                for (StackTraceElement stackTraceElement : stackTrace) {
                    logger.debug(stackTraceElement.toString());
                }
            }
        }
    }

    @Override // org.webrtc.CameraVideoCapturer
    public void requestFocus(float f10, float f11) {
        logger.debug("requestFocus: (" + f10 + ", " + f11 + ")");
    }

    @Override // org.webrtc.CameraVideoCapturer
    public void setExposureIndex(int i10) {
        com.sand.airdroid.x1.a("setExposureIndex: ", i10, logger);
    }

    public void setSwitchAllCamera(boolean z10) {
        this.mIsSupportSwithcAllCamera = z10;
    }

    @Override // org.webrtc.CameraVideoCapturer
    public void setZoomRatio(float f10) {
        logger.debug("setZoomRatio: " + f10);
    }

    @Override // org.webrtc.VideoCapturer
    public void startCapture(int i10, int i11, int i12) {
        Logger logger2 = logger;
        com.sand.airdroid.y1.a(androidx.camera.camera2.internal.i1.a("startCapture: ", i10, "x", i11, "@"), i12, logger2);
        if (this.applicationContext == null) {
            throw new RuntimeException("CameraCapturer must be initialized before calling startCapture.");
        }
        synchronized (this.stateLock) {
            try {
                if (!this.sessionOpening && this.currentSession == null) {
                    this.width = i10;
                    this.height = i11;
                    this.framerate = i12;
                    this.sessionOpening = true;
                    this.openAttemptsRemaining = 3;
                    createSessionInternal(0, false);
                    return;
                }
                logger2.warn("Session already open");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.webrtc.VideoCapturer
    public void stopCapture() {
        logger.debug("Stop capture");
        synchronized (this.stateLock) {
            while (this.sessionOpening) {
                logger.debug("Stop capture: Waiting for session to open");
                try {
                    this.stateLock.wait();
                } catch (InterruptedException unused) {
                    logger.warn("Stop capture interrupted while waiting for the session to open.");
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            if (this.currentSession != null) {
                logger.debug("Stop capture: Nulling session");
                this.cameraStatistics.release();
                this.cameraStatistics = null;
                final CameraSession cameraSession = this.currentSession;
                this.cameraThreadHandler.post(new Runnable() { // from class: org.webrtc.CameraCapturer.6
                    @Override // java.lang.Runnable
                    public void run() {
                        cameraSession.stop();
                    }
                });
                this.currentSession = null;
                this.capturerObserver.onCapturerStopped();
            } else {
                logger.debug("Stop capture: No session open");
            }
        }
        logger.debug("Stop capture done");
    }

    @Override // org.webrtc.CameraVideoCapturer
    public void switchCamera(final CameraVideoCapturer.CameraSwitchHandler cameraSwitchHandler) {
        logger.debug("switchCamera");
        this.cameraThreadHandler.post(new Runnable() { // from class: org.webrtc.CameraCapturer.7
            @Override // java.lang.Runnable
            public void run() {
                CameraCapturer.this.switchCameraInternal(cameraSwitchHandler);
            }
        });
    }
}