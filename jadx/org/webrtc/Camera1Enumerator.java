package org.webrtc;

import android.hardware.Camera;
import android.os.SystemClock;
import androidx.camera.camera2.internal.o3;
import androidx.camera.camera2.internal.q2;
import java.util.ArrayList;
import java.util.List;
import org.apache.log4j.Logger;
import org.webrtc.CameraEnumerationAndroid;
import org.webrtc.CameraVideoCapturer;
import org.webrtc.InitWebRTCCameraEvent;

/* JADX INFO: loaded from: classes8.dex */
public class Camera1Enumerator implements CameraEnumerator {
    private static List<List<CameraEnumerationAndroid.CaptureFormat>> cachedSupportedFormats;
    private final boolean captureToTexture;
    private static final String TAG = "Camera1Enumerator";
    private static final Logger logger = Logger.getLogger("Camera1Enumerator");

    public Camera1Enumerator() {
        this(true);
    }

    static List<CameraEnumerationAndroid.CaptureFormat.FramerateRange> convertFramerates(List<int[]> list) {
        ArrayList arrayList = new ArrayList();
        for (int[] iArr : list) {
            arrayList.add(new CameraEnumerationAndroid.CaptureFormat.FramerateRange(iArr[0], iArr[1]));
        }
        return arrayList;
    }

    static List<Size> convertSizes(List<Camera.Size> list) {
        ArrayList arrayList = new ArrayList();
        for (Camera.Size size : list) {
            arrayList.add(new Size(size.width, size.height));
        }
        return arrayList;
    }

    private static List<CameraEnumerationAndroid.CaptureFormat> enumerateFormats(int i10) {
        int i11;
        Logger logger2 = logger;
        logger2.debug("Get supported formats for camera index " + i10 + ".");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Camera cameraOpen = null;
        try {
            try {
                logger2.debug("Opening camera with index " + i10);
                cameraOpen = Camera.open(i10);
                Camera.Parameters parameters = cameraOpen.getParameters();
                org.greenrobot.eventbus.c.f().q(new InitWebRTCCameraEvent(InitWebRTCCameraEvent.Type.OPEN_SUCCESS));
                logger2.debug("camera release");
                cameraOpen.release();
                ArrayList arrayList = new ArrayList();
                try {
                    List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
                    int i12 = 0;
                    if (supportedPreviewFpsRange != null) {
                        int[] iArr = supportedPreviewFpsRange.get(supportedPreviewFpsRange.size() - 1);
                        i12 = iArr[0];
                        i11 = iArr[1];
                    } else {
                        i11 = 0;
                    }
                    for (Camera.Size size : parameters.getSupportedPreviewSizes()) {
                        arrayList.add(new CameraEnumerationAndroid.CaptureFormat(size.width, size.height, i12, i11));
                    }
                } catch (Exception e10) {
                    logger.error("getSupportedFormats() failed on camera index " + i10, e10);
                }
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                Logger logger3 = logger;
                StringBuilder sbA = o3.a("Get supported formats for camera index ", i10, " done. Time spent: ");
                sbA.append(jElapsedRealtime2 - jElapsedRealtime);
                sbA.append(" ms.");
                logger3.debug(sbA.toString());
                return arrayList;
            } catch (RuntimeException e11) {
                Logger logger4 = logger;
                logger4.error("Open camera failed on camera index " + i10, e11);
                org.greenrobot.eventbus.c.f().q(new InitWebRTCCameraEvent(InitWebRTCCameraEvent.Type.OPEN_FAIL));
                ArrayList arrayList2 = new ArrayList();
                if (cameraOpen != null) {
                    logger4.debug("camera release");
                    cameraOpen.release();
                }
                return arrayList2;
            }
        } catch (Throwable th) {
            if (cameraOpen != null) {
                logger.debug("camera release");
                cameraOpen.release();
            }
            throw th;
        }
    }

    static int getCameraIndex(String str) {
        com.codebutler.android_websockets.b.a("getCameraIndex: ", str, logger);
        for (int i10 = 0; i10 < Camera.getNumberOfCameras(); i10++) {
            if (str.equals(getDeviceName(i10))) {
                return i10;
            }
        }
        throw new IllegalArgumentException(q2.a("No such camera: ", str));
    }

    @androidx.annotation.q0
    private static Camera.CameraInfo getCameraInfo(int i10) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        try {
            Camera.getCameraInfo(i10, cameraInfo);
            return cameraInfo;
        } catch (Exception e10) {
            logger.error("getCameraInfo failed on index " + i10, e10);
            return null;
        }
    }

    @androidx.annotation.q0
    static String getDeviceName(int i10) {
        Camera.CameraInfo cameraInfo = getCameraInfo(i10);
        if (cameraInfo == null) {
            return null;
        }
        StringBuilder sbA = androidx.work.impl.background.systemjob.d.a("Camera ", i10, ", Facing ", cameraInfo.facing == 1 ? "front" : "back", ", Orientation ");
        sbA.append(cameraInfo.orientation);
        return sbA.toString();
    }

    @Override // org.webrtc.CameraEnumerator
    public CameraVideoCapturer createCapturer(String str, CameraVideoCapturer.CameraEventsHandler cameraEventsHandler) {
        return new Camera1Capturer(str, cameraEventsHandler, this.captureToTexture);
    }

    @Override // org.webrtc.CameraEnumerator
    public String[] getDeviceNames() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < Camera.getNumberOfCameras(); i10++) {
            String deviceName = getDeviceName(i10);
            if (deviceName != null) {
                arrayList.add(deviceName);
                logger.debug("Index: " + i10 + ". " + deviceName);
            } else {
                logger.error("Index: " + i10 + ". Failed to query camera name.");
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    @Override // org.webrtc.CameraEnumerator
    public List<CameraEnumerationAndroid.CaptureFormat> getSupportedFormats(String str) {
        return getSupportedFormats(getCameraIndex(str));
    }

    @Override // org.webrtc.CameraEnumerator
    public boolean isBackFacing(String str) {
        Camera.CameraInfo cameraInfo = getCameraInfo(getCameraIndex(str));
        return cameraInfo != null && cameraInfo.facing == 0;
    }

    @Override // org.webrtc.CameraEnumerator
    public boolean isFrontFacing(String str) {
        Camera.CameraInfo cameraInfo = getCameraInfo(getCameraIndex(str));
        return cameraInfo != null && cameraInfo.facing == 1;
    }

    public Camera1Enumerator(boolean z10) {
        this.captureToTexture = z10;
    }

    static synchronized List<CameraEnumerationAndroid.CaptureFormat> getSupportedFormats(int i10) {
        try {
            List<List<CameraEnumerationAndroid.CaptureFormat>> list = cachedSupportedFormats;
            if (list == null) {
                cachedSupportedFormats = new ArrayList();
                for (int i11 = 0; i11 < Camera.getNumberOfCameras(); i11++) {
                    cachedSupportedFormats.add(enumerateFormats(i11));
                }
            } else if (!list.isEmpty()) {
                org.greenrobot.eventbus.c.f().q(new InitWebRTCCameraEvent(InitWebRTCCameraEvent.Type.OPEN_BY_CACHE));
            }
        } catch (Throwable th) {
            throw th;
        }
        return cachedSupportedFormats.get(i10);
    }
}