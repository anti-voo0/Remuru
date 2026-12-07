package dagger.internal;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: LazyClassKeyMap.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n<V> implements Map<Class<?>, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, V> f96485a;

    /* JADX INFO: compiled from: LazyClassKeyMap.java */
    public static class a<V> implements h<Map<Class<?>, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        h<Map<String, V>> f96486a;

        private a(h<Map<String, V>> delegate) {
            this.f96486a = delegate;
        }

        public static <V> a<V> b(h<Map<String, V>> delegate) {
            return new a<>(delegate);
        }

        @Override // wb.c, sb.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<Class<?>, V> get() {
            return n.a(this.f96486a.get());
        }
    }

    /* JADX INFO: compiled from: LazyClassKeyMap.java */
    public static class b<V> implements h<Map<Class<?>, t<V>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        h<Map<String, t<V>>> f96487a;

        private b(h<Map<String, t<V>>> delegate) {
            this.f96487a = delegate;
        }

        public static <V> b<V> b(h<Map<String, t<V>>> delegate) {
            return new b<>(delegate);
        }

        @Override // wb.c, sb.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<Class<?>, t<V>> get() {
            return n.a(this.f96487a.get());
        }
    }

    private n(Map<String, V> delegate) {
        this.f96485a = delegate;
    }

    public static <V> Map<Class<?>, V> a(Map<String, V> delegate) {
        return new n(delegate);
    }

    public V b(Class<?> key, V value) {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }

    @Override // java.util.Map
    public boolean containsKey(Object key) {
        if (key instanceof Class) {
            return this.f96485a.containsKey(((Class) key).getName());
        }
        throw new IllegalArgumentException("Key must be a class");
    }

    @Override // java.util.Map
    public boolean containsValue(Object value) {
        return this.f96485a.containsValue(value);
    }

    @Override // java.util.Map
    public Set<Map.Entry<Class<?>, V>> entrySet() {
        throw new UnsupportedOperationException("Maps created with @LazyClassKey do not support usage of entrySet(). Consider @ClassKey instead.");
    }

    @Override // java.util.Map
    public V get(Object key) {
        if (key instanceof Class) {
            return this.f96485a.get(((Class) key).getName());
        }
        throw new IllegalArgumentException("Key must be a class");
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f96485a.isEmpty();
    }

    @Override // java.util.Map
    public Set<Class<?>> keySet() {
        throw new UnsupportedOperationException("Maps created with @LazyClassKey do not support usage of keySet(). Consider @ClassKey instead.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object put(Class<?> key, Object value) {
        b(key, value);
        throw null;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends Class<?>, ? extends V> map) {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }

    @Override // java.util.Map
    public V remove(Object key) {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }

    @Override // java.util.Map
    public int size() {
        return this.f96485a.size();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return this.f96485a.values();
    }
}