package androidx.camera.camera2.internal.compat.workaround;

import android.hardware.camera2.CaptureRequest;
import android.util.Rational;
import android.util.Size;
import androidx.annotation.o0;
import androidx.annotation.s0;
import androidx.camera.camera2.impl.a;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import androidx.camera.core.impl.z2;

/* JADX INFO: compiled from: PreviewPixelHDRnet.java */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Rational f3424a = new Rational(16, 9);

    private o() {
    }

    private static boolean a(@o0 Size size, @o0 Rational rational) {
        return rational.equals(new Rational(size.getWidth(), size.getHeight()));
    }

    @s0(markerClass = {androidx.camera.camera2.interop.n.class})
    public static void b(@o0 Size size, @o0 z2.b bVar) {
        if (((PreviewPixelHDRnetQuirk) androidx.camera.camera2.internal.compat.quirk.c.b(PreviewPixelHDRnetQuirk.class)) == null || a(size, f3424a)) {
            return;
        }
        a.C0013a c0013a = new a.C0013a();
        c0013a.l(CaptureRequest.TONEMAP_MODE, 2);
        bVar.g(c0013a.build());
    }
}