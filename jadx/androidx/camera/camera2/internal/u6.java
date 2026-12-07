package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.w1;
import androidx.camera.core.impl.z2;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: ZslControlImpl.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.x0(23)
final class u6 implements q6 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f3902k = "ZslControlImpl";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.m1
    static final int f3903l = 3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.m1
    static final int f3904m = 9;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final androidx.camera.camera2.internal.compat.w f3905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    @androidx.annotation.m1
    final androidx.camera.core.internal.utils.f f3906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3907c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3908d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3909e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f3910f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    androidx.camera.core.c3 f3911g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private androidx.camera.core.impl.r f3912h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DeferrableSurface f3913i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.q0
    ImageWriter f3914j;

    /* JADX INFO: compiled from: ZslControlImpl.java */
    class a extends CameraCaptureSession.StateCallback {
        a() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession) {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession) {
            Surface inputSurface = cameraCaptureSession.getInputSurface();
            if (inputSurface != null) {
                u6.this.f3914j = ImageWriter.newInstance(inputSurface, 1);
            }
        }
    }

    u6(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.w wVar) {
        this.f3909e = false;
        this.f3910f = false;
        this.f3905a = wVar;
        this.f3909e = w6.a(wVar, 4);
        this.f3910f = androidx.camera.camera2.internal.compat.quirk.c.b(ZslDisablerQuirk.class) != null;
        this.f3906b = new androidx.camera.core.internal.utils.f(3, new s6());
    }

    public static /* synthetic */ void b(u6 u6Var, androidx.camera.core.impl.w1 w1Var) {
        u6Var.getClass();
        try {
            androidx.camera.core.c2 c2VarE = w1Var.e();
            if (c2VarE != null) {
                u6Var.f3906b.c(c2VarE);
            }
        } catch (IllegalStateException e10) {
            androidx.camera.core.j2.c("ZslControlImpl", "Failed to acquire latest image IllegalStateException = " + e10.getMessage());
        }
    }

    private void j() {
        androidx.camera.core.internal.utils.f fVar = this.f3906b;
        while (!fVar.isEmpty()) {
            fVar.b().close();
        }
        DeferrableSurface deferrableSurface = this.f3913i;
        if (deferrableSurface != null) {
            androidx.camera.core.c3 c3Var = this.f3911g;
            if (c3Var != null) {
                deferrableSurface.k().addListener(new r6(c3Var), androidx.camera.core.impl.utils.executor.c.f());
                this.f3911g = null;
            }
            deferrableSurface.d();
            this.f3913i = null;
        }
        ImageWriter imageWriter = this.f3914j;
        if (imageWriter != null) {
            imageWriter.close();
            this.f3914j = null;
        }
    }

    @androidx.annotation.o0
    private Map<Integer, Size> k(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.w wVar) {
        StreamConfigurationMap streamConfigurationMap;
        try {
            streamConfigurationMap = (StreamConfigurationMap) wVar.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        } catch (AssertionError e10) {
            androidx.camera.core.j2.c("ZslControlImpl", "Failed to retrieve StreamConfigurationMap, error = " + e10.getMessage());
            streamConfigurationMap = null;
        }
        if (streamConfigurationMap == null || streamConfigurationMap.getInputFormats() == null) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        for (int i10 : streamConfigurationMap.getInputFormats()) {
            Size[] inputSizes = streamConfigurationMap.getInputSizes(i10);
            if (inputSizes != null) {
                Arrays.sort(inputSizes, new androidx.camera.core.impl.utils.g(true));
                map.put(Integer.valueOf(i10), inputSizes[0]);
            }
        }
        return map;
    }

    private boolean l(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.w wVar, int i10) {
        int[] validOutputFormatsForInput;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) wVar.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap != null && (validOutputFormatsForInput = streamConfigurationMap.getValidOutputFormatsForInput(i10)) != null) {
            for (int i11 : validOutputFormatsForInput) {
                if (i11 == 256) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.camera.camera2.internal.q6
    public void a(boolean z10) {
        this.f3907c = z10;
    }

    @Override // androidx.camera.camera2.internal.q6
    public void c(@androidx.annotation.o0 z2.b bVar) {
        j();
        if (this.f3907c) {
            bVar.C(1);
            return;
        }
        if (this.f3910f) {
            bVar.C(1);
            return;
        }
        Map<Integer, Size> mapK = k(this.f3905a);
        if (this.f3909e) {
            HashMap map = (HashMap) mapK;
            if (!map.isEmpty() && map.containsKey(34) && l(this.f3905a, 34)) {
                Size size = (Size) map.get(34);
                androidx.camera.core.m2 m2Var = new androidx.camera.core.m2(size.getWidth(), size.getHeight(), 34, 9);
                this.f3912h = m2Var.m();
                this.f3911g = new androidx.camera.core.c3(m2Var);
                m2Var.g(new w1.a() { // from class: androidx.camera.camera2.internal.t6
                    @Override // androidx.camera.core.impl.w1.a
                    public final void a(androidx.camera.core.impl.w1 w1Var) {
                        u6.b(this.f3879a, w1Var);
                    }
                }, androidx.camera.core.impl.utils.executor.c.d());
                androidx.camera.core.impl.x1 x1Var = new androidx.camera.core.impl.x1(this.f3911g.getSurface(), new Size(this.f3911g.getWidth(), this.f3911g.getHeight()), 34);
                this.f3913i = x1Var;
                androidx.camera.core.c3 c3Var = this.f3911g;
                com.google.common.util.concurrent.t1<Void> t1VarK = x1Var.k();
                Objects.requireNonNull(c3Var);
                t1VarK.addListener(new r6(c3Var), androidx.camera.core.impl.utils.executor.c.f());
                bVar.m(this.f3913i);
                bVar.e(this.f3912h);
                bVar.l(new a());
                bVar.y(new InputConfiguration(this.f3911g.getWidth(), this.f3911g.getHeight(), this.f3911g.a()));
                return;
            }
        }
        bVar.C(1);
    }

    @Override // androidx.camera.camera2.internal.q6
    public boolean d() {
        return this.f3907c;
    }

    @Override // androidx.camera.camera2.internal.q6
    public void e(boolean z10) {
        this.f3908d = z10;
    }

    @Override // androidx.camera.camera2.internal.q6
    @androidx.annotation.q0
    public androidx.camera.core.c2 f() {
        try {
            return this.f3906b.b();
        } catch (NoSuchElementException unused) {
            androidx.camera.core.j2.c("ZslControlImpl", "dequeueImageFromBuffer no such element");
            return null;
        }
    }

    @Override // androidx.camera.camera2.internal.q6
    public boolean g(@androidx.annotation.o0 androidx.camera.core.c2 c2Var) {
        Image imageI0 = c2Var.i0();
        ImageWriter imageWriter = this.f3914j;
        if (imageWriter != null && imageI0 != null) {
            try {
                imageWriter.queueInputImage(imageI0);
                return true;
            } catch (IllegalStateException e10) {
                androidx.camera.core.j2.c("ZslControlImpl", "enqueueImageToImageWriter throws IllegalStateException = " + e10.getMessage());
            }
        }
        return false;
    }

    @Override // androidx.camera.camera2.internal.q6
    public boolean h() {
        return this.f3908d;
    }
}