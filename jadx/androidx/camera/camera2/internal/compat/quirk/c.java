package androidx.camera.camera2.internal.compat.quirk;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.impl.q2;
import androidx.camera.core.impl.r2;
import androidx.camera.core.impl.s2;
import androidx.camera.core.impl.t2;
import androidx.camera.core.j2;

/* JADX INFO: compiled from: DeviceQuirks.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3389a = "DeviceQuirks";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private static volatile t2 f3390b;

    static {
        s2.b().c(androidx.camera.core.impl.utils.executor.c.b(), new b());
    }

    private c() {
    }

    public static /* synthetic */ void a(r2 r2Var) {
        f3390b = new t2(d.a(r2Var));
        j2.a("DeviceQuirks", "camera2 DeviceQuirks = " + t2.e(f3390b));
    }

    @q0
    public static <T extends q2> T b(@o0 Class<T> cls) {
        return (T) f3390b.c(cls);
    }

    @o0
    public static t2 c() {
        return f3390b;
    }
}