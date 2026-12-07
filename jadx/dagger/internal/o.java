package dagger.internal;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: MapBuilder.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<K, V> f96488a;

    private o(int size) {
        this.f96488a = d.d(size);
    }

    public static <K, V> o<K, V> b(int size) {
        return new o<>(size);
    }

    public Map<K, V> a() {
        return this.f96488a.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f96488a);
    }

    public o<K, V> c(K key, V value) {
        this.f96488a.put(key, value);
        return this;
    }

    public o<K, V> d(Map<K, V> map) {
        this.f96488a.putAll(map);
        return this;
    }
}