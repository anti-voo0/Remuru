package com.google.android.datatransport.runtime.dagger.internal;

/* JADX INFO: compiled from: InstanceFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d<T> implements c<T>, f5.d<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d<Object> f77488b = new d<>(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f77489a;

    private d(T t10) {
        this.f77489a = t10;
    }

    public static <T> c<T> a(T t10) {
        e.c(t10, "instance cannot be null");
        return new d(t10);
    }

    public static <T> c<T> b(T t10) {
        return t10 == null ? f77488b : new d(t10);
    }

    private static <T> d<T> c() {
        return (d<T>) f77488b;
    }

    @Override // wb.c, sb.c
    public T get() {
        return this.f77489a;
    }
}