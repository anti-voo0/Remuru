package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.o;
import r5.c;

/* JADX INFO: compiled from: StreamSpec.java */
/* JADX INFO: loaded from: classes.dex */
@r5.c
public abstract class f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Range<Integer> f4514a = new Range<>(0, 0);

    /* JADX INFO: compiled from: StreamSpec.java */
    @c.a
    public static abstract class a {
        a() {
        }

        @androidx.annotation.o0
        public abstract f3 a();

        @androidx.annotation.o0
        public abstract a b(@androidx.annotation.o0 androidx.camera.core.m0 m0Var);

        @androidx.annotation.o0
        public abstract a c(@androidx.annotation.o0 Range<Integer> range);

        @androidx.annotation.o0
        public abstract a d(@androidx.annotation.o0 w0 w0Var);

        @androidx.annotation.o0
        public abstract a e(@androidx.annotation.o0 Size size);

        @androidx.annotation.o0
        public abstract a f(boolean z10);
    }

    @androidx.annotation.o0
    public static a a(@androidx.annotation.o0 Size size) {
        o.b bVar = new o.b();
        bVar.e(size);
        bVar.c(f4514a);
        bVar.b(androidx.camera.core.m0.f5149n);
        bVar.f(false);
        return bVar;
    }

    @androidx.annotation.o0
    public abstract androidx.camera.core.m0 b();

    @androidx.annotation.o0
    public abstract Range<Integer> c();

    @androidx.annotation.q0
    public abstract w0 d();

    @androidx.annotation.o0
    public abstract Size e();

    public abstract boolean f();

    @androidx.annotation.o0
    public abstract a g();
}