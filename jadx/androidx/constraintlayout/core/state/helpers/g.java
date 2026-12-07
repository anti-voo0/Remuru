package androidx.constraintlayout.core.state.helpers;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.constraintlayout.core.state.k;

/* JADX INFO: compiled from: GridReference.java */
/* JADX INFO: loaded from: classes2.dex */
public class g extends androidx.constraintlayout.core.state.f {
    private String A0;
    private String B0;
    private String C0;
    private String D0;
    private int E0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private androidx.constraintlayout.core.utils.b f39673q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private int f39674r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private int f39675s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private int f39676t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f39677u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private int f39678v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private int f39679w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f39680x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private float f39681y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private float f39682z0;
    private static final String G0 = "subgridbycolrow";
    private static final String F0 = "spansrespectwidgetorder";

    public g(@o0 k kVar, @o0 k.d dVar) {
        super(kVar, dVar);
        this.f39674r0 = 0;
        this.f39675s0 = 0;
        this.f39676t0 = 0;
        this.f39677u0 = 0;
        if (dVar == k.d.ROW) {
            this.f39679w0 = 1;
        } else if (dVar == k.d.COLUMN) {
            this.f39680x0 = 1;
        }
    }

    @Override // androidx.constraintlayout.core.state.f
    @o0
    public androidx.constraintlayout.core.widgets.j R0() {
        if (this.f39673q0 == null) {
            this.f39673q0 = new androidx.constraintlayout.core.utils.b();
        }
        return this.f39673q0;
    }

    @Override // androidx.constraintlayout.core.state.f
    public void T0(@q0 androidx.constraintlayout.core.widgets.j jVar) {
        if (jVar instanceof androidx.constraintlayout.core.utils.b) {
            this.f39673q0 = (androidx.constraintlayout.core.utils.b) jVar;
        } else {
            this.f39673q0 = null;
        }
    }

    @q0
    public String U0() {
        return this.B0;
    }

    public int V0() {
        return this.f39680x0;
    }

    public int W0() {
        return this.E0;
    }

    public float X0() {
        return this.f39681y0;
    }

    public int Y0() {
        return this.f39678v0;
    }

    public int Z0() {
        return this.f39677u0;
    }

    public int a1() {
        return this.f39675s0;
    }

    @Override // androidx.constraintlayout.core.state.f, androidx.constraintlayout.core.state.a, androidx.constraintlayout.core.state.h
    public void apply() {
        R0();
        this.f39673q0.s3(this.f39678v0);
        int i10 = this.f39679w0;
        if (i10 != 0) {
            this.f39673q0.u3(i10);
        }
        int i11 = this.f39680x0;
        if (i11 != 0) {
            this.f39673q0.o3(i11);
        }
        float f10 = this.f39681y0;
        if (f10 != 0.0f) {
            this.f39673q0.r3(f10);
        }
        float f11 = this.f39682z0;
        if (f11 != 0.0f) {
            this.f39673q0.x3(f11);
        }
        String str = this.A0;
        if (str != null && !str.isEmpty()) {
            this.f39673q0.t3(this.A0);
        }
        String str2 = this.B0;
        if (str2 != null && !str2.isEmpty()) {
            this.f39673q0.n3(this.B0);
        }
        String str3 = this.C0;
        if (str3 != null && !str3.isEmpty()) {
            this.f39673q0.w3(this.C0);
        }
        String str4 = this.D0;
        if (str4 != null && !str4.isEmpty()) {
            this.f39673q0.v3(this.D0);
        }
        this.f39673q0.q3(this.E0);
        this.f39673q0.H2(this.f39674r0);
        this.f39673q0.E2(this.f39675s0);
        this.f39673q0.I2(this.f39676t0);
        this.f39673q0.D2(this.f39677u0);
        Q0();
    }

    public int b1() {
        return this.f39674r0;
    }

    public int c1() {
        return this.f39676t0;
    }

    @q0
    public String d1() {
        return this.A0;
    }

    public int e1() {
        return this.f39679w0;
    }

    @q0
    public String f1() {
        return this.D0;
    }

    @q0
    public String g1() {
        return this.C0;
    }

    public float h1() {
        return this.f39682z0;
    }

    public void i1(@o0 String str) {
        this.B0 = str;
    }

    public void j1(int i10) {
        if (super.S0() == k.d.ROW) {
            return;
        }
        this.f39680x0 = i10;
    }

    public void k1(int i10) {
        this.E0 = i10;
    }

    public void l1(@o0 String str) {
        if (str.isEmpty()) {
            return;
        }
        String[] strArrSplit = str.split("\\|");
        this.E0 = 0;
        for (String str2 : strArrSplit) {
            String lowerCase = str2.toLowerCase();
            lowerCase.getClass();
            if (lowerCase.equals("subgridbycolrow")) {
                this.E0 |= 1;
            } else if (lowerCase.equals("spansrespectwidgetorder")) {
                this.E0 |= 2;
            }
        }
    }

    public void m1(float f10) {
        this.f39681y0 = f10;
    }

    public void n1(int i10) {
        this.f39678v0 = i10;
    }

    public void o1(int i10) {
        this.f39677u0 = i10;
    }

    public void p1(int i10) {
        this.f39675s0 = i10;
    }

    public void q1(int i10) {
        this.f39674r0 = i10;
    }

    public void r1(int i10) {
        this.f39676t0 = i10;
    }

    public void s1(@o0 String str) {
        this.A0 = str;
    }

    public void t1(int i10) {
        if (super.S0() == k.d.COLUMN) {
            return;
        }
        this.f39679w0 = i10;
    }

    public void u1(@o0 String str) {
        this.D0 = str;
    }

    public void v1(@o0 String str) {
        this.C0 = str;
    }

    public void w1(float f10) {
        this.f39682z0 = f10;
    }
}