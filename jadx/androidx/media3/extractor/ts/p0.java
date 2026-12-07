package androidx.media3.extractor.ts;

import androidx.media3.common.m0;
import androidx.media3.common.util.s0;
import androidx.media3.container.m;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.ts.m0;
import java.util.List;

/* JADX INFO: compiled from: UserDataReader.java */
/* JADX INFO: loaded from: classes3.dex */
final class p0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f57570e = 434;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<androidx.media3.common.m0> f57571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f57572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a1[] f57573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.container.m f57574d;

    public p0(List<androidx.media3.common.m0> list, String str) {
        this.f57571a = list;
        this.f57572b = str;
        this.f57573c = new a1[list.size()];
        androidx.media3.container.m mVar = new androidx.media3.container.m(new m.b() { // from class: androidx.media3.extractor.ts.o0
            @Override // androidx.media3.container.m.b
            public final void a(long j10, s0 s0Var) {
                androidx.media3.extractor.f.b(j10, s0Var, this.f57515a.f57573c);
            }
        });
        this.f57574d = mVar;
        mVar.g(3);
    }

    public void b(long j10, s0 s0Var) {
        if (s0Var.a() < 9) {
            return;
        }
        int iB = s0Var.B();
        int iB2 = s0Var.B();
        int iU = s0Var.U();
        if (iB == f57570e && iB2 == 1195456820 && iU == 3) {
            this.f57574d.a(j10, s0Var);
        }
    }

    public void c(androidx.media3.extractor.u uVar, m0.e eVar) {
        for (int i10 = 0; i10 < this.f57573c.length; i10++) {
            eVar.a();
            a1 a1VarB = uVar.b(eVar.c(), 3);
            androidx.media3.common.m0 m0Var = this.f57571a.get(i10);
            String str = m0Var.f48328p;
            com.google.common.base.j0.u("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: %s", str);
            m0.b bVar = new m0.b();
            bVar.k0(eVar.b());
            bVar.X(this.f57572b);
            bVar.A0(str);
            bVar.C0(m0Var.f48317e);
            bVar.o0(m0Var.f48316d);
            bVar.R(m0Var.M);
            bVar.l0(m0Var.f48331s);
            a1VarB.e(bVar.Q());
            this.f57573c[i10] = a1VarB;
        }
    }
}