package org.webrtc;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import androidx.camera.camera2.internal.o3;
import com.sand.airdroid.common.jni.YuvUtils;
import com.sand.airdroid.h2;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import java.util.concurrent.TimeUnit;
import org.apache.log4j.Logger;
import org.webrtc.VideoFrame;

/* JADX INFO: loaded from: classes8.dex */
@TargetApi(21)
public class ScreenCapturerAndroid2 implements VideoCapturer {
    private static final int CHECK_LISTENER_TIME = 3000;
    private static final int DEFAULT_LUM = 2560;
    private static final int DISPLAY_FLAGS = 3;
    private static final int MAX_FRAME_COUNT = 360;
    private static final int VIRTUAL_DISPLAY_DPI = 400;
    private static int height;
    private static final Logger logger = Logger.getLogger("ScreenCapturerAndroid2");
    private static int mBlockColor;
    private static String mBlockText;
    private static int mBlockTextColor;
    private static float mBlockTextSizeSp;
    private static boolean mIsBlockOn;
    private static boolean mIsIncreaseBrightNess;
    private static byte[] mLastByteData;
    private static int width;
    private Context applicationContext;

    @androidx.annotation.q0
    private CapturerObserver capturerObserver;
    private Handler mCallBackHandler;
    private CaptureMODE mCaptureMODE;
    private String mCaptureName;
    private int mDpi;
    int mFrameCount;
    private ImageReader mImageReader;
    private int mInitOri;
    private boolean mIsCapturerObserverStart;
    private int mLastOri;
    private VideoFrame.VideoQualityMode mMode;
    View mTransparentView;
    private WindowManager mWindowManager;

    @androidx.annotation.q0
    private MediaProjection mediaProjection;
    private final MediaProjection.Callback mediaProjectionCallback;

    @androidx.annotation.q0
    private MediaProjectionManager mediaProjectionManager;
    private Intent mediaProjectionPermissionResultData;

    @androidx.annotation.q0
    private SurfaceTextureHelper surfaceTextureHelper;

    @androidx.annotation.q0
    private VirtualDisplay virtualDisplay;
    private boolean mIsNeedAppendRotation = true;
    private long numCapturedFrames = 0;
    private boolean isDisposed = false;
    private boolean mIsPasue = false;
    private Object mCaptureFormatLock = new Object();
    private Runnable mGetImageRunnable = new Runnable() { // from class: org.webrtc.ScreenCapturerAndroid2.3
        @Override // java.lang.Runnable
        public void run() {
            if (ScreenCapturerAndroid2.this.mImageReader == null || !ScreenCapturerAndroid2.this.mIsCapturerObserverStart) {
                return;
            }
            ScreenCapturerAndroid2.this.surfaceTextureHelper.getHandler().removeCallbacks(ScreenCapturerAndroid2.this.mGetImageRunnable);
            try {
                ScreenCapturerAndroid2.this.processGetImage();
                ScreenCapturerAndroid2 screenCapturerAndroid2 = ScreenCapturerAndroid2.this;
                if (screenCapturerAndroid2.mFrameCount >= ScreenCapturerAndroid2.MAX_FRAME_COUNT) {
                    ScreenCapturerAndroid2.logger.debug("image listener");
                    ScreenCapturerAndroid2.this.initImageReaderListener();
                } else {
                    if (screenCapturerAndroid2.mCaptureMODE == CaptureMODE.MIX_MODE) {
                        ScreenCapturerAndroid2.this.mFrameCount++;
                    }
                    ScreenCapturerAndroid2.this.surfaceTextureHelper.getHandler().postDelayed(ScreenCapturerAndroid2.this.mGetImageRunnable, 10L);
                }
            } catch (Throwable th) {
                ScreenCapturerAndroid2 screenCapturerAndroid22 = ScreenCapturerAndroid2.this;
                if (screenCapturerAndroid22.mFrameCount < ScreenCapturerAndroid2.MAX_FRAME_COUNT) {
                    if (screenCapturerAndroid22.mCaptureMODE == CaptureMODE.MIX_MODE) {
                        ScreenCapturerAndroid2.this.mFrameCount++;
                    }
                    ScreenCapturerAndroid2.this.surfaceTextureHelper.getHandler().postDelayed(ScreenCapturerAndroid2.this.mGetImageRunnable, 10L);
                } else {
                    ScreenCapturerAndroid2.logger.debug("image listener");
                    ScreenCapturerAndroid2.this.initImageReaderListener();
                }
                throw th;
            }
        }
    };

