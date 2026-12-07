package dagger.internal;

/* JADX INFO: compiled from: DoubleCheck.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g<T> implements t<T>, dagger.e<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f96479c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final /* synthetic */ boolean f96480d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile t<T> f96481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f96482b = f96479c;

    private g(t<T> provider) {
        this.f96481a = provider;
    }

    private synchronized Object a() {
        Object obj;
        obj = this.f96482b;
        if (obj == f96479c) {
            obj = this.f96481a.get();
            f(this.f96482b, obj);
            this.f96482b = obj;
            this.f96481a = null;
        }
        return obj;
    }

    public static <T> dagger.e<T> b(t<T> provider) {
        if (provider instanceof dagger.e) {
            return (dagger.e) provider;
        }
        provider.getClass();
        return new g(provider);
    }

    public static <P extends wb.c<T>, T> dagger.e<T> c(P provider) {
        return b(v.a(provider));
    }

    public static <T> t<T> d(t<T> delegate) {
        delegate.getClass();
        return delegate instanceof g ? delegate : new g(delegate);
    }

    @Deprecated
    public static <P extends wb.c<T>, T> wb.c<T> e(P delegate) {
        return d(v.a(delegate));
    }

    private static Object f(Object currentInstance, Object newInstance) {
        if (currentInstance == f96479c || currentInstance == newInstance) {
            return newInstance;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + currentInstance + " & " + newInstance + ". This is likely due to a circular dependency.");
    }

    @Override // wb.c, sb.c
    public T get() {
        T t10 = (T) this.f96482b;
        return t10 == f96479c ? (T) a() : t10;
    }
}