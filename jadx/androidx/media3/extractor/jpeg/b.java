package androidx.media3.extractor.jpeg;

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
import java.util.Objects;

/* JADX INFO: compiled from: JpegMotionPhotoExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
final class b implements s {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f55508n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f55509o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f55510p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f55511q = 4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f55512r = 5;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f55513s = 6;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f55514t = 65496;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f55515u = 65498;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f55516v = 65505;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f55517w = "http://ns.adobe.com/xap/1.0/";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f55518x = 2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f55519y = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private u f55521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f55522f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f55523g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f55524h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    private androidx.media3.extractor.metadata.c f55526j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private t f55527k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private x0 f55528l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    private androidx.media3.extractor.mp4.s f55529m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s0 f55520d = new s0(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f55525i = -1;

    private void g() {
        u uVar = this.f55521e;
        uVar.getClass();
        uVar.o();
        this.f55521e.t(new s0.b(-9223372036854775807L));
        this.f55522f = 6;
    }

    @q0
    private static androidx.media3.extractor.metadata.c h(String str, long j10) throws IOException {
        c cVarB;
        if (j10 == -1 || (cVarB = d.b(str)) == null) {
            return null;
        }
        return cVarB.a(j10);
    }

    private boolean i(androidx.media3.common.util.s0 s0Var) {
        if (Objects.equals(s0Var.y((char) 0), "http://ns.adobe.com/xap/1.0/")) {
            return d.a(s0Var.y((char) 0));
        }
        return false;
    }

    private void j(androidx.media3.extractor.metadata.c cVar) {
        u uVar = this.f55521e;
        uVar.getClass();
        a1 a1VarB = uVar.b(1024, 4);
        m0.b bVar = new m0.b();
        bVar.X("image/jpeg");
        bVar.s0(new g1(cVar));
        a1VarB.e(bVar.Q());
    }

    private int k(t tVar) throws IOException {
        this.f55520d.f0(2);
        tVar.j(this.f55520d.f(), 0, 2);
        return this.f55520d.c0();
    }

    private int l(t tVar) throws IOException {
        this.f55520d.f0(2);
        tVar.j(this.f55520d.f(), 0, 2);
        return this.f55520d.c0() - 2;
    }

    private void m(t tVar) throws IOException {
        this.f55520d.f0(2);
        tVar.readFully(this.f55520d.f(), 0, 2);
        int iC0 = this.f55520d.c0();
        this.f55523g = iC0;
        if (iC0 == f55515u) {
            if (this.f55525i != -1) {
                this.f55522f = 4;
                return;
            } else {
                g();
                return;
            }
        }
        if ((iC0 < 65488 || iC0 > 65497) && iC0 != 65281) {
            this.f55522f = 1;
        }
    }

    private void n(t tVar) throws IOException {
        String strY;
        if (this.f55523g == f55516v) {
            androidx.media3.common.util.s0 s0Var = new androidx.media3.common.util.s0(this.f55524h);
            tVar.readFully(s0Var.f(), 0, this.f55524h);
            if (this.f55526j == null && "http://ns.adobe.com/xap/1.0/".equals(s0Var.y((char) 0)) && (strY = s0Var.y((char) 0)) != null) {
                androidx.media3.extractor.metadata.c cVarH = h(strY, tVar.getLength());
                this.f55526j = cVarH;
                if (cVarH != null) {
                    this.f55525i = cVarH.f55698d;
                }
            }
        } else {
            tVar.r(this.f55524h);
        }
        this.f55522f = 0;
    }

    private void o(t tVar) throws IOException {
        this.f55524h = l(tVar);
        tVar.r(2);
        this.f55522f = 2;
    }

    private void p(t tVar) throws IOException {
        if (!tVar.n(this.f55520d.f(), 0, 1, true)) {
            g();
            return;
        }
        tVar.o();
        if (this.f55529m == null) {
            this.f55529m = new androidx.media3.extractor.mp4.s(q.a.f56755a, 8);
        }
        x0 x0Var = new x0(tVar, this.f55525i);
        this.f55528l = x0Var;
        if (!this.f55529m.e(x0Var)) {
            g();
            return;
        }
        androidx.media3.extractor.mp4.s sVar = this.f55529m;
        long j10 = this.f55525i;
        u uVar = this.f55521e;
        uVar.getClass();
        sVar.f(new y0(j10, uVar));
        q();
    }

    private void q() {
        androidx.media3.extractor.metadata.c cVar = this.f55526j;
        cVar.getClass();
        j(cVar);
        this.f55522f = 5;
    }

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        if (j10 == 0) {
            this.f55522f = 0;
            this.f55529m = null;
        } else if (this.f55522f == 5) {
            androidx.media3.extractor.mp4.s sVar = this.f55529m;
            sVar.getClass();
            sVar.a(j10, j11);
        }
    }

    @Override // androidx.media3.extractor.s
    public int d(t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
        int i10 = this.f55522f;
        if (i10 == 0) {
            m(tVar);
            return 0;
        }
        if (i10 == 1) {
            o(tVar);
            return 0;
        }
        if (i10 == 2) {
            n(tVar);
            return 0;
        }
        if (i10 == 4) {
            long position = tVar.getPosition();
            long j10 = this.f55525i;
            if (position != j10) {
                q0Var.f56481a = j10;
                return 1;
            }
            p(tVar);
            return 0;
        }
        if (i10 != 5) {
            if (i10 == 6) {
                return -1;
            }
            throw new IllegalStateException();
        }
        if (this.f55528l == null || tVar != this.f55527k) {
            this.f55527k = tVar;
            this.f55528l = new x0(tVar, this.f55525i);
        }
        androidx.media3.extractor.mp4.s sVar = this.f55529m;
        sVar.getClass();
        int iD = sVar.d(this.f55528l, q0Var);
        if (iD == 1) {
            q0Var.f56481a += this.f55525i;
        }
        return iD;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        return false;
     */
    @Override // androidx.media3.extractor.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean e(t tVar) throws IOException {
        int iL;
        if (k(tVar) == f55514t) {
            while (true) {
                int iK = k(tVar);
                this.f55523g = iK;
                if (iK == f55515u || (iL = l(tVar)) < 0) {
                    break;
                }
                if (this.f55523g != f55516v) {
                    tVar.q(iL);
                } else {
                    this.f55520d.f0(iL);
                    tVar.j(this.f55520d.f(), 0, iL);
                    if (i(this.f55520d)) {
                        return true;
                    }
                }
            }
        } else {
            return false;
        }
    }

    @Override // androidx.media3.extractor.s
    public void f(u uVar) {
        this.f55521e = uVar;
    }

    @Override // androidx.media3.extractor.s
    public void release() {
        androidx.media3.extractor.mp4.s sVar = this.f55529m;
        if (sVar != null) {
            sVar.getClass();
        }
    }
}