    public enum CaptureMODE {
        LISTENER_MODE,
        MANUALLY_MODE,
        MIX_MODE
    }

    public ScreenCapturerAndroid2(Intent intent, MediaProjection.Callback callback) {
        logger.debug("ScreenCapturerAndroid2 create");
        this.mediaProjectionPermissionResultData = intent;
        this.mediaProjectionCallback = callback;
        this.mFrameCount = 0;
        this.mMode = VideoFrame.VideoQualityMode.MODE_AUTO_LIMIT_MIN_LEN;
        this.mCaptureMODE = CaptureMODE.MIX_MODE;
    }

    private boolean checkBufferIsEnoughForBitmap(Buffer buffer, Bitmap bitmap) {
        char c10;
        if (bitmap == null) {
            return false;
        }
        int iRemaining = buffer.remaining();
        if (buffer instanceof ByteBuffer) {
            c10 = 0;
        } else if (buffer instanceof ShortBuffer) {
            c10 = 1;
        } else {
            if (!(buffer instanceof IntBuffer)) {
                throw new RuntimeException("unsupported Buffer subclass");
            }
            c10 = 2;
        }
        if ((((long) iRemaining) << c10) >= bitmap.getByteCount()) {
            return true;
        }
        logger.error("Buffer not large enough for pixels");
        return false;
    }

    private void checkNotDisposed() {
        if (this.isDisposed) {
            throw new RuntimeException("capturer is disposed.");
        }
    }

    private boolean checkOrientation() {
        int frameOrientation = getFrameOrientation();
        int i10 = this.mLastOri;
        return (i10 == frameOrientation || i10 + frameOrientation == 180 || i10 + frameOrientation == MAX_FRAME_COUNT) ? false : true;
    }

