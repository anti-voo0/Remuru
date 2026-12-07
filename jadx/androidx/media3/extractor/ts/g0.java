package androidx.media3.extractor.ts;

import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;
import androidx.media3.container.m;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.ts.m0;
import java.util.List;

/* JADX INFO: compiled from: SeiReader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<androidx.media3.common.m0> f57265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f57266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a1[] f57267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.container.m f57268d = new androidx.media3.container.m(new m.b() { // from class: androidx.media3.extractor.ts.f0
        @Override // androidx.media3.container.m.b
        public final void a(long j10, s0 s0Var) {
            androidx.media3.extractor.f.a(j10, s0Var, this.f57264a.f57267c);
        }
    });

    public g0(List<androidx.media3.common.m0> list, String str) {
        this.f57265a = list;
        this.f57266b = str;
        this.f57267c = new a1[list.size()];
    }

    public void b() {
        this.f57268d.d();
    }

    public void c(long j10, s0 s0Var) {
        this.f57268d.a(j10, s0Var);
    }

    public void d(androidx.media3.extractor.u uVar, m0.e eVar) {
        for (int i10 = 0; i10 < this.f57267c.length; i10++) {
            eVar.a();
            a1 a1VarB = uVar.b(eVar.c(), 3);
            androidx.media3.common.m0 m0Var = this.f57265a.get(i10);
            String str = m0Var.f48328p;
            com.google.common.base.j0.u("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: %s", str);
            String strB = m0Var.f48313a;
            if (strB == null) {
                strB = eVar.b();
            }
            m0.b bVar = new m0.b();
            bVar.k0(strB);
            bVar.X(this.f57266b);
            bVar.A0(str);
            bVar.C0(m0Var.f48317e);
            bVar.o0(m0Var.f48316d);
            bVar.R(m0Var.M);
            bVar.l0(m0Var.f48331s);
            a1VarB.e(bVar.Q());
            this.f57267c[i10] = a1VarB;
        }
    }

    public void e() {
        this.f57268d.d();
    }

    public void f(int i10) {
        this.f57268d.g(i10);
    }
}