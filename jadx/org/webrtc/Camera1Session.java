package org.webrtc;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.hardware.Camera;
import android.os.Handler;
import android.os.SystemClock;
import android.view.WindowManager;
import com.sand.airdroid.h2;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.apache.log4j.Logger;
import org.webrtc.CameraEnumerationAndroid;
import org.webrtc.CameraSession;

/* JADX INFO: loaded from: classes8.dex */
public class Camera1Session implements CameraSession {
    private static final int NUMBER_OF_CAPTURE_BUFFERS = 3;
    private static final int WAIT_TIME_OUT = 20;
    private static int mInfoRotation;
    private static Camera1Session mInstance;
    public static byte[] mLastBytes;
    private static int save_height;
    private static int save_rotation;
    private static int save_width;
    private final Context applicationContext;
    private final Camera camera;
    private final int cameraId;
    private final Handler cameraThreadHandler;
    private final CameraEnumerationAndroid.CaptureFormat captureFormat;
    private final boolean captureToTexture;
    private final long constructionTimeNs;
    private final CameraSession.Events events;
    private boolean firstFrameReported;
    private final Camera.CameraInfo info;
    boolean mIsWaitEnd = false;
    byte[] mLastTakePic;
    private SessionState state;
    private final SurfaceTextureHelper surfaceTextureHelper;
    private static final String TAG = "Camera1Session";
    private static final Logger logger = Logger.getLogger("Camera1Session");
    private static final Histogram camera1StartTimeMsHistogram = Histogram.createCounts("WebRTC.Android.Camera1.StartTimeMs", 1, 10000, 50);
    private static final Histogram camera1StopTimeMsHistogram = Histogram.createCounts("WebRTC.Android.Camera1.StopTimeMs", 1, 10000, 50);
    private static final Histogram camera1ResolutionHistogram = Histogram.createEnumeration("WebRTC.Android.Camera1.Resolution", CameraEnumerationAndroid.COMMON_RESOLUTIONS.size());

    /* JADX INFO: renamed from: org.webrtc.Camera1Session$2, reason: invalid class name */
    class AnonymousClass2 implements Camera.PreviewCallback {
        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPreviewFrame$0(byte[] bArr) {
            if (Camera1Session.this.state == SessionState.RUNNING) {
                Camera1Session.this.camera.addCallbackBuffer(bArr);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPreviewFrame$1(final byte[] bArr) {
            Camera1Session.this.cameraThreadHandler.post(new Runnable() { // from class: org.webrtc.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f118035a.lambda$onPreviewFrame$0(bArr);
                }
            });
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(final byte[] bArr, Camera camera) {
            Camera1Session.this.checkIsOnCameraThread();
            if (camera != Camera1Session.this.camera) {
                Camera1Session.logger.error("Callback from a different camera. This should never happen.");
                return;
            }
            if (Camera1Session.this.state != SessionState.RUNNING) {
                Camera1Session.logger.debug("Bytebuffer frame captured but camera is no longer running.");
                return;
            }
            long nanos = TimeUnit.MILLISECONDS.toNanos(SystemClock.elapsedRealtime());
            if (!Camera1Session.this.firstFrameReported) {
                Camera1Session.camera1StartTimeMsHistogram.addSample((int) TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - Camera1Session.this.constructionTimeNs));
                Camera1Session.this.firstFrameReported = true;
            }
            VideoFrame videoFrame = new VideoFrame(new NV21Buffer(bArr, Camera1Session.this.captureFormat.width, Camera1Session.this.captureFormat.height, new Runnable() { // from class: org.webrtc.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f118029a.lambda$onPreviewFrame$1(bArr);
                }
            }), Camera1Session.this.info.orientation, nanos);
            Camera1Session.logger.debug("send pic");
            Camera1Session.this.events.onFrameCaptured(Camera1Session.this, videoFrame);
            videoFrame.release();
        }
    }

    private enum SessionState {
        RUNNING,
        STOPPED
    }

