package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import androidx.camera.core.j2;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: StreamConfigurationMapCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class p0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f3291f = "StreamConfigurationMapCompat";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.workaround.m f3293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Integer, Size[]> f3294c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Integer, Size[]> f3295d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<Class<?>, Size[]> f3296e = new HashMap();

    /* JADX INFO: compiled from: StreamConfigurationMapCompat.java */
    interface a {
        @androidx.annotation.o0
        StreamConfigurationMap a();

        @androidx.annotation.q0
        Size[] b(int i10);

        @androidx.annotation.q0
        int[] c();

        @androidx.annotation.q0
        <T> Size[] d(@androidx.annotation.o0 Class<T> cls);

        @androidx.annotation.q0
        Size[] e(int i10);
    }

    private p0(@androidx.annotation.o0 StreamConfigurationMap streamConfigurationMap, @androidx.annotation.o0 androidx.camera.camera2.internal.compat.workaround.m mVar) {
        this.f3292a = new q0(streamConfigurationMap);
        this.f3293b = mVar;
    }

    @androidx.annotation.o0
    static p0 f(@androidx.annotation.o0 StreamConfigurationMap streamConfigurationMap, @androidx.annotation.o0 androidx.camera.camera2.internal.compat.workaround.m mVar) {
        return new p0(streamConfigurationMap, mVar);
    }

    @androidx.annotation.q0
    public Size[] a(int i10) {
        if (this.f3295d.containsKey(Integer.valueOf(i10))) {
            if (this.f3295d.get(Integer.valueOf(i10)) == null) {
                return null;
            }
            return (Size[]) this.f3295d.get(Integer.valueOf(i10)).clone();
        }
        Size[] sizeArrE = this.f3292a.e(i10);
        if (sizeArrE != null && sizeArrE.length > 0) {
            sizeArrE = this.f3293b.c(sizeArrE, i10);
        }
        this.f3295d.put(Integer.valueOf(i10), sizeArrE);
        if (sizeArrE != null) {
            return (Size[]) sizeArrE.clone();
        }
        return null;
    }

    @androidx.annotation.q0
    public int[] b() {
        int[] iArrC = this.f3292a.c();
        if (iArrC == null) {
            return null;
        }
        return (int[]) iArrC.clone();
    }

    @androidx.annotation.q0
    public Size[] c(int i10) {
        if (this.f3294c.containsKey(Integer.valueOf(i10))) {
            if (this.f3294c.get(Integer.valueOf(i10)) == null) {
                return null;
            }
            return (Size[]) this.f3294c.get(Integer.valueOf(i10)).clone();
        }
        Size[] sizeArrB = this.f3292a.b(i10);
        if (sizeArrB != null && sizeArrB.length != 0) {
            Size[] sizeArrC = this.f3293b.c(sizeArrB, i10);
            this.f3294c.put(Integer.valueOf(i10), sizeArrC);
            return (Size[]) sizeArrC.clone();
        }
        j2.q("StreamConfigurationMapCompat", "Retrieved output sizes array is null or empty for format " + i10);
        return sizeArrB;
    }

    @androidx.annotation.q0
    public <T> Size[] d(@androidx.annotation.o0 Class<T> cls) {
        if (this.f3296e.containsKey(cls)) {
            if (this.f3296e.get(cls) == null) {
                return null;
            }
            return (Size[]) this.f3296e.get(cls).clone();
        }
        Size[] sizeArrD = this.f3292a.d(cls);
        if (sizeArrD != null && sizeArrD.length != 0) {
            Size[] sizeArrD2 = this.f3293b.d(sizeArrD, cls);
            this.f3296e.put(cls, sizeArrD2);
            return (Size[]) sizeArrD2.clone();
        }
        j2.q("StreamConfigurationMapCompat", "Retrieved output sizes array is null or empty for class " + cls);
        return sizeArrD;
    }

    @androidx.annotation.o0
    public StreamConfigurationMap e() {
        return this.f3292a.a();
    }
}