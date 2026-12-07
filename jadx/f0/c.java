package f0;

import androidx.compose.runtime.external.kotlinx.collections.immutable.e;
import androidx.compose.runtime.internal.y0;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ReadOnlyCollectionAdapters.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010&\n\u0002\b\u0005\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0006\b\u0001\u0010\u0002 \u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\fJ\u0018\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00028\u0001H\u0096\u0001¢\u0006\u0004\b\u0018\u0010\fJ\u001a\u0010\u0019\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0015\u001a\u00028\u0000H\u0096\u0003¢\u0006\u0004\b\u0019\u0010\u001aR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR \u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R \u0010(\u001a\b\u0012\u0004\u0012\u00028\u00010#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R,\u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010)0\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010!R\u0014\u0010-\u001a\u00020\r8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u000f¨\u0006."}, d2 = {"Lf0/c;", "K", "V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/d;", "", "impl", "<init>", "(Ljava/util/Map;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "isEmpty", "()Z", "key", "containsKey", "value", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "a", "Ljava/util/Map;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/e;", "b", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/e;", "f", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/e;", "keys", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/b;", "c", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/b;", "f0", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/b;", "values", "", "d", "q4", "entries", "size", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class c<K, V> implements androidx.compose.runtime.external.kotlinx.collections.immutable.d<K, V>, Map<K, V>, KMappedMarker {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f96592e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Map<K, V> f96593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final e<K> f96594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final androidx.compose.runtime.external.kotlinx.collections.immutable.b<V> f96595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final e<Map.Entry<K, V>> f96596d;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@l Map<K, ? extends V> map) {
        this.f96593a = map;
        this.f96594b = new d((Collection) map.keySet());
        this.f96595c = new a(map.values());
        this.f96596d = new d((Collection) map.entrySet());
    }

    public final e<Map.Entry<K, V>> a() {
        return this.f96596d;
    }

    public int b() {
        return this.f96593a.size();
    }

    public final e<K> c() {
        return this.f96594b;
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public V compute(K k10, BiFunction<? super K, ? super V, ? extends V> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public V computeIfAbsent(K k10, Function<? super K, ? extends V> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public V computeIfPresent(K k10, BiFunction<? super K, ? super V, ? extends V> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f96593a.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.f96593a.containsValue(obj);
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.b<V> d() {
        return this.f96595c;
    }

    @Override // java.util.Map
    public Set entrySet() {
        return this.f96596d;
    }

    @Override // java.util.Map
    public boolean equals(@m Object obj) {
        return this.f96593a.equals(obj);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.d
    @l
    public e<K> f() {
        return this.f96594b;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.d
    @l
    public androidx.compose.runtime.external.kotlinx.collections.immutable.b<V> f0() {
        return this.f96595c;
    }

    @Override // java.util.Map
    @m
    public V get(Object obj) {
        return this.f96593a.get(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.f96593a.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f96593a.isEmpty();
    }

    @Override // java.util.Map
    public Set keySet() {
        return this.f96594b;
    }

    @Override // java.util.Map
    public V merge(K k10, V v10, BiFunction<? super V, ? super V, ? extends V> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public V put(K k10, V v10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public V putIfAbsent(K k10, V v10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.d
    @l
    public e<Map.Entry<K, V>> q4() {
        return this.f96596d;
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public V replace(K k10, V v10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void replaceAll(BiFunction<? super K, ? super V, ? extends V> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.f96593a.size();
    }

    @l
    public String toString() {
        return this.f96593a.toString();
    }

    @Override // java.util.Map
    public Collection values() {
        return this.f96595c;
    }

    @Override // java.util.Map
    public boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean replace(K k10, V v10, V v11) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}