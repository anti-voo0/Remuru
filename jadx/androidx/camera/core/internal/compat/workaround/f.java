package androidx.camera.core.internal.compat.workaround;

import android.media.MediaCodec;
import androidx.annotation.o0;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.z2;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import androidx.camera.core.u2;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: SurfaceSorter.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f5037b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f5038c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f5039d = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f5040a;

    public f() {
        this.f5040a = androidx.camera.core.internal.compat.quirk.b.b(SurfaceOrderQuirk.class) != null;
    }

    public static /* synthetic */ int a(f fVar, z2.f fVar2, z2.f fVar3) {
        fVar.getClass();
        return fVar.b(fVar2.f()) - fVar.b(fVar3.f());
    }

    private int b(@o0 DeferrableSurface deferrableSurface) {
        if (deferrableSurface.g() == MediaCodec.class) {
            return 2;
        }
        return deferrableSurface.g() == u2.class ? 0 : 1;
    }

    public void c(@o0 List<z2.f> list) {
        if (this.f5040a) {
            Collections.sort(list, new Comparator() { // from class: androidx.camera.core.internal.compat.workaround.e
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return f.a(this.f5036a, (z2.f) obj, (z2.f) obj2);
                }
            });
        }
    }
}