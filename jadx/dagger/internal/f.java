package dagger.internal;

/* JADX INFO: compiled from: DelegateFactory.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f<T> implements h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private t<T> f96478a;

    public static <T> void b(t<T> delegateFactory, t<T> delegate) {
        d((f) delegateFactory, delegate);
    }

    @Deprecated
    public static <T> void c(wb.c<T> delegateFactory, wb.c<T> delegate) {
        d((f) delegateFactory, v.a(delegate));
    }

    private static <T> void d(f<T> delegateFactory, t<T> delegate) {
        delegate.getClass();
        if (((f) delegateFactory).f96478a != null) {
            throw new IllegalStateException();
        }
        ((f) delegateFactory).f96478a = delegate;
    }

    t<T> a() {
        t<T> tVar = this.f96478a;
        tVar.getClass();
        return tVar;
    }

    @Deprecated
    public void e(t<T> delegate) {
        d(this, delegate);
    }

    @Deprecated
    public void f(wb.c<T> delegate) {
        d(this, v.a(delegate));
    }

    @Override // wb.c, sb.c
    public T get() {
        t<T> tVar = this.f96478a;
        if (tVar != null) {
            return tVar.get();
        }
        throw new IllegalStateException();
    }
}