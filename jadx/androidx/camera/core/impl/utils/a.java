package androidx.camera.core.impl.utils;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.util.i0;

/* JADX INFO: compiled from: Absent.java */
/* JADX INFO: loaded from: classes.dex */
final class a<T> extends s<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final a<Object> f4704b = new a<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f4705c = 0;

    private a() {
    }

    private Object j() {
        return f4704b;
    }

    static <T> s<T> k() {
        return f4704b;
    }

    @Override // androidx.camera.core.impl.utils.s
    @o0
    public T c() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // androidx.camera.core.impl.utils.s
    public boolean d() {
        return false;
    }

    @Override // androidx.camera.core.impl.utils.s
    public boolean equals(@q0 Object obj) {
        return obj == this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.camera.core.impl.utils.s
    @o0
    public s<T> f(@o0 s<? extends T> sVar) {
        sVar.getClass();
        return sVar;
    }

    @Override // androidx.camera.core.impl.utils.s
    @o0
    public T g(@o0 i0<? extends T> i0Var) {
        return i0Var.get();
    }

    @Override // androidx.camera.core.impl.utils.s
    @o0
    public T h(@o0 T t10) {
        androidx.core.util.t.m(t10, "use Optional.orNull() instead of Optional.or(null)");
        return t10;
    }

    @Override // androidx.camera.core.impl.utils.s
    public int hashCode() {
        return 2040732332;
    }

    @Override // androidx.camera.core.impl.utils.s
    @q0
    public T i() {
        return null;
    }

    @Override // androidx.camera.core.impl.utils.s
    @o0
    public String toString() {
        return "Optional.absent()";
    }
}