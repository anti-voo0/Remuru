package androidx.camera.core.impl;

import androidx.camera.core.impl.u;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/* JADX INFO: compiled from: ConvergenceUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4444a = "ConvergenceUtils";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<u.d> f4445b = Collections.unmodifiableSet(EnumSet.of(u.d.PASSIVE_FOCUSED, u.d.PASSIVE_NOT_FOCUSED, u.d.LOCKED_FOCUSED, u.d.LOCKED_NOT_FOCUSED));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<u.f> f4446c = Collections.unmodifiableSet(EnumSet.of(u.f.CONVERGED, u.f.UNKNOWN));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<u.b> f4447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set<u.b> f4448e;

    static {
        u.b bVar = u.b.CONVERGED;
        u.b bVar2 = u.b.FLASH_REQUIRED;
        u.b bVar3 = u.b.UNKNOWN;
        Set<u.b> setUnmodifiableSet = Collections.unmodifiableSet(EnumSet.of(bVar, bVar2, bVar3));
        f4447d = setUnmodifiableSet;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) setUnmodifiableSet);
        enumSetCopyOf.remove(bVar2);
        enumSetCopyOf.remove(bVar3);
        f4448e = Collections.unmodifiableSet(enumSetCopyOf);
    }

    private a1() {
    }

    public static boolean a(@androidx.annotation.o0 v vVar, boolean z10) {
        boolean z11 = vVar.f() == u.c.OFF || vVar.f() == u.c.UNKNOWN || f4445b.contains(vVar.c());
        boolean z12 = vVar.k() == u.a.OFF;
        boolean z13 = !z10 ? !(z12 || f4447d.contains(vVar.g())) : !(z12 || f4448e.contains(vVar.g()));
        boolean z14 = vVar.i() == u.e.OFF || f4446c.contains(vVar.e());
        androidx.camera.core.j2.a("ConvergenceUtils", "checkCaptureResult, AE=" + vVar.g() + " AF =" + vVar.c() + " AWB=" + vVar.e());
        return z11 && z13 && z14;
    }
}