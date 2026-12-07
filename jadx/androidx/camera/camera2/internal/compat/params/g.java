package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.camera.camera2.internal.compat.w;
import androidx.camera.core.m0;
import androidx.core.util.t;
import java.util.Set;

/* JADX INFO: compiled from: DynamicRangesCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3300a;

    /* JADX INFO: compiled from: DynamicRangesCompat.java */
    interface a {
        @q0
        DynamicRangeProfiles a();

        @o0
        Set<m0> d();

        @o0
        Set<m0> e(@o0 m0 m0Var);

        boolean f(@o0 m0 m0Var);
    }

    g(@o0 a aVar) {
        this.f3300a = aVar;
    }

    @o0
    public static g a(@o0 w wVar) {
        g gVarF = Build.VERSION.SDK_INT >= 33 ? f(f.a(wVar.a(e.a()))) : null;
        return gVarF == null ? i.f3302a : gVarF;
    }

    @q0
    @x0(33)
    public static g f(@q0 DynamicRangeProfiles dynamicRangeProfiles) {
        if (dynamicRangeProfiles == null) {
            return null;
        }
        t.o(Build.VERSION.SDK_INT >= 33, "DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher.");
        return new g(new h(dynamicRangeProfiles));
    }

    @o0
    public Set<m0> b(@o0 m0 m0Var) {
        return this.f3300a.e(m0Var);
    }

    @o0
    public Set<m0> c() {
        return this.f3300a.d();
    }

    public boolean d(@o0 m0 m0Var) {
        return this.f3300a.f(m0Var);
    }

    @q0
    @x0(33)
    public DynamicRangeProfiles e() {
        t.o(Build.VERSION.SDK_INT >= 33, "DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.");
        return this.f3300a.a();
    }
}