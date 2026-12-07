package androidx.media3.exoplayer.source.preload;

import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.o5;
import androidx.media3.exoplayer.source.f2;
import androidx.media3.exoplayer.source.q1;
import androidx.media3.exoplayer.source.r0;
import androidx.media3.exoplayer.w3;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: PreloadMediaPeriod.java */
/* JADX INFO: loaded from: classes3.dex */
final class w0 implements androidx.media3.exoplayer.source.r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.media3.exoplayer.source.r0 f53690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f53691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f53692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private r0.a f53693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    private b f53694e;

    /* JADX INFO: compiled from: PreloadMediaPeriod.java */
    class a implements r0.a {
        a() {
        }

        @Override // androidx.media3.exoplayer.source.r1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void m(androidx.media3.exoplayer.source.r0 r0Var) {
            r0.a aVar = w0.this.f53693d;
            aVar.getClass();
            aVar.m(w0.this);
        }

        @Override // androidx.media3.exoplayer.source.r0.a
        public void h(androidx.media3.exoplayer.source.r0 r0Var) {
            w0 w0Var = w0.this;
            w0Var.f53691b = true;
            r0.a aVar = w0Var.f53693d;
            aVar.getClass();
            aVar.h(w0.this);
        }
    }

    /* JADX INFO: compiled from: PreloadMediaPeriod.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.media3.exoplayer.trackselection.v[] f53696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f53697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final q1[] f53698c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean[] f53699d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f53700e;

        public b(androidx.media3.exoplayer.trackselection.v[] vVarArr, boolean[] zArr, q1[] q1VarArr, boolean[] zArr2, long j10) {
            this.f53696a = vVarArr;
            this.f53697b = zArr;
            this.f53698c = q1VarArr;
            this.f53699d = zArr2;
            this.f53700e = j10;
        }
    }

    public w0(androidx.media3.exoplayer.source.r0 r0Var) {
        this.f53690a = r0Var;
    }

    private static boolean h(androidx.media3.exoplayer.trackselection.v vVar, androidx.media3.exoplayer.trackselection.v vVar2) {
        if (!Objects.equals(vVar.i(), vVar2.i()) || vVar.length() != vVar2.length()) {
            return false;
        }
        for (int i10 = 0; i10 < vVar.length(); i10++) {
            if (vVar.d(i10) != vVar2.d(i10)) {
                return false;
            }
        }
        return true;
    }

    private static boolean n(androidx.media3.exoplayer.trackselection.v[] vVarArr, b bVar) {
        bVar.getClass();
        androidx.media3.exoplayer.trackselection.v[] vVarArr2 = bVar.f53696a;
        int i10 = 0;
        boolean z10 = false;
        while (i10 < vVarArr.length) {
            androidx.media3.exoplayer.trackselection.v vVar = vVarArr[i10];
            androidx.media3.exoplayer.trackselection.v vVar2 = vVarArr2[i10];
            if (vVar != null || vVar2 != null) {
                bVar.f53697b[i10] = false;
                if (vVar == null) {
                    bVar.f53696a[i10] = null;
                } else if (vVar2 == null || !h(vVar, vVar2)) {
                    bVar.f53696a[i10] = vVar;
                } else if (vVar.i().f48572c == 2 || vVar.i().f48572c == 1 || vVar.m() == vVar2.m()) {
                    bVar.f53697b[i10] = true;
                } else {
                    bVar.f53696a[i10] = vVar;
                }
                z10 = true;
            }
            i10++;
        }
        return z10;
    }

    private void q(long j10) {
        this.f53692c = true;
        this.f53690a.v(new a(), j10);
    }

    private long t(androidx.media3.exoplayer.trackselection.v[] vVarArr, boolean[] zArr, q1[] q1VarArr, boolean[] zArr2, long j10) {
        b bVar = this.f53694e;
        if (bVar == null) {
            return this.f53690a.s(vVarArr, zArr, q1VarArr, zArr2, j10);
        }
        com.google.common.base.j0.g0(q1VarArr.length == bVar.f53698c.length);
        b bVar2 = this.f53694e;
        if (j10 == bVar2.f53700e) {
            bVar2.getClass();
            long jS = bVar2.f53700e;
            boolean[] zArr3 = bVar2.f53699d;
            if (n(vVarArr, bVar2)) {
                boolean[] zArr4 = new boolean[zArr3.length];
                jS = this.f53690a.s(bVar2.f53696a, bVar2.f53697b, bVar2.f53698c, zArr4, bVar2.f53700e);
                int i10 = 0;
                while (true) {
                    boolean[] zArr5 = bVar2.f53697b;
                    if (i10 >= zArr5.length) {
                        break;
                    }
                    if (zArr5[i10]) {
                        zArr4[i10] = true;
                    }
                    i10++;
                }
                zArr3 = zArr4;
            }
            q1[] q1VarArr2 = bVar2.f53698c;
            System.arraycopy(q1VarArr2, 0, q1VarArr, 0, q1VarArr2.length);
            System.arraycopy(zArr3, 0, zArr2, 0, zArr3.length);
            this.f53694e = null;
            return jS;
        }
        int i11 = 0;
        while (true) {
            q1[] q1VarArr3 = this.f53694e.f53698c;
            if (i11 >= q1VarArr3.length) {
                this.f53694e = null;
                return this.f53690a.s(vVarArr, zArr, q1VarArr, zArr2, j10);
            }
            q1 q1Var = q1VarArr3[i11];
            if (q1Var != null) {
                q1VarArr[i11] = q1Var;
                zArr[i11] = false;
            }
            i11++;
        }
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public boolean a() {
        return this.f53690a.a();
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long c(long j10, o5 o5Var) {
        return this.f53690a.c(j10, o5Var);
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public long d() {
        return this.f53690a.d();
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public void e(long j10) {
        this.f53690a.e(j10);
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public boolean f(w3 w3Var) {
        return this.f53690a.f(w3Var);
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public long g() {
        return this.f53690a.g();
    }

    @Override // androidx.media3.exoplayer.source.r0
    public List<StreamKey> i(List<androidx.media3.exoplayer.trackselection.v> list) {
        return this.f53690a.i(list);
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long j(long j10) {
        return this.f53690a.j(j10);
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long k() {
        return this.f53690a.k();
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long l(long j10) {
        return this.f53690a.l(j10);
    }

    public void m() throws IOException {
        com.google.common.base.j0.g0(this.f53691b);
        b bVar = this.f53694e;
        if (bVar != null) {
            for (q1 q1Var : bVar.f53698c) {
                if (q1Var != null) {
                    q1Var.b();
                }
            }
        }
    }

    public void o(r0.a aVar, long j10) {
        this.f53693d = aVar;
        if (this.f53691b) {
            aVar.h(this);
        }
        if (this.f53692c) {
            return;
        }
        q(j10);
    }

    @Override // androidx.media3.exoplayer.source.r0
    public f2 p() {
        return this.f53690a.p();
    }

    public long r(androidx.media3.exoplayer.trackselection.v[] vVarArr, long j10) {
        q1[] q1VarArr = new q1[vVarArr.length];
        boolean[] zArr = new boolean[vVarArr.length];
        boolean[] zArr2 = new boolean[vVarArr.length];
        long jT = t(vVarArr, zArr2, q1VarArr, zArr, j10);
        this.f53694e = new b(vVarArr, zArr2, q1VarArr, zArr, jT);
        return jT;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long s(androidx.media3.exoplayer.trackselection.v[] vVarArr, boolean[] zArr, q1[] q1VarArr, boolean[] zArr2, long j10) {
        return t(vVarArr, zArr, q1VarArr, zArr2, j10);
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void u() throws IOException {
        this.f53690a.u();
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void v(r0.a aVar, long j10) {
        this.f53693d = aVar;
        if (this.f53691b) {
            aVar.h(this);
        } else {
            if (this.f53692c) {
                return;
            }
            q(j10);
        }
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void x(long j10, boolean z10) {
        this.f53690a.x(j10, z10);
    }
}