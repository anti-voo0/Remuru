package androidx.constraintlayout.core.dsl;

/* JADX INFO: compiled from: KeyCycles.java */
/* JADX INFO: loaded from: classes2.dex */
public class l extends j {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a f38704s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float[] f38705t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float[] f38706u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float[] f38707v;

    /* JADX INFO: compiled from: KeyCycles.java */
    public enum a {
        SIN,
        SQUARE,
        TRIANGLE,
        SAW,
        REVERSE_SAW,
        COS
    }

    l(int i10, String... strArr) {
        super(i10, strArr);
        this.f38704s = null;
        this.f38705t = null;
        this.f38706u = null;
        this.f38707v = null;
        this.f38681a = "KeyCycle";
    }

    public float[] N() {
        return this.f38706u;
    }

    public float[] O() {
        return this.f38705t;
    }

    public float[] P() {
        return this.f38707v;
    }

    public a Q() {
        return this.f38704s;
    }

    public void R(float... fArr) {
        this.f38706u = fArr;
    }

    public void S(float... fArr) {
        this.f38705t = fArr;
    }

    public void T(float... fArr) {
        this.f38707v = fArr;
    }

    public void U(a aVar) {
        this.f38704s = aVar;
    }

    @Override // androidx.constraintlayout.core.dsl.j
    protected void g(StringBuilder sb2) {
        super.g(sb2);
        if (this.f38704s != null) {
            sb2.append("shape:'");
            sb2.append(this.f38704s);
            sb2.append("',\n");
        }
        d(sb2, "period", this.f38705t);
        d(sb2, "offset", this.f38706u);
        d(sb2, "phase", this.f38707v);
    }
}