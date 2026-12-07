package androidx.media3.exoplayer;

import androidx.media3.exoplayer.source.s0;
import java.util.Objects;

/* JADX INFO: compiled from: MediaPeriodInfo.java */
/* JADX INFO: loaded from: classes3.dex */
final class e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s0.b f51822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f51823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f51824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f51825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f51826e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f51827f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f51828g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f51829h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f51830i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f51831j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f51832k;

    e4(s0.b bVar, long j10, long j11, long j12, long j13, long j14, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        boolean z15 = true;
        com.google.common.base.j0.d(!z14 || z12);
        com.google.common.base.j0.d(!z13 || z12);
        if (z11 && (z12 || z13 || z14)) {
            z15 = false;
        }
        com.google.common.base.j0.d(z15);
        this.f51822a = bVar;
        this.f51823b = j10;
        this.f51824c = j11;
        this.f51825d = j12;
        this.f51826e = j13;
        this.f51827f = j14;
        this.f51828g = z10;
        this.f51829h = z11;
        this.f51830i = z12;
        this.f51831j = z13;
        this.f51832k = z14;
    }

    public e4 a(long j10) {
        return j10 == this.f51825d ? this : new e4(this.f51822a, this.f51823b, this.f51824c, j10, this.f51826e, this.f51827f, this.f51828g, this.f51829h, this.f51830i, this.f51831j, this.f51832k);
    }

    public e4 b(long j10, long j11) {
        return (j10 == this.f51823b && j11 == this.f51824c) ? this : new e4(this.f51822a, j10, j11, this.f51825d, this.f51826e, this.f51827f, this.f51828g, this.f51829h, this.f51830i, this.f51831j, this.f51832k);
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e4.class == obj.getClass()) {
            e4 e4Var = (e4) obj;
            if (this.f51823b == e4Var.f51823b && this.f51825d == e4Var.f51825d && this.f51826e == e4Var.f51826e && this.f51827f == e4Var.f51827f && this.f51828g == e4Var.f51828g && this.f51829h == e4Var.f51829h && this.f51830i == e4Var.f51830i && this.f51831j == e4Var.f51831j && this.f51832k == e4Var.f51832k && Objects.equals(this.f51822a, e4Var.f51822a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((((((this.f51822a.hashCode() + 527) * 31) + ((int) this.f51823b)) * 31) + ((int) this.f51825d)) * 31) + ((int) this.f51826e)) * 31) + ((int) this.f51827f)) * 31) + (this.f51828g ? 1 : 0)) * 31) + (this.f51829h ? 1 : 0)) * 31) + (this.f51830i ? 1 : 0)) * 31) + (this.f51831j ? 1 : 0)) * 31) + (this.f51832k ? 1 : 0);
    }
}