package androidx.camera.core.impl.utils;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.util.i0;

/* JADX INFO: compiled from: Present.java */
/* JADX INFO: loaded from: classes.dex */
final class t<T> extends s<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f4920c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f4921b;

    t(T t10) {
        this.f4921b = t10;
    }

    @Override // androidx.camera.core.impl.utils.s
    @o0
    public T c() {
        return this.f4921b;
    }

    @Override // androidx.camera.core.impl.utils.s
    public boolean d() {
        return true;
    }

    @Override // androidx.camera.core.impl.utils.s
    public boolean equals(@q0 Object obj) {
        if (obj instanceof t) {
            return this.f4921b.equals(((t) obj).f4921b);
        }
        return false;
    }

    @Override // androidx.camera.core.impl.utils.s
    @o0
    public s<T> f(@o0 s<? extends T> sVar) {
        sVar.getClass();
        return this;
    }

    @Override // androidx.camera.core.impl.utils.s
    @o0
    public T g(@o0 i0<? extends T> i0Var) {
        i0Var.getClass();
        return this.f4921b;
    }

    @Override // androidx.camera.core.impl.utils.s
    @o0
    public T h(@o0 T t10) {
        androidx.core.util.t.m(t10, "use Optional.orNull() instead of Optional.or(null)");
        return this.f4921b;
    }

    @Override // androidx.camera.core.impl.utils.s
    public int hashCode() {
        return this.f4921b.hashCode() + 1502476572;
    }

    @Override // androidx.camera.core.impl.utils.s
    public T i() {
        return this.f4921b;
    }

    @Override // androidx.camera.core.impl.utils.s
    @o0
    public String toString() {
        return androidx.camera.core.impl.d.a(new StringBuilder("Optional.of("), this.f4921b, ")");
    }
}