package androidx.constraintlayout.core.dsl;

/* JADX INFO: compiled from: KeyCycle.java */
/* JADX INFO: loaded from: classes2.dex */
public class k extends i {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f38699w = "KeyCycle";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a f38700s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f38701t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f38702u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f38703v;

    /* JADX INFO: compiled from: KeyCycle.java */
    public enum a {
        SIN,
        SQUARE,
        TRIANGLE,
        SAW,
        REVERSE_SAW,
        COS
    }

    k(int i10, String str) {
        super(i10, str);
        this.f38700s = null;
        this.f38701t = Float.NaN;
        this.f38702u = Float.NaN;
        this.f38703v = Float.NaN;
        this.f38663a = "KeyCycle";
    }

    public float N() {
        return this.f38702u;
    }

    public float O() {
        return this.f38701t;
    }

    public float P() {
        return this.f38703v;
    }

    public a Q() {
        return this.f38700s;
    }

    public void R(float f10) {
        this.f38702u = f10;
    }

    public void S(float f10) {
        this.f38701t = f10;
    }

    public void T(float f10) {
        this.f38703v = f10;
    }

    public void U(a aVar) {
        this.f38700s = aVar;
    }

    @Override // androidx.constraintlayout.core.dsl.i
    protected void g(StringBuilder sb2) {
        super.g(sb2);
        if (this.f38700s != null) {
            sb2.append("shape:'");
            sb2.append(this.f38700s);
            sb2.append("',\n");
        }
        a(sb2, "period", this.f38701t);
        a(sb2, "offset", this.f38702u);
        a(sb2, "phase", this.f38703v);
    }
}