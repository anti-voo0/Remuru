package dagger.internal;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: AbstractMapFactory.java */
/* JADX INFO: loaded from: classes7.dex */
abstract class a<K, V, V2> implements h<Map<K, V2>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<K, t<V>> f96471a;

    /* JADX INFO: renamed from: dagger.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMapFactory.java */
    public static abstract class AbstractC1047a<K, V, V2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final LinkedHashMap<K, t<V>> f96472a;

        AbstractC1047a(int size) {
            this.f96472a = d.d(size);
        }

        AbstractC1047a<K, V, V2> a(K key, t<V> providerOfValue) {
            LinkedHashMap<K, t<V>> linkedHashMap = this.f96472a;
            s.c(key, "key");
            s.c(providerOfValue, "provider");
            linkedHashMap.put(key, providerOfValue);
            return this;
        }

        AbstractC1047a<K, V, V2> b(t<Map<K, V2>> mapOfProviders) {
            if (mapOfProviders instanceof f) {
                return b(((f) mapOfProviders).a());
            }
            this.f96472a.putAll(((a) mapOfProviders).f96471a);
            return this;
        }
    }

    a(Map<K, t<V>> map) {
        this.f96471a = Collections.unmodifiableMap(map);
    }

    final Map<K, t<V>> b() {
        return this.f96471a;
    }
}