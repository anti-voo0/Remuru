package androidx.media3.extractor.ts;

import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.ts.m0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: DvbSubtitleReader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class l implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<m0.a> f57366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f57367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a1[] f57368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f57369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f57370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f57371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f57372g = -9223372036854775807L;

    public l(List<m0.a> list, String str) {
        this.f57366a = list;
        this.f57367b = str;
        this.f57368c = new a1[list.size()];
    }

    private boolean f(s0 s0Var, int i10) {
        if (s0Var.a() == 0) {
            return false;
        }
        if (s0Var.U() != i10) {
            this.f57369d = false;
        }
        this.f57370e--;
        return this.f57369d;
    }

    @Override // androidx.media3.extractor.ts.m
    public void a(s0 s0Var) {
        if (this.f57369d) {
            if (this.f57370e != 2 || f(s0Var, 32)) {
                if (this.f57370e != 1 || f(s0Var, 0)) {
                    int iG = s0Var.g();
                    int iA = s0Var.a();
                    for (a1 a1Var : this.f57368c) {
                        s0Var.j0(iG);
                        a1Var.b(s0Var, iA);
                    }
                    this.f57371f += iA;
                }
            }
        }
    }

    @Override // androidx.media3.extractor.ts.m
    public void b() {
        this.f57369d = false;
        this.f57372g = -9223372036854775807L;
    }

    @Override // androidx.media3.extractor.ts.m
    public void c(androidx.media3.extractor.u uVar, m0.e eVar) {
        for (int i10 = 0; i10 < this.f57368c.length; i10++) {
            m0.a aVar = this.f57366a.get(i10);
            eVar.a();
            a1 a1VarB = uVar.b(eVar.c(), 3);
            m0.b bVar = new m0.b();
            bVar.k0(eVar.b());
            bVar.X(this.f57367b);
            bVar.A0("application/dvbsubs");
            bVar.l0(Collections.singletonList(aVar.f57428c));
            bVar.o0(aVar.f57426a);
            a1VarB.e(bVar.Q());
            this.f57368c[i10] = a1VarB;
        }
    }

    @Override // androidx.media3.extractor.ts.m
    public void d(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f57369d = true;
        this.f57372g = j10;
        this.f57371f = 0;
        this.f57370e = 2;
    }

    @Override // androidx.media3.extractor.ts.m
    public void e(boolean z10) {
        if (this.f57369d) {
            com.google.common.base.j0.g0(this.f57372g != -9223372036854775807L);
            for (a1 a1Var : this.f57368c) {
                a1Var.g(this.f57372g, 1, this.f57371f, 0, null);
            }
            this.f57369d = false;
        }
    }
}