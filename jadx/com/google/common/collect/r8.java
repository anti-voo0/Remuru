package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: MutableClassToInstanceMap.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
@com.google.common.annotations.d
public final class r8<B> extends f5<Class<? extends B>, B> implements a0<B>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<? extends B>, B> f83277a;

    /* JADX INFO: compiled from: MutableClassToInstanceMap.java */
    class a extends g5<Class<? extends B>, B> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map.Entry f83278a;

        a(final Map.Entry val$entry) {
            this.f83278a = val$entry;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.g5, com.google.common.collect.l5
        public Map.Entry<Class<? extends B>, B> P4() {
            return this.f83278a;
        }

        @Override // com.google.common.collect.g5, java.util.Map.Entry
        @a9
        public B setValue(@a9 B b10) {
            r8.b5((Class) getKey(), b10);
            return (B) super.setValue(b10);
        }
    }

    /* JADX INFO: compiled from: MutableClassToInstanceMap.java */
    class b extends n5<Map.Entry<Class<? extends B>, B>> {

        /* JADX INFO: compiled from: MutableClassToInstanceMap.java */
        class a extends db<Map.Entry<Class<? extends B>, B>, Map.Entry<Class<? extends B>, B>> {
            a(Iterator backingIterator) {
                super(backingIterator);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.db
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<Class<? extends B>, B> a(Map.Entry<Class<? extends B>, B> from) {
                return new a(from);
            }
        }

        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.n5, com.google.common.collect.u4
        /* JADX INFO: renamed from: b5 */
        public Set<Map.Entry<Class<? extends B>, B>> P4() {
            return r8.this.P4().entrySet();
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<Class<? extends B>, B>> iterator() {
            return new a(P4().iterator());
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return Y4();
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) Z4(tArr);
        }
    }

    /* JADX INFO: compiled from: MutableClassToInstanceMap.java */
    private static final class c<B> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f83281b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<Class<? extends B>, B> f83282a;

        c(Map<Class<? extends B>, B> backingMap) {
            this.f83282a = backingMap;
        }

        Object a() {
            return r8.e5(this.f83282a);
        }
    }

    private r8(Map<Class<? extends B>, B> delegate) {
        delegate.getClass();
        this.f83277a = delegate;
    }

    static Map.Entry a5(Map.Entry entry) {
        return new a(entry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @tb.a
    @y5.a
    public static <T> T b5(Class<T> cls, @tb.a Object obj) {
        return (T) com.google.common.primitives.q.f(cls).cast(obj);
    }

    private static <B> Map.Entry<Class<? extends B>, B> c5(final Map.Entry<Class<? extends B>, B> entry) {
        return new a(entry);
    }

    public static <B> r8<B> d5() {
        return new r8<>(new HashMap());
    }

    public static <B> r8<B> e5(Map<Class<? extends B>, B> backingMap) {
        return new r8<>(backingMap);
    }

    private void g5(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    private Object h5() {
        return new c(this.f83277a);
    }

    @Override // com.google.common.collect.f5, com.google.common.collect.l5
    /* JADX INFO: renamed from: O4 */
    protected Object P4() {
        return this.f83277a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.f5
    public Map<Class<? extends B>, B> P4() {
        return this.f83277a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.a0
    @tb.a
    @y5.a
    public <T extends B> T Q(Class<T> cls, @a9 T t10) {
        return (T) com.google.common.primitives.q.f(cls).cast(put(cls, t10));
    }

    @Override // com.google.common.collect.a0
    @tb.a
    public <T extends B> T c0(Class<T> cls) {
        return (T) b5(cls, get(cls));
    }

    @Override // com.google.common.collect.f5, java.util.Map
    public Set<Map.Entry<Class<? extends B>, B>> entrySet() {
        return new b();
    }

    @Override // com.google.common.collect.f5, java.util.Map, com.google.common.collect.w
    @tb.a
    @y5.a
    /* JADX INFO: renamed from: f5, reason: merged with bridge method [inline-methods] */
    public B put(Class<? extends B> cls, @a9 B b10) {
        b5(cls, b10);
        return (B) super.put(cls, b10);
    }

    @Override // com.google.common.collect.f5, java.util.Map, com.google.common.collect.w
    public void putAll(Map<? extends Class<? extends B>, ? extends B> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            b5((Class) entry.getKey(), entry.getValue());
        }
        super.putAll(linkedHashMap);
    }
}