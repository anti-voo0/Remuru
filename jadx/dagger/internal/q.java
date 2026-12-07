package dagger.internal;

import dagger.internal.a;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: MapProviderFactory.java */
/* JADX INFO: loaded from: classes7.dex */
public final class q<K, V> extends dagger.internal.a<K, V, t<V>> implements dagger.e<Map<K, t<V>>> {

    /* JADX INFO: compiled from: MapProviderFactory.java */
    public static final class b<K, V> extends a.AbstractC1047a<K, V, t<V>> {

        /* JADX INFO: compiled from: MapProviderFactory.java */
        class a implements t<Map<K, t<V>>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ wb.c f96490a;

            a(final wb.c val$mapProviderFactory) {
                this.f96490a = val$mapProviderFactory;
            }

            @Override // wb.c, sb.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map<K, t<V>> get() {
                Map map = (Map) this.f96490a.get();
                if (map.isEmpty()) {
                    return Collections.EMPTY_MAP;
                }
                LinkedHashMap linkedHashMapD = d.d(map.size());
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    linkedHashMapD.put(entry.getKey(), v.a((wb.c) entry.getValue()));
                }
                return Collections.unmodifiableMap(linkedHashMapD);
            }
        }

        private b(int size) {
            super(size);
        }

        @Override // dagger.internal.a.AbstractC1047a
        public a.AbstractC1047a a(Object key, t providerOfValue) {
            super.a(key, providerOfValue);
            return this;
        }

        @Override // dagger.internal.a.AbstractC1047a
        public a.AbstractC1047a b(t mapProviderFactory) {
            super.b(mapProviderFactory);
            return this;
        }

        public q<K, V> c() {
            return new q<>(this.f96472a);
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

        public b<K, V> f(t<Map<K, t<V>>> mapProviderFactory) {
            super.b(mapProviderFactory);
            return this;
        }

        @Deprecated
        public b<K, V> g(final wb.c<Map<K, wb.c<V>>> mapProviderFactory) {
            super.b(new a(mapProviderFactory));
            return this;
        }

        b(int i10, a aVar) {
            super(i10);
        }
    }

    private q(Map<K, t<V>> contributingMap) {
        super(contributingMap);
    }

    public static <K, V> b<K, V> c(int size) {
        return new b<>(size);
    }

    public Map<K, t<V>> d() {
        return b();
    }

    @Override // wb.c, sb.c
    public Object get() {
        return b();
    }

    q(Map map, a aVar) {
        super(map);
    }
}