    public static Bitmap createSolidColorBitmap(Bitmap bitmap, int i10, String str, int i11, float f10) {
        bitmap.eraseColor(i10);
        float fMin = (f10 * Math.min(bitmap.getWidth(), bitmap.getHeight())) / 320.0f;
        if (str != null && !str.isEmpty()) {
            Canvas canvas = new Canvas(bitmap);
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(fMin);
            textPaint.setColor(i11);
            textPaint.setAntiAlias(true);
            textPaint.setStyle(Paint.Style.FILL);
            StaticLayout staticLayout = new StaticLayout(str, textPaint, canvas.getWidth(), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            canvas.translate(0.0f, (canvas.getHeight() - staticLayout.getHeight()) / 2.0f);
            staticLayout.draw(canvas);
        }
        return bitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createVirtualDisplay() {
        if (this.mImageReader != null) {
            this.surfaceTextureHelper.getHandler().removeCallbacks(this.mGetImageRunnable);
            this.mImageReader.setOnImageAvailableListener(null, this.surfaceTextureHelper.getHandler());
            try {
                logger.debug("createVirtualDisplay release ImageReader");
                this.mImageReader.close();
            } catch (Exception e10) {
                com.sand.airdroidkid.common.base.z1.a(e10, new StringBuilder("createVirtualDisplay release ImageReader error "), logger);
            }
        }
        this.mImageReader = ImageReader.newInstance(width, height, 1, 2);
        if (TextUtils.isEmpty(this.mCaptureName)) {
            this.mCaptureName = "AirDroid_ScreenCapture";
        }
        this.virtualDisplay = this.mediaProjection.createVirtualDisplay(this.mCaptureName, width, height, 400, 16, this.mImageReader.getSurface(), null, null);
        this.mFrameCount = 0;
        mLastByteData = null;
        startGetImage();
    }

    private static String getPathByFileNameInSdcard(String str) {
        File file = new File(getSdcardPath(), str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    private byte[] getScreenshot2() throws IOException {
        byte[] bArr;
        Bitmap bitmapChangeLum;
        Bitmap bitmapCreateSolidColorBitmap;
        ImageReader imageReader = this.mImageReader;
        if (imageReader != null) {
            try {
                Image imageAcquireLatestImage = imageReader.acquireLatestImage();
                if (imageAcquireLatestImage != null) {
                    Image.Plane[] planes = imageAcquireLatestImage.getPlanes();
                    Buffer buffer = planes[0].getBuffer();
                    int pixelStride = planes[0].getPixelStride();
                    int rowStride = planes[0].getRowStride() - (width * pixelStride);
                    imageAcquireLatestImage.close();
                    if (buffer == null) {
                        logger.warn("Empty buffer");
                        return null;
                    }
                    if (mIsBlockOn) {
                        bitmapCreateSolidColorBitmap = createSolidColorBitmap(Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_4444), mBlockColor, mBlockText, mBlockTextColor, mBlockTextSizeSp);
                    } else {
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((rowStride / pixelStride) + width, height, Bitmap.Config.ARGB_8888);
                        if (!checkBufferIsEnoughForBitmap(buffer, bitmapCreateBitmap)) {
                            if (bitmapCreateBitmap != null) {
                                bitmapCreateBitmap.recycle();
                            }
                            return null;
                        }
                        bitmapCreateBitmap.copyPixelsFromBuffer(buffer);
                        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, width, height);
                        if (mIsIncreaseBrightNess) {
                            bitmapChangeLum = changeLum(bitmapCreateBitmap2, DEFAULT_LUM);
                            Logger logger2 = logger;
                            StringBuilder sb2 = new StringBuilder("lum width ");
                            sb2.append(width);
                            sb2.append(" height ");
                            com.sand.airdroid.y1.a(sb2, height, logger2);
                        } else {
                            bitmapChangeLum = bitmapCreateBitmap2;
                        }
                        bitmapCreateBitmap.recycle();
                        bitmapCreateSolidColorBitmap = bitmapChangeLum;
                    }
                    if (this.mIsPasue || bitmapCreateSolidColorBitmap == null) {
                        logger.debug("pause, ignore data");
                    } else {
                        sendFrame(processBitmapToJavaI420Buffer(bitmapCreateSolidColorBitmap));
                    }
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapCreateSolidColorBitmap.getByteCount());
                    bitmapCreateSolidColorBitmap.copyPixelsToBuffer(byteBufferAllocate);
                    mLastByteData = byteBufferAllocate.array();
                    bitmapCreateSolidColorBitmap.recycle();
                    return null;
                }
                if (!this.mIsPasue && (bArr = mLastByteData) != null && bArr.length > 0) {
                    Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap3.copyPixelsFromBuffer(ByteBuffer.wrap(mLastByteData));
                    if (mIsBlockOn) {
                        bitmapCreateBitmap3 = createSolidColorBitmap(bitmapCreateBitmap3, mBlockColor, mBlockText, mBlockTextColor, mBlockTextSizeSp);
                    } else if (mIsIncreaseBrightNess) {
                        bitmapCreateBitmap3 = changeLum(bitmapCreateBitmap3, DEFAULT_LUM);
                        Logger logger3 = logger;
                        StringBuilder sb3 = new StringBuilder("lum width ");
                        sb3.append(width);
                        sb3.append(" height ");
                        com.sand.airdroid.y1.a(sb3, height, logger3);
                    }
                    sendFrame(processBitmapToJavaI420Buffer(bitmapCreateBitmap3));
                    bitmapCreateBitmap3.recycle();
                }
            } catch (Exception e10) {
                com.sand.airdroidkid.common.base.z1.a(e10, new StringBuilder("acquireLatestImage error "), logger);
            }
        }
        return null;
    }

    private static String getSdcardPath() {
        return android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
    }

    private void handleErrorOfImage() {
        ImageReader imageReader = this.mImageReader;
        if (imageReader != null) {
            try {
                Image imageAcquireLatestImage = imageReader.acquireLatestImage();
                if (imageAcquireLatestImage != null) {
                    imageAcquireLatestImage.close();
                }
            } catch (Exception e10) {
                logger.error("handleErrorOfImage " + Log.getStackTraceString(e10));
            }
        }
    }

    private void handleRotateChanged() {
        releaseResource();
        renewResource();
    }

    public static void increaseBrightNess(boolean z10) {
        mIsIncreaseBrightNess = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initImageReaderListener() {
        try {
            Image imageAcquireLatestImage = this.mImageReader.acquireLatestImage();
            if (imageAcquireLatestImage != null) {
                logger.error("initImageReaderListener close image");
                imageAcquireLatestImage.close();
            }
        } catch (Exception e10) {
            com.sand.airdroidkid.common.base.z1.a(e10, new StringBuilder("initImageReaderListener close image err "), logger);
        }
        this.mImageReader.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: org.webrtc.ScreenCapturerAndroid2.4
            @Override // android.media.ImageReader.OnImageAvailableListener
            public void onImageAvailable(ImageReader imageReader) {
                ScreenCapturerAndroid2.this.surfaceTextureHelper.getHandler().removeCallbacks(ScreenCapturerAndroid2.this.mGetImageRunnable);
                ThreadUtils.invokeAtFrontUninterruptibly(ScreenCapturerAndroid2.this.surfaceTextureHelper.getHandler(), new Runnable() { // from class: org.webrtc.ScreenCapturerAndroid2.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (ScreenCapturerAndroid2.this.mImageReader == null || !ScreenCapturerAndroid2.this.mIsCapturerObserverStart) {
                            return;
                        }
                        ScreenCapturerAndroid2.this.processGetImage();
                    }
                });
            }
        }, this.surfaceTextureHelper.getHandler());
    }

    private static String newSaveScreenshotFile() {
        return getPathByFileNameInSdcard("DCIM/Screenshots") + "/" + System.currentTimeMillis() + ".jpg";
    }

    private JavaI420Buffer processBitmapToJavaI420Buffer(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        int i10 = width;
        int i11 = height;
        int i12 = i10 * i11;
        int i13 = (i12 * 3) / 2;
        int i14 = i12 / 4;
        YuvUtils.allocateMemo(i13, i12 * 4, i13);
        byte[] bArr = new byte[i13];
        YuvUtils.rgbToYuvBylibyuv(bitmap, bArr);
        YuvUtils.releaseMemo();
        JavaI420Buffer javaI420BufferAllocate = JavaI420Buffer.allocate(i10, i11);
        javaI420BufferAllocate.getDataY().put(bArr, 0, i12).flip();
        javaI420BufferAllocate.getDataU().put(bArr, i12, i14).flip();
        javaI420BufferAllocate.getDataV().put(bArr, i12 + i14, i14).flip();
        return javaI420BufferAllocate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processGetImage() {
        try {
            if (checkOrientation()) {
                this.mLastOri = getFrameOrientation();
                handleRotateChanged();
                return;
            }
            synchronized (this.mCaptureFormatLock) {
                try {
                    byte[] screenshot2 = getScreenshot2();
                    if (screenshot2 == null) {
                        return;
                    }
                    if (screenshot2.length < 1) {
                    }
                } finally {
                }
            }
        } catch (IOException e10) {
            logger.error("IOException " + e10.getMessage());
            handleErrorOfImage();
        } catch (Exception e11) {
            com.sand.airdroidkid.common.base.z1.a(e11, new StringBuilder("Exception "), logger);
            handleErrorOfImage();
        }
    }

    private void releaseResource() {
        ImageReader imageReader = this.mImageReader;
        if (imageReader != null) {
            imageReader.setOnImageAvailableListener(null, null);
            this.mImageReader.close();
            this.mImageReader = null;
        }
        VirtualDisplay virtualDisplay = this.virtualDisplay;
        if (virtualDisplay != null) {
            virtualDisplay.release();
            this.virtualDisplay = null;
        }
    }

    private void renewResource() {
        if (this.mediaProjectionPermissionResultData == null) {
            return;
        }
        logger.debug("renewResource");
        this.mediaProjection.registerCallback(this.mediaProjectionCallback, this.surfaceTextureHelper.getHandler());
        int i10 = width;
        width = height;
        height = i10;
        createVirtualDisplay();
    }

    public static String saveToFile() {
        byte[] bArr = mLastByteData;
        if (bArr == null) {
            return null;
        }
        File file = new File(newSaveScreenshotFile());
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            fileOutputStream.write(byteArrayOutputStream.toByteArray());
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (IOException e10) {
            logger.error("error " + Log.getStackTraceString(e10));
        }
        return file.getAbsolutePath();
    }

    private void sendFrame(JavaI420Buffer javaI420Buffer) {
        if (javaI420Buffer == null) {
            return;
        }
        int frameOrientation = getFrameOrientation();
        VideoFrame videoFrame = new VideoFrame(javaI420Buffer, this.mIsNeedAppendRotation ? frameOrientation : 0, TimeUnit.MILLISECONDS.toNanos(SystemClock.elapsedRealtime()));
        videoFrame.setIsScreenShare(true);
        videoFrame.setVideoQualityMode(this.mMode);
        videoFrame.setDPI(this.mDpi);
        Logger logger2 = logger;
        StringBuilder sbA = o3.a("send pic ori ", frameOrientation, " w ");
        sbA.append(width);
        sbA.append(" h ");
        sbA.append(height);
        sbA.append(" mInitOri ");
        com.sand.airdroid.y1.a(sbA, this.mInitOri, logger2);
        this.capturerObserver.onFrameCaptured(videoFrame);
        videoFrame.release();
    }

    public static void setBlock(boolean z10, int i10, String str, int i11, float f10) {
        mIsBlockOn = z10;
        mBlockColor = i10;
        mBlockText = str;
        mBlockTextColor = i11;
        mBlockTextSizeSp = f10;
    }

    private void startGetImage() {
        this.surfaceTextureHelper.getHandler().removeCallbacks(this.mGetImageRunnable);
        CaptureMODE captureMODE = this.mCaptureMODE;
        if (captureMODE == CaptureMODE.LISTENER_MODE) {
            initImageReaderListener();
        } else if (captureMODE == CaptureMODE.MANUALLY_MODE || captureMODE == CaptureMODE.MIX_MODE) {
            this.surfaceTextureHelper.getHandler().post(this.mGetImageRunnable);
        }
    }

    @Override // org.webrtc.VideoCapturer
    public synchronized void changeCaptureFormat(int i10, int i11, int i12) {
        checkNotDisposed();
        logger.debug("changeCaptureFormat w " + i10 + " h " + i11);
        synchronized (this.mCaptureFormatLock) {
            width = i10;
            height = i11;
        }
        if (this.virtualDisplay == null) {
            return;
        }
        ThreadUtils.invokeAtFrontUninterruptibly(this.surfaceTextureHelper.getHandler(), new Runnable() { // from class: org.webrtc.ScreenCapturerAndroid2.2
            @Override // java.lang.Runnable
            public void run() {
                ScreenCapturerAndroid2.this.virtualDisplay.release();
                ScreenCapturerAndroid2.this.createVirtualDisplay();
            }
        });
    }

    public Bitmap changeLum(Bitmap bitmap, int i10) {
        if (bitmap == null) {
            return null;
        }
        float f10 = (i10 * 1.0f) / 128.0f;
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setScale(f10, f10, f10, 1.0f);
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    @Override // org.webrtc.VideoCapturer
    public synchronized void dispose() {
        this.isDisposed = true;
    }

    public CaptureMODE getCaptureMode() {
        return this.mCaptureMODE;
    }

    int getFrameOrientation() {
        WindowManager windowManager = this.mWindowManager;
        if (windowManager == null) {
            return 0;
        }
        int rotation = windowManager.getDefaultDisplay().getRotation();
        if (rotation == 1) {
            return 90;
        }
        if (rotation != 2) {
            return rotation != 3 ? 0 : 270;
        }
        return 180;
    }

    @androidx.annotation.q0
    public MediaProjection getMediaProjection() {
        return this.mediaProjection;
    }

    public long getNumCapturedFrames() {
        return this.numCapturedFrames;
    }

    public VideoFrame.VideoQualityMode getVideoMode() {
        return this.mMode;
    }

    @Override // org.webrtc.VideoCapturer
    public synchronized void initialize(SurfaceTextureHelper surfaceTextureHelper, Context context, CapturerObserver capturerObserver) {
        checkNotDisposed();
        if (capturerObserver == null) {
            throw new RuntimeException("capturerObserver not set.");
        }
        this.capturerObserver = capturerObserver;
        if (surfaceTextureHelper == null) {
            throw new RuntimeException("surfaceTextureHelper not set.");
        }
        this.surfaceTextureHelper = surfaceTextureHelper;
        this.mediaProjectionManager = (MediaProjectionManager) context.getSystemService("media_projection");
        this.applicationContext = context;
        this.mWindowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.mWindowManager.getDefaultDisplay().getMetrics(displayMetrics);
        this.mDpi = displayMetrics.densityDpi;
        this.mLastOri = getFrameOrientation();
        this.mInitOri = getFrameOrientation();
        this.mTransparentView = new View(context);
    }

    @Override // org.webrtc.VideoCapturer
    public boolean isScreencast() {
        return false;
    }

    @Override // org.webrtc.VideoCapturer
    public void pauseCapture(boolean z10) {
        h2.a("pauseCapture ", z10, logger);
        this.mIsPasue = z10;
    }

    public void setCallBackHandler(Handler handler) {
        this.mCallBackHandler = handler;
    }

    public void setCaptureMode(CaptureMODE captureMODE) {
        this.mCaptureMODE = captureMODE;
    }

    public void setCaptureName(String str) {
        this.mCaptureName = str;
    }

    public void setIsNeedAppendRotation(boolean z10) {
        this.mIsNeedAppendRotation = z10;
    }

    public void setNewResultData(Intent intent) {
        logger.debug("setNewResultData");
        this.mediaProjectionPermissionResultData = intent;
    }

    public void setVideoQualityMode(VideoFrame.VideoQualityMode videoQualityMode) {
        this.mMode = videoQualityMode;
    }

    @Override // org.webrtc.VideoCapturer
    public synchronized void startCapture(int i10, int i11, int i12) {
        try {
            checkNotDisposed();
            Logger logger2 = logger;
            logger2.debug("mLastOri " + this.mLastOri + " width " + i10 + " height " + i11);
            int i13 = this.mLastOri;
            if (i13 == 0 || i13 == 180) {
                width = i10;
                height = i11;
            } else {
                width = i10;
                height = i11;
            }
            Intent intent = this.mediaProjectionPermissionResultData;
            if (intent == null) {
                return;
            }
            this.mediaProjection = this.mediaProjectionManager.getMediaProjection(-1, intent);
            if (this.mCallBackHandler == null && Looper.myLooper() == null) {
                logger2.info("callback handler null and looper not prepare");
                Looper.prepare();
            }
            MediaProjection mediaProjection = this.mediaProjection;
            MediaProjection.Callback callback = this.mediaProjectionCallback;
            Handler handler = this.mCallBackHandler;
            if (handler == null) {
                handler = null;
            }
            mediaProjection.registerCallback(callback, handler);
            logger2.debug("screen mIsCapturerObserverStart " + this.mIsCapturerObserverStart);
            if (!this.mIsCapturerObserverStart) {
                this.capturerObserver.onCapturerStarted(true);
                this.mIsCapturerObserverStart = true;
            }
            createVirtualDisplay();
            logger2.debug("startCapture");
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // org.webrtc.VideoCapturer
    public synchronized void stopCapture() {
        try {
            checkNotDisposed();
            this.mIsCapturerObserverStart = false;
            ThreadUtils.invokeAtFrontUninterruptibly(this.surfaceTextureHelper.getHandler(), new Runnable() { // from class: org.webrtc.ScreenCapturerAndroid2.1
                @Override // java.lang.Runnable
                public void run() {
                    ScreenCapturerAndroid2.this.surfaceTextureHelper.getHandler().removeCallbacks(ScreenCapturerAndroid2.this.mGetImageRunnable);
                    ScreenCapturerAndroid2.this.surfaceTextureHelper.stopListening();
                    ScreenCapturerAndroid2.this.capturerObserver.onCapturerStopped();
                    if (ScreenCapturerAndroid2.this.mImageReader != null) {
                        ScreenCapturerAndroid2.this.mImageReader.setOnImageAvailableListener(null, null);
                        ScreenCapturerAndroid2.this.mImageReader.close();
                        ScreenCapturerAndroid2.this.mImageReader = null;
                    }
                    if (ScreenCapturerAndroid2.this.virtualDisplay != null) {
                        ScreenCapturerAndroid2.this.virtualDisplay.release();
                        ScreenCapturerAndroid2.this.virtualDisplay = null;
                    }
                    if (ScreenCapturerAndroid2.this.mediaProjection != null) {
                        ScreenCapturerAndroid2.this.mediaProjection.unregisterCallback(ScreenCapturerAndroid2.this.mediaProjectionCallback);
                        ScreenCapturerAndroid2.this.mediaProjection.stop();
                        ScreenCapturerAndroid2.this.mediaProjection = null;
                    }
                    ScreenCapturerAndroid2.this.mediaProjectionPermissionResultData = null;
                    ScreenCapturerAndroid2.logger.debug("stopCapture");
                }
            });
        } catch (Exception e10) {
            logger.error("error " + e10.getMessage());
        }
    }
}