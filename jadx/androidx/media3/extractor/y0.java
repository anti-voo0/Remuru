package androidx.media3.extractor;

import androidx.annotation.c1;
import androidx.media3.extractor.s0;

/* JADX INFO: compiled from: StartOffsetExtractorOutput.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class y0 implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f57822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u f57823b;

    /* JADX INFO: compiled from: StartOffsetExtractorOutput.java */
    class a extends g0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s0 f57824b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(s0 s0Var, s0 s0Var2) {
            super(s0Var);
            this.f57824b = s0Var2;
        }

        @Override // androidx.media3.extractor.g0, androidx.media3.extractor.s0
        public s0.a b(long j10) {
            s0.a aVarB = this.f57824b.b(j10);
            t0 t0Var = aVarB.f56486a;
            t0 t0Var2 = new t0(t0Var.f56491a, t0Var.f56492b + y0.this.f57822a);
            t0 t0Var3 = aVarB.f56487b;
            return new s0.a(t0Var2, new t0(t0Var3.f56491a, t0Var3.f56492b + y0.this.f57822a));
        }
    }

    public y0(long j10, u uVar) {
        this.f57822a = j10;
        this.f57823b = uVar;
    }

    @Override // androidx.media3.extractor.u
    public a1 b(int i10, int i11) {
        return this.f57823b.b(i10, i11);
    }

    @Override // androidx.media3.extractor.u
    public void o() {
        this.f57823b.o();
    }

    @Override // androidx.media3.extractor.u
    public void t(s0 s0Var) {
        this.f57823b.t(new a(s0Var, s0Var));
    }
}