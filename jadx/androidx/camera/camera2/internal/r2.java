package androidx.camera.camera2.internal;

import android.content.Context;
import android.media.CamcorderProfile;
import android.util.Pair;
import android.util.Size;
import androidx.annotation.c1;
import androidx.camera.core.CameraUnavailableException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Camera2DeviceSurfaceManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class r2 implements androidx.camera.core.impl.b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f3795c = "Camera2DeviceSurfaceManager";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, m5> f3796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f3797b;

    /* JADX INFO: compiled from: Camera2DeviceSurfaceManager.java */
    class a implements h {
        a() {
        }

        @Override // androidx.camera.camera2.internal.h
        public CamcorderProfile a(int i10, int i11) {
            return CamcorderProfile.get(i10, i11);
        }

        @Override // androidx.camera.camera2.internal.h
        public boolean b(int i10, int i11) {
            return CamcorderProfile.hasProfile(i10, i11);
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public r2(@androidx.annotation.o0 Context context, @androidx.annotation.q0 Object obj, @androidx.annotation.o0 Set<String> set) throws CameraUnavailableException {
        this(context, new a(), obj, set);
    }

    private void c(@androidx.annotation.o0 Context context, @androidx.annotation.o0 androidx.camera.camera2.internal.compat.k0 k0Var, @androidx.annotation.o0 Set<String> set) throws CameraUnavailableException {
        context.getClass();
        for (String str : set) {
            this.f3796a.put(str, new m5(context, str, k0Var, this.f3797b));
        }
    }

    @Override // androidx.camera.core.impl.b0
    @androidx.annotation.q0
    public androidx.camera.core.impl.h3 a(int i10, @androidx.annotation.o0 String str, int i11, @androidx.annotation.o0 Size size) {
        m5 m5Var = this.f3796a.get(str);
        if (m5Var != null) {
            return m5Var.P(i10, i11, size);
        }
        return null;
    }

    @Override // androidx.camera.core.impl.b0
    @androidx.annotation.o0
    public Pair<Map<androidx.camera.core.impl.s3<?>, androidx.camera.core.impl.f3>, Map<androidx.camera.core.impl.a, androidx.camera.core.impl.f3>> b(int i10, @androidx.annotation.o0 String str, @androidx.annotation.o0 List<androidx.camera.core.impl.a> list, @androidx.annotation.o0 Map<androidx.camera.core.impl.s3<?>, List<Size>> map, boolean z10, boolean z11) {
        androidx.core.util.t.b(!map.isEmpty(), "No new use cases to be bound.");
        m5 m5Var = this.f3796a.get(str);
        if (m5Var != null) {
            return m5Var.B(i10, list, map, z10, z11);
        }
        throw new IllegalArgumentException(q2.a("No such camera id in supported combination list: ", str));
    }

    r2(@androidx.annotation.o0 Context context, @androidx.annotation.o0 h hVar, @androidx.annotation.q0 Object obj, @androidx.annotation.o0 Set<String> set) throws CameraUnavailableException {
        androidx.camera.camera2.internal.compat.k0 k0VarA;
        this.f3796a = new HashMap();
        hVar.getClass();
        this.f3797b = hVar;
        if (obj instanceof androidx.camera.camera2.internal.compat.k0) {
            k0VarA = (androidx.camera.camera2.internal.compat.k0) obj;
        } else {
            k0VarA = androidx.camera.camera2.internal.compat.k0.a(context);
        }
        c(context, k0VarA, set);
    }
}