package dagger.internal;

/* JADX INFO: compiled from: ProviderOfLazy.java */
/* JADX INFO: loaded from: classes7.dex */
public final class u<T> implements t<dagger.e<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final /* synthetic */ boolean f96492b = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<T> f96493a;

    private u(t<T> provider) {
        this.f96493a = provider;
    }

    public static <T> t<dagger.e<T>> a(t<T> provider) {
        provider.getClass();
        return new u(provider);
    }

    @Deprecated
    public static <T> t<dagger.e<T>> b(wb.c<T> provider) {
        return new u(v.a(provider));
    }

    public dagger.e<T> c() {
        return g.b(this.f96493a);
    }

    @Override // wb.c, sb.c
    public Object get() {
        return g.b(this.f96493a);
    }
}