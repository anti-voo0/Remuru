package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.i1;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ExtensionRegistryLite.java */
/* JADX INFO: loaded from: classes2.dex */
public class s0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f45114b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f45115c = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile s0 f45118f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<a, i1.h<?, ?>> f45120a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f45116d = "androidx.datastore.preferences.protobuf.Extension";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Class<?> f45117e = h();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final s0 f45119g = new s0(true);

    /* JADX INFO: compiled from: ExtensionRegistryLite.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f45121a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f45122b;

        a(Object obj, int i10) {
            this.f45121a = obj;
            this.f45122b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f45121a == aVar.f45121a && this.f45122b == aVar.f45122b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f45121a) * 65535) + this.f45122b;
        }
    }

    s0() {
        this.f45120a = new HashMap();
    }

    public static s0 d() {
        s0 s0VarB;
        s0 s0Var = f45118f;
        if (s0Var != null) {
            return s0Var;
        }
        synchronized (s0.class) {
            try {
                s0VarB = f45118f;
                if (s0VarB == null) {
                    s0VarB = f45115c ? r0.b() : f45119g;
                    f45118f = s0VarB;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return s0VarB;
    }

    public static boolean f() {
        return f45114b;
    }

    public static s0 g() {
        return f45115c ? r0.a() : new s0();
    }

    static Class<?> h() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.Extension");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static void i(boolean z10) {
        f45114b = z10;
    }

    public final void a(q0<?, ?> q0Var) {
        if (i1.h.class.isAssignableFrom(q0Var.getClass())) {
            b((i1.h) q0Var);
        }
        if (f45115c && r0.d(this)) {
            try {
                getClass().getMethod("add", f45117e).invoke(this, q0Var);
            } catch (Exception e10) {
                throw new IllegalArgumentException(String.format("Could not invoke ExtensionRegistry#add for %s", q0Var), e10);
            }
        }
    }

    public final void b(i1.h<?, ?> hVar) {
        this.f45120a.put(new a(hVar.h(), hVar.d()), hVar);
    }

    public <ContainingType extends i2> i1.h<ContainingType, ?> c(ContainingType containingtype, int i10) {
        return (i1.h) this.f45120a.get(new a(containingtype, i10));
    }

    public s0 e() {
        return new s0(this);
    }

    s0(s0 s0Var) {
        if (s0Var == f45119g) {
            this.f45120a = Collections.EMPTY_MAP;
        } else {
            this.f45120a = Collections.unmodifiableMap(s0Var.f45120a);
        }
    }

    s0(boolean z10) {
        this.f45120a = Collections.EMPTY_MAP;
    }
}