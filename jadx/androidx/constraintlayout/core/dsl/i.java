package androidx.constraintlayout.core.dsl;

/* JADX INFO: compiled from: KeyAttribute.java */
/* JADX INFO: loaded from: classes2.dex */
public class i extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f38664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f38665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f38666d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f38663a = "KeyAttributes";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f38667e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f38668f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f38669g = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f38670h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f38671i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f38672j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f38673k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f38674l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f38675m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f38676n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f38677o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f38678p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f38679q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f38680r = Float.NaN;

    /* JADX INFO: compiled from: KeyAttribute.java */
    public enum a {
        SPLINE,
        LINEAR
    }

    /* JADX INFO: compiled from: KeyAttribute.java */
    public enum b {
        VISIBLE,
        INVISIBLE,
        GONE
    }

    public i(int i10, String str) {
        this.f38664b = str;
        this.f38665c = i10;
    }

    public void A(float f10) {
        this.f38674l = f10;
    }

    public void B(float f10) {
        this.f38670h = f10;
    }

    public void C(float f10) {
        this.f38671i = f10;
    }

    public void D(float f10) {
        this.f38672j = f10;
    }

    public void E(float f10) {
        this.f38676n = f10;
    }

    public void F(float f10) {
        this.f38677o = f10;
    }

    public void G(String str) {
        this.f38664b = str;
    }

    public void H(String str) {
        this.f38666d = str;
    }

    public void I(float f10) {
        this.f38675m = f10;
    }

    public void J(float f10) {
        this.f38678p = f10;
    }

    public void K(float f10) {
        this.f38679q = f10;
    }

    public void L(float f10) {
        this.f38680r = f10;
    }

    public void M(b bVar) {
        this.f38668f = bVar;
    }

    protected void g(StringBuilder sb2) {
        c(sb2, "target", this.f38664b);
        sb2.append("frame:");
        sb2.append(this.f38665c);
        sb2.append(",\n");
        c(sb2, "easing", this.f38666d);
        if (this.f38667e != null) {
            sb2.append("fit:'");
            sb2.append(this.f38667e);
            sb2.append("',\n");
        }
        if (this.f38668f != null) {
            sb2.append("visibility:'");
            sb2.append(this.f38668f);
            sb2.append("',\n");
        }
        a(sb2, "alpha", this.f38669g);
        a(sb2, "rotationX", this.f38671i);
        a(sb2, "rotationY", this.f38672j);
        a(sb2, "rotationZ", this.f38670h);
        a(sb2, "pivotX", this.f38673k);
        a(sb2, "pivotY", this.f38674l);
        a(sb2, "pathRotate", this.f38675m);
        a(sb2, "scaleX", this.f38676n);
        a(sb2, "scaleY", this.f38677o);
        a(sb2, "translationX", this.f38678p);
        a(sb2, "translationY", this.f38679q);
        a(sb2, "translationZ", this.f38680r);
    }

    public float h() {
        return this.f38669g;
    }

    public a i() {
        return this.f38667e;
    }

    public float j() {
        return this.f38673k;
    }

    public float k() {
        return this.f38674l;
    }

    public float l() {
        return this.f38670h;
    }

    public float m() {
        return this.f38671i;
    }

    public float n() {
        return this.f38672j;
    }

    public float o() {
        return this.f38676n;
    }

    public float p() {
        return this.f38677o;
    }

    public String q() {
        return this.f38664b;
    }

    public String r() {
        return this.f38666d;
    }

    public float s() {
        return this.f38675m;
    }

    public float t() {
        return this.f38678p;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f38663a);
        sb2.append(":{\n");
        g(sb2);
        sb2.append("},\n");
        return sb2.toString();
    }

    public float u() {
        return this.f38679q;
    }

    public float v() {
        return this.f38680r;
    }

    public b w() {
        return this.f38668f;
    }

    public void x(float f10) {
        this.f38669g = f10;
    }

    public void y(a aVar) {
        this.f38667e = aVar;
    }

    public void z(float f10) {
        this.f38673k = f10;
    }
}