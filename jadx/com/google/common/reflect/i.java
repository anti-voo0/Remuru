package com.google.common.reflect;

import com.google.common.collect.f5;
import com.google.common.collect.g5;
import com.google.common.collect.n5;
import com.google.common.collect.o7;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: MutableTypeToInstanceMap.java */
/* JADX INFO: loaded from: classes4.dex */
@d
public final class i<B> extends f5<q<? extends B>, B> implements p<B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<q<? extends B>, B> f84695a = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MutableTypeToInstanceMap.java */
    static final class a<K, V> extends g5<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map.Entry<K, V> f84696a;

        /* JADX INFO: renamed from: com.google.common.reflect.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MutableTypeToInstanceMap.java */
        class C0899a extends n5<Map.Entry<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Set f84697a;

            C0899a(final Set val$entries) {
                this.f84697a = val$entries;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.n5, com.google.common.collect.u4
            /* JADX INFO: renamed from: b5 */
            public Set<Map.Entry<K, V>> P4() {
                return this.f84697a;
            }

            @Override // com.google.common.collect.u4, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return a.V4(super.iterator());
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

        private a(Map.Entry<K, V> delegate) {
            delegate.getClass();
            this.f84696a = delegate;
        }

        public static /* synthetic */ a T4(Map.Entry entry) {
            return new a(entry);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <K, V> Iterator<Map.Entry<K, V>> V4(Iterator<Map.Entry<K, V>> entries) {
            return o7.b0(entries, new h());
        }

        static <K, V> Set<Map.Entry<K, V>> W4(Set<Map.Entry<K, V>> entries) {
            return new C0899a(entries);
        }

        @Override // com.google.common.collect.g5, com.google.common.collect.l5
        /* JADX INFO: renamed from: O4 */
        protected Object P4() {
            return this.f84696a;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.g5
        public Map.Entry<K, V> P4() {
            return this.f84696a;
        }

        @Override // com.google.common.collect.g5, java.util.Map.Entry
        @k
        public V setValue(@k V value) {
            throw new UnsupportedOperationException();
        }
    }

    @tb.a
    private <T extends B> T a5(q<T> qVar) {
        return this.f84695a.get(qVar);
    }

    @tb.a
    private <T extends B> T b5(q<T> qVar, @k T t10) {
        return this.f84695a.put(qVar, t10);
    }

    @Override // com.google.common.reflect.p
    @tb.a
    public <T extends B> T B1(q<T> qVar) {
        qVar.U();
        return this.f84695a.get(qVar);
    }

    @Override // com.google.common.collect.f5, com.google.common.collect.l5
    /* JADX INFO: renamed from: O4 */
    protected Object P4() {
        return this.f84695a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.f5
    public Map<q<? extends B>, B> P4() {
        return this.f84695a;
    }

    @Override // com.google.common.reflect.p
    @tb.a
    @y5.a
    public <T extends B> T Q(Class<T> cls, @k T t10) {
        return this.f84695a.put(q.S(cls), t10);
    }

    @Deprecated
    @y5.a
    @tb.a
    @y5.e("Always throws UnsupportedOperationException")
    public B Z4(q<? extends B> key, @k B value) {
        throw new UnsupportedOperationException("Please use putInstance() instead.");
    }

    @Override // com.google.common.reflect.p
    @tb.a
    public <T extends B> T c0(Class<T> cls) {
        return this.f84695a.get(q.S(cls));
    }

    @Override // com.google.common.collect.f5, java.util.Map
    public Set<Map.Entry<q<? extends B>, B>> entrySet() {
        return new a.C0899a(super.entrySet());
    }

    @Override // com.google.common.reflect.p
    @tb.a
    @y5.a
    public <T extends B> T g4(q<T> qVar, @k T t10) {
        qVar.U();
        return this.f84695a.put(qVar, t10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.f5, java.util.Map, com.google.common.collect.w
    @Deprecated
    @y5.a
    @tb.a
    @y5.e("Always throws UnsupportedOperationException")
    public /* bridge */ /* synthetic */ Object put(Object key, @k Object value) {
        Z4((q) key, value);
        throw null;
    }

    @Override // com.google.common.collect.f5, java.util.Map, com.google.common.collect.w
    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public void putAll(Map<? extends q<? extends B>, ? extends B> map) {
        throw new UnsupportedOperationException("Please use putInstance() instead.");
    }
}