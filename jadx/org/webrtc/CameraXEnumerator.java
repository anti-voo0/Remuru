package org.webrtc;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import androidx.camera.core.t3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.log4j.Logger;
import org.webrtc.CameraVideoCapturer;

/* JADX INFO: compiled from: CameraXEnumerator.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000b0\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J#\u0010\u0016\u001a\u00020\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u001c\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0019¨\u0006\u001b"}, d2 = {"Lorg/webrtc/CameraXEnumerator;", "Lorg/webrtc/Camera2Enumerator;", "Landroid/content/Context;", "context", "Landroidx/lifecycle/o0;", "lifecycleOwner", "", "Landroidx/camera/core/t3;", "useCases", "<init>", "(Landroid/content/Context;Landroidx/lifecycle/o0;[Landroidx/camera/core/t3;)V", "", "getDeviceNames", "()[Ljava/lang/String;", "deviceName", "", "isBackFacing", "(Ljava/lang/String;)Z", "isFrontFacing", "Lorg/webrtc/CameraVideoCapturer$CameraEventsHandler;", "eventsHandler", "Lorg/webrtc/CameraVideoCapturer;", "createCapturer", "(Ljava/lang/String;Lorg/webrtc/CameraVideoCapturer$CameraEventsHandler;)Lorg/webrtc/CameraVideoCapturer;", "Landroidx/lifecycle/o0;", "[Landroidx/camera/core/t3;", "Companion", "libjingle_peerconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@androidx.camera.camera2.interop.n
@SourceDebugExtension({"SMAP\nCameraXEnumerator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraXEnumerator.kt\norg/webrtc/CameraXEnumerator\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,109:1\n37#2,2:110\n*S KotlinDebug\n*F\n+ 1 CameraXEnumerator.kt\norg/webrtc/CameraXEnumerator\n*L\n37#1:110,2\n*E\n"})
public final class CameraXEnumerator extends Camera2Enumerator {

    @qd.l
    public static final Companion Companion = new Companion(null);
    private static final Logger logger = Logger.getLogger("CameraXEnumerator");

    @qd.l
    private final androidx.lifecycle.o0 lifecycleOwner;

    @qd.l
    private final t3[] useCases;

    /* JADX INFO: compiled from: CameraXEnumerator.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0011\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lorg/webrtc/CameraXEnumerator$Companion;", "", "<init>", "()V", "", "Landroid/util/Size;", "cameraSizes", "", "Lorg/webrtc/Size;", "convertSizes", "([Landroid/util/Size;)Ljava/util/List;", "Landroidx/camera/camera2/interop/j;", "camera", "getSupportedSizes", "(Landroidx/camera/camera2/interop/j;)Ljava/util/List;", "Lorg/apache/log4j/Logger;", "kotlin.jvm.PlatformType", "logger", "Lorg/apache/log4j/Logger;", "libjingle_peerconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final List<Size> convertSizes(android.util.Size[] sizeArr) {
            ArrayList arrayList = new ArrayList();
            for (android.util.Size size : sizeArr) {
                arrayList.add(new Size(size.getWidth(), size.getHeight()));
            }
            return arrayList;
        }

        @qd.l
        public final List<Size> getSupportedSizes(@qd.l androidx.camera.camera2.interop.j camera) {
            Intrinsics.p(camera, "camera");
            StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) camera.c(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
            Intrinsics.m(streamConfigurationMap);
            android.util.Size[] outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
            Intrinsics.m(outputSizes);
            List<Size> listConvertSizes = convertSizes(outputSizes);
            return listConvertSizes;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraXEnumerator(@qd.l Context context, @qd.l androidx.lifecycle.o0 lifecycleOwner, @qd.l t3[] useCases) {
        super(context);
        Intrinsics.p(context, "context");
        Intrinsics.p(lifecycleOwner, "lifecycleOwner");
        Intrinsics.p(useCases, "useCases");
        this.lifecycleOwner = lifecycleOwner;
        this.useCases = useCases;
    }

    @Override // org.webrtc.Camera2Enumerator, org.webrtc.CameraEnumerator
    @qd.l
    public CameraVideoCapturer createCapturer(@qd.m String str, @qd.m CameraVideoCapturer.CameraEventsHandler cameraEventsHandler) {
        return new CameraXCapturer(this, this.lifecycleOwner, str, cameraEventsHandler, this.useCases);
    }

    @Override // org.webrtc.Camera2Enumerator, org.webrtc.CameraEnumerator
    @qd.l
    public String[] getDeviceNames() throws CameraAccessException {
        CameraManager cameraManager = this.cameraManager;
        Intrinsics.m(cameraManager);
        ArrayList arrayList = new ArrayList();
        String[] cameraIdList = cameraManager.getCameraIdList();
        Intrinsics.o(cameraIdList, "getCameraIdList(...)");
        for (String str : cameraIdList) {
            arrayList.add(str);
            if (Build.VERSION.SDK_INT >= 28) {
                CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                Intrinsics.o(cameraCharacteristics, "getCameraCharacteristics(...)");
                Iterator it = cameraCharacteristics.getPhysicalCameraIds().iterator();
                while (it.hasNext()) {
                    arrayList.add((String) it.next());
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    @Override // org.webrtc.Camera2Enumerator, org.webrtc.CameraEnumerator
    public boolean isBackFacing(@qd.m String str) {
        try {
            CameraManager cameraManager = this.cameraManager;
            Intrinsics.m(cameraManager);
            Intrinsics.m(str);
            CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
            Intrinsics.o(cameraCharacteristics, "getCameraCharacteristics(...)");
            Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
            if (num != null) {
                if (num.intValue() == 1) {
                    return true;
                }
            }
            return false;
        } catch (IllegalArgumentException e10) {
            logger.error("isBackFacing: unable to check camera facing for " + str + ": " + e10.getMessage());
            return false;
        } catch (Exception e11) {
            logger.error("isBackFacing: unable to check camera facing for " + str + ": " + e11.getMessage());
            return false;
        }
    }

    @Override // org.webrtc.Camera2Enumerator, org.webrtc.CameraEnumerator
    public boolean isFrontFacing(@qd.m String str) {
        try {
            CameraManager cameraManager = this.cameraManager;
            Intrinsics.m(cameraManager);
            Intrinsics.m(str);
            CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
            Intrinsics.o(cameraCharacteristics, "getCameraCharacteristics(...)");
            Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
            if (num != null) {
                if (num.intValue() == 0) {
                    return true;
                }
            }
            return false;
        } catch (IllegalArgumentException e10) {
            logger.error("isFrontFacing: unable to check camera facing for " + str + ": " + e10.getMessage());
            return false;
        } catch (Exception e11) {
            logger.error("isFrontFacing: unable to check camera facing for " + str + ": " + e11.getMessage());
            return false;
        }
    }

    public /* synthetic */ CameraXEnumerator(Context context, androidx.lifecycle.o0 o0Var, t3[] t3VarArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, o0Var, (i10 & 4) != 0 ? new t3[0] : t3VarArr);
    }
}