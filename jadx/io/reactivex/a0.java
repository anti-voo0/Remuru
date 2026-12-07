package io.reactivex;

/* JADX INFO: compiled from: Notification.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a0<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final a0<Object> f98583b = new a0<>(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f98584a;

    private a0(Object obj) {
        this.f98584a = obj;
    }

    @pb.f
    public static <T> a0<T> a() {
        return (a0<T>) f98583b;
    }

    @pb.f
    public static <T> a0<T> b(@pb.f Throwable th) {
        io.reactivex.internal.functions.b.g(th, "error is null");
        return new a0<>(io.reactivex.internal.util.q.g(th));
    }

    @pb.f
    public static <T> a0<T> c(@pb.f T t10) {
        io.reactivex.internal.functions.b.g(t10, "value is null");
        return new a0<>(t10);
    }

    @pb.g
    public Throwable d() {
        Object obj = this.f98584a;
        if (io.reactivex.internal.util.q.n(obj)) {
            return io.reactivex.internal.util.q.i(obj);
        }
        return null;
    }

    @pb.g
    public T e() {
        Object obj = this.f98584a;
        if (obj == null || io.reactivex.internal.util.q.n(obj)) {
            return null;
        }
        return (T) this.f98584a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a0) {
            return io.reactivex.internal.functions.b.c(this.f98584a, ((a0) obj).f98584a);
        }
        return false;
    }

    public boolean f() {
        return this.f98584a == null;
    }

    public boolean g() {
        return io.reactivex.internal.util.q.n(this.f98584a);
    }

    public boolean h() {
        Object obj = this.f98584a;
        return (obj == null || io.reactivex.internal.util.q.n(obj)) ? false : true;
    }

    public int hashCode() {
        Object obj = this.f98584a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public String toString() {
        Object obj = this.f98584a;
        if (obj == null) {
            return "OnCompleteNotification";
        }
        if (!io.reactivex.internal.util.q.n(obj)) {
            return androidx.camera.core.impl.d.a(new StringBuilder("OnNextNotification["), this.f98584a, "]");
        }
        return "OnErrorNotification[" + io.reactivex.internal.util.q.i(obj) + "]";
    }
}