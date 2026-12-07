package androidx.media3.common.util;

import android.os.Looper;

/* JADX INFO: compiled from: HandlerWrapper.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface x {

    /* JADX INFO: compiled from: HandlerWrapper.java */
    public interface a {
        void a();

        x c();
    }

    boolean a(int i10, int i11);

    boolean b(Runnable runnable);

    a c(int i10);

    boolean d(int i10);

    a e(int i10, @androidx.annotation.q0 Object obj);

    void f(@androidx.annotation.q0 Object obj);

    a g(int i10, int i11, int i12);

    boolean h(a aVar);

    void i(Runnable runnable);

    a j(int i10, int i11, int i12, @androidx.annotation.q0 Object obj);

    Looper k();

    boolean l(Runnable runnable);

    boolean m(Runnable runnable, long j10);

    boolean n(int i10);

    boolean o(int i10, long j10);

    void p(int i10);
}