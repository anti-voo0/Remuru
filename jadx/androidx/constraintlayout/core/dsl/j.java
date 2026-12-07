package androidx.constraintlayout.core.dsl;

import java.util.Arrays;

/* JADX INFO: compiled from: KeyAttributes.java */
/* JADX INFO: loaded from: classes2.dex */
public class j extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String[] f38682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f38683c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f38685e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f38681a = "KeyAttributes";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f38684d = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b[] f38686f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float[] f38687g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float[] f38688h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float[] f38689i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float[] f38690j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float[] f38691k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float[] f38692l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float[] f38693m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float[] f38694n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float[] f38695o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float[] f38696p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float[] f38697q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float[] f38698r = null;

    /* JADX INFO: compiled from: KeyAttributes.java */
    public enum a {
        SPLINE,
        LINEAR
    }

    /* JADX INFO: compiled from: KeyAttributes.java */
    public enum b {
        VISIBLE,
        INVISIBLE,
        GONE
    }

    j(int i10, String... strArr) {
        this.f38685e = null;
        this.f38682b = strArr;
        this.f38685e = new int[i10];
        float length = 100.0f / (r3.length + 1);
        int i11 = 0;
        while (true) {
            int[] iArr = this.f38685e;
            if (i11 >= iArr.length) {
                return;
            }
            iArr[i11] = (int) ((i11 * length) + length);
            i11++;
        }
    }

    public void A(float... fArr) {
        this.f38692l = fArr;
    }

    public void B(float... fArr) {
        this.f38688h = fArr;
    }

    public void C(float... fArr) {
        this.f38689i = fArr;
    }

    public void D(float... fArr) {
        this.f38690j = fArr;
    }

    public void E(float[] fArr) {
        this.f38694n = fArr;
    }

    public void F(float[] fArr) {
        this.f38695o = fArr;
    }

    public void G(String[] strArr) {
        this.f38682b = strArr;
    }

    public void H(String str) {
        this.f38683c = str;
    }

    public void I(float... fArr) {
        this.f38693m = fArr;
    }

    public void J(float[] fArr) {
        this.f38696p = fArr;
    }

    public void K(float[] fArr) {
        this.f38697q = fArr;
    }

    public void L(float[] fArr) {
        this.f38698r = fArr;
    }

    public void M(b... bVarArr) {
        this.f38686f = bVarArr;
    }

    protected void g(StringBuilder sb2) {
        e(sb2, "target", this.f38682b);
        sb2.append("frame:");
        sb2.append(Arrays.toString(this.f38685e));
        sb2.append(",\n");
        c(sb2, "easing", this.f38683c);
        if (this.f38684d != null) {
            sb2.append("fit:'");
            sb2.append(this.f38684d);
            sb2.append("',\n");
        }
        if (this.f38686f != null) {
            sb2.append("visibility:'");
            sb2.append(Arrays.toString(this.f38686f));
            sb2.append("',\n");
        }
        d(sb2, "alpha", this.f38687g);
        d(sb2, "rotationX", this.f38689i);
        d(sb2, "rotationY", this.f38690j);
        d(sb2, "rotationZ", this.f38688h);
        d(sb2, "pivotX", this.f38691k);
        d(sb2, "pivotY", this.f38692l);
        d(sb2, "pathRotate", this.f38693m);
        d(sb2, "scaleX", this.f38694n);
        d(sb2, "scaleY", this.f38695o);
        d(sb2, "translationX", this.f38696p);
        d(sb2, "translationY", this.f38697q);
        d(sb2, "translationZ", this.f38698r);
    }

    public float[] h() {
        return this.f38687g;
    }

    public a i() {
        return this.f38684d;
    }

    public float[] j() {
        return this.f38691k;
    }

    public float[] k() {
        return this.f38692l;
    }

    public float[] l() {
        return this.f38688h;
    }

    public float[] m() {
        return this.f38689i;
    }

    public float[] n() {
        return this.f38690j;
    }

    public float[] o() {
        return this.f38694n;
    }

    public float[] p() {
        return this.f38695o;
    }

    public String[] q() {
        return this.f38682b;
    }

    public String r() {
        return this.f38683c;
    }

    public float[] s() {
        return this.f38693m;
    }

    public float[] t() {
        return this.f38696p;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f38681a);
        sb2.append(":{\n");
        g(sb2);
        sb2.append("},\n");
        return sb2.toString();
    }

    public float[] u() {
        return this.f38697q;
    }

    public float[] v() {
        return this.f38698r;
    }

    public b[] w() {
        return this.f38686f;
    }

    public void x(float... fArr) {
        this.f38687g = fArr;
    }

    public void y(a aVar) {
        this.f38684d = aVar;
    }

    public void z(float... fArr) {
        this.f38691k = fArr;
    }
}