package androidx.camera.core;

import android.util.Range;
import androidx.annotation.c1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: CameraInfo.java */
/* JADX INFO: loaded from: classes.dex */
public interface v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final float f5710a = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public static final String f5711b = "<unknown>";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public static final String f5712c = "androidx.camera.camera2";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public static final String f5713d = "androidx.camera.camera2.legacy";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public static final String f5714e = "androidx.camera.fake";

    /* JADX INFO: compiled from: CameraInfo.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    static boolean F() {
        return androidx.camera.core.internal.compat.e.a();
    }

    @androidx.annotation.o0
    androidx.lifecycle.v0<Integer> D();

    @androidx.annotation.o0
    v0 E();

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    String H();

    @androidx.annotation.x(from = 0.0d, fromInclusive = false)
    default float J() {
        return 1.0f;
    }

    @androidx.annotation.o0
    androidx.lifecycle.v0<y> c();

    @androidx.annotation.o0
    x g();

    @androidx.annotation.o0
    default Set<v> i() {
        return Collections.EMPTY_SET;
    }

    @androidx.annotation.o0
    default Set<m0> k(@androidx.annotation.o0 Set<m0> set) {
        return androidx.camera.core.impl.i1.e(set, Collections.singleton(m0.f5149n));
    }

    default int l() {
        return -1;
    }

    @androidx.annotation.o0
    default Set<Range<Integer>> m() {
        return Collections.EMPTY_SET;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    default boolean o() {
        return false;
    }

    int p(int i10);

    @u0
    default boolean q() {
        return false;
    }

    @androidx.annotation.o0
    androidx.lifecycle.v0<w3> s();

    int t();

    default boolean u(@androidx.annotation.o0 x0 x0Var) {
        return false;
    }

    default boolean v() {
        return false;
    }

    boolean z();
}