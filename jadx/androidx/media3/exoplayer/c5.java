package androidx.media3.exoplayer;

import android.os.SystemClock;
import androidx.media3.exoplayer.source.s0;
import com.google.common.collect.k6;
import java.util.List;

/* JADX INFO: compiled from: PlaybackInfo.java */
/* JADX INFO: loaded from: classes3.dex */
final class c5 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final s0.b f51277u = new s0.b(new Object());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.media3.common.o4 f51278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s0.b f51279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f51280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f51281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f51282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    public final ExoPlaybackException f51283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f51284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.media3.exoplayer.source.f2 f51285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.media3.exoplayer.trackselection.f0 f51286i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List<androidx.media3.common.g1> f51287j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final s0.b f51288k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f51289l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f51290m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f51291n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final androidx.media3.common.l1 f51292o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f51293p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile long f51294q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile long f51295r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile long f51296s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile long f51297t;

    public c5(androidx.media3.common.o4 o4Var, s0.b bVar, long j10, long j11, int i10, @androidx.annotation.q0 ExoPlaybackException exoPlaybackException, boolean z10, androidx.media3.exoplayer.source.f2 f2Var, androidx.media3.exoplayer.trackselection.f0 f0Var, List<androidx.media3.common.g1> list, s0.b bVar2, boolean z11, int i11, int i12, androidx.media3.common.l1 l1Var, long j12, long j13, long j14, long j15, boolean z12) {
        this.f51278a = o4Var;
        this.f51279b = bVar;
        this.f51280c = j10;
        this.f51281d = j11;
        this.f51282e = i10;
        this.f51283f = exoPlaybackException;
        this.f51284g = z10;
        this.f51285h = f2Var;
        this.f51286i = f0Var;
        this.f51287j = list;
        this.f51288k = bVar2;
        this.f51289l = z11;
        this.f51290m = i11;
        this.f51291n = i12;
        this.f51292o = l1Var;
        this.f51294q = j12;
        this.f51295r = j13;
        this.f51296s = j14;
        this.f51297t = j15;
        this.f51293p = z12;
    }

    public static c5 k(androidx.media3.exoplayer.trackselection.f0 f0Var) {
        androidx.media3.common.o4 o4Var = androidx.media3.common.o4.f48490a;
        s0.b bVar = f51277u;
        return new c5(o4Var, bVar, -9223372036854775807L, 0L, 1, null, false, androidx.media3.exoplayer.source.f2.f53197e, f0Var, k6.I(), bVar, false, 1, 0, androidx.media3.common.l1.f48271d, 0L, 0L, 0L, 0L, false);
    }

    public static s0.b l() {
        return f51277u;
    }

    @androidx.annotation.j
    public c5 a() {
        return new c5(this.f51278a, this.f51279b, this.f51280c, this.f51281d, this.f51282e, this.f51283f, this.f51284g, this.f51285h, this.f51286i, this.f51287j, this.f51288k, this.f51289l, this.f51290m, this.f51291n, this.f51292o, this.f51294q, this.f51295r, m(), SystemClock.elapsedRealtime(), this.f51293p);
    }

    @androidx.annotation.j
    public c5 b(boolean z10) {
        return new c5(this.f51278a, this.f51279b, this.f51280c, this.f51281d, this.f51282e, this.f51283f, z10, this.f51285h, this.f51286i, this.f51287j, this.f51288k, this.f51289l, this.f51290m, this.f51291n, this.f51292o, this.f51294q, this.f51295r, this.f51296s, this.f51297t, this.f51293p);
    }

    @androidx.annotation.j
    public c5 c(s0.b bVar) {
        return new c5(this.f51278a, this.f51279b, this.f51280c, this.f51281d, this.f51282e, this.f51283f, this.f51284g, this.f51285h, this.f51286i, this.f51287j, bVar, this.f51289l, this.f51290m, this.f51291n, this.f51292o, this.f51294q, this.f51295r, this.f51296s, this.f51297t, this.f51293p);
    }

    @androidx.annotation.j
    public c5 d(s0.b bVar, long j10, long j11, long j12, long j13, androidx.media3.exoplayer.source.f2 f2Var, androidx.media3.exoplayer.trackselection.f0 f0Var, List<androidx.media3.common.g1> list) {
        return new c5(this.f51278a, bVar, j11, j12, this.f51282e, this.f51283f, this.f51284g, f2Var, f0Var, list, this.f51288k, this.f51289l, this.f51290m, this.f51291n, this.f51292o, this.f51294q, j13, j10, SystemClock.elapsedRealtime(), this.f51293p);
    }

    @androidx.annotation.j
    public c5 e(boolean z10, int i10, int i11) {
        return new c5(this.f51278a, this.f51279b, this.f51280c, this.f51281d, this.f51282e, this.f51283f, this.f51284g, this.f51285h, this.f51286i, this.f51287j, this.f51288k, z10, i10, i11, this.f51292o, this.f51294q, this.f51295r, this.f51296s, this.f51297t, this.f51293p);
    }

    @androidx.annotation.j
    public c5 f(@androidx.annotation.q0 ExoPlaybackException exoPlaybackException) {
        return new c5(this.f51278a, this.f51279b, this.f51280c, this.f51281d, this.f51282e, exoPlaybackException, this.f51284g, this.f51285h, this.f51286i, this.f51287j, this.f51288k, this.f51289l, this.f51290m, this.f51291n, this.f51292o, this.f51294q, this.f51295r, this.f51296s, this.f51297t, this.f51293p);
    }

    @androidx.annotation.j
    public c5 g(androidx.media3.common.l1 l1Var) {
        return new c5(this.f51278a, this.f51279b, this.f51280c, this.f51281d, this.f51282e, this.f51283f, this.f51284g, this.f51285h, this.f51286i, this.f51287j, this.f51288k, this.f51289l, this.f51290m, this.f51291n, l1Var, this.f51294q, this.f51295r, this.f51296s, this.f51297t, this.f51293p);
    }

    @androidx.annotation.j
    public c5 h(int i10) {
        return new c5(this.f51278a, this.f51279b, this.f51280c, this.f51281d, i10, this.f51283f, this.f51284g, this.f51285h, this.f51286i, this.f51287j, this.f51288k, this.f51289l, this.f51290m, this.f51291n, this.f51292o, this.f51294q, this.f51295r, this.f51296s, this.f51297t, this.f51293p);
    }

    @androidx.annotation.j
    public c5 i(boolean z10) {
        return new c5(this.f51278a, this.f51279b, this.f51280c, this.f51281d, this.f51282e, this.f51283f, this.f51284g, this.f51285h, this.f51286i, this.f51287j, this.f51288k, this.f51289l, this.f51290m, this.f51291n, this.f51292o, this.f51294q, this.f51295r, this.f51296s, this.f51297t, z10);
    }

    @androidx.annotation.j
    public c5 j(androidx.media3.common.o4 o4Var) {
        return new c5(o4Var, this.f51279b, this.f51280c, this.f51281d, this.f51282e, this.f51283f, this.f51284g, this.f51285h, this.f51286i, this.f51287j, this.f51288k, this.f51289l, this.f51290m, this.f51291n, this.f51292o, this.f51294q, this.f51295r, this.f51296s, this.f51297t, this.f51293p);
    }

    public long m() {
        long j10;
        long j11;
        if (!n()) {
            return this.f51296s;
        }
        do {
            j10 = this.f51297t;
            j11 = this.f51296s;
        } while (j10 != this.f51297t);
        return androidx.media3.common.util.r1.N1(androidx.media3.common.util.r1.Q2(j11) + ((long) ((SystemClock.elapsedRealtime() - j10) * this.f51292o.f48274a)));
    }

    public boolean n() {
        return this.f51282e == 3 && this.f51289l && this.f51291n == 0;
    }

    public void o(long j10) {
        this.f51296s = j10;
        this.f51297t = SystemClock.elapsedRealtime();
    }
}