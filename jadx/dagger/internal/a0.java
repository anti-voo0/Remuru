package dagger.internal;

/* JADX INFO: compiled from: SingleCheck.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a0<T> implements t<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f96473c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final /* synthetic */ boolean f96474d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile t<T> f96475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f96476b = f96473c;

    private a0(t<T> provider) {
        this.f96475a = provider;
    }

    public static <T> t<T> a(t<T> provider) {
        if ((provider instanceof a0) || (provider instanceof g)) {
            return provider;
        }
        provider.getClass();
        return new a0(provider);
    }

    public static <P extends wb.c<T>, T> wb.c<T> b(P delegate) {
        return a(v.a(delegate));
    }

    @Override // wb.c, sb.c
    public T get() {
        T t10 = (T) this.f96476b;
        if (t10 != f96473c) {
            return t10;
        }
        t<T> tVar = this.f96475a;
        if (tVar == null) {
            return (T) this.f96476b;
        }
        T t11 = tVar.get();
        this.f96476b = t11;
        this.f96475a = null;
        return t11;
    }
}