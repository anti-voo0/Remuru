package androidx.media3.extractor.heif;

import androidx.annotation.q0;
import androidx.media3.common.g1;
import androidx.media3.common.m0;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.s;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.t;
import androidx.media3.extractor.text.q;
import androidx.media3.extractor.u;
import androidx.media3.extractor.x0;
import androidx.media3.extractor.y0;
import java.io.IOException;

/* JADX INFO: compiled from: HeicMotionPhotoExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
final class a implements s {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f55477o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f55478p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f55479q = 2;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f55480r = 3;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f55481s = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private u f55483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private androidx.media3.extractor.metadata.c f55484f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private t f55485g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private x0 f55486h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private androidx.media3.extractor.mp4.s f55487i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f55489k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f55490l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f55491m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s0 f55482d = new s0(16);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f55492n = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f55488j = 0;

    private void g() {
        u uVar = this.f55483e;
        uVar.getClass();
        uVar.o();
        this.f55483e.t(new s0.b(-9223372036854775807L));
        this.f55488j = 4;
    }

    private void h(androidx.media3.extractor.metadata.c cVar) {
        u uVar = this.f55483e;
        uVar.getClass();
        a1 a1VarB = uVar.b(1024, 4);
        m0.b bVar = new m0.b();
        bVar.X("image/heic");
        bVar.s0(new g1(cVar));
        a1VarB.e(bVar.Q());
    }

    private boolean i(t tVar) throws IOException {
        if (this.f55491m == 0) {
            if (!tVar.e(this.f55482d.f(), 0, 8, true)) {
                return false;
            }
            this.f55491m = 8;
            this.f55482d.j0(0);
            this.f55490l = this.f55482d.W();
            this.f55489k = this.f55482d.B();
        }
        if (this.f55490l == 1) {
            tVar.readFully(this.f55482d.f(), 8, 8);
            this.f55491m += 8;
            this.f55490l = this.f55482d.b0();
        }
        if (this.f55489k == 1836086884) {
            long position = tVar.getPosition();
            this.f55492n = position;
            int i10 = this.f55491m;
            androidx.media3.extractor.metadata.c cVar = new androidx.media3.extractor.metadata.c(0L, position - ((long) i10), -9223372036854775807L, position, this.f55490l - ((long) i10));
            this.f55484f = cVar;
            h(cVar);
            this.f55488j = 2;
        } else {
            this.f55488j = 1;
        }
        return true;
    }

    private void j(t tVar) throws IOException {
        tVar.r((int) (this.f55490l - ((long) this.f55491m)));
        this.f55491m = 0;
        this.f55488j = 0;
    }

    private int k(t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
        if (this.f55486h == null || tVar != this.f55485g) {
            this.f55485g = tVar;
            this.f55486h = new x0(tVar, this.f55492n);
        }
        androidx.media3.extractor.mp4.s sVar = this.f55487i;
        sVar.getClass();
        int iD = sVar.d(this.f55486h, q0Var);
        if (iD == 1) {
            q0Var.f56481a += this.f55492n;
        }
        return iD;
    }

    private void l(t tVar) throws IOException {
        if (this.f55487i == null) {
            this.f55487i = new androidx.media3.extractor.mp4.s(q.a.f56755a, 8);
        }
        x0 x0Var = new x0(tVar, this.f55492n);
        this.f55486h = x0Var;
        if (!this.f55487i.e(x0Var)) {
            g();
            return;
        }
        androidx.media3.extractor.mp4.s sVar = this.f55487i;
        long j10 = this.f55492n;
        u uVar = this.f55483e;
        uVar.getClass();
        sVar.f(new y0(j10, uVar));
        this.f55488j = 3;
    }

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        if (j10 != 0) {
            if (this.f55488j == 3) {
                androidx.media3.extractor.mp4.s sVar = this.f55487i;
                sVar.getClass();
                sVar.a(j10, j11);
                return;
            }
            return;
        }
        this.f55488j = 0;
        this.f55491m = 0;
        this.f55492n = -1L;
        androidx.media3.extractor.mp4.s sVar2 = this.f55487i;
        if (sVar2 != null) {
            sVar2.getClass();
            this.f55487i = null;
        }
    }

    @Override // androidx.media3.extractor.s
    public int d(t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
        while (true) {
            int i10 = this.f55488j;
            if (i10 != 0) {
                if (i10 == 1) {
                    j(tVar);
                } else {
                    if (i10 != 2) {
                        if (i10 == 3) {
                            return k(tVar, q0Var);
                        }
                        if (i10 == 4) {
                            return -1;
                        }
                        throw new IllegalStateException();
                    }
                    l(tVar);
                }
            } else if (!i(tVar)) {
                g();
                return -1;
            }
        }
    }

    @Override // androidx.media3.extractor.s
    public boolean e(t tVar) throws IOException {
        return c.a(tVar, true);
    }

    @Override // androidx.media3.extractor.s
    public void f(u uVar) {
        this.f55483e = uVar;
    }

    @Override // androidx.media3.extractor.s
    public void release() {
        androidx.media3.extractor.mp4.s sVar = this.f55487i;
        if (sVar != null) {
            sVar.getClass();
            this.f55487i = null;
        }
    }
}