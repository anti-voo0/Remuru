package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: Protobuf.java */
/* JADX INFO: loaded from: classes2.dex */
final class g3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final g3 f44861c = new g3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap<Class<?>, n3<?>> f44863b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o3 f44862a = new a2();

    private g3() {
    }

    public static g3 a() {
        return f44861c;
    }

    int b() {
        int iV = 0;
        for (n3<?> n3Var : this.f44863b.values()) {
            if (n3Var instanceof o2) {
                iV += ((o2) n3Var).v();
            }
        }
        return iV;
    }

    public <T> boolean c(T t10) {
        return j(t10).b(t10);
    }

    public <T> void d(T t10) {
        j(t10).c(t10);
    }

    public <T> void e(T t10, l3 l3Var) throws IOException {
        f(t10, l3Var, s0.d());
    }

    public <T> void f(T t10, l3 l3Var, s0 s0Var) throws IOException {
        j(t10).g(t10, l3Var, s0Var);
    }

    public n3<?> g(Class<?> cls, n3<?> n3Var) {
        p1.e(cls, "messageType");
        p1.e(n3Var, "schema");
        return this.f44863b.putIfAbsent(cls, n3Var);
    }

    public n3<?> h(Class<?> cls, n3<?> n3Var) {
        p1.e(cls, "messageType");
        p1.e(n3Var, "schema");
        return this.f44863b.put(cls, n3Var);
    }

    public <T> n3<T> i(Class<T> cls) {
        p1.e(cls, "messageType");
        n3<T> n3VarA = (n3) this.f44863b.get(cls);
        if (n3VarA == null) {
            n3VarA = this.f44862a.a(cls);
            n3<T> n3Var = (n3<T>) g(cls, n3VarA);
            if (n3Var != null) {
                return n3Var;
            }
        }
        return n3VarA;
    }

    public <T> n3<T> j(T t10) {
        return i(t10.getClass());
    }

    public <T> void k(T t10, w4 w4Var) throws IOException {
        j(t10).f(t10, w4Var);
    }
}