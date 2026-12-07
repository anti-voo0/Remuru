package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: compiled from: ViewState.java */
/* JADX INFO: loaded from: classes2.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f39542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f39543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f39544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f39545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f39546e;

    public void a(androidx.constraintlayout.core.motion.f fVar) {
        this.f39543b = fVar.l();
        this.f39544c = fVar.w();
        this.f39545d = fVar.q();
        this.f39546e = fVar.h();
        this.f39542a = (int) fVar.t();
    }

    public int b() {
        return this.f39546e - this.f39544c;
    }

    public int c() {
        return this.f39545d - this.f39543b;
    }
}