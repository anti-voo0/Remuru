package androidx.media3.extractor.avi;

import androidx.annotation.q0;
import androidx.media3.common.util.s0;
import com.google.common.collect.k6;
import com.google.common.collect.mb;

/* JADX INFO: compiled from: ListChunk.java */
/* JADX INFO: loaded from: classes3.dex */
final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k6<a> f55185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f55186b;

    private f(int i10, k6<a> k6Var) {
        this.f55186b = i10;
        this.f55185a = k6Var;
    }

    @q0
    private static a a(int i10, int i11, s0 s0Var) {
        switch (i10) {
            case b.D /* 1718776947 */:
                return g.d(i11, s0Var);
            case b.f55130x /* 1751742049 */:
                return c.b(s0Var);
            case b.F /* 1752331379 */:
                return d.d(s0Var);
            case b.E /* 1852994675 */:
                return h.a(s0Var);
            default:
                return null;
        }
    }

    public static f c(int i10, s0 s0Var) {
        k6.a aVar = new k6.a();
        int iJ = s0Var.j();
        int iC = -2;
        while (s0Var.a() > 8) {
            int iF = s0Var.F();
            int iG = s0Var.g() + s0Var.F();
            s0Var.i0(iG);
            a aVarC = iF == 1414744396 ? c(s0Var.F(), s0Var) : a(iF, iC, s0Var);
            if (aVarC != null) {
                if (aVarC.getType() == 1752331379) {
                    iC = ((d) aVarC).c();
                }
                aVar.j(aVarC);
            }
            s0Var.j0(iG);
            s0Var.i0(iJ);
        }
        return new f(i10, aVar.e());
    }

    @q0
    public <T extends a> T b(Class<T> cls) {
        mb<a> it = this.f55185a.iterator();
        while (it.hasNext()) {
            T t10 = (T) it.next();
            if (t10.getClass() == cls) {
                return t10;
            }
        }
        return null;
    }

    @Override // androidx.media3.extractor.avi.a
    public int getType() {
        return this.f55186b;
    }
}