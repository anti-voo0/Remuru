package androidx.camera.core.impl;

import android.util.Pair;
import android.util.Size;
import androidx.camera.core.impl.w0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: ImageOutputConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface u1 extends u2 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f4687l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f4688m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final w0.a<Integer> f4689n = w0.a.a("camerax.core.imageOutput.targetAspectRatio", androidx.camera.core.e.class);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final w0.a<Integer> f4690o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final w0.a<Integer> f4691p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final w0.a<Integer> f4692q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final w0.a<Size> f4693r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final w0.a<Size> f4694s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final w0.a<Size> f4695t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final w0.a<List<Pair<Integer, Size[]>>> f4696u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final w0.a<androidx.camera.core.resolutionselector.c> f4697v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final w0.a<List<Size>> f4698w;

    /* JADX INFO: compiled from: ImageOutputConfig.java */
    public interface a<B> {
        @androidx.annotation.o0
        B b(int i10);

        @androidx.annotation.o0
        B c(int i10);

        @androidx.annotation.o0
        B n(@androidx.annotation.o0 Size size);

        @androidx.annotation.o0
        B o(@androidx.annotation.o0 List<Size> list);

        @androidx.annotation.o0
        B p(@androidx.annotation.o0 androidx.camera.core.resolutionselector.c cVar);

        @androidx.annotation.o0
        B q(@androidx.annotation.o0 Size size);

        @androidx.annotation.o0
        B r(@androidx.annotation.o0 Size size);

        @androidx.annotation.o0
        B t(int i10);

        @androidx.annotation.o0
        B w(@androidx.annotation.o0 List<Pair<Integer, Size[]>> list);
    }

    /* JADX INFO: compiled from: ImageOutputConfig.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    /* JADX INFO: compiled from: ImageOutputConfig.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    /* JADX INFO: compiled from: ImageOutputConfig.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    static {
        Class cls = Integer.TYPE;
        f4690o = w0.a.a("camerax.core.imageOutput.targetRotation", cls);
        f4691p = w0.a.a("camerax.core.imageOutput.appTargetRotation", cls);
        f4692q = w0.a.a("camerax.core.imageOutput.mirrorMode", cls);
        f4693r = w0.a.a("camerax.core.imageOutput.targetResolution", Size.class);
        f4694s = w0.a.a("camerax.core.imageOutput.defaultResolution", Size.class);
        f4695t = w0.a.a("camerax.core.imageOutput.maxResolution", Size.class);
        f4696u = w0.a.a("camerax.core.imageOutput.supportedResolutions", List.class);
        f4697v = w0.a.a("camerax.core.imageOutput.resolutionSelector", androidx.camera.core.resolutionselector.c.class);
        f4698w = w0.a.a("camerax.core.imageOutput.customOrderedResolutions", List.class);
    }

    static void Y(@androidx.annotation.o0 u1 u1Var) {
        boolean zD0 = u1Var.d0();
        boolean z10 = u1Var.H(null) != null;
        if (zD0 && z10) {
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }
        if (u1Var.a0(null) != null) {
            if (zD0 || z10) {
                throw new IllegalArgumentException("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    @androidx.annotation.q0
    default List<Size> C(@androidx.annotation.q0 List<Size> list) {
        List list2 = (List) f(f4698w, list);
        if (list2 != null) {
            return new ArrayList(list2);
        }
        return null;
    }

    @androidx.annotation.o0
    default List<Size> G() {
        List list = (List) c(f4698w);
        Objects.requireNonNull(list);
        return new ArrayList(list);
    }

    @androidx.annotation.q0
    default Size H(@androidx.annotation.q0 Size size) {
        return (Size) f(f4693r, size);
    }

    default int O(int i10) {
        return ((Integer) f(f4692q, Integer.valueOf(i10))).intValue();
    }

    @androidx.annotation.o0
    default List<Pair<Integer, Size[]>> R() {
        return (List) c(f4696u);
    }

    @androidx.annotation.o0
    default androidx.camera.core.resolutionselector.c S() {
        return (androidx.camera.core.resolutionselector.c) c(f4697v);
    }

    @androidx.annotation.o0
    default Size W() {
        return (Size) c(f4694s);
    }

    @androidx.annotation.q0
    default androidx.camera.core.resolutionselector.c a0(@androidx.annotation.q0 androidx.camera.core.resolutionselector.c cVar) {
        return (androidx.camera.core.resolutionselector.c) f(f4697v, cVar);
    }

    default boolean d0() {
        return g(f4689n);
    }

    default int f0() {
        return ((Integer) c(f4689n)).intValue();
    }

    @androidx.annotation.q0
    default Size h0(@androidx.annotation.q0 Size size) {
        return (Size) f(f4694s, size);
    }

    @androidx.annotation.q0
    default Size k(@androidx.annotation.q0 Size size) {
        return (Size) f(f4695t, size);
    }

    @androidx.annotation.q0
    default List<Pair<Integer, Size[]>> m(@androidx.annotation.q0 List<Pair<Integer, Size[]>> list) {
        return (List) f(f4696u, list);
    }

    default int r(int i10) {
        return ((Integer) f(f4691p, Integer.valueOf(i10))).intValue();
    }

    default int t() {
        return ((Integer) c(f4690o)).intValue();
    }

    @androidx.annotation.o0
    default Size u() {
        return (Size) c(f4693r);
    }

    @androidx.annotation.o0
    default Size y() {
        return (Size) c(f4695t);
    }

    default int z(int i10) {
        return ((Integer) f(f4690o, Integer.valueOf(i10))).intValue();
    }
}