package org.jsoup.internal;

import java.lang.ref.SoftReference;
import java.util.ArrayDeque;
import java.util.function.Supplier;

/* JADX INFO: compiled from: SoftPool.java */
/* JADX INFO: loaded from: classes7.dex */
public class q<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f116863c = 12;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ThreadLocal<SoftReference<ArrayDeque<T>>> f116864a = ThreadLocal.withInitial(new p());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Supplier<T> f116865b;

    public q(Supplier<T> supplier) {
        this.f116865b = supplier;
    }

    public static /* synthetic */ SoftReference a() {
        return new SoftReference(new ArrayDeque());
    }

    public T b() {
        ArrayDeque<T> arrayDequeC = c();
        return !arrayDequeC.isEmpty() ? arrayDequeC.pop() : this.f116865b.get();
    }

    ArrayDeque<T> c() {
        ArrayDeque<T> arrayDeque = this.f116864a.get().get();
        if (arrayDeque != null) {
            return arrayDeque;
        }
        ArrayDeque<T> arrayDeque2 = new ArrayDeque<>();
        this.f116864a.set(new SoftReference<>(arrayDeque2));
        return arrayDeque2;
    }

    public void d(T t10) {
        ArrayDeque<T> arrayDequeC = c();
        if (arrayDequeC.size() < 12) {
            arrayDequeC.push(t10);
        }
    }
}