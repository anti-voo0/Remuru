package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.common.o4;

/* JADX INFO: compiled from: AbstractConcatenatedTimeline.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public abstract class a extends androidx.media3.common.o4 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f50308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final androidx.media3.exoplayer.source.s1 f50309f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f50310g;

    public a(boolean z10, androidx.media3.exoplayer.source.s1 s1Var) {
        this.f50310g = z10;
        this.f50309f = s1Var;
        this.f50308e = s1Var.getLength();
    }

    public static Object G(Object obj) {
        return ((Pair) obj).second;
    }

    public static Object H(Object obj) {
        return ((Pair) obj).first;
    }

    public static Object J(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    private int M(int i10, boolean z10) {
        if (z10) {
            return this.f50309f.b(i10);
        }
        if (i10 < this.f50308e - 1) {
            return i10 + 1;
        }
        return -1;
    }

    private int N(int i10, boolean z10) {
        if (z10) {
            return this.f50309f.a(i10);
        }
        if (i10 > 0) {
            return i10 - 1;
        }
        return -1;
    }

    protected abstract int D(Object obj);

    protected abstract int E(int i10);

    protected abstract int F(int i10);

    protected abstract Object I(int i10);

    protected abstract int K(int i10);

    protected abstract int L(int i10);

    protected abstract androidx.media3.common.o4 O(int i10);

    @Override // androidx.media3.common.o4
    public int h(boolean z10) {
        if (this.f50308e == 0) {
            return -1;
        }
        if (this.f50310g) {
            z10 = false;
        }
        int iE = z10 ? this.f50309f.e() : 0;
        while (O(iE).z()) {
            iE = M(iE, z10);
            if (iE == -1) {
                return -1;
            }
        }
        return O(iE).h(z10) + L(iE);
    }

    @Override // androidx.media3.common.o4
    public final int i(Object obj) {
        int i10;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int iD = D(obj2);
        if (iD == -1 || (i10 = O(iD).i(obj3)) == -1) {
            return -1;
        }
        return K(iD) + i10;
    }

    @Override // androidx.media3.common.o4
    public int j(boolean z10) {
        int i10 = this.f50308e;
        if (i10 == 0) {
            return -1;
        }
        if (this.f50310g) {
            z10 = false;
        }
        int iC = z10 ? this.f50309f.c() : i10 - 1;
        while (O(iC).z()) {
            iC = N(iC, z10);
            if (iC == -1) {
                return -1;
            }
        }
        return O(iC).j(z10) + L(iC);
    }

    @Override // androidx.media3.common.o4
    public int l(int i10, int i11, boolean z10) {
        if (this.f50310g) {
            if (i11 == 1) {
                i11 = 2;
            }
            z10 = false;
        }
        int iF = F(i10);
        int iL = L(iF);
        int iL2 = O(iF).l(i10 - iL, i11 != 2 ? i11 : 0, z10);
        if (iL2 != -1) {
            return iL + iL2;
        }
        int iM = M(iF, z10);
        while (iM != -1 && O(iM).z()) {
            iM = M(iM, z10);
        }
        if (iM != -1) {
            return O(iM).h(z10) + L(iM);
        }
        if (i11 == 2) {
            return h(z10);
        }
        return -1;
    }

    @Override // androidx.media3.common.o4
    public final o4.b n(int i10, o4.b bVar, boolean z10) {
        int iE = E(i10);
        int iL = L(iE);
        O(iE).n(i10 - K(iE), bVar, z10);
        bVar.f48501c += iL;
        if (z10) {
            Object objI = I(iE);
            Object obj = bVar.f48500b;
            obj.getClass();
            bVar.f48500b = Pair.create(objI, obj);
        }
        return bVar;
    }

    @Override // androidx.media3.common.o4
    public final o4.b o(Object obj, o4.b bVar) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int iD = D(obj2);
        int iL = L(iD);
        O(iD).o(obj3, bVar);
        bVar.f48501c += iL;
        bVar.f48500b = obj;
        return bVar;
    }

    @Override // androidx.media3.common.o4
    public int u(int i10, int i11, boolean z10) {
        if (this.f50310g) {
            if (i11 == 1) {
                i11 = 2;
            }
            z10 = false;
        }
        int iF = F(i10);
        int iL = L(iF);
        int iU = O(iF).u(i10 - iL, i11 != 2 ? i11 : 0, z10);
        if (iU != -1) {
            return iL + iU;
        }
        int iN = N(iF, z10);
        while (iN != -1 && O(iN).z()) {
            iN = N(iN, z10);
        }
        if (iN != -1) {
            return O(iN).j(z10) + L(iN);
        }
        if (i11 == 2) {
            return j(z10);
        }
        return -1;
    }

    @Override // androidx.media3.common.o4
    public final Object v(int i10) {
        int iE = E(i10);
        return Pair.create(I(iE), O(iE).v(i10 - K(iE)));
    }

    @Override // androidx.media3.common.o4
    public final o4.d x(int i10, o4.d dVar, long j10) {
        int iF = F(i10);
        int iL = L(iF);
        int iK = K(iF);
        O(iF).x(i10 - iL, dVar, j10);
        Object objI = I(iF);
        if (!o4.d.f48510q.equals(dVar.f48520a)) {
            objI = Pair.create(objI, dVar.f48520a);
        }
        dVar.f48520a = objI;
        dVar.f48533n += iK;
        dVar.f48534o += iK;
        return dVar;
    }
}