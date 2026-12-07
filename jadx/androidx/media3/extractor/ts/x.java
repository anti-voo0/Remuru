package androidx.media3.extractor.ts;

import androidx.media3.common.m0;
import androidx.media3.common.util.c1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.ts.m0;

/* JADX INFO: compiled from: PassthroughSectionPayloadReader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class x implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private androidx.media3.common.m0 f57716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c1 f57717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a1 f57718c;

    public x(String str, String str2) {
        m0.b bVar = new m0.b();
        bVar.X(str2);
        bVar.A0(str);
        this.f57716a = bVar.Q();
    }

    @xc.d({"timestampAdjuster", "output"})
    private void b() {
        this.f57717b.getClass();
        r1.o(this.f57718c);
    }

    @Override // androidx.media3.extractor.ts.d0
    public void a(s0 s0Var) {
        b();
        long jE = this.f57717b.e();
        long jF = this.f57717b.f();
        if (jE == -9223372036854775807L || jF == -9223372036854775807L) {
            return;
        }
        androidx.media3.common.m0 m0Var = this.f57716a;
        if (jF != m0Var.f48333u) {
            m0.b bVarB = m0Var.b();
            bVarB.E0(jF);
            androidx.media3.common.m0 m0VarQ = bVarB.Q();
            this.f57716a = m0VarQ;
            this.f57718c.e(m0VarQ);
        }
        int iA = s0Var.a();
        this.f57718c.b(s0Var, iA);
        this.f57718c.g(jE, 1, iA, 0, null);
    }

    @Override // androidx.media3.extractor.ts.d0
    public void c(c1 c1Var, androidx.media3.extractor.u uVar, m0.e eVar) {
        this.f57717b = c1Var;
        eVar.a();
        a1 a1VarB = uVar.b(eVar.c(), 5);
        this.f57718c = a1VarB;
        a1VarB.e(this.f57716a);
    }
}