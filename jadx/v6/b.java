package v6;

/* JADX INFO: compiled from: SystemClock.java */
/* JADX INFO: loaded from: classes5.dex */
public class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f119247a;

    private b() {
    }

    public static b a() {
        if (f119247a == null) {
            f119247a = new b();
        }
        return f119247a;
    }

    @Override // v6.a
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}