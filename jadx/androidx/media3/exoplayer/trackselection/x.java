package androidx.media3.exoplayer.trackselection;

import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.q4;
import androidx.media3.common.util.h1;
import java.util.List;

/* JADX INFO: compiled from: ForwardingTrackSelection.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class x implements v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f54049c;

    public x(v vVar) {
        this.f54049c = vVar;
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public long a() {
        return this.f54049c.a();
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public boolean b(int i10, long j10) {
        return this.f54049c.b(i10, j10);
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public int c() {
        return this.f54049c.c();
    }

    @Override // androidx.media3.exoplayer.trackselection.b0
    public int d(int i10) {
        return this.f54049c.d(i10);
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public void e() {
        this.f54049c.e();
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x) {
            return this.f54049c.equals(((x) obj).f54049c);
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public boolean f(int i10, long j10) {
        return this.f54049c.f(i10, j10);
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public void g() {
        this.f54049c.g();
    }

    @Override // androidx.media3.exoplayer.trackselection.b0
    public int getType() {
        return this.f54049c.getType();
    }

    @Override // androidx.media3.exoplayer.trackselection.b0
    public int h(int i10) {
        return this.f54049c.h(i10);
    }

    public int hashCode() {
        return this.f54049c.hashCode();
    }

    @Override // androidx.media3.exoplayer.trackselection.b0
    public q4 i() {
        return this.f54049c.i();
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public boolean j(long j10, androidx.media3.exoplayer.source.chunk.f fVar, List<? extends androidx.media3.exoplayer.source.chunk.n> list) {
        return this.f54049c.j(j10, fVar, list);
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public void k() {
        this.f54049c.k();
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public int l(long j10, List<? extends androidx.media3.exoplayer.source.chunk.n> list) {
        return this.f54049c.l(j10, list);
    }

    @Override // androidx.media3.exoplayer.trackselection.b0
    public int length() {
        return this.f54049c.length();
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public int m() {
        return this.f54049c.m();
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public m0 n() {
        return this.f54049c.n();
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public void o() {
        this.f54049c.o();
    }

    @Override // androidx.media3.exoplayer.trackselection.b0
    public int p(m0 m0Var) {
        return this.f54049c.p(m0Var);
    }

    @Override // androidx.media3.exoplayer.trackselection.b0
    public m0 q(int i10) {
        return this.f54049c.q(i10);
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public void r(long j10, long j11, long j12, List<? extends androidx.media3.exoplayer.source.chunk.n> list, androidx.media3.exoplayer.source.chunk.o[] oVarArr) {
        this.f54049c.r(j10, j11, j12, list, oVarArr);
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public void s(float f10) {
        this.f54049c.s(f10);
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    @q0
    public Object t() {
        return this.f54049c.t();
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public void u(boolean z10) {
        this.f54049c.u(z10);
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public int v() {
        return this.f54049c.v();
    }

    public v w() {
        return this.f54049c;
    }
}