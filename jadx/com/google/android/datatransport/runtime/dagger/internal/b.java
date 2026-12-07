package com.google.android.datatransport.runtime.dagger.internal;

/* JADX INFO: compiled from: DoubleCheck.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b<T> implements wb.c<T>, f5.d<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f77484c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final /* synthetic */ boolean f77485d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile wb.c<T> f77486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f77487b = f77484c;

    private b(wb.c<T> cVar) {
        this.f77486a = cVar;
    }

    public static <P extends wb.c<T>, T> f5.d<T> a(P p10) {
        if (p10 instanceof f5.d) {
            return (f5.d) p10;
        }
        p10.getClass();
        return new b(p10);
    }

    public static <P extends wb.c<T>, T> wb.c<T> b(P p10) {
        p10.getClass();
        return p10 instanceof b ? p10 : new b(p10);
    }

    private static Object c(Object obj, Object obj2) {
        if (obj == f77484c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // wb.c, sb.c
    public T get() {
        T t10;
        T t11 = (T) this.f77487b;
        Object obj = f77484c;
        if (t11 != obj) {
            return t11;
        }
        synchronized (this) {
            try {
                t10 = (T) this.f77487b;
                if (t10 == obj) {
                    t10 = this.f77486a.get();
                    c(this.f77487b, t10);
                    this.f77487b = t10;
                    this.f77486a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t10;
    }
}