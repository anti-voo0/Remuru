package dagger.internal;

import dagger.internal.a;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: MapFactory.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p<K, V> extends dagger.internal.a<K, V, V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final t<Map<Object, Object>> f96489b = l.a(Collections.EMPTY_MAP);

    /* JADX INFO: compiled from: MapFactory.java */
    public static final class b<K, V> extends a.AbstractC1047a<K, V, V> {
        private b(int size) {
            super(size);
        }

        @Override // dagger.internal.a.AbstractC1047a
        public a.AbstractC1047a a(Object key, t providerOfValue) {
            super.a(key, providerOfValue);
            return this;
        }

        @Override // dagger.internal.a.AbstractC1047a
        public a.AbstractC1047a b(t mapFactory) {
            super.b(mapFactory);
            return this;
        }

        public p<K, V> c() {
            return new p<>(this.f96472a);
        }

        public b<K, V> d(K key, t<V> providerOfValue) {
            super.a(key, providerOfValue);
            return this;
        }

        @Deprecated
        public b<K, V> e(K key, wb.c<V> providerOfValue) {
            super.a(key, v.a(providerOfValue));
            return this;
        }

        public b<K, V> f(t<Map<K, V>> mapFactory) {
            super.b(mapFactory);
            return this;
        }

        @Deprecated
        public b<K, V> g(wb.c<Map<K, V>> mapFactory) {
            super.b(v.a(mapFactory));
            return this;
        }

        b(int i10, a aVar) {
            super(i10);
        }
    }

    private p(Map<K, t<V>> map) {
        super(map);
    }

    public static <K, V> b<K, V> c(int size) {
        return new b<>(size);
    }

    public static <K, V> t<Map<K, V>> d() {
        return (t<Map<K, V>>) f96489b;
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Map<K, V> get() {
        LinkedHashMap linkedHashMapD = d.d(b().size());
        for (Map.Entry<K, V> entry : b().entrySet()) {
            linkedHashMapD.put(entry.getKey(), ((t) entry.getValue()).get());
        }
        return Collections.unmodifiableMap(linkedHashMapD);
    }

    p(Map map, a aVar) {
        super(map);
    }
}