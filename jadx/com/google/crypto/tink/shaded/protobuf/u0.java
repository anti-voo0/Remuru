package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.k1;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ExtensionRegistryLite.java */
/* JADX INFO: loaded from: classes5.dex */
public class u0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f87150b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile u0 f87152d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<b, k1.h<?, ?>> f87154a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f87151c = "com.google.crypto.tink.shaded.protobuf.Extension";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final u0 f87153e = new u0(true);

    /* JADX INFO: compiled from: ExtensionRegistryLite.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Class<?> f87155a = a();

        private a() {
        }

        static Class<?> a() {
            try {
                return Class.forName("com.google.crypto.tink.shaded.protobuf.Extension");
            } catch (ClassNotFoundException unused) {
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: ExtensionRegistryLite.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f87156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f87157b;

        b(final Object object, final int number) {
            this.f87156a = object;
            this.f87157b = number;
        }

        public boolean equals(final Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f87156a == bVar.f87156a && this.f87157b == bVar.f87157b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f87156a) * 65535) + this.f87157b;
        }
    }

    u0() {
        this.f87154a = new HashMap();
    }

    public static u0 d() {
        u0 u0VarB;
        if (i3.f86854d) {
            return f87153e;
        }
        u0 u0Var = f87152d;
        if (u0Var != null) {
            return u0Var;
        }
        synchronized (u0.class) {
            try {
                u0VarB = f87152d;
                if (u0VarB == null) {
                    u0VarB = t0.b();
                    f87152d = u0VarB;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return u0VarB;
    }

    public static boolean f() {
        return f87150b;
    }

    public static u0 g() {
        return i3.f86854d ? new u0() : t0.a();
    }

    public static void h(boolean isEagerlyParse) {
        f87150b = isEagerlyParse;
    }

    public final void a(s0<?, ?> extension) {
        if (k1.h.class.isAssignableFrom(extension.getClass())) {
            b((k1.h) extension);
        }
        if (i3.f86854d || !t0.d(this)) {
            return;
        }
        try {
            getClass().getMethod("add", a.f87155a).invoke(this, extension);
        } catch (Exception e10) {
            throw new IllegalArgumentException(String.format("Could not invoke ExtensionRegistry#add for %s", extension), e10);
        }
    }

    public final void b(final k1.h<?, ?> extension) {
        this.f87154a.put(new b(extension.h(), extension.d()), extension);
    }

    public <ContainingType extends o2> k1.h<ContainingType, ?> c(final ContainingType containingTypeDefaultInstance, final int fieldNumber) {
        return (k1.h) this.f87154a.get(new b(containingTypeDefaultInstance, fieldNumber));
    }

    public u0 e() {
        return new u0(this);
    }

    u0(u0 other) {
        if (other == f87153e) {
            this.f87154a = Collections.EMPTY_MAP;
        } else {
            this.f87154a = Collections.unmodifiableMap(other.f87154a);
        }
    }

    u0(boolean empty) {
        this.f87154a = Collections.EMPTY_MAP;
    }
}