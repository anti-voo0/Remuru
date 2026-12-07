package com.google.common.reflect;

import com.google.common.collect.f5;
import com.google.common.collect.m6;
import java.util.Map;

/* JADX INFO: compiled from: ImmutableTypeToInstanceMap.java */
/* JADX INFO: loaded from: classes4.dex */
@d
public final class f<B> extends f5<q<? extends B>, B> implements p<B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m6<q<? extends B>, B> f84688a;

    /* JADX INFO: compiled from: ImmutableTypeToInstanceMap.java */
    public static final class b<B> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m6.b<q<? extends B>, B> f84689a;

        public f<B> a() {
            return new f<>(this.f84689a.d());
        }

        @y5.a
        public <T extends B> b<B> b(q<T> key, T value) {
            m6.b<q<? extends B>, B> bVar = this.f84689a;
            key.U();
            bVar.i(key, value);
            return this;
        }

        @y5.a
        public <T extends B> b<B> c(Class<T> key, T value) {
            this.f84689a.i(q.S(key), value);
            return this;
        }

        private b() {
            this.f84689a = new m6.b<>();
        }
    }

    public static <B> b<B> Z4() {
        return new b<>();
    }

    public static <B> f<B> a5() {
        return new f<>(m6.r());
    }

    @tb.a
    private <T extends B> T c5(q<T> qVar) {
        return (T) this.f84688a.get(qVar);
    }

    @Override // com.google.common.reflect.p
    @tb.a
    public <T extends B> T B1(q<T> qVar) {
        qVar.U();
        return (T) this.f84688a.get(qVar);
    }

    @Override // com.google.common.collect.f5, com.google.common.collect.l5
    /* JADX INFO: renamed from: O4 */
    protected Object P4() {
        return this.f84688a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.f5
    public Map<q<? extends B>, B> P4() {
        return this.f84688a;
    }

    @Override // com.google.common.reflect.p
    @Deprecated
    @y5.a
    @tb.a
    @y5.e("Always throws UnsupportedOperationException")
    public <T extends B> T Q(Class<T> type, T value) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.a
    @tb.a
    @y5.e("Always throws UnsupportedOperationException")
    public B b5(q<? extends B> key, B value) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.reflect.p
    @tb.a
    public <T extends B> T c0(Class<T> cls) {
        return (T) this.f84688a.get(q.S(cls));
    }

    @Override // com.google.common.reflect.p
    @Deprecated
    @y5.a
    @tb.a
    @y5.e("Always throws UnsupportedOperationException")
    public <T extends B> T g4(q<T> type, T value) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.f5, java.util.Map, com.google.common.collect.w
    @Deprecated
    @y5.a
    @tb.a
    @y5.e("Always throws UnsupportedOperationException")
    public Object put(Object key, Object value) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.f5, java.util.Map, com.google.common.collect.w
    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public void putAll(Map<? extends q<? extends B>, ? extends B> map) {
        throw new UnsupportedOperationException();
    }

    private f(m6<q<? extends B>, B> delegate) {
        this.f84688a = delegate;
    }
}