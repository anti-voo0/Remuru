package androidx.camera.core.impl.utils;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.util.i0;
import java.io.Serializable;

/* JADX INFO: compiled from: Optional.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class s<T> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f4919a = 0;

    s() {
    }

    @o0
    public static <T> s<T> a() {
        return a.k();
    }

    @o0
    public static <T> s<T> b(@q0 T t10) {
        return t10 == null ? a.k() : new t(t10);
    }

    @o0
    public static <T> s<T> e(@o0 T t10) {
        t10.getClass();
        return new t(t10);
    }

    @o0
    public abstract T c();

    public abstract boolean d();

    public abstract boolean equals(@q0 Object obj);

    @o0
    public abstract s<T> f(@o0 s<? extends T> sVar);

    @o0
    public abstract T g(@o0 i0<? extends T> i0Var);

    @o0
    public abstract T h(@o0 T t10);

    public abstract int hashCode();

    @q0
    public abstract T i();

    @o0
    public abstract String toString();
}