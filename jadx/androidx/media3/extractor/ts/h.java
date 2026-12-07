package androidx.media3.extractor.ts;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r0;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.ts.m0;
import java.io.EOFException;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: AdtsExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class h implements androidx.media3.extractor.s {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final androidx.media3.extractor.x f57269p = new g();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f57270q = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f57271r = 2;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f57272s = 2048;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f57273t = 8192;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f57274u = 1000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f57275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f57276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final s0 f57277f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final s0 f57278g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final r0 f57279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private androidx.media3.extractor.u f57280i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f57281j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f57282k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f57283l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f57284m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f57285n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f57286o;

    /* JADX INFO: compiled from: AdtsExtractor.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public h() {
        this(0);
    }

    public static androidx.media3.extractor.s[] g() {
        return new androidx.media3.extractor.s[]{new h(0)};
    }

    private void h(androidx.media3.extractor.t tVar) throws IOException {
        int iH;
        if (this.f57284m) {
            return;
        }
        this.f57283l = -1;
        tVar.o();
        long j10 = 0;
        if (tVar.getPosition() == 0) {
            l(tVar);
        }
        int i10 = 0;
        int i11 = 0;
        do {
            try {
                if (!tVar.n(this.f57278g.f(), 0, 2, true)) {
                    break;
                }
                this.f57278g.j0(0);
                if (!i.m(this.f57278g.c0())) {
                    break;
                }
                if (!tVar.n(this.f57278g.f(), 0, 4, true)) {
                    break;
                }
                this.f57279h.q(14);
                iH = this.f57279h.h(13);
                if (iH <= 6) {
                    this.f57284m = true;
                    throw ParserException.a("Malformed ADTS stream", null);
                }
                j10 += (long) iH;
                i11++;
                if (i11 == 1000) {
                    break;
                }
            } catch (EOFException unused) {
            }
        } while (tVar.s(iH - 6, true));
        i10 = i11;
        tVar.o();
        if (i10 > 0) {
            this.f57283l = (int) (j10 / ((long) i10));
        } else {
            this.f57283l = -1;
        }
        this.f57284m = true;
    }

    private static int i(int i10, long j10) {
        return (int) ((((long) i10) * 8000000) / j10);
    }

    private androidx.media3.extractor.s0 j(long j10, boolean z10) {
        return new androidx.media3.extractor.j(j10, this.f57282k, i(this.f57283l, this.f57276e.k()), this.f57283l, z10);
    }

    @xc.m({"extractorOutput"})
    private void k(long j10, boolean z10) {
        if (this.f57286o) {
            return;
        }
        boolean z11 = (this.f57275d & 1) != 0 && this.f57283l > 0;
        if (z11 && this.f57276e.k() == -9223372036854775807L && !z10) {
            return;
        }
        if (!z11 || this.f57276e.k() == -9223372036854775807L) {
            this.f57280i.t(new s0.b(-9223372036854775807L));
        } else {
            this.f57280i.t(j(j10, (this.f57275d & 2) != 0));
        }
        this.f57286o = true;
    }

    private int l(androidx.media3.extractor.t tVar) throws IOException {
        int i10 = 0;
        while (true) {
            tVar.j(this.f57278g.f(), 0, 10);
            this.f57278g.j0(0);
            if (this.f57278g.X() != 4801587) {
                break;
            }
            this.f57278g.l0(3);
            int iT = this.f57278g.T();
            i10 += iT + 10;
            tVar.q(iT);
        }
        tVar.o();
        tVar.q(i10);
        if (this.f57282k == -1) {
            this.f57282k = i10;
        }
        return i10;
    }

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        this.f57285n = false;
        this.f57276e.b();
        this.f57281j = j11;
    }

    @Override // androidx.media3.extractor.s
    public int d(androidx.media3.extractor.t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
        this.f57280i.getClass();
        long length = tVar.getLength();
        int i10 = this.f57275d;
        if ((i10 & 2) != 0 || ((i10 & 1) != 0 && length != -1)) {
            h(tVar);
        }
        int i11 = tVar.read(this.f57277f.f(), 0, 2048);
        boolean z10 = i11 == -1;
        k(length, z10);
        if (z10) {
            return -1;
        }
        this.f57277f.j0(0);
        this.f57277f.i0(i11);
        if (!this.f57285n) {
            this.f57276e.d(this.f57281j, 4);
            this.f57285n = true;
        }
        this.f57276e.a(this.f57277f);
        return 0;
    }

    @Override // androidx.media3.extractor.s
    public boolean e(androidx.media3.extractor.t tVar) throws IOException {
        int iL = l(tVar);
        int i10 = iL;
        int i11 = 0;
        int i12 = 0;
        do {
            tVar.j(this.f57278g.f(), 0, 2);
            this.f57278g.j0(0);
            if (i.m(this.f57278g.c0())) {
                i11++;
                if (i11 >= 4 && i12 > 188) {
                    return true;
                }
                tVar.j(this.f57278g.f(), 0, 4);
                this.f57279h.q(14);
                int iH = this.f57279h.h(13);
                if (iH <= 6) {
                    i10++;
                    tVar.o();
                    tVar.q(i10);
                } else {
                    tVar.q(iH - 6);
                    i12 += iH;
                }
            } else {
                i10++;
                tVar.o();
                tVar.q(i10);
            }
            i11 = 0;
            i12 = 0;
        } while (i10 - iL < 8192);
        return false;
    }

    @Override // androidx.media3.extractor.s
    public void f(androidx.media3.extractor.u uVar) {
        this.f57280i = uVar;
        this.f57276e.c(uVar, new m0.e(0, 1));
        uVar.o();
    }

    @Override // androidx.media3.extractor.s
    public void release() {
    }

    public h(int i10) {
        this.f57275d = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f57276e = new i(true, "audio/mp4a-latm");
        this.f57277f = new androidx.media3.common.util.s0(2048);
        this.f57283l = -1;
        this.f57282k = -1L;
        androidx.media3.common.util.s0 s0Var = new androidx.media3.common.util.s0(10);
        this.f57278g = s0Var;
        byte[] bArrF = s0Var.f();
        this.f57279h = new r0(bArrF, bArrF.length);
    }
}