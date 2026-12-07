package com.google.common.collect;

import com.google.common.collect.m6;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: compiled from: ImmutableClassToInstanceMap.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
@y5.j(containerOf = {"B"})
public final class f6<B> extends f5<Class<? extends B>, B> implements a0<B>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f6<Object> f82593b = new f6<>(m9.f82982o);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m6<Class<? extends B>, B> f82594a;

    /* JADX INFO: compiled from: ImmutableClassToInstanceMap.java */
    public static final class b<B> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m6.b<Class<? extends B>, B> f82595a = new m6.b<>();

        private static <T> T b(Class<T> cls, Object obj) {
            return (T) com.google.common.primitives.q.f(cls).cast(obj);
        }

        public f6<B> a() {
            m6<Class<? extends B>, B> m6VarD = this.f82595a.d();
            return m6VarD.isEmpty() ? f6.b5() : new f6<>(m6VarD);
        }

        @y5.a
        public <T extends B> b<B> c(Class<T> key, T value) {
            this.f82595a.i(key, value);
            return this;
        }

        @y5.a
        public <T extends B> b<B> d(Map<? extends Class<? extends T>, ? extends T> map) {
            for (Map.Entry<? extends Class<? extends T>, ? extends T> entry : map.entrySet()) {
                Class key = entry.getKey();
                T value = entry.getValue();
                this.f82595a.i((Class<? extends B>) key, (B) b(key, value));
            }
            return this;
        }
    }

    public static <B> b<B> Z4() {
        return new b<>();
    }

    public static <B, S extends B> f6<B> a5(Map<? extends Class<? extends S>, ? extends S> map) {
        if (map instanceof f6) {
            return (f6) map;
        }
        b bVar = new b();
        bVar.d(map);
        return bVar.a();
    }

    public static <B> f6<B> b5() {
        return (f6<B>) f82593b;
    }

    public static <B, T extends B> f6<B> c5(Class<T> type, T value) {
        return new f6<>(m6.s(type, value));
    }

    @Override // com.google.common.collect.f5, com.google.common.collect.l5
    /* JADX INFO: renamed from: O4 */
    protected Object P4() {
        return this.f82594a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.f5
    public Map<Class<? extends B>, B> P4() {
        return this.f82594a;
    }

    @Override // com.google.common.collect.a0
    @Deprecated
    @y5.a
    @tb.a
    @y5.e("Always throws UnsupportedOperationException")
    public <T extends B> T Q(Class<T> type, T value) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.a0
    @tb.a
    public <T extends B> T c0(Class<T> cls) {
        m6<Class<? extends B>, B> m6Var = this.f82594a;
        cls.getClass();
        return m6Var.get(cls);
    }

    Object d5() {
        return isEmpty() ? f82593b : this;
    }

    private f6(m6<Class<? extends B>, B> delegate) {
        this.f82594a = delegate;
    }
}