package androidx.constraintlayout.core.state;

import androidx.annotation.q0;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.constraintlayout.core.state.k;
import androidx.constraintlayout.core.widgets.d;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: ConstraintReference.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f39571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final k f39573b;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private float f39576c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private float f39578d0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    e f39582f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    e f39584g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Object f39586h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private androidx.constraintlayout.core.widgets.e f39588i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private HashMap<String, Integer> f39590j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private HashMap<String, Float> f39592k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    androidx.constraintlayout.core.motion.utils.u f39594l0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f39575c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    androidx.constraintlayout.core.state.helpers.e f39577d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f39579e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f39581f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f39583g = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f39585h = -1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected float f39587i = 0.5f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected float f39589j = 0.5f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f39591k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected int f39593l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected int f39595m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected int f39596n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f39597o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected int f39598p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected int f39599q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected int f39600r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected int f39601s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected int f39602t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected int f39603u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected int f39604v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f39605w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f39606x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    float f39607y = Float.NaN;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    float f39608z = Float.NaN;
    float A = Float.NaN;
    float B = Float.NaN;
    float C = Float.NaN;
    float D = Float.NaN;
    float E = Float.NaN;
    float F = Float.NaN;
    float G = Float.NaN;
    float H = Float.NaN;
    float I = Float.NaN;
    int J = 0;
    protected Object K = null;
    protected Object L = null;
    protected Object M = null;
    protected Object N = null;
    protected Object O = null;
    protected Object P = null;
    protected Object Q = null;
    protected Object R = null;
    protected Object S = null;
    protected Object T = null;

    @q0
    Object U = null;
    protected Object V = null;
    protected Object W = null;

    @q0
    Object X = null;
    Object Y = null;
    Object Z = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    Object f39572a0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    Object f39574b0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    k.b f39580e0 = null;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.state.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstraintReference.java */
    static /* synthetic */ class C0314a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39609a;

        static {
            int[] iArr = new int[k.b.values().length];
            f39609a = iArr;
            try {
                iArr[k.b.LEFT_TO_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39609a[k.b.LEFT_TO_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39609a[k.b.RIGHT_TO_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f39609a[k.b.RIGHT_TO_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f39609a[k.b.START_TO_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f39609a[k.b.START_TO_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f39609a[k.b.END_TO_START.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f39609a[k.b.END_TO_END.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f39609a[k.b.TOP_TO_TOP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f39609a[k.b.TOP_TO_BOTTOM.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f39609a[k.b.TOP_TO_BASELINE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f39609a[k.b.BOTTOM_TO_TOP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f39609a[k.b.BOTTOM_TO_BOTTOM.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f39609a[k.b.BOTTOM_TO_BASELINE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f39609a[k.b.BASELINE_TO_BOTTOM.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f39609a[k.b.BASELINE_TO_TOP.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f39609a[k.b.BASELINE_TO_BASELINE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f39609a[k.b.CIRCULAR_CONSTRAINT.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f39609a[k.b.CENTER_HORIZONTALLY.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f39609a[k.b.CENTER_VERTICALLY.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
        }
    }

    /* JADX INFO: compiled from: ConstraintReference.java */
    public interface b {
        a a(k kVar);
    }

    /* JADX INFO: compiled from: ConstraintReference.java */
    static class c extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayList<String> f39610a;

        c(ArrayList<String> arrayList) {
            this.f39610a = arrayList;
        }

        public ArrayList<String> a() {
            return this.f39610a;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return toString();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "IncorrectConstraintException: " + this.f39610a.toString();
        }
    }

    public a(k kVar) {
        Object obj = e.f39633j;
        this.f39582f0 = e.l(obj);
        this.f39584g0 = e.l(obj);
        this.f39590j0 = new HashMap<>();
        this.f39592k0 = new HashMap<>();
        this.f39594l0 = null;
        this.f39573b = kVar;
    }

    private void A() {
        this.K = E(this.K);
        this.L = E(this.L);
        this.M = E(this.M);
        this.N = E(this.N);
        this.O = E(this.O);
        this.P = E(this.P);
        this.Q = E(this.Q);
        this.R = E(this.R);
        this.S = E(this.S);
        this.T = E(this.T);
        this.V = E(this.V);
        this.W = E(this.W);
        this.Y = E(this.Y);
        this.Z = E(this.Z);
        this.f39572a0 = E(this.f39572a0);
    }

    private Object E(Object obj) {
        if (obj == null) {
            return null;
        }
        return !(obj instanceof a) ? this.f39573b.C(obj) : obj;
    }

    private androidx.constraintlayout.core.widgets.e R(Object obj) {
        if (obj instanceof h) {
            return ((h) obj).a();
        }
        return null;
    }

    private void h(androidx.constraintlayout.core.widgets.e eVar, Object obj, k.b bVar) {
        androidx.constraintlayout.core.widgets.e eVarR = R(obj);
        if (eVarR == null) {
            return;
        }
        int[] iArr = C0314a.f39609a;
        int i10 = iArr[bVar.ordinal()];
        switch (iArr[bVar.ordinal()]) {
            case 1:
                d.a aVar = d.a.LEFT;
                eVar.r(aVar).b(eVarR.r(aVar), this.f39591k, this.f39599q, false);
                break;
            case 2:
                eVar.r(d.a.LEFT).b(eVarR.r(d.a.RIGHT), this.f39591k, this.f39599q, false);
                break;
            case 3:
                eVar.r(d.a.RIGHT).b(eVarR.r(d.a.LEFT), this.f39593l, this.f39600r, false);
                break;
            case 4:
                d.a aVar2 = d.a.RIGHT;
                eVar.r(aVar2).b(eVarR.r(aVar2), this.f39593l, this.f39600r, false);
                break;
            case 5:
                d.a aVar3 = d.a.LEFT;
                eVar.r(aVar3).b(eVarR.r(aVar3), this.f39595m, this.f39601s, false);
                break;
            case 6:
                eVar.r(d.a.LEFT).b(eVarR.r(d.a.RIGHT), this.f39595m, this.f39601s, false);
                break;
            case 7:
                eVar.r(d.a.RIGHT).b(eVarR.r(d.a.LEFT), this.f39596n, this.f39602t, false);
                break;
            case 8:
                d.a aVar4 = d.a.RIGHT;
                eVar.r(aVar4).b(eVarR.r(aVar4), this.f39596n, this.f39602t, false);
                break;
            case 9:
                d.a aVar5 = d.a.TOP;
                eVar.r(aVar5).b(eVarR.r(aVar5), this.f39597o, this.f39603u, false);
                break;
            case 10:
                eVar.r(d.a.TOP).b(eVarR.r(d.a.BOTTOM), this.f39597o, this.f39603u, false);
                break;
            case 11:
                eVar.v0(d.a.TOP, eVarR, d.a.BASELINE, this.f39597o, this.f39603u);
                break;
            case 12:
                eVar.r(d.a.BOTTOM).b(eVarR.r(d.a.TOP), this.f39598p, this.f39604v, false);
                break;
            case 13:
                d.a aVar6 = d.a.BOTTOM;
                eVar.r(aVar6).b(eVarR.r(aVar6), this.f39598p, this.f39604v, false);
                break;
            case 14:
                eVar.v0(d.a.BOTTOM, eVarR, d.a.BASELINE, this.f39598p, this.f39604v);
                break;
            case 15:
                eVar.v0(d.a.BASELINE, eVarR, d.a.BOTTOM, this.f39605w, this.f39606x);
                break;
            case 16:
                eVar.v0(d.a.BASELINE, eVarR, d.a.TOP, this.f39605w, this.f39606x);
                break;
            case 17:
                d.a aVar7 = d.a.BASELINE;
                eVar.v0(aVar7, eVarR, aVar7, this.f39605w, this.f39606x);
                break;
            case 18:
                eVar.m(eVarR, this.f39576c0, (int) this.f39578d0);
                break;
        }
    }

    public a A0(e eVar) {
        this.f39582f0 = eVar;
        return this;
    }

    public a B() {
        if (this.Q != null) {
            this.f39580e0 = k.b.END_TO_START;
            return this;
        }
        this.f39580e0 = k.b.END_TO_END;
        return this;
    }

    public a B0() {
        if (this.O != null) {
            this.f39580e0 = k.b.START_TO_START;
            return this;
        }
        this.f39580e0 = k.b.START_TO_END;
        return this;
    }

    public a C(Object obj) {
        this.f39580e0 = k.b.END_TO_END;
        this.R = obj;
        return this;
    }

    public a C0(Object obj) {
        this.f39580e0 = k.b.START_TO_END;
        this.P = obj;
        return this;
    }

    public a D(Object obj) {
        this.f39580e0 = k.b.END_TO_START;
        this.Q = obj;
        return this;
    }

    public a D0(Object obj) {
        this.f39580e0 = k.b.START_TO_START;
        this.O = obj;
        return this;
    }

    public a E0() {
        if (this.S != null) {
            this.f39580e0 = k.b.TOP_TO_TOP;
            return this;
        }
        this.f39580e0 = k.b.TOP_TO_BOTTOM;
        return this;
    }

    public float F() {
        return this.G;
    }

    a F0(Object obj) {
        this.f39580e0 = k.b.TOP_TO_BASELINE;
        this.U = obj;
        return this;
    }

    public e G() {
        return this.f39584g0;
    }

    public a G0(Object obj) {
        this.f39580e0 = k.b.TOP_TO_BOTTOM;
        this.T = obj;
        return this;
    }

    public int H() {
        return this.f39579e;
    }

    public a H0(Object obj) {
        this.f39580e0 = k.b.TOP_TO_TOP;
        this.S = obj;
        return this;
    }

    public float I() {
        return this.f39583g;
    }

    public a I0(float f10) {
        this.D = f10;
        return this;
    }

    public float J() {
        return this.f39607y;
    }

    public a J0(float f10) {
        this.E = f10;
        return this;
    }

    public float K() {
        return this.f39608z;
    }

    public a K0(float f10) {
        this.F = f10;
        return this;
    }

    public float L() {
        return this.A;
    }

    public void L0() throws c {
        ArrayList arrayList = new ArrayList();
        if (this.K != null && this.L != null) {
            arrayList.add("LeftToLeft and LeftToRight both defined");
        }
        if (this.M != null && this.N != null) {
            arrayList.add("RightToLeft and RightToRight both defined");
        }
        if (this.O != null && this.P != null) {
            arrayList.add("StartToStart and StartToEnd both defined");
        }
        if (this.Q != null && this.R != null) {
            arrayList.add("EndToStart and EndToEnd both defined");
        }
        if ((this.K != null || this.L != null || this.M != null || this.N != null) && (this.O != null || this.P != null || this.Q != null || this.R != null)) {
            arrayList.add("Both left/right and start/end constraints defined");
        }
        if (arrayList.size() > 0) {
            throw new c(arrayList);
        }
    }

    public float M() {
        return this.B;
    }

    public a M0(float f10) {
        this.f39589j = f10;
        return this;
    }

    public float N() {
        return this.C;
    }

    public a N0(int i10) {
        this.J = i10;
        return this;
    }

    public float O() {
        return this.H;
    }

    public a O0(e eVar) {
        return A0(eVar);
    }

    public float P() {
        return this.I;
    }

    public String Q() {
        return this.f39575c;
    }

    public float S() {
        return this.D;
    }

    public float T() {
        return this.E;
    }

    public float U() {
        return this.F;
    }

    public int V(int i10) {
        return this.f39581f;
    }

    public float W() {
        return this.f39585h;
    }

    public Object X() {
        return this.f39586h0;
    }

    public e Y() {
        return this.f39582f0;
    }

    public a Z(e eVar) {
        return t0(eVar);
    }

    @Override // androidx.constraintlayout.core.state.h
    public androidx.constraintlayout.core.widgets.e a() {
        if (this.f39588i0 == null) {
            androidx.constraintlayout.core.widgets.e eVarZ = z();
            this.f39588i0 = eVarZ;
            eVarZ.i1(this.f39586h0);
        }
        return this.f39588i0;
    }

    public a a0(float f10) {
        this.f39587i = f10;
        return this;
    }

    @Override // androidx.constraintlayout.core.state.h
    public void apply() {
        if (this.f39588i0 == null) {
            return;
        }
        androidx.constraintlayout.core.state.helpers.e eVar = this.f39577d;
        if (eVar != null) {
            eVar.apply();
        }
        this.f39582f0.j(this.f39573b, this.f39588i0, 0);
        this.f39584g0.j(this.f39573b, this.f39588i0, 1);
        A();
        i();
        int i10 = this.f39579e;
        if (i10 != 0) {
            this.f39588i0.C1(i10);
        }
        int i11 = this.f39581f;
        if (i11 != 0) {
            this.f39588i0.X1(i11);
        }
        float f10 = this.f39583g;
        if (f10 != -1.0f) {
            this.f39588i0.G1(f10);
        }
        float f11 = this.f39585h;
        if (f11 != -1.0f) {
            this.f39588i0.b2(f11);
        }
        this.f39588i0.B1(this.f39587i);
        this.f39588i0.W1(this.f39589j);
        androidx.constraintlayout.core.widgets.e eVar2 = this.f39588i0;
        v vVar = eVar2.f40021n;
        vVar.f39781f = this.f39607y;
        vVar.f39782g = this.f39608z;
        vVar.f39783h = this.A;
        vVar.f39784i = this.B;
        vVar.f39785j = this.C;
        vVar.f39786k = this.D;
        vVar.f39787l = this.E;
        vVar.f39788m = this.F;
        vVar.f39789n = this.H;
        vVar.f39790o = this.I;
        vVar.f39791p = this.G;
        int i12 = this.J;
        vVar.f39793r = i12;
        eVar2.c2(i12);
        this.f39588i0.f40021n.C(this.f39594l0);
        HashMap<String, Integer> map = this.f39590j0;
        if (map != null) {
            for (String str : map.keySet()) {
                this.f39588i0.f40021n.y(str, v.b.f39385l, this.f39590j0.get(str).intValue());
            }
        }
        HashMap<String, Float> map2 = this.f39592k0;
        if (map2 != null) {
            for (String str2 : map2.keySet()) {
                this.f39588i0.f40021n.x(str2, v.b.f39384k, this.f39592k0.get(str2).floatValue());
            }
        }
    }

    @Override // androidx.constraintlayout.core.state.h
    public void b(androidx.constraintlayout.core.widgets.e eVar) {
        if (eVar == null) {
            return;
        }
        this.f39588i0 = eVar;
        eVar.i1(this.f39586h0);
    }

    public a b0() {
        if (this.K != null) {
            this.f39580e0 = k.b.LEFT_TO_LEFT;
            return this;
        }
        this.f39580e0 = k.b.LEFT_TO_RIGHT;
        return this;
    }

    @Override // androidx.constraintlayout.core.state.h
    public void c(Object obj) {
        this.f39571a = obj;
    }

    public a c0(Object obj) {
        this.f39580e0 = k.b.LEFT_TO_LEFT;
        this.K = obj;
        return this;
    }

    @Override // androidx.constraintlayout.core.state.h
    public androidx.constraintlayout.core.state.helpers.e d() {
        return this.f39577d;
    }

    public a d0(Object obj) {
        this.f39580e0 = k.b.LEFT_TO_RIGHT;
        this.L = obj;
        return this;
    }

    public void e(String str, int i10) {
        this.f39590j0.put(str, Integer.valueOf(i10));
    }

    public a e0(int i10) {
        k.b bVar = this.f39580e0;
        if (bVar == null) {
            this.f39591k = i10;
            this.f39593l = i10;
            this.f39595m = i10;
            this.f39596n = i10;
            this.f39597o = i10;
            this.f39598p = i10;
            return this;
        }
        switch (C0314a.f39609a[bVar.ordinal()]) {
            case 1:
            case 2:
                this.f39591k = i10;
                break;
            case 3:
            case 4:
                this.f39593l = i10;
                break;
            case 5:
            case 6:
                this.f39595m = i10;
                break;
            case 7:
            case 8:
                this.f39596n = i10;
                break;
            case 9:
            case 10:
            case 11:
                this.f39597o = i10;
                break;
            case 12:
            case 13:
            case 14:
                this.f39598p = i10;
                break;
            case 15:
            case 16:
            case 17:
                this.f39605w = i10;
                break;
            case 18:
                this.f39578d0 = i10;
                break;
        }
        return this;
    }

    public void f(String str, float f10) {
        if (this.f39592k0 == null) {
            this.f39592k0 = new HashMap<>();
        }
        this.f39592k0.put(str, Float.valueOf(f10));
    }

    public a f0(Object obj) {
        return e0(this.f39573b.g(obj));
    }

    public a g(float f10) {
        this.G = f10;
        return this;
    }

    public a g0(int i10) {
        k.b bVar = this.f39580e0;
        if (bVar == null) {
            this.f39599q = i10;
            this.f39600r = i10;
            this.f39601s = i10;
            this.f39602t = i10;
            this.f39603u = i10;
            this.f39604v = i10;
            return this;
        }
        switch (C0314a.f39609a[bVar.ordinal()]) {
            case 1:
            case 2:
                this.f39599q = i10;
                break;
            case 3:
            case 4:
                this.f39600r = i10;
                break;
            case 5:
            case 6:
                this.f39601s = i10;
                break;
            case 7:
            case 8:
                this.f39602t = i10;
                break;
            case 9:
            case 10:
            case 11:
                this.f39603u = i10;
                break;
            case 12:
            case 13:
            case 14:
                this.f39604v = i10;
                break;
            case 15:
            case 16:
            case 17:
                this.f39606x = i10;
                break;
        }
        return this;
    }

    @Override // androidx.constraintlayout.core.state.h
    public Object getKey() {
        return this.f39571a;
    }

    public a h0(Object obj) {
        return g0(this.f39573b.g(obj));
    }

    public void i() {
        h(this.f39588i0, this.K, k.b.LEFT_TO_LEFT);
        h(this.f39588i0, this.L, k.b.LEFT_TO_RIGHT);
        h(this.f39588i0, this.M, k.b.RIGHT_TO_LEFT);
        h(this.f39588i0, this.N, k.b.RIGHT_TO_RIGHT);
        h(this.f39588i0, this.O, k.b.START_TO_START);
        h(this.f39588i0, this.P, k.b.START_TO_END);
        h(this.f39588i0, this.Q, k.b.END_TO_START);
        h(this.f39588i0, this.R, k.b.END_TO_END);
        h(this.f39588i0, this.S, k.b.TOP_TO_TOP);
        h(this.f39588i0, this.T, k.b.TOP_TO_BOTTOM);
        h(this.f39588i0, this.U, k.b.TOP_TO_BASELINE);
        h(this.f39588i0, this.V, k.b.BOTTOM_TO_TOP);
        h(this.f39588i0, this.W, k.b.BOTTOM_TO_BOTTOM);
        h(this.f39588i0, this.X, k.b.BOTTOM_TO_BASELINE);
        h(this.f39588i0, this.Y, k.b.BASELINE_TO_BASELINE);
        h(this.f39588i0, this.Z, k.b.BASELINE_TO_TOP);
        h(this.f39588i0, this.f39572a0, k.b.BASELINE_TO_BOTTOM);
        h(this.f39588i0, this.f39574b0, k.b.CIRCULAR_CONSTRAINT);
    }

    public a i0(float f10) {
        this.f39607y = f10;
        return this;
    }

    public a j() {
        this.f39580e0 = k.b.BASELINE_TO_BASELINE;
        return this;
    }

    public a j0(float f10) {
        this.f39608z = f10;
        return this;
    }

    public a k(Object obj) {
        this.f39580e0 = k.b.BASELINE_TO_BASELINE;
        this.Y = obj;
        return this;
    }

    public a k0() {
        if (this.M != null) {
            this.f39580e0 = k.b.RIGHT_TO_LEFT;
            return this;
        }
        this.f39580e0 = k.b.RIGHT_TO_RIGHT;
        return this;
    }

    public a l(Object obj) {
        this.f39580e0 = k.b.BASELINE_TO_BOTTOM;
        this.f39572a0 = obj;
        return this;
    }

    public a l0(Object obj) {
        this.f39580e0 = k.b.RIGHT_TO_LEFT;
        this.M = obj;
        return this;
    }

    public a m(Object obj) {
        this.f39580e0 = k.b.BASELINE_TO_TOP;
        this.Z = obj;
        return this;
    }

    public a m0(Object obj) {
        this.f39580e0 = k.b.RIGHT_TO_RIGHT;
        this.N = obj;
        return this;
    }

    public a n(float f10) {
        k.b bVar = this.f39580e0;
        if (bVar != null) {
            int i10 = C0314a.f39609a[bVar.ordinal()];
            if (i10 != 19) {
                if (i10 != 20) {
                    switch (i10) {
                    }
                }
                this.f39589j = f10;
                return this;
            }
            this.f39587i = f10;
            return this;
        }
        return this;
    }

    public a n0(float f10) {
        this.A = f10;
        return this;
    }

    public a o() {
        if (this.V != null) {
            this.f39580e0 = k.b.BOTTOM_TO_TOP;
            return this;
        }
        this.f39580e0 = k.b.BOTTOM_TO_BOTTOM;
        return this;
    }

    public a o0(float f10) {
        this.B = f10;
        return this;
    }

    a p(Object obj) {
        this.f39580e0 = k.b.BOTTOM_TO_BASELINE;
        this.X = obj;
        return this;
    }

    public a p0(float f10) {
        this.C = f10;
        return this;
    }

    public a q(Object obj) {
        this.f39580e0 = k.b.BOTTOM_TO_BOTTOM;
        this.W = obj;
        return this;
    }

    public a q0(float f10) {
        this.H = f10;
        return this;
    }

    public a r(Object obj) {
        this.f39580e0 = k.b.BOTTOM_TO_TOP;
        this.V = obj;
        return this;
    }

    public a r0(float f10) {
        this.I = f10;
        return this;
    }

    public a s(Object obj) {
        Object objE = E(obj);
        this.O = objE;
        this.R = objE;
        this.f39580e0 = k.b.CENTER_HORIZONTALLY;
        this.f39587i = 0.5f;
        return this;
    }

    public void s0(androidx.constraintlayout.core.state.helpers.e eVar) {
        this.f39577d = eVar;
        if (eVar != null) {
            b(eVar.a());
        }
    }

    public a t(Object obj) {
        Object objE = E(obj);
        this.S = objE;
        this.W = objE;
        this.f39580e0 = k.b.CENTER_VERTICALLY;
        this.f39589j = 0.5f;
        return this;
    }

    public a t0(e eVar) {
        this.f39584g0 = eVar;
        return this;
    }

    public a u(Object obj, float f10, float f11) {
        this.f39574b0 = E(obj);
        this.f39576c0 = f10;
        this.f39578d0 = f11;
        this.f39580e0 = k.b.CIRCULAR_CONSTRAINT;
        return this;
    }

    public void u0(int i10) {
        this.f39579e = i10;
    }

    public a v() {
        k.b bVar = this.f39580e0;
        if (bVar == null) {
            w();
            return this;
        }
        switch (C0314a.f39609a[bVar.ordinal()]) {
            case 1:
            case 2:
                this.K = null;
                this.L = null;
                this.f39591k = 0;
                this.f39599q = 0;
                break;
            case 3:
            case 4:
                this.M = null;
                this.N = null;
                this.f39593l = 0;
                this.f39600r = 0;
                break;
            case 5:
            case 6:
                this.O = null;
                this.P = null;
                this.f39595m = 0;
                this.f39601s = 0;
                break;
            case 7:
            case 8:
                this.Q = null;
                this.R = null;
                this.f39596n = 0;
                this.f39602t = 0;
                break;
            case 9:
            case 10:
            case 11:
                this.S = null;
                this.T = null;
                this.U = null;
                this.f39597o = 0;
                this.f39603u = 0;
                break;
            case 12:
            case 13:
            case 14:
                this.V = null;
                this.W = null;
                this.X = null;
                this.f39598p = 0;
                this.f39604v = 0;
                break;
            case 17:
                this.Y = null;
                break;
            case 18:
                this.f39574b0 = null;
                break;
        }
        return this;
    }

    public void v0(float f10) {
        this.f39583g = f10;
    }

    public a w() {
        this.K = null;
        this.L = null;
        this.f39591k = 0;
        this.M = null;
        this.N = null;
        this.f39593l = 0;
        this.O = null;
        this.P = null;
        this.f39595m = 0;
        this.Q = null;
        this.R = null;
        this.f39596n = 0;
        this.S = null;
        this.T = null;
        this.f39597o = 0;
        this.V = null;
        this.W = null;
        this.f39598p = 0;
        this.Y = null;
        this.f39574b0 = null;
        this.f39587i = 0.5f;
        this.f39589j = 0.5f;
        this.f39599q = 0;
        this.f39600r = 0;
        this.f39601s = 0;
        this.f39602t = 0;
        this.f39603u = 0;
        this.f39604v = 0;
        return this;
    }

    public void w0(String str) {
        this.f39575c = str;
    }

    public a x() {
        B0().v();
        B().v();
        b0().v();
        k0().v();
        return this;
    }

    public void x0(int i10) {
        this.f39581f = i10;
    }

    public a y() {
        E0().v();
        j().v();
        o().v();
        return this;
    }

    public void y0(float f10) {
        this.f39585h = f10;
    }

    public androidx.constraintlayout.core.widgets.e z() {
        return new androidx.constraintlayout.core.widgets.e(0, 0, Y().w(), G().w());
    }

    public void z0(Object obj) {
        this.f39586h0 = obj;
        androidx.constraintlayout.core.widgets.e eVar = this.f39588i0;
        if (eVar != null) {
            eVar.i1(obj);
        }
    }
}