package androidx.transition;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.c1;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class TransitionSet extends Transition {
    private static final int L2 = 1;
    private static final int M2 = 2;
    private static final int N2 = 4;
    private static final int O2 = 8;
    public static final int P2 = 0;
    public static final int Q2 = 1;
    ArrayList<Transition> F2;
    private boolean G2;
    int H2;
    boolean I2;
    private int J2;
    private Transition[] K2;

    class a extends b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Transition f63529a;

        a(Transition transition) {
            this.f63529a = transition;
        }

        @Override // androidx.transition.b0, androidx.transition.Transition.j
        public void p(Transition transition) {
            this.f63529a.B0();
            transition.u0(this);
        }
    }

    class b extends b0 {
        b() {
        }

        @Override // androidx.transition.b0, androidx.transition.Transition.j
        public void r(Transition transition) {
            TransitionSet.this.F2.remove(transition);
            if (TransitionSet.this.d0()) {
                return;
            }
            TransitionSet.this.p0(Transition.k.f63526c, false);
            TransitionSet transitionSet = TransitionSet.this;
            transitionSet.B = true;
            transitionSet.p0(Transition.k.f63525b, false);
        }
    }

    static class c extends b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TransitionSet f63532a;

        c(TransitionSet transitionSet) {
            this.f63532a = transitionSet;
        }

        @Override // androidx.transition.b0, androidx.transition.Transition.j
        public void k(Transition transition) {
            TransitionSet transitionSet = this.f63532a;
            if (transitionSet.I2) {
                return;
            }
            transitionSet.M0();
            this.f63532a.I2 = true;
        }

        @Override // androidx.transition.b0, androidx.transition.Transition.j
        public void p(Transition transition) {
            TransitionSet transitionSet = this.f63532a;
            int i10 = transitionSet.H2 - 1;
            transitionSet.H2 = i10;
            if (i10 == 0) {
                transitionSet.I2 = false;
                transitionSet.v();
            }
            transition.u0(this);
        }
    }

    public TransitionSet() {
        this.F2 = new ArrayList<>();
        this.G2 = true;
        this.I2 = false;
        this.J2 = 0;
    }

    private void U0(Transition transition) {
        this.F2.add(transition);
        transition.f63492r = this;
    }

    private int Z0(long j10) {
        for (int i10 = 1; i10 < this.F2.size(); i10++) {
            if (this.F2.get(i10).Q > j10) {
                return i10 - 1;
            }
        }
        return this.F2.size() - 1;
    }

    private void h1(Transition[] transitionArr) {
        Arrays.fill(transitionArr, (Object) null);
        this.K2 = transitionArr;
    }

    private void m1() {
        c cVar = new c(this);
        ArrayList<Transition> arrayList = this.F2;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Transition transition = arrayList.get(i10);
            i10++;
            transition.c(cVar);
        }
        this.H2 = this.F2.size();
    }

    private Transition[] n1() {
        Transition[] transitionArr = this.K2;
        this.K2 = null;
        if (transitionArr == null) {
            transitionArr = new Transition[this.F2.size()];
        }
        return (Transition[]) this.F2.toArray(transitionArr);
    }

    @Override // androidx.transition.Transition
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    protected void B0() {
        if (this.F2.isEmpty()) {
            M0();
            v();
            return;
        }
        m1();
        int i10 = 0;
        if (this.G2) {
            ArrayList<Transition> arrayList = this.F2;
            int size = arrayList.size();
            while (i10 < size) {
                Transition transition = arrayList.get(i10);
                i10++;
                transition.B0();
            }
            return;
        }
        for (int i11 = 1; i11 < this.F2.size(); i11++) {
            this.F2.get(i11 - 1).c(new a(this.F2.get(i11)));
        }
        Transition transition2 = this.F2.get(0);
        if (transition2 != null) {
            transition2.B0();
        }
    }

    @Override // androidx.transition.Transition
    public Transition C(int i10, boolean z10) {
        for (int i11 = 0; i11 < this.F2.size(); i11++) {
            this.F2.get(i11).C(i10, z10);
        }
        super.C(i10, z10);
        return this;
    }

    @Override // androidx.transition.Transition
    void C0(boolean z10) {
        this.f63497w = z10;
        int size = this.F2.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.F2.get(i10).C0(z10);
        }
    }

    @Override // androidx.transition.Transition
    public Transition D(View view, boolean z10) {
        for (int i10 = 0; i10 < this.F2.size(); i10++) {
            this.F2.get(i10).D(view, z10);
        }
        super.D(view, z10);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // androidx.transition.Transition
    @androidx.annotation.x0(34)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void D0(long j10, long j11) {
        long j12;
        long j13 = this.L;
        long j14 = 0;
        if (this.f63492r != null) {
            if (j10 < 0 && j11 < 0) {
                return;
            }
            if (j10 > j13 && j11 > j13) {
                return;
            }
        }
        boolean z10 = j10 < j11;
        if ((j10 >= 0 && j11 < 0) || (j10 <= j13 && j11 > j13)) {
            this.B = false;
            p0(Transition.k.f63524a, z10);
        }
        if (!this.G2) {
            int iZ0 = Z0(j11);
            if (j10 >= j11) {
                while (iZ0 < this.F2.size()) {
                    Transition transition = this.F2.get(iZ0);
                    long j15 = transition.Q;
                    j12 = j14;
                    long j16 = j10 - j15;
                    if (j16 < j12) {
                        break;
                    }
                    transition.D0(j16, j11 - j15);
                    iZ0++;
                    j14 = j12;
                }
            } else {
                j12 = 0;
                while (iZ0 >= 0) {
                    Transition transition2 = this.F2.get(iZ0);
                    long j17 = transition2.Q;
                    long j18 = j10 - j17;
                    transition2.D0(j18, j11 - j17);
                    if (j18 >= 0) {
                        break;
                    } else {
                        iZ0--;
                    }
                }
            }
            if (this.f63492r == null) {
                if ((j10 <= j13 || j11 > j13) && (j10 >= 0 || j11 < j12)) {
                    return;
                }
                if (j10 > j13) {
                    this.B = true;
                }
                p0(Transition.k.f63525b, z10);
                return;
            }
            return;
        }
        for (int i10 = 0; i10 < this.F2.size(); i10++) {
            this.F2.get(i10).D0(j10, j11);
        }
        j12 = j14;
        if (this.f63492r == null) {
        }
    }

    @Override // androidx.transition.Transition
    public Transition E(Class<?> cls, boolean z10) {
        for (int i10 = 0; i10 < this.F2.size(); i10++) {
            this.F2.get(i10).E(cls, z10);
        }
        super.E(cls, z10);
        return this;
    }

    @Override // androidx.transition.Transition
    public Transition G(String str, boolean z10) {
        for (int i10 = 0; i10 < this.F2.size(); i10++) {
            this.F2.get(i10).G(str, z10);
        }
        super.G(str, z10);
        return this;
    }

    @Override // androidx.transition.Transition
    public void G0(Transition.f fVar) {
        super.G0(fVar);
        this.J2 |= 8;
        int size = this.F2.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.F2.get(i10).G0(fVar);
        }
    }

    @Override // androidx.transition.Transition
    public void J0(PathMotion pathMotion) {
        super.J0(pathMotion);
        this.J2 |= 4;
        if (this.F2 != null) {
            for (int i10 = 0; i10 < this.F2.size(); i10++) {
                this.F2.get(i10).J0(pathMotion);
            }
        }
    }

    @Override // androidx.transition.Transition
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    void K(ViewGroup viewGroup) {
        super.K(viewGroup);
        Transition[] transitionArrN1 = n1();
        int size = this.F2.size();
        for (int i10 = 0; i10 < size; i10++) {
            transitionArrN1[i10].K(viewGroup);
        }
        h1(transitionArrN1);
    }

    @Override // androidx.transition.Transition
    public void K0(d0 d0Var) {
        this.F = d0Var;
        this.J2 |= 2;
        int size = this.F2.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.F2.get(i10).K0(d0Var);
        }
    }

    @Override // androidx.transition.Transition
    String N0(String str) {
        String strN0 = super.N0(str);
        for (int i10 = 0; i10 < this.F2.size(); i10++) {
            StringBuilder sbA = androidx.camera.core.processing.util.e.a(strN0, "\n");
            sbA.append(this.F2.get(i10).N0(androidx.camera.core.k.a(str, "  ")));
            strN0 = sbA.toString();
        }
        return strN0;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public TransitionSet c(Transition.j jVar) {
        super.c(jVar);
        return this;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public TransitionSet d(@androidx.annotation.d0 int i10) {
        for (int i11 = 0; i11 < this.F2.size(); i11++) {
            this.F2.get(i11).d(i10);
        }
        super.d(i10);
        return this;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public TransitionSet e(View view) {
        for (int i10 = 0; i10 < this.F2.size(); i10++) {
            this.F2.get(i10).e(view);
        }
        this.f63480f.add(view);
        return this;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public TransitionSet f(Class<?> cls) {
        for (int i10 = 0; i10 < this.F2.size(); i10++) {
            this.F2.get(i10).f(cls);
        }
        super.f(cls);
        return this;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public TransitionSet g(String str) {
        for (int i10 = 0; i10 < this.F2.size(); i10++) {
            this.F2.get(i10).g(str);
        }
        super.g(str);
        return this;
    }

    public TransitionSet T0(Transition transition) {
        U0(transition);
        long j10 = this.f63477c;
        if (j10 >= 0) {
            transition.F0(j10);
        }
        if ((this.J2 & 1) != 0) {
            transition.H0(O());
        }
        if ((this.J2 & 2) != 0) {
            transition.K0(S());
        }
        if ((this.J2 & 4) != 0) {
            transition.J0(R());
        }
        if ((this.J2 & 8) != 0) {
            transition.G0(N());
        }
        return this;
    }

    public int V0() {
        return !this.G2 ? 1 : 0;
    }

    public Transition X0(int i10) {
        if (i10 < 0 || i10 >= this.F2.size()) {
            return null;
        }
        return this.F2.get(i10);
    }

    public int Y0() {
        return this.F2.size();
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public TransitionSet u0(Transition.j jVar) {
        super.u0(jVar);
        return this;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
    public TransitionSet v0(@androidx.annotation.d0 int i10) {
        for (int i11 = 0; i11 < this.F2.size(); i11++) {
            this.F2.get(i11).v0(i10);
        }
        super.v0(i10);
        return this;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public TransitionSet w0(View view) {
        for (int i10 = 0; i10 < this.F2.size(); i10++) {
            this.F2.get(i10).w0(view);
        }
        this.f63480f.remove(view);
        return this;
    }

    @Override // androidx.transition.Transition
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    protected void cancel() {
        super.cancel();
        Transition[] transitionArrN1 = n1();
        int size = this.F2.size();
        for (int i10 = 0; i10 < size; i10++) {
            transitionArrN1[i10].cancel();
        }
        h1(transitionArrN1);
    }

    @Override // androidx.transition.Transition
    boolean d0() {
        for (int i10 = 0; i10 < this.F2.size(); i10++) {
            if (this.F2.get(i10).d0()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: d1, reason: merged with bridge method [inline-methods] */
    public TransitionSet x0(Class<?> cls) {
        for (int i10 = 0; i10 < this.F2.size(); i10++) {
            this.F2.get(i10).x0(cls);
        }
        super.x0(cls);
        return this;
    }

    @Override // androidx.transition.Transition
    public boolean e0() {
        int size = this.F2.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!this.F2.get(i10).e0()) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: e1, reason: merged with bridge method [inline-methods] */
    public TransitionSet y0(String str) {
        for (int i10 = 0; i10 < this.F2.size(); i10++) {
            this.F2.get(i10).y0(str);
        }
        super.y0(str);
        return this;
    }

    public TransitionSet f1(Transition transition) {
        this.F2.remove(transition);
        transition.f63492r = null;
        return this;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: i1, reason: merged with bridge method [inline-methods] */
    public TransitionSet F0(long j10) {
        ArrayList<Transition> arrayList;
        this.f63477c = j10;
        if (j10 >= 0 && (arrayList = this.F2) != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.F2.get(i10).F0(j10);
            }
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: j1, reason: merged with bridge method [inline-methods] */
    public TransitionSet H0(TimeInterpolator timeInterpolator) {
        this.J2 |= 1;
        ArrayList<Transition> arrayList = this.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.F2.get(i10).H0(timeInterpolator);
            }
        }
        super.H0(timeInterpolator);
        return this;
    }

    public TransitionSet k1(int i10) {
        if (i10 == 0) {
            this.G2 = true;
            return this;
        }
        if (i10 != 1) {
            throw new AndroidRuntimeException(android.support.v4.media.a.a("Invalid parameter for TransitionSet ordering: ", i10));
        }
        this.G2 = false;
        return this;
    }

    @Override // androidx.transition.Transition
    public void l(g0 g0Var) {
        if (h0(g0Var.f63595b)) {
            ArrayList<Transition> arrayList = this.F2;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Transition transition = arrayList.get(i10);
                i10++;
                Transition transition2 = transition;
                if (transition2.h0(g0Var.f63595b)) {
                    transition2.l(g0Var);
                    g0Var.f63596c.add(transition2);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public TransitionSet L0(long j10) {
        super.L0(j10);
        return this;
    }

    @Override // androidx.transition.Transition
    void n(g0 g0Var) {
        super.n(g0Var);
        int size = this.F2.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.F2.get(i10).n(g0Var);
        }
    }

    @Override // androidx.transition.Transition
    public void o(g0 g0Var) {
        if (h0(g0Var.f63595b)) {
            ArrayList<Transition> arrayList = this.F2;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Transition transition = arrayList.get(i10);
                i10++;
                Transition transition2 = transition;
                if (transition2.h0(g0Var.f63595b)) {
                    transition2.o(g0Var);
                    g0Var.f63596c.add(transition2);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: r */
    public Transition clone() {
        TransitionSet transitionSet = (TransitionSet) super.clone();
        transitionSet.F2 = new ArrayList<>();
        int size = this.F2.size();
        for (int i10 = 0; i10 < size; i10++) {
            transitionSet.U0(this.F2.get(i10).clone());
        }
        return transitionSet;
    }

    @Override // androidx.transition.Transition
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void r0(View view) {
        super.r0(view);
        int size = this.F2.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.F2.get(i10).r0(view);
        }
    }

    @Override // androidx.transition.Transition
    void t(ViewGroup viewGroup, h0 h0Var, h0 h0Var2, ArrayList<g0> arrayList, ArrayList<g0> arrayList2) {
        long jV = V();
        int size = this.F2.size();
        for (int i10 = 0; i10 < size; i10++) {
            Transition transition = this.F2.get(i10);
            if (jV > 0 && (this.G2 || i10 == 0)) {
                long jV2 = transition.V();
                if (jV2 > 0) {
                    transition.L0(jV2 + jV);
                } else {
                    transition.L0(jV);
                }
            }
            transition.t(viewGroup, h0Var, h0Var2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.Transition
    @androidx.annotation.x0(34)
    void t0() {
        this.L = 0L;
        b bVar = new b();
        for (int i10 = 0; i10 < this.F2.size(); i10++) {
            Transition transition = this.F2.get(i10);
            transition.c(bVar);
            transition.t0();
            long j10 = transition.L;
            if (this.G2) {
                this.L = Math.max(this.L, j10);
            } else {
                long j11 = this.L;
                transition.Q = j11;
                this.L = j11 + j10;
            }
        }
    }

    @Override // androidx.transition.Transition
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void z0(View view) {
        super.z0(view);
        Transition[] transitionArrN1 = n1();
        int size = this.F2.size();
        for (int i10 = 0; i10 < size; i10++) {
            transitionArrN1[i10].z0(view);
        }
        h1(transitionArrN1);
    }

    public TransitionSet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.F2 = new ArrayList<>();
        this.G2 = true;
        this.I2 = false;
        this.J2 = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.f63688i);
        k1(androidx.core.content.res.n.k(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionOrdering", 0, 0));
        typedArrayObtainStyledAttributes.recycle();
    }
}