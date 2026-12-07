package androidx.media3.extractor.text;

import androidx.annotation.q0;
import androidx.media3.common.ParserException;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.n0;
import androidx.media3.extractor.text.q;
import com.google.common.base.j0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: SubtitleExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class m implements androidx.media3.extractor.s {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f56712o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f56713p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f56714q = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f56715r = 2;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f56716s = 3;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f56717t = 4;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f56718u = 5;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f56719v = 1024;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f56720d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private final m0 f56722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<b> f56723g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a1 f56726j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f56727k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f56728l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long[] f56729m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f56730n;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f56721e = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f56725i = r1.f48988f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final s0 f56724h = new s0();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SubtitleExtractor.java */
    static class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f56731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f56732b;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            return Long.compare(this.f56731a, bVar.f56731a);
        }

        private b(long j10, byte[] bArr) {
            this.f56731a = j10;
            this.f56732b = bArr;
        }
    }

    public m(q qVar, @q0 m0 m0Var) {
        m0 m0VarQ;
        this.f56720d = qVar;
        if (m0Var != null) {
            m0.b bVarB = m0Var.b();
            bVarB.A0("application/x-media3-cues");
            bVarB.V(m0Var.f48328p);
            bVarB.Z(qVar.b());
            m0VarQ = bVarB.Q();
        } else {
            m0VarQ = null;
        }
        this.f56722f = m0VarQ;
        this.f56723g = new ArrayList();
        this.f56728l = 0;
        this.f56729m = r1.f48989g;
        this.f56730n = -9223372036854775807L;
    }

    public static /* synthetic */ void g(m mVar, d dVar) {
        mVar.getClass();
        b bVar = new b(dVar.f56630b, mVar.f56721e.a(dVar.f56629a, dVar.f56631c));
        mVar.f56723g.add(bVar);
        long j10 = mVar.f56730n;
        if (j10 == -9223372036854775807L || dVar.f56632d >= j10) {
            mVar.l(bVar);
        }
    }

    private void h() throws IOException {
        try {
            long j10 = this.f56730n;
            this.f56720d.a(this.f56725i, 0, this.f56727k, j10 != -9223372036854775807L ? q.b.c(j10) : q.b.b(), new androidx.media3.common.util.r() { // from class: androidx.media3.extractor.text.l
                @Override // androidx.media3.common.util.r
                public final void accept(Object obj) {
                    m.g(this.f56711a, (d) obj);
                }
            });
            Collections.sort(this.f56723g);
            this.f56729m = new long[this.f56723g.size()];
            for (int i10 = 0; i10 < this.f56723g.size(); i10++) {
                this.f56729m[i10] = this.f56723g.get(i10).f56731a;
            }
            this.f56725i = r1.f48988f;
        } catch (RuntimeException e10) {
            throw ParserException.a("SubtitleParser failed.", e10);
        }
    }

    private boolean i(androidx.media3.extractor.t tVar) throws IOException {
        byte[] bArr = this.f56725i;
        if (bArr.length == this.f56727k) {
            this.f56725i = Arrays.copyOf(bArr, bArr.length + 1024);
        }
        byte[] bArr2 = this.f56725i;
        int i10 = this.f56727k;
        int i11 = tVar.read(bArr2, i10, bArr2.length - i10);
        if (i11 != -1) {
            this.f56727k += i11;
        }
        long length = tVar.getLength();
        return (length != -1 && ((long) this.f56727k) == length) || i11 == -1;
    }

    private boolean j(androidx.media3.extractor.t tVar) throws IOException {
        return tVar.c((tVar.getLength() > (-1L) ? 1 : (tVar.getLength() == (-1L) ? 0 : -1)) != 0 ? com.google.common.primitives.l.e(tVar.getLength()) : 1024) == -1;
    }

    private void k() {
        long j10 = this.f56730n;
        for (int iN = j10 == -9223372036854775807L ? 0 : r1.n(this.f56729m, j10, true, true); iN < this.f56723g.size(); iN++) {
            l(this.f56723g.get(iN));
        }
    }

    private void l(b bVar) {
        this.f56726j.getClass();
        int length = bVar.f56732b.length;
        s0 s0Var = this.f56724h;
        byte[] bArr = bVar.f56732b;
        s0Var.getClass();
        s0Var.h0(bArr, bArr.length);
        this.f56726j.b(this.f56724h, length);
        this.f56726j.g(bVar.f56731a, 1, length, 0, null);
    }

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        int i10 = this.f56728l;
        j0.g0((i10 == 0 || i10 == 5) ? false : true);
        this.f56730n = j11;
        if (this.f56728l == 2) {
            this.f56728l = 1;
        }
        if (this.f56728l == 4) {
            this.f56728l = 3;
        }
    }

    @Override // androidx.media3.extractor.s
    public int d(androidx.media3.extractor.t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
        int i10 = this.f56728l;
        j0.g0((i10 == 0 || i10 == 5) ? false : true);
        if (this.f56728l == 1) {
            int iE = tVar.getLength() != -1 ? com.google.common.primitives.l.e(tVar.getLength()) : 1024;
            if (iE > this.f56725i.length) {
                this.f56725i = new byte[iE];
            }
            this.f56727k = 0;
            this.f56728l = 2;
        }
        if (this.f56728l == 2 && i(tVar)) {
            h();
            this.f56728l = 4;
        }
        if (this.f56728l == 3 && j(tVar)) {
            k();
            this.f56728l = 4;
        }
        return this.f56728l == 4 ? -1 : 0;
    }

    @Override // androidx.media3.extractor.s
    public boolean e(androidx.media3.extractor.t tVar) throws IOException {
        return true;
    }

    @Override // androidx.media3.extractor.s
    public void f(androidx.media3.extractor.u uVar) {
        j0.g0(this.f56728l == 0);
        a1 a1VarB = uVar.b(0, 3);
        this.f56726j = a1VarB;
        m0 m0Var = this.f56722f;
        if (m0Var != null) {
            a1VarB.e(m0Var);
            uVar.o();
            uVar.t(new n0(new long[]{0}, new long[]{0}, -9223372036854775807L));
        }
        this.f56728l = 1;
    }

    @Override // androidx.media3.extractor.s
    public void release() {
        if (this.f56728l == 5) {
            return;
        }
        this.f56720d.reset();
        this.f56728l = 5;
    }
}