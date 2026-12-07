package dagger.internal;

/* JADX INFO: compiled from: Providers.java */
/* JADX INFO: loaded from: classes7.dex */
public final class v {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Providers.java */
    class a<T> implements t<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ wb.c f96494a;

        a(final wb.c val$provider) {
            this.f96494a = val$provider;
        }

        @Override // wb.c, sb.c
        public T get() {
            return (T) this.f96494a.get();
        }
    }

    private v() {
    }

    public static <T> t<T> a(final wb.c<T> provider) {
        provider.getClass();
        return provider instanceof t ? (t) provider : new a(provider);
    }
}