package androidx.media3.exoplayer;

import androidx.media3.common.o4;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: PlaylistTimeline.java */
/* JADX INFO: loaded from: classes3.dex */
final class f5 extends androidx.media3.exoplayer.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f51882h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f51883i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f51884j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int[] f51885k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final androidx.media3.common.o4[] f51886l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object[] f51887m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final HashMap<Object, Integer> f51888n;

    /* JADX INFO: compiled from: PlaylistTimeline.java */
    class a extends androidx.media3.exoplayer.source.a0 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final o4.d f51889f;

        a(androidx.media3.common.o4 o4Var) {
            super(o4Var);
            this.f51889f = new o4.d();
        }

        @Override // androidx.media3.exoplayer.source.a0, androidx.media3.common.o4
        public o4.b n(int i10, o4.b bVar, boolean z10) {
            o4.b bVarN = super.n(i10, bVar, z10);
            if (x(bVarN.f48501c, this.f51889f, 0L).j()) {
                bVarN.x(bVar.f48499a, bVar.f48500b, bVar.f48501c, bVar.f48502d, bVar.f48503e, androidx.media3.common.b.f47785l, true);
                return bVarN;
            }
            bVarN.f48504f = true;
            return bVarN;
        }
    }

    public f5(Collection<? extends h4> collection, androidx.media3.exoplayer.source.s1 s1Var) {
        this(R(collection), S(collection), s1Var);
    }

    private static androidx.media3.common.o4[] R(Collection<? extends h4> collection) {
        androidx.media3.common.o4[] o4VarArr = new androidx.media3.common.o4[collection.size()];
        Iterator<? extends h4> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            o4VarArr[i10] = it.next().b();
            i10++;
        }
        return o4VarArr;
    }

    private static Object[] S(Collection<? extends h4> collection) {
        Object[] objArr = new Object[collection.size()];
        Iterator<? extends h4> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            objArr[i10] = it.next().a();
            i10++;
        }
        return objArr;
    }

    @Override // androidx.media3.exoplayer.a
    protected int D(Object obj) {
        Integer num = this.f51888n.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // androidx.media3.exoplayer.a
    protected int E(int i10) {
        return androidx.media3.common.util.r1.m(this.f51884j, i10 + 1, false, false);
    }

    @Override // androidx.media3.exoplayer.a
    protected int F(int i10) {
        return androidx.media3.common.util.r1.m(this.f51885k, i10 + 1, false, false);
    }

    @Override // androidx.media3.exoplayer.a
    protected Object I(int i10) {
        return this.f51887m[i10];
    }

    @Override // androidx.media3.exoplayer.a
    protected int K(int i10) {
        return this.f51884j[i10];
    }

    @Override // androidx.media3.exoplayer.a
    protected int L(int i10) {
        return this.f51885k[i10];
    }

    @Override // androidx.media3.exoplayer.a
    protected androidx.media3.common.o4 O(int i10) {
        return this.f51886l[i10];
    }

    public f5 P(androidx.media3.exoplayer.source.s1 s1Var) {
        androidx.media3.common.o4[] o4VarArr = new androidx.media3.common.o4[this.f51886l.length];
        int i10 = 0;
        while (true) {
            androidx.media3.common.o4[] o4VarArr2 = this.f51886l;
            if (i10 >= o4VarArr2.length) {
                return new f5(o4VarArr, this.f51887m, s1Var);
            }
            o4VarArr[i10] = new a(o4VarArr2[i10]);
            i10++;
        }
    }

    List<androidx.media3.common.o4> Q() {
        return Arrays.asList(this.f51886l);
    }

    @Override // androidx.media3.common.o4
    public int p() {
        return this.f51883i;
    }

    @Override // androidx.media3.common.o4
    public int y() {
        return this.f51882h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private f5(androidx.media3.common.o4[] o4VarArr, Object[] objArr, androidx.media3.exoplayer.source.s1 s1Var) {
        super(false, s1Var);
        int i10 = 0;
        int length = o4VarArr.length;
        this.f51886l = o4VarArr;
        this.f51884j = new int[length];
        this.f51885k = new int[length];
        this.f51887m = objArr;
        this.f51888n = new HashMap<>();
        int length2 = o4VarArr.length;
        int iY = 0;
        int iP = 0;
        int i11 = 0;
        while (i10 < length2) {
            androidx.media3.common.o4 o4Var = o4VarArr[i10];
            this.f51886l[i11] = o4Var;
            this.f51885k[i11] = iY;
            this.f51884j[i11] = iP;
            iY += o4Var.y();
            iP += this.f51886l[i11].p();
            this.f51888n.put(objArr[i11], Integer.valueOf(i11));
            i10++;
            i11++;
        }
        this.f51882h = iY;
        this.f51883i = iP;
    }
}