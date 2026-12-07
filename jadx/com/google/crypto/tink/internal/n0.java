package com.google.crypto.tink.internal;

import com.google.crypto.tink.a1;
import com.google.crypto.tink.internal.k0;
import com.google.crypto.tink.internal.q;
import com.google.crypto.tink.o1;
import com.google.crypto.tink.proto.l5;
import com.google.crypto.tink.proto.q5;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: PrimitiveSet.java */
/* JADX INFO: loaded from: classes5.dex */
public final class n0<P> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<x5.a, List<c<P>>> f85996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<c<P>> f85997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c<P> f85998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class<P> f85999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u f86000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k0.b<x0, P> f86001f;

    /* JADX INFO: compiled from: PrimitiveSet.java */
    public static class b<P> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<P> f86002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<x5.a, List<c<P>>> f86003b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<c<P>> f86004c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c<P> f86005d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private u f86006e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private k0.b<x0, P> f86007f;

        public static /* synthetic */ Object a(x0 x0Var) throws GeneralSecurityException {
            throw new GeneralSecurityException("No PrimitiveConstructionFunction specified");
        }

        @y5.a
        private b<P> c(x0 key, q5.c protoKey, boolean asPrimary) throws GeneralSecurityException {
            if (this.f86003b == null) {
                throw new IllegalStateException("addEntry cannot be called after build");
            }
            if (protoKey.getStatus() != l5.ENABLED) {
                throw new GeneralSecurityException("only ENABLED key is allowed");
            }
            c<P> cVar = new c<>(x5.a.a(com.google.crypto.tink.q0.a(protoKey)), a1.f85207b, protoKey.E1(), key, asPrimary);
            n0.l(cVar, this.f86003b, this.f86004c);
            if (!asPrimary) {
                return this;
            }
            if (this.f86005d != null) {
                throw new IllegalStateException("you cannot set two primary primitives");
            }
            this.f86005d = cVar;
            return this;
        }

        @y5.a
        public b<P> b(x0 key, q5.c protoKey) throws GeneralSecurityException {
            c(key, protoKey, false);
            return this;
        }

        @y5.a
        public b<P> d(x0 key, q5.c protoKey) throws GeneralSecurityException {
            c(key, protoKey, true);
            return this;
        }

        @y5.a
        public b<P> e(k0.b<x0, P> primitiveConstructionFunction) {
            this.f86007f = primitiveConstructionFunction;
            return this;
        }

        public n0<P> f() throws GeneralSecurityException {
            Map<x5.a, List<c<P>>> map = this.f86003b;
            if (map == null) {
                throw new IllegalStateException("build cannot be called twice");
            }
            n0<P> n0Var = new n0<>(map, this.f86004c, this.f86005d, this.f86006e, this.f86007f, this.f86002a);
            this.f86003b = null;
            return n0Var;
        }

        @y5.a
        public b<P> g(u annotations) {
            if (this.f86003b == null) {
                throw new IllegalStateException("setAnnotations cannot be called after build");
            }
            this.f86006e = annotations;
            return this;
        }

        private b(Class<P> primitiveClass) {
            this.f86003b = new HashMap();
            this.f86004c = new ArrayList();
            this.f86007f = new o0();
            this.f86002a = primitiveClass;
            this.f86006e = u.f86039b;
        }
    }

    /* JADX INFO: compiled from: PrimitiveSet.java */
    public static final class c<P> implements q.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x5.a f86008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a1 f86009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f86010c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final x0 f86011d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f86012e;

        @Override // com.google.crypto.tink.internal.q.a
        public boolean a() {
            return this.f86012e;
        }

        final x5.a b() {
            return this.f86008a;
        }

        @tb.h
        public o1 c() {
            x0 x0Var = this.f86011d;
            if (x0Var == null) {
                return null;
            }
            return x0Var.c();
        }

        @Override // com.google.crypto.tink.internal.q.a
        public int getId() {
            return this.f86010c;
        }

        @Override // com.google.crypto.tink.internal.q.a
        public x0 getKey() {
            return this.f86011d;
        }

        @Override // com.google.crypto.tink.internal.q.a
        public a1 getStatus() {
            return this.f86009b;
        }

        private c(final x5.a outputPrefix, a1 status, int keyId, x0 key, boolean isPrimary) {
            this.f86008a = outputPrefix;
            this.f86009b = status;
            this.f86010c = keyId;
            this.f86011d = key;
            this.f86012e = isPrimary;
        }
    }

    /* JADX INFO: compiled from: PrimitiveSet.java */
    private class d implements q {
        private d() {
        }

        @Override // com.google.crypto.tink.internal.q
        public q.a a(int i10) {
            return (q.a) n0.this.f85997b.get(i10);
        }

        @Override // com.google.crypto.tink.internal.q
        public q.a b() {
            return n0.this.f85998c;
        }

        @Override // com.google.crypto.tink.internal.q
        public int size() {
            return n0.this.f85997b.size();
        }
    }

    public static <P> b<P> k(Class<P> primitiveClass) {
        return new b<>(primitiveClass);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <P> void l(c<P> entry, Map<x5.a, List<c<P>>> entries, List<c<P>> entriesInKeysetOrder) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(entry);
        List<c<P>> listPut = entries.put(entry.b(), Collections.unmodifiableList(arrayList));
        if (listPut != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(listPut);
            arrayList2.add(entry);
            entries.put(entry.b(), Collections.unmodifiableList(arrayList2));
        }
        entriesInKeysetOrder.add(entry);
    }

    Collection<List<c<P>>> d() {
        return this.f85996a.values();
    }

    List<c<P>> e() {
        return Collections.unmodifiableList(this.f85997b);
    }

    public u f() {
        return this.f86000e;
    }

    public q g() {
        return new d();
    }

    @tb.h
    c<P> h() {
        return this.f85998c;
    }

    public Class<P> i() {
        return this.f85999d;
    }

    public P j(q.a entry) throws GeneralSecurityException {
        return this.f86001f.a(entry.getKey());
    }

    private n0(Map<x5.a, List<c<P>>> entries, List<c<P>> entriesInKeysetOrder, c<P> primary, u annotations, k0.b<x0, P> primitiveConstructionFunction, Class<P> primitiveClass) {
        this.f85996a = entries;
        this.f85997b = entriesInKeysetOrder;
        this.f85998c = primary;
        this.f86001f = primitiveConstructionFunction;
        this.f85999d = primitiveClass;
        this.f86000e = annotations;
    }
}