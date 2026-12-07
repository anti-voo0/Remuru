package androidx.camera.core.internal.compat.quirk;

import androidx.annotation.o0;
import androidx.camera.core.impl.q2;
import androidx.camera.core.impl.r2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DeviceQuirksLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private c() {
    }

    @o0
    static List<q2> a(@o0 r2 r2Var) {
        ArrayList arrayList = new ArrayList();
        if (r2Var.d(ImageCaptureRotationOptionQuirk.class, ImageCaptureRotationOptionQuirk.j())) {
            arrayList.add(new ImageCaptureRotationOptionQuirk());
        }
        if (r2Var.d(SurfaceOrderQuirk.class, true)) {
            arrayList.add(new SurfaceOrderQuirk());
        }
        if (r2Var.d(CaptureFailedRetryQuirk.class, CaptureFailedRetryQuirk.f())) {
            arrayList.add(new CaptureFailedRetryQuirk());
        }
        if (r2Var.d(LowMemoryQuirk.class, LowMemoryQuirk.e())) {
            arrayList.add(new LowMemoryQuirk());
        }
        if (r2Var.d(LargeJpegImageQuirk.class, LargeJpegImageQuirk.h())) {
            arrayList.add(new LargeJpegImageQuirk());
        }
        if (r2Var.d(IncorrectJpegMetadataQuirk.class, IncorrectJpegMetadataQuirk.i())) {
            arrayList.add(new IncorrectJpegMetadataQuirk());
        }
        return arrayList;
    }
}