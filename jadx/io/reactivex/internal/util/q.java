package io.reactivex.internal.util;

import io.reactivex.i0;
import java.io.Serializable;

/* JADX INFO: compiled from: NotificationLite.java */
/* JADX INFO: loaded from: classes7.dex */
public enum q {
    COMPLETE;

    /* JADX INFO: compiled from: NotificationLite.java */
    static final class a implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f103360b = -7482590109178395495L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.disposables.c f103361a;

        a(io.reactivex.disposables.c cVar) {
            this.f103361a = cVar;
        }

        public String toString() {
            return "NotificationLite.Disposable[" + this.f103361a + "]";
        }
    }

    /* JADX INFO: compiled from: NotificationLite.java */
    static final class b implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f103362b = -8759979445933046293L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f103363a;

        b(Throwable th) {
            this.f103363a = th;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return io.reactivex.internal.functions.b.c(this.f103363a, ((b) obj).f103363a);
            }
            return false;
        }

        public int hashCode() {
            return this.f103363a.hashCode();
        }

        public String toString() {
            return "NotificationLite.Error[" + this.f103363a + "]";
        }
    }

    /* JADX INFO: compiled from: NotificationLite.java */
    static final class c implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f103364b = -1322257508628817540L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.w f103365a;

        c(org.reactivestreams.w wVar) {
            this.f103365a = wVar;
        }

        public String toString() {
            return "NotificationLite.Subscription[" + this.f103365a + "]";
        }
    }

    public static <T> boolean a(Object obj, i0<? super T> i0Var) {
        if (obj == COMPLETE) {
            i0Var.onComplete();
            return true;
        }
        if (obj instanceof b) {
            i0Var.onError(((b) obj).f103363a);
            return true;
        }
        i0Var.onNext(obj);
        return false;
    }

    public static <T> boolean b(Object obj, org.reactivestreams.v<? super T> vVar) {
        if (obj == COMPLETE) {
            vVar.onComplete();
            return true;
        }
        if (obj instanceof b) {
            vVar.onError(((b) obj).f103363a);
            return true;
        }
        vVar.onNext(obj);
        return false;
    }

    public static <T> boolean c(Object obj, i0<? super T> i0Var) {
        if (obj == COMPLETE) {
            i0Var.onComplete();
            return true;
        }
        if (obj instanceof b) {
            i0Var.onError(((b) obj).f103363a);
            return true;
        }
        if (obj instanceof a) {
            i0Var.onSubscribe(((a) obj).f103361a);
            return false;
        }
        i0Var.onNext(obj);
        return false;
    }

    public static <T> boolean d(Object obj, org.reactivestreams.v<? super T> vVar) {
        if (obj == COMPLETE) {
            vVar.onComplete();
            return true;
        }
        if (obj instanceof b) {
            vVar.onError(((b) obj).f103363a);
            return true;
        }
        if (obj instanceof c) {
            vVar.onSubscribe(((c) obj).f103365a);
            return false;
        }
        vVar.onNext(obj);
        return false;
    }

    public static Object e() {
        return COMPLETE;
    }

    public static Object f(io.reactivex.disposables.c cVar) {
        return new a(cVar);
    }

    public static Object g(Throwable th) {
        return new b(th);
    }

    public static io.reactivex.disposables.c h(Object obj) {
        return ((a) obj).f103361a;
    }

    public static Throwable i(Object obj) {
        return ((b) obj).f103363a;
    }

    public static org.reactivestreams.w j(Object obj) {
        return ((c) obj).f103365a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T k(Object obj) {
        return obj;
    }

    public static boolean l(Object obj) {
        return obj == COMPLETE;
    }

    public static boolean m(Object obj) {
        return obj instanceof a;
    }

    public static boolean n(Object obj) {
        return obj instanceof b;
    }

    public static boolean o(Object obj) {
        return obj instanceof c;
    }

    public static <T> Object p(T t10) {
        return t10;
    }

    public static Object q(org.reactivestreams.w wVar) {
        return new c(wVar);
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }
}