    private Camera1Session(CameraSession.Events events, boolean z10, Context context, SurfaceTextureHelper surfaceTextureHelper, int i10, Camera camera, Camera.CameraInfo cameraInfo, CameraEnumerationAndroid.CaptureFormat captureFormat, long j10) {
        logger.debug("Create new camera1 session on camera " + i10);
        this.cameraThreadHandler = new Handler();
        this.events = events;
        this.captureToTexture = z10;
        this.applicationContext = context;
        this.surfaceTextureHelper = surfaceTextureHelper;
        this.cameraId = i10;
        this.camera = camera;
        this.info = cameraInfo;
        this.captureFormat = captureFormat;
        this.constructionTimeNs = j10;
        surfaceTextureHelper.setTextureSize(captureFormat.width, captureFormat.height);
        mInstance = this;
        startCapturing();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkIsOnCameraThread() {
        if (Thread.currentThread() != this.cameraThreadHandler.getLooper().getThread()) {
            throw new IllegalStateException("Wrong thread");
        }
    }

    public static void create(CameraSession.CreateSessionCallback createSessionCallback, CameraSession.Events events, boolean z10, Context context, SurfaceTextureHelper surfaceTextureHelper, String str, int i10, int i11, int i12, boolean z11) {
        Camera.Parameters parameters;
        CameraEnumerationAndroid.CaptureFormat captureFormatFindClosestCaptureFormat;
        long jNanoTime = System.nanoTime();
        logger.debug("Open camera " + str);
        events.onCameraOpening();
        try {
            int cameraIndex = Camera1Enumerator.getCameraIndex(str);
            try {
                Camera cameraOpen = Camera.open(cameraIndex);
                if (cameraOpen == null) {
                    createSessionCallback.onFailure(CameraSession.FailureType.ERROR, "Camera.open returned null for camera id = " + cameraIndex);
                    return;
                }
                try {
                    cameraOpen.setPreviewTexture(surfaceTextureHelper.getSurfaceTexture());
                    Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                    Camera.getCameraInfo(cameraIndex, cameraInfo);
                    try {
                        mInfoRotation = cameraInfo.orientation;
                        parameters = cameraOpen.getParameters();
                        captureFormatFindClosestCaptureFormat = findClosestCaptureFormat(parameters, i10, i11, i12);
                    } catch (RuntimeException e10) {
                        e = e10;
                    }
                    try {
                        updateCameraParameters(cameraOpen, parameters, captureFormatFindClosestCaptureFormat, findClosestPictureSize(parameters, i10, i11), z10, z11, cameraInfo);
                        if (z10) {
                            int iFrameSize = captureFormatFindClosestCaptureFormat.frameSize();
                            for (int i13 = 0; i13 < 3; i13++) {
                                cameraOpen.addCallbackBuffer(ByteBuffer.allocateDirect(iFrameSize).array());
                            }
                        }
                        try {
                            cameraOpen.setDisplayOrientation(0);
                            createSessionCallback.onDone(new Camera1Session(events, z10, context, surfaceTextureHelper, cameraIndex, cameraOpen, cameraInfo, captureFormatFindClosestCaptureFormat, jNanoTime));
                        } catch (RuntimeException e11) {
                            cameraOpen.release();
                            createSessionCallback.onFailure(CameraSession.FailureType.ERROR, e11.getMessage());
                        }
                    } catch (RuntimeException e12) {
                        e = e12;
                        cameraOpen = cameraOpen;
                        cameraOpen.release();
                        logger.error("camera error release");
                        createSessionCallback.onFailure(CameraSession.FailureType.ERROR, e.getMessage());
                    }
                } catch (IOException | RuntimeException e13) {
                    cameraOpen.release();
                    logger.error("camera error so release");
                    createSessionCallback.onFailure(CameraSession.FailureType.ERROR, e13.getMessage());
                }
            } catch (RuntimeException e14) {
                createSessionCallback.onFailure(CameraSession.FailureType.ERROR, e14.getMessage());
            }
        } catch (IllegalArgumentException e15) {
            createSessionCallback.onFailure(CameraSession.FailureType.ERROR, e15.getMessage());
        }
    }

    private static CameraEnumerationAndroid.CaptureFormat findClosestCaptureFormat(Camera.Parameters parameters, int i10, int i11, int i12) {
        List<CameraEnumerationAndroid.CaptureFormat.FramerateRange> listConvertFramerates = Camera1Enumerator.convertFramerates(parameters.getSupportedPreviewFpsRange());
        logger.debug("Available fps ranges: " + listConvertFramerates);
        CameraEnumerationAndroid.CaptureFormat.FramerateRange closestSupportedFramerateRange = CameraEnumerationAndroid.getClosestSupportedFramerateRange(listConvertFramerates, i12);
        Size closestSupportedSize = CameraEnumerationAndroid.getClosestSupportedSize(Camera1Enumerator.convertSizes(parameters.getSupportedPreviewSizes()), i10, i11);
        CameraEnumerationAndroid.reportCameraResolution(camera1ResolutionHistogram, closestSupportedSize);
        return new CameraEnumerationAndroid.CaptureFormat(closestSupportedSize.width, closestSupportedSize.height, closestSupportedFramerateRange);
    }

    private static Size findClosestPictureSize(Camera.Parameters parameters, int i10, int i11) {
        return CameraEnumerationAndroid.getClosestSupportedSize(Camera1Enumerator.convertSizes(parameters.getSupportedPictureSizes()), i10, i11);
    }

    private int getDeviceOrientation() {
        int rotation = ((WindowManager) this.applicationContext.getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation == 1) {
            return 90;
        }
        if (rotation != 2) {
            return rotation != 3 ? 0 : 270;
        }
        return 180;
    }

    private int getFrameOrientation() {
        int deviceOrientation = CameraSession.getDeviceOrientation(this.applicationContext);
        Camera.CameraInfo cameraInfo = this.info;
        if (cameraInfo.facing == 0) {
            deviceOrientation = 360 - deviceOrientation;
        }
        return (cameraInfo.orientation + deviceOrientation) % 360;
    }

    public static int getInfoRotation() {
        return mInfoRotation;
    }

    public static Camera1Session getInstance() {
        return mInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$listenForTextureFrames$0(VideoFrame videoFrame) {
        checkIsOnCameraThread();
        if (this.state != SessionState.RUNNING) {
            logger.debug("Texture frame captured but camera is no longer running.");
            return;
        }
        if (!this.firstFrameReported) {
            camera1StartTimeMsHistogram.addSample((int) TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.constructionTimeNs));
            this.firstFrameReported = true;
        }
        save_rotation = getFrameOrientation();
        VideoFrame videoFrame2 = new VideoFrame(CameraSession.createTextureBufferWithModifiedTransformMatrix((TextureBufferImpl) videoFrame.getBuffer(), this.info.facing == 1, 0), getFrameOrientation(), videoFrame.getTimestampNs());
        logger.debug("Texture send pic");
        this.events.onFrameCaptured(this, videoFrame2);
        videoFrame2.release();
    }

    private void listenForBytebufferFrames() {
        this.camera.setPreviewCallbackWithBuffer(new AnonymousClass2());
    }

    private void listenForBytebufferFramesWorkaround() {
        this.camera.setPreviewCallbackWithBuffer(new Camera.PreviewCallback() { // from class: org.webrtc.Camera1Session.3
            @Override // android.hardware.Camera.PreviewCallback
            public void onPreviewFrame(byte[] bArr, Camera camera) {
                Camera1Session.this.checkIsOnCameraThread();
                if (camera != Camera1Session.this.camera) {
                    Camera1Session.logger.error("Callback from a different camera. This should never happen.");
                } else if (Camera1Session.this.state != SessionState.RUNNING) {
                    Camera1Session.logger.debug("Bytebuffer frame captured but camera is no longer running.");
                } else {
                    Camera1Session.mLastBytes = bArr;
                    Camera1Session.this.camera.addCallbackBuffer(bArr);
                }
            }
        });
    }

    private void listenForTextureFrames() {
        this.surfaceTextureHelper.startListening(new VideoSink() { // from class: org.webrtc.a
            @Override // org.webrtc.VideoSink
            public final void onFrame(VideoFrame videoFrame) {
                this.f118026a.lambda$listenForTextureFrames$0(videoFrame);
            }
        });
    }

    private byte[] processByteData(int i10, byte[] bArr) throws Throwable {
        if (bArr == null) {
            return null;
        }
        try {
            byte[] bArrProcessDataByBitmap = processDataByBitmap(i10, bArr);
            return bArrProcessDataByBitmap == null ? processDataByYUV(i10, bArr) : bArrProcessDataByBitmap;
        } catch (Exception e10) {
            com.sand.airdroidkid.common.base.z1.a(e10, new StringBuilder("processByteData error "), logger);
            return processDataByYUV(i10, bArr);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private byte[] processDataByBitmap(int i10, byte[] bArr) throws Throwable {
        Throwable th;
        Bitmap bitmap;
        Exception exc;
        Bitmap bitmap2;
        byte[] bArr2;
        Bitmap bitmapDecodeByteArray;
        Bitmap bitmap3;
        Bitmap bitmap4;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap5 = null;
        byte[] byteArray = null;
        bitmap5 = null;
        try {
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
            try {
                Matrix matrix = new Matrix();
                matrix.postRotate(i10);
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, true);
            } catch (Exception e10) {
                exc = e10;
                bitmap4 = null;
                bArr2 = null;
            } catch (Throwable th2) {
                th = th2;
                bitmap3 = null;
            }
        } catch (Exception e11) {
            exc = e11;
            bitmap2 = null;
            bArr2 = null;
        } catch (Throwable th3) {
            th = th3;
            bitmap = null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
            byteArray = byteArrayOutputStream.toByteArray();
            logger.info("JPG");
            bitmapDecodeByteArray.recycle();
            bitmapCreateBitmap.recycle();
            return byteArray;
        } catch (Exception e12) {
            exc = e12;
            bArr2 = byteArray;
            bitmap4 = bitmapCreateBitmap;
            bitmap5 = bitmapDecodeByteArray;
            bitmap2 = bitmap4;
            try {
                logger.error("processDataByBitmap error " + exc.getMessage());
                if (bitmap5 != null) {
                    bitmap5.recycle();
                }
                if (bitmap2 != null) {
                    bitmap2.recycle();
                }
                return bArr2;
            } catch (Throwable th4) {
                th = th4;
                bitmap = bitmap2;
                if (bitmap5 != null) {
                    bitmap5.recycle();
                }
                if (bitmap != null) {
                    throw th;
                }
                bitmap.recycle();
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            bitmap3 = bitmapCreateBitmap;
            bitmap5 = bitmapDecodeByteArray;
            bitmap = bitmap3;
            if (bitmap5 != null) {
            }
            if (bitmap != null) {
            }
        }
    }

    private byte[] processDataByYUV(int i10, byte[] bArr) {
        try {
            YuvImage yuvImage = new YuvImage(bArr, 17, save_width, save_height, null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            yuvImage.compressToJpeg(new Rect(0, 0, save_width, save_height), 100, byteArrayOutputStream);
            logger.info("YUV");
            return processDataByBitmap(i10, byteArrayOutputStream.toByteArray());
        } catch (Exception e10) {
            com.sand.airdroidkid.common.base.z1.a(e10, new StringBuilder("processDataByYUV error "), logger);
            return null;
        }
    }

    private void startCapturing() {
        logger.debug("Start capturing");
        checkIsOnCameraThread();
        this.state = SessionState.RUNNING;
        this.camera.setErrorCallback(new Camera.ErrorCallback() { // from class: org.webrtc.Camera1Session.1
            @Override // android.hardware.Camera.ErrorCallback
            public void onError(int i10, Camera camera) {
                String strA = i10 == 100 ? "Camera server died!" : android.support.v4.media.a.a("Camera error: ", i10);
                Camera1Session.logger.error(strA);
                Camera1Session.this.stopInternal();
                if (i10 == 2) {
                    Camera1Session.this.events.onCameraDisconnected(Camera1Session.this);
                } else {
                    Camera1Session.this.events.onCameraError(Camera1Session.this, strA);
                }
            }
        });
        if (this.captureToTexture) {
            listenForTextureFrames();
            listenForBytebufferFramesWorkaround();
        } else {
            listenForBytebufferFrames();
        }
        try {
            this.camera.startPreview();
        } catch (RuntimeException e10) {
            stopInternal();
            this.events.onCameraError(this, e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopInternal() {
        Logger logger2 = logger;
        logger2.debug("Stop internal");
        checkIsOnCameraThread();
        SessionState sessionState = this.state;
        SessionState sessionState2 = SessionState.STOPPED;
        if (sessionState == sessionState2) {
            logger2.debug("Camera is already stopped");
            return;
        }
        this.state = sessionState2;
        this.surfaceTextureHelper.stopListening();
        try {
            this.camera.stopPreview();
        } catch (Exception e10) {
            com.sand.airdroidkid.common.base.z1.a(e10, new StringBuilder("stopPreview error "), logger);
        }
        try {
            this.camera.release();
        } catch (Exception e11) {
            com.sand.airdroidkid.common.base.z1.a(e11, new StringBuilder("release camera error "), logger);
        }
        this.events.onCameraClosed(this);
        mInstance = null;
        logger.info("stopInternal camera release done");
    }

    private static void updateCameraParameters(Camera camera, Camera.Parameters parameters, CameraEnumerationAndroid.CaptureFormat captureFormat, Size size, boolean z10, boolean z11, Camera.CameraInfo cameraInfo) {
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        CameraEnumerationAndroid.CaptureFormat.FramerateRange framerateRange = captureFormat.framerate;
        parameters.setPreviewFpsRange(framerateRange.min, framerateRange.max);
        parameters.setPreviewSize(captureFormat.width, captureFormat.height);
        parameters.setPictureSize(size.width, size.height);
        save_width = captureFormat.width;
        save_height = captureFormat.height;
        if (z10) {
            parameters.setPreviewFormat(17);
        }
        if (parameters.isVideoStabilizationSupported()) {
            parameters.setVideoStabilization(true);
        }
        if (supportedFocusModes != null && supportedFocusModes.contains("continuous-video")) {
            parameters.setFocusMode("continuous-video");
        }
        if (cameraInfo != null && cameraInfo.facing != 1) {
            if (z11) {
                parameters.setFlashMode("torch");
            } else {
                parameters.setFlashMode("off");
            }
        }
        logger.debug("preview format " + parameters.getPreviewFormat() + " pic " + parameters.getPictureFormat());
        camera.setParameters(parameters);
    }

    @Override // org.webrtc.CameraSession
    public void stop() {
        com.sand.airdroid.y1.a(new StringBuilder("Stop camera1 session on camera "), this.cameraId, logger);
        checkIsOnCameraThread();
        if (this.state != SessionState.STOPPED) {
            long jNanoTime = System.nanoTime();
            stopInternal();
            camera1StopTimeMsHistogram.addSample((int) TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime));
        }
    }

    public synchronized byte[] takePic(int i10) {
        int i11 = 0;
        this.mIsWaitEnd = false;
        try {
            this.camera.autoFocus(new Camera.AutoFocusCallback() { // from class: org.webrtc.Camera1Session.4
                @Override // android.hardware.Camera.AutoFocusCallback
                public void onAutoFocus(boolean z10, Camera camera) {
                    h2.a("onAutoFocus ", z10, Camera1Session.logger);
                    if (z10) {
                        Camera1Session.this.camera.takePicture(null, null, new Camera.PictureCallback() { // from class: org.webrtc.Camera1Session.4.1
                            @Override // android.hardware.Camera.PictureCallback
                            public void onPictureTaken(byte[] bArr, Camera camera2) {
                                if (bArr == null) {
                                    bArr = Camera1Session.mLastBytes;
                                }
                                Camera1Session.logger.info("takepic success");
                                Camera1Session camera1Session = Camera1Session.this;
                                camera1Session.mLastTakePic = bArr;
                                camera1Session.mIsWaitEnd = true;
                            }
                        });
                        return;
                    }
                    Camera1Session camera1Session = Camera1Session.this;
                    camera1Session.mLastTakePic = Camera1Session.mLastBytes;
                    camera1Session.mIsWaitEnd = true;
                }
            });
        } catch (Exception unused) {
        }
        while (true) {
            if (this.mIsWaitEnd) {
                break;
            }
            i11++;
            if (i11 > 20) {
                logger.info("takepic fail");
                this.mLastTakePic = mLastBytes;
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return processByteData(i10, this.mLastTakePic);
    }
}