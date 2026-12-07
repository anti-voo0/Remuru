package org.webrtc;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import android.os.Handler;
import android.util.Range;
import android.view.Surface;
import androidx.camera.camera2.interop.k;
import androidx.camera.core.r3;
import androidx.camera.core.resolutionselector.c;
import androidx.camera.core.t3;
import androidx.camera.core.u2;
import androidx.camera.core.w3;
import androidx.camera.core.x;
import androidx.camera.core.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;
import org.apache.log4j.Logger;
import org.webrtc.CameraEnumerationAndroid;
import org.webrtc.CameraSession;
import org.webrtc.VideoFrame;

/* JADX INFO: compiled from: CameraXSession.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 f2\u00020\u0001:\u0004gfhiBc\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J%\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c\"\u0004\b\u0000\u0010\u001b*\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010\u0019J\u0017\u0010!\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0017H\u0002¢\u0006\u0004\b#\u0010\u0019J\u0017\u0010&\u001a\u00020\u00172\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00172\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b(\u0010'J\u000f\u0010)\u001a\u00020\u0017H\u0002¢\u0006\u0004\b)\u0010\u0019J!\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\fH\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0017H\u0016¢\u0006\u0004\b0\u0010\u0019J\r\u00101\u001a\u00020\u000e¢\u0006\u0004\b1\u00102J\r\u00104\u001a\u000203¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00106R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00107R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00108R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00109R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010:R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010;R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010<R\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010<R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010<R\u001c\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010=R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010E\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010H\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR(\u0010%\u001a\u0004\u0018\u00010J2\b\u0010K\u001a\u0004\u0018\u00010J8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b%\u0010L\u001a\u0004\bM\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010R\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010<R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010SR\u0016\u0010T\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010SR\u0014\u0010V\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010X\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010<R\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010]\u001a\u00020\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\"\u0010a\u001a\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020\u00170_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010e\u001a\u00020-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bc\u0010d¨\u0006j"}, d2 = {"Lorg/webrtc/CameraXSession;", "Lorg/webrtc/CameraSession;", "Lorg/webrtc/CameraSession$CreateSessionCallback;", "sessionCallback", "Lorg/webrtc/CameraSession$Events;", "events", "Landroid/content/Context;", "context", "Landroidx/lifecycle/o0;", "lifecycleOwner", "Lorg/webrtc/SurfaceTextureHelper;", "surfaceTextureHelper", "", "cameraId", "", "width", "height", "frameRate", "", "Landroidx/camera/core/t3;", "useCases", "<init>", "(Lorg/webrtc/CameraSession$CreateSessionCallback;Lorg/webrtc/CameraSession$Events;Landroid/content/Context;Landroidx/lifecycle/o0;Lorg/webrtc/SurfaceTextureHelper;Ljava/lang/String;III[Landroidx/camera/core/t3;)V", "", "start", "()V", "openCamera", "T", "Landroidx/camera/core/w0;", "applyCameraSettings", "(Landroidx/camera/core/w0;)Landroidx/camera/core/w0;", "stopInternal", "error", "reportError", "(Ljava/lang/String;)V", "obtainCameraConfiguration", "Landroidx/camera/camera2/interop/j;", "camera", "findCaptureFormat", "(Landroidx/camera/camera2/interop/j;)V", "findStabilizationMode", "checkIsOnCameraThread", "Landroid/hardware/camera2/CameraManager;", "cameraManager", "deviceId", "Lorg/webrtc/CameraXSession$CameraDeviceId;", "findCamera", "(Landroid/hardware/camera2/CameraManager;Ljava/lang/String;)Lorg/webrtc/CameraXSession$CameraDeviceId;", "stop", "getFrameOrientation", "()I", "", "isCameraFrontFacing", "()Z", "Lorg/webrtc/CameraSession$CreateSessionCallback;", "Lorg/webrtc/CameraSession$Events;", "Landroid/content/Context;", "Landroidx/lifecycle/o0;", "Lorg/webrtc/SurfaceTextureHelper;", "Ljava/lang/String;", "I", "[Landroidx/camera/core/t3;", "Lorg/webrtc/CameraXSession$SessionState;", "sessionState", "Lorg/webrtc/CameraXSession$SessionState;", "Landroid/os/Handler;", "cameraThreadHandler", "Landroid/os/Handler;", "Landroidx/camera/lifecycle/j;", "cameraProvider", "Landroidx/camera/lifecycle/j;", "Landroidx/camera/core/u2$c;", "surfaceProvider", "Landroidx/camera/core/u2$c;", "Landroidx/camera/core/p;", "value", "Landroidx/camera/core/p;", "getCamera", "()Landroidx/camera/core/p;", "Landroid/view/Surface;", "surface", "Landroid/view/Surface;", "cameraOrientation", "Z", "firstFrameReported", "", "constructionTimeNs", "J", "fpsUnitFactor", "Lorg/webrtc/CameraEnumerationAndroid$CaptureFormat;", "captureFormat", "Lorg/webrtc/CameraEnumerationAndroid$CaptureFormat;", "Lorg/webrtc/CameraXSession$StabilizationMode;", "stabilizationMode", "Lorg/webrtc/CameraXSession$StabilizationMode;", "Lkotlin/Function1;", "Lorg/webrtc/VideoFrame;", "surfaceTextureListener", "Lkotlin/jvm/functions/Function1;", "getCameraDevice", "()Lorg/webrtc/CameraXSession$CameraDeviceId;", "cameraDevice", "Companion", "CameraDeviceId", "SessionState", "StabilizationMode", "libjingle_peerconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@androidx.camera.camera2.interop.n
@SourceDebugExtension({"SMAP\nCameraXSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraXSession.kt\norg/webrtc/CameraXSession\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,396:1\n1563#2:397\n1634#2,3:398\n230#2,2:401\n774#2:404\n865#2,2:405\n1#3:403\n*S KotlinDebug\n*F\n+ 1 CameraXSession.kt\norg/webrtc/CameraXSession\n*L\n299#1:397\n299#1:398,3\n300#1:401,2\n157#1:404\n157#1:405,2\n*E\n"})
public final class CameraXSession implements CameraSession {

    @qd.m
    private androidx.camera.core.p camera;

    @qd.l
    private final String cameraId;
    private int cameraOrientation;
    private androidx.camera.lifecycle.j cameraProvider;

    @qd.l
    private Handler cameraThreadHandler;

    @qd.m
    private CameraEnumerationAndroid.CaptureFormat captureFormat;
    private final long constructionTimeNs;

    @qd.l
    private final Context context;

    @qd.l
    private final CameraSession.Events events;
    private boolean firstFrameReported;
    private int fpsUnitFactor;
    private final int frameRate;
    private final int height;
    private boolean isCameraFrontFacing;

    @qd.l
    private final androidx.lifecycle.o0 lifecycleOwner;

    @qd.l
    private final CameraSession.CreateSessionCallback sessionCallback;

    @qd.l
    private SessionState sessionState;

    @qd.l
    private StabilizationMode stabilizationMode;

    @qd.m
    private Surface surface;
    private u2.c surfaceProvider;

    @qd.l
    private final SurfaceTextureHelper surfaceTextureHelper;

    @qd.l
    private Function1<? super VideoFrame, Unit> surfaceTextureListener;

    @qd.l
    private final t3[] useCases;
    private final int width;

    @qd.l
    public static final Companion Companion = new Companion(null);
    private static final Logger logger = Logger.getLogger("CameraXSession");
    private static final Histogram cameraXStartTimeMsHistogram = Histogram.createCounts("WebRTC.Android.CameraX.StartTimeMs", 1, 10000, 50);
    private static final Histogram cameraXStopTimeMsHistogram = Histogram.createCounts("WebRTC.Android.CameraX.StopTimeMs", 1, 10000, 50);
    private static final Histogram cameraXResolutionHistogram = Histogram.createEnumeration("WebRTC.Android.CameraX.Resolution", CameraEnumerationAndroid.COMMON_RESOLUTIONS.size());

    /* JADX INFO: compiled from: CameraXSession.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lorg/webrtc/CameraXSession$CameraDeviceId;", "", "deviceId", "", "physicalId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDeviceId", "()Ljava/lang/String;", "getPhysicalId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libjingle_peerconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class CameraDeviceId {

        @qd.l
        private final String deviceId;

        @qd.m
        private final String physicalId;

        public CameraDeviceId(@qd.l String deviceId, @qd.m String str) {
            Intrinsics.p(deviceId, "deviceId");
            this.deviceId = deviceId;
            this.physicalId = str;
        }

        public static /* synthetic */ CameraDeviceId copy$default(CameraDeviceId cameraDeviceId, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = cameraDeviceId.deviceId;
            }
            if ((i10 & 2) != 0) {
                str2 = cameraDeviceId.physicalId;
            }
            return cameraDeviceId.copy(str, str2);
        }

        @qd.l
        public final String component1() {
            return this.deviceId;
        }

        @qd.m
        public final String component2() {
            return this.physicalId;
        }

        @qd.l
        public final CameraDeviceId copy(@qd.l String deviceId, @qd.m String str) {
            Intrinsics.p(deviceId, "deviceId");
            return new CameraDeviceId(deviceId, str);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CameraDeviceId)) {
                return false;
            }
            CameraDeviceId cameraDeviceId = (CameraDeviceId) obj;
            return Intrinsics.g(this.deviceId, cameraDeviceId.deviceId) && Intrinsics.g(this.physicalId, cameraDeviceId.physicalId);
        }

        @qd.l
        public final String getDeviceId() {
            return this.deviceId;
        }

        @qd.m
        public final String getPhysicalId() {
            return this.physicalId;
        }

        public int hashCode() {
            int iHashCode = this.deviceId.hashCode() * 31;
            String str = this.physicalId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @qd.l
        public String toString() {
            return androidx.camera.camera2.internal.compat.f0.a("CameraDeviceId(deviceId=", this.deviceId, ", physicalId=", this.physicalId, ")");
        }
    }

    /* JADX INFO: compiled from: CameraXSession.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u0006*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0006*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lorg/webrtc/CameraXSession$Companion;", "", "<init>", "()V", "logger", "Lorg/apache/log4j/Logger;", "kotlin.jvm.PlatformType", "cameraXStartTimeMsHistogram", "Lorg/webrtc/Histogram;", "cameraXStopTimeMsHistogram", "cameraXResolutionHistogram", "libjingle_peerconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: CameraXSession.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lorg/webrtc/CameraXSession$SessionState;", "", "<init>", "(Ljava/lang/String;I)V", "RUNNING", "STOPPED", "libjingle_peerconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SessionState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SessionState[] $VALUES;
        public static final SessionState RUNNING = new SessionState("RUNNING", 0);
        public static final SessionState STOPPED = new SessionState("STOPPED", 1);

        private static final /* synthetic */ SessionState[] $values() {
            return new SessionState[]{RUNNING, STOPPED};
        }

        static {
            SessionState[] sessionStateArr$values = $values();
            $VALUES = sessionStateArr$values;
            $ENTRIES = EnumEntriesKt.c(sessionStateArr$values);
        }

        private SessionState(String str, int i10) {
        }

        @qd.l
        public static EnumEntries<SessionState> getEntries() {
            return $ENTRIES;
        }

        public static SessionState valueOf(String str) {
            return (SessionState) Enum.valueOf(SessionState.class, str);
        }

        public static SessionState[] values() {
            return (SessionState[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: CameraXSession.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lorg/webrtc/CameraXSession$StabilizationMode;", "", "<init>", "(Ljava/lang/String;I)V", "OPTICAL", "VIDEO", "NONE", "libjingle_peerconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class StabilizationMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ StabilizationMode[] $VALUES;
        public static final StabilizationMode OPTICAL = new StabilizationMode("OPTICAL", 0);
        public static final StabilizationMode VIDEO = new StabilizationMode("VIDEO", 1);
        public static final StabilizationMode NONE = new StabilizationMode("NONE", 2);

        private static final /* synthetic */ StabilizationMode[] $values() {
            return new StabilizationMode[]{OPTICAL, VIDEO, NONE};
        }

        static {
            StabilizationMode[] stabilizationModeArr$values = $values();
            $VALUES = stabilizationModeArr$values;
            $ENTRIES = EnumEntriesKt.c(stabilizationModeArr$values);
        }

        private StabilizationMode(String str, int i10) {
        }

        @qd.l
        public static EnumEntries<StabilizationMode> getEntries() {
            return $ENTRIES;
        }

        public static StabilizationMode valueOf(String str) {
            return (StabilizationMode) Enum.valueOf(StabilizationMode.class, str);
        }

        public static StabilizationMode[] values() {
            return (StabilizationMode[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: CameraXSession.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StabilizationMode.values().length];
            try {
                iArr[StabilizationMode.OPTICAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StabilizationMode.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CameraXSession(@qd.l CameraSession.CreateSessionCallback sessionCallback, @qd.l CameraSession.Events events, @qd.l Context context, @qd.l androidx.lifecycle.o0 lifecycleOwner, @qd.l SurfaceTextureHelper surfaceTextureHelper, @qd.l String cameraId, int i10, int i11, int i12, @qd.l t3[] useCases) {
        Intrinsics.p(sessionCallback, "sessionCallback");
        Intrinsics.p(events, "events");
        Intrinsics.p(context, "context");
        Intrinsics.p(lifecycleOwner, "lifecycleOwner");
        Intrinsics.p(surfaceTextureHelper, "surfaceTextureHelper");
        Intrinsics.p(cameraId, "cameraId");
        Intrinsics.p(useCases, "useCases");
        this.sessionCallback = sessionCallback;
        this.events = events;
        this.context = context;
        this.lifecycleOwner = lifecycleOwner;
        this.surfaceTextureHelper = surfaceTextureHelper;
        this.cameraId = cameraId;
        this.width = i10;
        this.height = i11;
        this.frameRate = i12;
        this.useCases = useCases;
        this.sessionState = SessionState.RUNNING;
        Handler handler = surfaceTextureHelper.getHandler();
        Intrinsics.o(handler, "getHandler(...)");
        this.cameraThreadHandler = handler;
        this.isCameraFrontFacing = true;
        this.constructionTimeNs = System.nanoTime();
        this.fpsUnitFactor = 1;
        this.stabilizationMode = StabilizationMode.NONE;
        this.surfaceTextureListener = new Function1() { // from class: org.webrtc.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CameraXSession.surfaceTextureListener$lambda$0(this.f118090a, (VideoFrame) obj);
            }
        };
        this.cameraThreadHandler.post(new Runnable() { // from class: org.webrtc.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f118093a.start();
            }
        });
    }

    private final <T> androidx.camera.core.w0<T> applyCameraSettings(androidx.camera.core.w0<T> w0Var) {
        k.a aVar = new k.a(w0Var);
        String physicalId = getCameraDevice().getPhysicalId();
        if (physicalId != null && Build.VERSION.SDK_INT >= 28) {
            aVar.d(physicalId);
        }
        CameraEnumerationAndroid.CaptureFormat captureFormat = this.captureFormat;
        if (captureFormat != null) {
            aVar.a(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, new Range(Integer.valueOf(captureFormat.framerate.min / this.fpsUnitFactor), Integer.valueOf(captureFormat.framerate.max / this.fpsUnitFactor)));
            aVar.a(CaptureRequest.CONTROL_AE_MODE, 1);
            aVar.a(CaptureRequest.CONTROL_AE_LOCK, Boolean.FALSE);
            int i10 = WhenMappings.$EnumSwitchMapping$0[this.stabilizationMode.ordinal()];
            if (i10 == 1) {
                aVar.a(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 1);
                aVar.a(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
                return w0Var;
            }
            if (i10 == 2) {
                aVar.a(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 1);
                aVar.a(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 0);
                return w0Var;
            }
        }
        return w0Var;
    }

    private final void checkIsOnCameraThread() {
        if (Thread.currentThread() != this.cameraThreadHandler.getLooper().getThread()) {
            throw new IllegalStateException("Wrong thread");
        }
    }

    private final CameraDeviceId findCamera(CameraManager cameraManager, String str) throws CameraAccessException {
        String[] cameraIdList = cameraManager.getCameraIdList();
        Intrinsics.o(cameraIdList, "getCameraIdList(...)");
        for (String str2 : cameraIdList) {
            if (Intrinsics.g(str2, str)) {
                return new CameraDeviceId(str2, null);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str2);
                Intrinsics.o(cameraCharacteristics, "getCameraCharacteristics(...)");
                for (String str3 : cameraCharacteristics.getPhysicalCameraIds()) {
                    if (Intrinsics.g(str, str3)) {
                        Intrinsics.m(str2);
                        return new CameraDeviceId(str2, str3);
                    }
                }
            }
        }
        return null;
    }

    private final void findCaptureFormat(androidx.camera.camera2.interop.j jVar) {
        Range[] rangeArr = (Range[]) jVar.c(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        int fpsUnitFactor = Camera2Enumerator.getFpsUnitFactor(rangeArr);
        this.fpsUnitFactor = fpsUnitFactor;
        List listConvertFramerates = Camera2Enumerator.convertFramerates(rangeArr, fpsUnitFactor);
        List<Size> supportedSizes = CameraXEnumerator.Companion.getSupportedSizes(jVar);
        Logger logger2 = logger;
        logger2.debug("Available preview sizes: " + supportedSizes);
        logger2.debug("Available fps ranges: " + listConvertFramerates);
        if (listConvertFramerates.isEmpty() || supportedSizes.isEmpty()) {
            reportError("No supported capture formats.");
            return;
        }
        CameraEnumerationAndroid.CaptureFormat.FramerateRange closestSupportedFramerateRange = CameraEnumerationAndroid.getClosestSupportedFramerateRange(listConvertFramerates, this.frameRate);
        Size closestSupportedSize = CameraEnumerationAndroid.getClosestSupportedSize(supportedSizes, this.width, this.height);
        CameraEnumerationAndroid.reportCameraResolution(cameraXResolutionHistogram, closestSupportedSize);
        CameraEnumerationAndroid.CaptureFormat captureFormat = new CameraEnumerationAndroid.CaptureFormat(closestSupportedSize.width, closestSupportedSize.height, closestSupportedFramerateRange);
        this.captureFormat = captureFormat;
        logger2.debug("Using capture format: " + captureFormat);
    }

    private final void findStabilizationMode(androidx.camera.camera2.interop.j jVar) {
        CameraCharacteristics.Key key = CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION;
        int[] iArr = (int[]) jVar.c(key);
        if (iArr != null && ArraysKt.z8(iArr, 1)) {
            this.stabilizationMode = StabilizationMode.OPTICAL;
            return;
        }
        int[] iArr2 = (int[]) jVar.c(key);
        if (iArr2 == null || !ArraysKt.z8(iArr2, 1)) {
            return;
        }
        this.stabilizationMode = StabilizationMode.VIDEO;
    }

    private final CameraDeviceId getCameraDevice() throws CameraAccessException {
        Object systemService = this.context.getSystemService("camera");
        Intrinsics.n(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        CameraDeviceId cameraDeviceIdFindCamera = findCamera((CameraManager) systemService, this.cameraId);
        if (cameraDeviceIdFindCamera != null) {
            return cameraDeviceIdFindCamera;
        }
        throw new IllegalArgumentException(android.support.v4.media.d.a("Camera ID ", this.cameraId, " not found"));
    }

    private final void obtainCameraConfiguration() {
        androidx.camera.lifecycle.j jVar = this.cameraProvider;
        if (jVar == null) {
            Intrinsics.S("cameraProvider");
            throw null;
        }
        List<androidx.camera.core.v> listF = jVar.f();
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(listF, 10));
        Iterator<T> it = listF.iterator();
        while (it.hasNext()) {
            arrayList.add(androidx.camera.camera2.interop.j.b((androidx.camera.core.v) it.next()));
        }
        int size = arrayList.size();
        boolean z10 = false;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            androidx.camera.camera2.interop.j jVar2 = (androidx.camera.camera2.interop.j) obj;
            if (Intrinsics.g(jVar2.e(), getCameraDevice().getDeviceId()) || Intrinsics.g(jVar2.e(), getCameraDevice().getPhysicalId())) {
                Intrinsics.o(obj, "first(...)");
                androidx.camera.camera2.interop.j jVar3 = (androidx.camera.camera2.interop.j) obj;
                Integer num = (Integer) jVar3.c(CameraCharacteristics.SENSOR_ORIENTATION);
                this.cameraOrientation = num != null ? num.intValue() : -1;
                Integer num2 = (Integer) jVar3.c(CameraCharacteristics.LENS_FACING);
                if (num2 != null && num2.intValue() == 0) {
                    z10 = true;
                }
                this.isCameraFrontFacing = z10;
                findCaptureFormat(jVar3);
                findStabilizationMode(jVar3);
                return;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    private final void openCamera() {
        checkIsOnCameraThread();
        com.codebutler.android_websockets.b.a("Opening camera ", this.cameraId, logger);
        this.events.onCameraOpening();
        final com.google.common.util.concurrent.t1<androidx.camera.lifecycle.j> t1VarC = androidx.camera.lifecycle.j.f5826i.c(this.context);
        final Executor executor = new Executor() { // from class: org.webrtc.k
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                CameraXSession.openCamera$lambda$0(this.f118076a, runnable);
            }
        };
        ((androidx.camera.core.impl.utils.futures.d) t1VarC).addListener(new Runnable() { // from class: org.webrtc.l
            @Override // java.lang.Runnable
            public final void run() throws ExecutionException, InterruptedException {
                CameraXSession.openCamera$lambda$1(this.f118080a, t1VarC, executor);
            }
        }, executor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openCamera$lambda$0(CameraXSession cameraXSession, Runnable runnable) {
        Handler handler = cameraXSession.surfaceTextureHelper.getHandler();
        if (handler.getLooper().getThread().isAlive()) {
            handler.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void openCamera$lambda$1(final CameraXSession cameraXSession, com.google.common.util.concurrent.t1 t1Var, final Executor executor) throws ExecutionException, InterruptedException {
        V v10 = t1Var.get();
        Intrinsics.o(v10, "get(...)");
        cameraXSession.cameraProvider = (androidx.camera.lifecycle.j) v10;
        cameraXSession.obtainCameraConfiguration();
        SurfaceTextureHelper surfaceTextureHelper = cameraXSession.surfaceTextureHelper;
        CameraEnumerationAndroid.CaptureFormat captureFormat = cameraXSession.captureFormat;
        surfaceTextureHelper.setTextureSize(captureFormat != null ? captureFormat.width : cameraXSession.width, captureFormat != null ? captureFormat.height : cameraXSession.height);
        cameraXSession.surface = new Surface(cameraXSession.surfaceTextureHelper.getSurfaceTexture());
        cameraXSession.surfaceProvider = new u2.c() { // from class: org.webrtc.q
            @Override // androidx.camera.core.u2.c
            public final void a(r3 r3Var) {
                CameraXSession.openCamera$lambda$1$0(this.f118094a, executor, r3Var);
            }
        };
        x.a aVar = new x.a();
        aVar.a(new androidx.camera.core.u() { // from class: org.webrtc.s
            @Override // androidx.camera.core.u
            public final List b(List list) {
                return CameraXSession.openCamera$lambda$1$1(this.f118101b, list);
            }
        });
        final androidx.camera.core.x xVarB = aVar.b();
        try {
            androidx.core.content.e.getMainExecutor(cameraXSession.context).execute(new Runnable() { // from class: org.webrtc.t
                @Override // java.lang.Runnable
                public final void run() {
                    CameraXSession.openCamera$lambda$1$2(this.f118105a, xVarB);
                }
            });
        } catch (Exception e10) {
            cameraXSession.reportError("Failed to open camera: " + e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openCamera$lambda$1$0(CameraXSession cameraXSession, Executor executor, r3 request) {
        Intrinsics.p(request, "request");
        Surface surface = cameraXSession.surface;
        if (surface != null) {
            request.u(surface, executor, new n());
        } else {
            request.x();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openCamera$lambda$1$0$0$0(r3.g gVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List openCamera$lambda$1$1(CameraXSession cameraXSession, List cameraInfo) {
        Intrinsics.p(cameraInfo, "cameraInfo");
        ArrayList arrayList = new ArrayList();
        for (Object obj : cameraInfo) {
            String strE = androidx.camera.camera2.interop.j.b((androidx.camera.core.v) obj).e();
            Intrinsics.o(strE, "getCameraId(...)");
            if (strE.equals(cameraXSession.getCameraDevice().getDeviceId()) || strE.equals(cameraXSession.getCameraDevice().getPhysicalId())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openCamera$lambda$1$2(final CameraXSession cameraXSession, androidx.camera.core.x xVar) {
        androidx.camera.core.v vVarB;
        androidx.lifecycle.v0<androidx.camera.core.y> v0VarC;
        androidx.lifecycle.v0<w3> v0VarS;
        u2.a aVar = new u2.a();
        c.b bVar = new c.b();
        CameraEnumerationAndroid.CaptureFormat captureFormat = cameraXSession.captureFormat;
        bVar.f(new androidx.camera.core.resolutionselector.d(new android.util.Size(captureFormat != null ? captureFormat.width : cameraXSession.width, captureFormat != null ? captureFormat.height : cameraXSession.height), 1));
        aVar.N(bVar.a());
        Object objBuild = cameraXSession.applyCameraSettings(aVar).build();
        u2 u2Var = (u2) objBuild;
        u2.c cVar = cameraXSession.surfaceProvider;
        if (cVar == null) {
            Intrinsics.S("surfaceProvider");
            throw null;
        }
        u2Var.y0(cVar);
        Intrinsics.o(objBuild, "also(...)");
        u2 u2Var2 = (u2) objBuild;
        androidx.camera.lifecycle.j jVar = cameraXSession.cameraProvider;
        if (jVar == null) {
            Intrinsics.S("cameraProvider");
            throw null;
        }
        jVar.c();
        androidx.camera.lifecycle.j jVar2 = cameraXSession.cameraProvider;
        if (jVar2 == null) {
            Intrinsics.S("cameraProvider");
            throw null;
        }
        androidx.lifecycle.o0 o0Var = cameraXSession.lifecycleOwner;
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.a(u2Var2);
        spreadBuilder.b(cameraXSession.useCases);
        androidx.camera.core.p pVarD = jVar2.D(o0Var, xVar, (t3[]) spreadBuilder.d(new t3[spreadBuilder.c()]));
        cameraXSession.camera = pVarD;
        androidx.camera.core.v vVarB2 = ((androidx.camera.lifecycle.c) pVarD).b();
        w3 w3VarF = (vVarB2 == null || (v0VarS = vVarB2.s()) == null) ? null : v0VarS.f();
        Boolean boolValueOf = vVarB2 != null ? Boolean.valueOf(vVarB2.v()) : null;
        logger.debug("Camera info: zoomState: " + w3VarF + ", isLogicalMultiCameraSupported: " + boolValueOf);
        cameraXSession.cameraThreadHandler.post(new Runnable() { // from class: org.webrtc.u
            @Override // java.lang.Runnable
            public final void run() {
                CameraXSession.openCamera$lambda$1$2$1(this.f118108a);
            }
        });
        androidx.camera.core.p pVar = cameraXSession.camera;
        if (pVar == null || (vVarB = pVar.b()) == null || (v0VarC = vVarB.c()) == null) {
            return;
        }
        androidx.lifecycle.o0 o0Var2 = cameraXSession.lifecycleOwner;
        final Function1 function1 = new Function1() { // from class: org.webrtc.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CameraXSession.openCamera$lambda$1$2$2(this.f118111a, (androidx.camera.core.y) obj);
            }
        };
        v0VarC.k(o0Var2, new androidx.lifecycle.c1() { // from class: org.webrtc.i
            @Override // androidx.lifecycle.c1
            public final void onChanged(Object obj) {
                function1.invoke(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openCamera$lambda$1$2$1(CameraXSession cameraXSession) {
        cameraXSession.sessionCallback.onDone(cameraXSession);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openCamera$lambda$1$2$2(final CameraXSession cameraXSession, final androidx.camera.core.y yVar) {
        cameraXSession.cameraThreadHandler.postAtFrontOfQueue(new Runnable() { // from class: org.webrtc.j
            @Override // java.lang.Runnable
            public final void run() {
                CameraXSession.openCamera$lambda$1$2$2$0(this.f118071a, yVar);
            }
        });
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openCamera$lambda$1$2$2$0(CameraXSession cameraXSession, androidx.camera.core.y yVar) {
        logger.debug("Camera " + cameraXSession.cameraId + " state changed to " + yVar.d() + ", session state: " + cameraXSession.sessionState);
        if (yVar.d() == y.c.CLOSED && cameraXSession.sessionState == SessionState.STOPPED) {
            cameraXSession.events.onCameraClosed(cameraXSession);
        }
        y.b bVarC = yVar.c();
        if (bVarC != null) {
            if (bVarC.d() == 4) {
                cameraXSession.reportError("Stream configuration error: " + bVarC);
            } else {
                cameraXSession.reportError("Camera other error: " + bVarC);
            }
        }
    }

    private final void reportError(String str) {
        checkIsOnCameraThread();
        com.sand.airdroid.d.a("Error: ", str, logger);
        boolean z10 = this.camera == null && this.sessionState != SessionState.STOPPED;
        this.sessionState = SessionState.STOPPED;
        stopInternal();
        if (z10) {
            this.sessionCallback.onFailure(CameraSession.FailureType.ERROR, str);
        } else {
            this.events.onCameraError(this, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void start() {
        checkIsOnCameraThread();
        logger.debug("start");
        SurfaceTextureHelper surfaceTextureHelper = this.surfaceTextureHelper;
        final Function1<? super VideoFrame, Unit> function1 = this.surfaceTextureListener;
        surfaceTextureHelper.startListening(new VideoSink() { // from class: org.webrtc.h
            @Override // org.webrtc.VideoSink
            public final void onFrame(VideoFrame videoFrame) {
                function1.invoke(videoFrame);
            }
        });
        openCamera();
    }

    private final void stopInternal() {
        logger.debug("Stop internal");
        checkIsOnCameraThread();
        this.surfaceTextureHelper.stopListening();
        Surface surface = this.surface;
        if (surface != null) {
            Intrinsics.m(surface);
            surface.release();
            this.surface = null;
        }
        androidx.core.content.e.getMainExecutor(this.context).execute(new Runnable() { // from class: org.webrtc.m
            @Override // java.lang.Runnable
            public final void run() {
                CameraXSession.stopInternal$lambda$0(this.f118084a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stopInternal$lambda$0(CameraXSession cameraXSession) {
        androidx.camera.lifecycle.j jVar = cameraXSession.cameraProvider;
        if (jVar != null) {
            jVar.c();
        } else {
            Intrinsics.S("cameraProvider");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit surfaceTextureListener$lambda$0(CameraXSession cameraXSession, VideoFrame frame) {
        Intrinsics.p(frame, "frame");
        cameraXSession.checkIsOnCameraThread();
        if (cameraXSession.sessionState != SessionState.RUNNING) {
            logger.debug("Texture frame captured but camera is no longer running.");
        } else {
            if (!cameraXSession.firstFrameReported) {
                cameraXSession.firstFrameReported = true;
                cameraXStartTimeMsHistogram.addSample((int) TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - cameraXSession.constructionTimeNs));
            }
            VideoFrame.Buffer buffer = frame.getBuffer();
            Intrinsics.n(buffer, "null cannot be cast to non-null type org.webrtc.TextureBufferImpl");
            VideoFrame videoFrame = new VideoFrame(CameraSession.createTextureBufferWithModifiedTransformMatrix((TextureBufferImpl) buffer, cameraXSession.isCameraFrontFacing, -cameraXSession.cameraOrientation), cameraXSession.getFrameOrientation(), frame.getTimestampNs());
            cameraXSession.events.onFrameCaptured(cameraXSession, videoFrame);
            videoFrame.release();
        }
        return Unit.f107790a;
    }

    @qd.m
    public final androidx.camera.core.p getCamera() {
        return this.camera;
    }

    public final int getFrameOrientation() {
        int deviceOrientation = CameraSession.getDeviceOrientation(this.context);
        if (!this.isCameraFrontFacing) {
            deviceOrientation = 360 - deviceOrientation;
        }
        return (this.cameraOrientation + deviceOrientation) % 360;
    }

    public final boolean isCameraFrontFacing() {
        return this.isCameraFrontFacing;
    }

    @Override // org.webrtc.CameraSession
    public void stop() {
        com.codebutler.android_websockets.b.a("Stop cameraX session on camera ", this.cameraId, logger);
        checkIsOnCameraThread();
        SessionState sessionState = this.sessionState;
        SessionState sessionState2 = SessionState.STOPPED;
        if (sessionState != sessionState2) {
            long jNanoTime = System.nanoTime();
            this.sessionState = sessionState2;
            stopInternal();
            cameraXStopTimeMsHistogram.addSample((int) TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime));
        }
    }

    public /* synthetic */ CameraXSession(CameraSession.CreateSessionCallback createSessionCallback, CameraSession.Events events, Context context, androidx.lifecycle.o0 o0Var, SurfaceTextureHelper surfaceTextureHelper, String str, int i10, int i11, int i12, t3[] t3VarArr, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(createSessionCallback, events, context, o0Var, surfaceTextureHelper, str, i10, i11, i12, (i13 & 512) != 0 ? new t3[0] : t3VarArr);
    }
}