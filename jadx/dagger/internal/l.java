package dagger.internal;

/* JADX INFO: compiled from: InstanceFactory.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l<T> implements h<T>, dagger.e<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l<Object> f96483b = new l<>(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f96484a;

    private l(T instance) {
        this.f96484a = instance;
    }

    public static <T> h<T> a(T instance) {
        s.c(instance, "instance cannot be null");
        return new l(instance);
    }

    public static <T> h<T> b(T instance) {
        return instance == null ? f96483b : new l(instance);
    }

    private static <T> l<T> c() {
        return (l<T>) f96483b;
    }

    @Override // wb.c, sb.c
    public T get() {
        return this.f96484a;
    }
}