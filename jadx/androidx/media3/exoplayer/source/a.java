package androidx.media3.exoplayer.source;

import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.o4;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.exoplayer.drm.q;
import androidx.media3.exoplayer.source.a1;
import androidx.media3.exoplayer.source.s0;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: BaseMediaSource.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public abstract class a implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<s0.c> f52905a = new ArrayList<>(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashSet<s0.c> f52906b = new HashSet<>(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a1.a f52907c = new a1.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q.a f52908d = new q.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    private Looper f52909e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private o4 f52910f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private j4 f52911g;

    @Override // androidx.media3.exoplayer.source.s0
    @androidx.media3.common.util.h1
    public final void F(androidx.media3.exoplayer.drm.q qVar) {
        this.f52908d.n(qVar);
    }

    @Override // androidx.media3.exoplayer.source.s0
    @androidx.media3.common.util.h1
    public final void I(s0.c cVar, @androidx.annotation.q0 androidx.media3.datasource.m1 m1Var, j4 j4Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f52909e;
        com.google.common.base.j0.d(looper == null || looper == looperMyLooper);
        this.f52911g = j4Var;
        o4 o4Var = this.f52910f;
        this.f52905a.add(cVar);
        if (this.f52909e == null) {
            this.f52909e = looperMyLooper;
            this.f52906b.add(cVar);
            o0(m1Var);
        } else if (o4Var != null) {
            L(cVar);
            cVar.G(this, o4Var);
        }
    }

    @Override // androidx.media3.exoplayer.source.s0
    @androidx.media3.common.util.h1
    public final void L(s0.c cVar) {
        this.f52909e.getClass();
        boolean zIsEmpty = this.f52906b.isEmpty();
        this.f52906b.add(cVar);
        if (zIsEmpty) {
            e0();
        }
    }

    @Override // androidx.media3.exoplayer.source.s0
    @androidx.media3.common.util.h1
    public final void P(s0.c cVar) {
        boolean zIsEmpty = this.f52906b.isEmpty();
        this.f52906b.remove(cVar);
        if (zIsEmpty || !this.f52906b.isEmpty()) {
            return;
        }
        d0();
    }

    protected final q.a S(int i10, @androidx.annotation.q0 s0.b bVar) {
        return this.f52908d.o(i10, bVar);
    }

    protected final q.a U(@androidx.annotation.q0 s0.b bVar) {
        return this.f52908d.o(0, bVar);
    }

    protected final a1.a X(int i10, @androidx.annotation.q0 s0.b bVar) {
        return this.f52907c.D(i10, bVar);
    }

    @Deprecated
    protected final a1.a Y(int i10, @androidx.annotation.q0 s0.b bVar, long j10) {
        return this.f52907c.D(i10, bVar);
    }

    @Override // androidx.media3.exoplayer.source.s0
    @androidx.media3.common.util.h1
    public final void a(Handler handler, a1 a1Var) {
        handler.getClass();
        a1Var.getClass();
        this.f52907c.h(handler, a1Var);
    }

    protected final a1.a a0(@androidx.annotation.q0 s0.b bVar) {
        return this.f52907c.D(0, bVar);
    }

    @Deprecated
    protected final a1.a b0(s0.b bVar, long j10) {
        bVar.getClass();
        return this.f52907c.D(0, bVar);
    }

    protected void d0() {
    }

    @Override // androidx.media3.exoplayer.source.s0
    @androidx.media3.common.util.h1
    public final void e(Handler handler, androidx.media3.exoplayer.drm.q qVar) {
        handler.getClass();
        qVar.getClass();
        this.f52908d.g(handler, qVar);
    }

    protected void e0() {
    }

    protected final j4 f0() {
        j4 j4Var = this.f52911g;
        j4Var.getClass();
        return j4Var;
    }

    protected final boolean g0() {
        return !this.f52906b.isEmpty();
    }

    protected final boolean l0() {
        return !this.f52905a.isEmpty();
    }

    protected abstract void o0(@androidx.annotation.q0 androidx.media3.datasource.m1 m1Var);

    protected final void p0(o4 o4Var) {
        this.f52910f = o4Var;
        ArrayList<s0.c> arrayList = this.f52905a;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            s0.c cVar = arrayList.get(i10);
            i10++;
            cVar.G(this, o4Var);
        }
    }

    protected abstract void q0();

    protected final void r0(j4 j4Var) {
        this.f52911g = j4Var;
    }

    @Override // androidx.media3.exoplayer.source.s0
    @androidx.media3.common.util.h1
    public final void s(s0.c cVar) {
        this.f52905a.remove(cVar);
        if (!this.f52905a.isEmpty()) {
            P(cVar);
            return;
        }
        this.f52909e = null;
        this.f52910f = null;
        this.f52911g = null;
        this.f52906b.clear();
        q0();
    }

    @Override // androidx.media3.exoplayer.source.s0
    @androidx.media3.common.util.h1
    public final void z(a1 a1Var) {
        this.f52907c.A(a1Var);
    }
}