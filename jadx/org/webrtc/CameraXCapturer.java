package org.webrtc;

import android.content.Context;
import android.graphics.PointF;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Range;
import androidx.camera.core.CameraControl;
import androidx.camera.core.f3;
import androidx.camera.core.n2;
import androidx.camera.core.t3;
import androidx.camera.core.w3;
import androidx.camera.core.x0;
import com.sand.airdroid.h2;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.log4j.Logger;
import org.webrtc.CameraSession;
import org.webrtc.CameraVideoCapturer;

/* JADX INFO: compiled from: CameraXCapturer.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 K2\u00020\u0001:\u0001KB=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u000f*\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u000f*\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u0019Ja\u0010)\u001a\u00020(2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020\u0015H\u0014¢\u0006\u0004\b)\u0010*J!\u0010.\u001a\u00020(2\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010-\u001a\u00020\u0015H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020(2\u0006\u00100\u001a\u00020\u000fH\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000fH\u0016¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020(2\u0006\u00105\u001a\u00020#H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020#H\u0016¢\u0006\u0004\b8\u00109J\u0015\u0010;\u001a\b\u0012\u0004\u0012\u00020#0:H\u0016¢\u0006\u0004\b;\u0010<J\u001f\u0010=\u001a\u00020(2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010?R\u001c\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010@R\u0018\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR$\u0010E\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010J¨\u0006L"}, d2 = {"Lorg/webrtc/CameraXCapturer;", "Lorg/webrtc/CameraCapturer;", "Lorg/webrtc/CameraXEnumerator;", "enumerator", "Landroidx/lifecycle/o0;", "lifecycleOwner", "", "cameraName", "Lorg/webrtc/CameraVideoCapturer$CameraEventsHandler;", "eventsHandler", "", "Landroidx/camera/core/t3;", "useCases", "<init>", "(Lorg/webrtc/CameraXEnumerator;Landroidx/lifecycle/o0;Ljava/lang/String;Lorg/webrtc/CameraVideoCapturer$CameraEventsHandler;[Landroidx/camera/core/t3;)V", "", "x", "y", "Landroid/graphics/PointF;", "getAdjustedPoint", "(FF)Landroid/graphics/PointF;", "", "isLogicalMultiCameraSupported", "()Z", "mapToLinear", "(F)F", "mapFromLinear", "Lorg/webrtc/CameraSession$CreateSessionCallback;", "createSessionCallback", "Lorg/webrtc/CameraSession$Events;", "events", "Landroid/content/Context;", "applicationContext", "Lorg/webrtc/SurfaceTextureHelper;", "surfaceTextureHelper", "", "width", "height", "framerate", "openFlashLight", "", "createCameraSession", "(Lorg/webrtc/CameraSession$CreateSessionCallback;Lorg/webrtc/CameraSession$Events;Landroid/content/Context;Lorg/webrtc/SurfaceTextureHelper;Ljava/lang/String;IIIZ)V", "Lorg/webrtc/CameraVideoCapturer$CameraSwitchHandler;", "switchEventsHandler", "open", "openCameraFlashLight", "(Lorg/webrtc/CameraVideoCapturer$CameraSwitchHandler;Z)V", "ratio", "setZoomRatio", "(F)V", "getZoomRatio", "()F", "value", "setExposureIndex", "(I)V", "getExposureIndex", "()I", "Landroid/util/Range;", "getExposureRange", "()Landroid/util/Range;", "requestFocus", "(FF)V", "Landroidx/lifecycle/o0;", "[Landroidx/camera/core/t3;", "Lorg/webrtc/CameraXSession;", "cameraSession", "Lorg/webrtc/CameraXSession;", "Landroidx/camera/core/p;", "currentCamera", "Landroidx/camera/core/p;", "getCurrentCamera", "()Landroidx/camera/core/p;", "setCurrentCamera", "(Landroidx/camera/core/p;)V", "Companion", "libjingle_peerconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@androidx.camera.camera2.interop.n
public final class CameraXCapturer extends CameraCapturer {

    @qd.l
    public static final Companion Companion = new Companion(null);
    private static final Logger logger = Logger.getLogger("CameraXCapturer");

    @qd.m
    private CameraXSession cameraSession;

    @qd.m
    private androidx.camera.core.p currentCamera;

    @qd.l
    private final androidx.lifecycle.o0 lifecycleOwner;

    @qd.l
    private final t3[] useCases;

    /* JADX INFO: compiled from: CameraXCapturer.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lorg/webrtc/CameraXCapturer$Companion;", "", "<init>", "()V", "logger", "Lorg/apache/log4j/Logger;", "kotlin.jvm.PlatformType", "libjingle_peerconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraXCapturer(@qd.l CameraXEnumerator enumerator, @qd.l androidx.lifecycle.o0 lifecycleOwner, @qd.m String str, @qd.m CameraVideoCapturer.CameraEventsHandler cameraEventsHandler, @qd.l t3[] useCases) {
        super(str, cameraEventsHandler, enumerator);
        Intrinsics.p(enumerator, "enumerator");
        Intrinsics.p(lifecycleOwner, "lifecycleOwner");
        Intrinsics.p(useCases, "useCases");
        this.lifecycleOwner = lifecycleOwner;
        this.useCases = useCases;
    }

    private final PointF getAdjustedPoint(float f10, float f11) {
        CameraXSession cameraXSession = this.cameraSession;
        int frameOrientation = cameraXSession != null ? cameraXSession.getFrameOrientation() : 0;
        CameraXSession cameraXSession2 = this.cameraSession;
        boolean zIsCameraFrontFacing = cameraXSession2 != null ? cameraXSession2.isCameraFrontFacing() : false;
        if (frameOrientation == 90) {
            if (!zIsCameraFrontFacing) {
            }
            float f12 = f11;
            f11 = f10;
            f10 = f12;
            return new PointF(f10, f11);
        }
        if (frameOrientation != 180) {
            if (frameOrientation != 270) {
                if (zIsCameraFrontFacing) {
                    f10 = 1.0f - f10;
                }
            } else if (zIsCameraFrontFacing) {
                f11 = 1.0f - f11;
            } else {
                float f13 = 1.0f - f11;
                f11 = f10;
                f10 = f13;
            }
        } else if (zIsCameraFrontFacing) {
            f11 = 1.0f - f11;
        } else {
            f10 = 1.0f - f10;
            f11 = 1.0f - f11;
        }
        return new PointF(f10, f11);
        f10 = 1.0f - f10;
        float f122 = f11;
        f11 = f10;
        f10 = f122;
        return new PointF(f10, f11);
    }

    private final boolean isLogicalMultiCameraSupported() {
        androidx.camera.core.v vVarB;
        androidx.camera.core.p pVar = this.currentCamera;
        if (pVar == null || (vVarB = pVar.b()) == null) {
            return false;
        }
        return vVarB.v();
    }

    private final float mapFromLinear(float f10) {
        androidx.camera.core.v vVarB;
        androidx.lifecycle.v0<w3> v0VarS;
        w3 w3VarF;
        androidx.camera.core.v vVarB2;
        androidx.lifecycle.v0<w3> v0VarS2;
        w3 w3VarF2;
        androidx.camera.core.p pVar = this.currentCamera;
        float fC = (pVar == null || (vVarB2 = pVar.b()) == null || (v0VarS2 = vVarB2.s()) == null || (w3VarF2 = v0VarS2.f()) == null) ? 0.0f : w3VarF2.c();
        androidx.camera.core.p pVar2 = this.currentCamera;
        return (((((pVar2 == null || (vVarB = pVar2.b()) == null || (v0VarS = vVarB.s()) == null || (w3VarF = v0VarS.f()) == null) ? 1.0f : w3VarF.a()) - fC) * (f10 - 0.0f)) / 1.0f) + fC;
    }

    private final float mapToLinear(float f10) {
        androidx.camera.core.v vVarB;
        androidx.lifecycle.v0<w3> v0VarS;
        w3 w3VarF;
        androidx.camera.core.v vVarB2;
        androidx.lifecycle.v0<w3> v0VarS2;
        w3 w3VarF2;
        androidx.camera.core.p pVar = this.currentCamera;
        float fC = (pVar == null || (vVarB2 = pVar.b()) == null || (v0VarS2 = vVarB2.s()) == null || (w3VarF2 = v0VarS2.f()) == null) ? 0.0f : w3VarF2.c();
        androidx.camera.core.p pVar2 = this.currentCamera;
        return (((f10 - fC) * 1.0f) / (((pVar2 == null || (vVarB = pVar2.b()) == null || (v0VarS = vVarB.s()) == null || (w3VarF = v0VarS.f()) == null) ? 1.0f : w3VarF.a()) - fC)) + 0.0f;
    }

    @Override // org.webrtc.CameraCapturer
    protected void createCameraSession(@qd.m final CameraSession.CreateSessionCallback createSessionCallback, @qd.m final CameraSession.Events events, @qd.m Context context, @qd.m SurfaceTextureHelper surfaceTextureHelper, @qd.m String str, int i10, int i11, int i12, boolean z10) {
        CameraSession.CreateSessionCallback createSessionCallback2 = new CameraSession.CreateSessionCallback() { // from class: org.webrtc.CameraXCapturer.createCameraSession.1
            @Override // org.webrtc.CameraSession.CreateSessionCallback
            public void onCaptureSessionConfigured(CameraCaptureSession cameraCaptureSession, CaptureRequest.Builder builder, CameraCaptureSession.CaptureCallback captureCallback, Handler handler) {
                CameraSession.CreateSessionCallback createSessionCallback3 = createSessionCallback;
                if (createSessionCallback3 != null) {
                    createSessionCallback3.onCaptureSessionConfigured(cameraCaptureSession, builder, captureCallback, handler);
                }
            }

            @Override // org.webrtc.CameraSession.CreateSessionCallback
            public void onDone(CameraSession session) {
                Intrinsics.p(session, "session");
                CameraSession.CreateSessionCallback createSessionCallback3 = createSessionCallback;
                if (createSessionCallback3 != null) {
                    createSessionCallback3.onDone(session);
                }
                CameraXSession cameraXSession = (CameraXSession) session;
                this.cameraSession = cameraXSession;
                this.setCurrentCamera(cameraXSession.getCamera());
            }

            @Override // org.webrtc.CameraSession.CreateSessionCallback
            public void onFailure(CameraSession.FailureType failureType, String error) {
                Intrinsics.p(failureType, "failureType");
                Intrinsics.p(error, "error");
                CameraSession.CreateSessionCallback createSessionCallback3 = createSessionCallback;
                if (createSessionCallback3 != null) {
                    createSessionCallback3.onFailure(failureType, error);
                }
            }
        };
        CameraSession.Events events2 = new CameraSession.Events() { // from class: org.webrtc.CameraXCapturer.createCameraSession.2
            @Override // org.webrtc.CameraSession.Events
            public void onCameraClosed(CameraSession session) {
                Intrinsics.p(session, "session");
                CameraSession.Events events3 = events;
                if (events3 != null) {
                    events3.onCameraClosed(session);
                }
            }

            @Override // org.webrtc.CameraSession.Events
            public void onCameraDisconnected(CameraSession session) {
                Intrinsics.p(session, "session");
                CameraSession.Events events3 = events;
                if (events3 != null) {
                    events3.onCameraDisconnected(session);
                }
            }

            @Override // org.webrtc.CameraSession.Events
            public void onCameraError(CameraSession session, String error) {
                Intrinsics.p(session, "session");
                Intrinsics.p(error, "error");
                CameraSession.Events events3 = events;
                if (events3 != null) {
                    events3.onCameraError(session, error);
                }
            }

            @Override // org.webrtc.CameraSession.Events
            public void onCameraOpening() {
                CameraSession.Events events3 = events;
                if (events3 != null) {
                    events3.onCameraOpening();
                }
            }

            @Override // org.webrtc.CameraSession.Events
            public void onFrameCaptured(CameraSession session, VideoFrame frame) {
                Intrinsics.p(session, "session");
                Intrinsics.p(frame, "frame");
                CameraSession.Events events3 = events;
                if (events3 != null) {
                    events3.onFrameCaptured(session, frame);
                }
            }
        };
        Intrinsics.m(context);
        androidx.lifecycle.o0 o0Var = this.lifecycleOwner;
        Intrinsics.m(surfaceTextureHelper);
        Intrinsics.m(str);
        new CameraXSession(createSessionCallback2, events2, context, o0Var, surfaceTextureHelper, str, i10, i11, i12, this.useCases);
    }

    @qd.m
    public final androidx.camera.core.p getCurrentCamera() {
        return this.currentCamera;
    }

    @Override // org.webrtc.CameraCapturer, org.webrtc.CameraVideoCapturer
    public int getExposureIndex() {
        androidx.camera.core.v vVarB;
        androidx.camera.core.p pVar = this.currentCamera;
        androidx.camera.core.v0 v0VarE = (pVar == null || (vVarB = pVar.b()) == null) ? null : vVarB.E();
        if (v0VarE != null) {
            return v0VarE.a();
        }
        return 0;
    }

    @Override // org.webrtc.CameraCapturer, org.webrtc.CameraVideoCapturer
    @qd.l
    public Range<Integer> getExposureRange() {
        androidx.camera.core.v vVarB;
        Range<Integer> range = new Range<>(0, 0);
        androidx.camera.core.p pVar = this.currentCamera;
        androidx.camera.core.v0 v0VarE = (pVar == null || (vVarB = pVar.b()) == null) ? null : vVarB.E();
        if (v0VarE == null) {
            return range;
        }
        boolean zC = v0VarE.c();
        float fFloatValue = v0VarE.b().floatValue();
        int iA = v0VarE.a();
        Range<Integer> rangeD = v0VarE.d();
        Intrinsics.o(rangeD, "getExposureCompensationRange(...)");
        logger.debug("getExposureRange: isSupported: " + zC + ", step: " + fFloatValue + ", index: " + iA + ", range: " + rangeD);
        return rangeD;
    }

    @Override // org.webrtc.CameraCapturer, org.webrtc.CameraVideoCapturer
    public float getZoomRatio() {
        float fMapToLinear;
        androidx.camera.core.v vVarB;
        androidx.lifecycle.v0<w3> v0VarS;
        w3 w3VarF;
        androidx.camera.core.v vVarB2;
        androidx.lifecycle.v0<w3> v0VarS2;
        w3 w3VarF2;
        if (isLogicalMultiCameraSupported()) {
            androidx.camera.core.p pVar = this.currentCamera;
            fMapToLinear = (pVar == null || (vVarB2 = pVar.b()) == null || (v0VarS2 = vVarB2.s()) == null || (w3VarF2 = v0VarS2.f()) == null) ? 0.0f : w3VarF2.b();
        } else {
            androidx.camera.core.p pVar2 = this.currentCamera;
            fMapToLinear = mapToLinear((pVar2 == null || (vVarB = pVar2.b()) == null || (v0VarS = vVarB.s()) == null || (w3VarF = v0VarS.f()) == null) ? 0.0f : w3VarF.getZoomRatio());
        }
        float fD = o1.a.d(fMapToLinear, 0.0f, 1.0f);
        logger.debug("getZoomRatio: " + fD);
        return fD;
    }

    @Override // org.webrtc.CameraCapturer, org.webrtc.CameraVideoCapturer
    public void openCameraFlashLight(@qd.m CameraVideoCapturer.CameraSwitchHandler cameraSwitchHandler, boolean z10) {
        CameraControl cameraControlA;
        h2.a("openCameraFlashLight: open: ", z10, logger);
        androidx.camera.core.p pVar = this.currentCamera;
        if (pVar != null && (cameraControlA = pVar.a()) != null) {
            cameraControlA.e(z10);
        }
        super.openCameraFlashLight(cameraSwitchHandler, z10);
    }

    @Override // org.webrtc.CameraCapturer, org.webrtc.CameraVideoCapturer
    public void requestFocus(float f10, float f11) {
        CameraControl cameraControlA;
        PointF adjustedPoint = getAdjustedPoint(f10, f11);
        n2 n2VarC = new f3(1.0f, 1.0f).c(adjustedPoint.x, adjustedPoint.y, 0.15f);
        logger.debug("requestFocus: (" + f10 + ", " + f11 + "), adjustedPoint: (" + adjustedPoint + ")");
        x0.a aVar = new x0.a(n2VarC, 3);
        aVar.f(5L, TimeUnit.SECONDS);
        androidx.camera.core.x0 x0VarC = aVar.c();
        androidx.camera.core.p pVar = this.currentCamera;
        if (pVar == null || (cameraControlA = pVar.a()) == null) {
            return;
        }
        cameraControlA.i(x0VarC);
    }

    public final void setCurrentCamera(@qd.m androidx.camera.core.p pVar) {
        this.currentCamera = pVar;
    }

    @Override // org.webrtc.CameraCapturer, org.webrtc.CameraVideoCapturer
    public void setExposureIndex(int i10) {
        CameraControl cameraControlA;
        com.sand.airdroid.x1.a("setExposureIndex: ", i10, logger);
        androidx.camera.core.p pVar = this.currentCamera;
        if (pVar == null || (cameraControlA = pVar.a()) == null) {
            return;
        }
        cameraControlA.m(i10);
    }

    @Override // org.webrtc.CameraCapturer, org.webrtc.CameraVideoCapturer
    public void setZoomRatio(float f10) {
        CameraControl cameraControlA;
        CameraControl cameraControlA2;
        logger.debug("setZoomRatio: ratio: " + f10);
        float fD = o1.a.d(f10, 0.0f, 1.0f);
        if (isLogicalMultiCameraSupported()) {
            androidx.camera.core.p pVar = this.currentCamera;
            if (pVar == null || (cameraControlA2 = pVar.a()) == null) {
                return;
            }
            cameraControlA2.d(f10);
            return;
        }
        float fMapFromLinear = mapFromLinear(fD);
        androidx.camera.core.p pVar2 = this.currentCamera;
        if (pVar2 == null || (cameraControlA = pVar2.a()) == null) {
            return;
        }
        cameraControlA.setZoomRatio(fMapFromLinear);
    }

    public /* synthetic */ CameraXCapturer(CameraXEnumerator cameraXEnumerator, androidx.lifecycle.o0 o0Var, String str, CameraVideoCapturer.CameraEventsHandler cameraEventsHandler, t3[] t3VarArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cameraXEnumerator, o0Var, str, cameraEventsHandler, (i10 & 16) != 0 ? new t3[0] : t3VarArr);
    }
}