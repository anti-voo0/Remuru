package androidx.camera.camera2.internal.compat.workaround;

import android.hardware.camera2.CaptureRequest;
import android.util.Range;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.s0;
import androidx.camera.camera2.impl.a;
import androidx.camera.camera2.internal.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.core.impl.t2;
import androidx.camera.core.impl.w0;

/* JADX INFO: compiled from: AeFpsRange.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final Range<Integer> f3402a;

    public a(@o0 t2 t2Var) {
        AeFpsRangeLegacyQuirk aeFpsRangeLegacyQuirk = (AeFpsRangeLegacyQuirk) t2Var.c(AeFpsRangeLegacyQuirk.class);
        if (aeFpsRangeLegacyQuirk == null) {
            this.f3402a = null;
        } else {
            this.f3402a = aeFpsRangeLegacyQuirk.f();
        }
    }

    @s0(markerClass = {androidx.camera.camera2.interop.n.class})
    public void a(@o0 a.C0013a c0013a) {
        Range<Integer> range = this.f3402a;
        if (range != null) {
            c0013a.m(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range, w0.c.REQUIRED);
        }
    }
}