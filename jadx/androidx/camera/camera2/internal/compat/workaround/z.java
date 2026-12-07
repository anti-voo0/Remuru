package androidx.camera.camera2.internal.compat.workaround;

import android.hardware.camera2.CaptureRequest;
import androidx.annotation.o0;
import androidx.annotation.s0;
import androidx.camera.camera2.impl.a;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.u0;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: TorchStateReset.java */
/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f3446a;

    public z() {
        this.f3446a = androidx.camera.camera2.internal.compat.quirk.c.b(TorchIsClosedAfterImageCapturingQuirk.class) != null;
    }

    @o0
    @s0(markerClass = {androidx.camera.camera2.interop.n.class})
    public u0 a(@o0 u0 u0Var) {
        u0.a aVar = new u0.a();
        aVar.z(u0Var.k());
        Iterator<DeferrableSurface> it = u0Var.i().iterator();
        while (it.hasNext()) {
            aVar.f(it.next());
        }
        aVar.e(u0Var.g());
        a.C0013a c0013a = new a.C0013a();
        c0013a.l(CaptureRequest.FLASH_MODE, 0);
        aVar.e(c0013a.build());
        return aVar.h();
    }

    public boolean b(@o0 List<CaptureRequest> list, boolean z10) {
        if (!this.f3446a || !z10) {
            return false;
        }
        Iterator<CaptureRequest> it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next().get(CaptureRequest.FLASH_MODE);
            if (num != null && num.intValue() == 2) {
                return true;
            }
        }
        return false;
    }
}