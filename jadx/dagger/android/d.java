package dagger.android;

/* JADX INFO: compiled from: AndroidInjector.java */
/* JADX INFO: loaded from: classes7.dex */
public interface d<T> {

    /* JADX INFO: compiled from: AndroidInjector.java */
    @Deprecated
    public static abstract class a<T> implements b<T> {
        public abstract d<T> a();

        @dagger.b
        public abstract void b(T instance);

        @Override // dagger.android.d.b
        public final d<T> create(T instance) {
            b(instance);
            return a();
        }
    }

    /* JADX INFO: compiled from: AndroidInjector.java */
    public interface b<T> {
        d<T> create(@dagger.b T instance);
    }

    void k(T instance);
}