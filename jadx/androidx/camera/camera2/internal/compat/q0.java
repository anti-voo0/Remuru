package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import androidx.annotation.x0;

/* JADX INFO: compiled from: StreamConfigurationMapCompatApi23Impl.java */
/* JADX INFO: loaded from: classes.dex */
@x0(23)
class q0 extends r0 {
    q0(@androidx.annotation.o0 StreamConfigurationMap streamConfigurationMap) {
        super(streamConfigurationMap);
    }

    @Override // androidx.camera.camera2.internal.compat.r0, androidx.camera.camera2.internal.compat.p0.a
    @androidx.annotation.q0
    public Size[] b(int i10) {
        return this.f3392a.getOutputSizes(i10);
    }
}