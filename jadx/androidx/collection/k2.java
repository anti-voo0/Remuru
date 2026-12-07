package androidx.collection;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: compiled from: ScatterMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\u0005\n\u0002\u0010\u001f\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u00020\t2\u0014\u0010\u0010\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R$\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR$\u0010#\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R&\u0010(\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010%0$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010'R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00010+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"Landroidx/collection/k2;", "K", "V", "Landroidx/collection/n1;", "", "Landroidx/collection/r2;", "parent", "<init>", "(Landroidx/collection/r2;)V", "", "clear", "()V", "key", "remove", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "from", "putAll", "(Ljava/util/Map;)V", "value", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "e", "Landroidx/collection/r2;", "Landroidx/collection/p1;", "f", "Landroidx/collection/p1;", "_entries", "Landroidx/collection/c2;", "g", "Landroidx/collection/c2;", "_keys", "Landroidx/collection/u2;", "h", "Landroidx/collection/u2;", "_values", "", "", "a", "()Ljava/util/Set;", "entries", "b", "keys", "", "d", "()Ljava/util/Collection;", "values", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableMapWrapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1787:1\n1#2:1788\n215#3,2:1789\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableMapWrapper\n*L\n1782#1:1789,2\n*E\n"})
final class k2<K, V> extends n1<K, V> implements Map<K, V>, KMutableMap {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final r2<K, V> f6038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private p1<K, V> f6039f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private c2<K, V> f6040g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private u2<K, V> f6041h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(@qd.l r2<K, V> parent) {
        super(parent);
        Intrinsics.p(parent, "parent");
        this.f6038e = parent;
    }

    @Override // androidx.collection.n1
    @qd.l
    public Set<Map.Entry<K, V>> a() {
        p1<K, V> p1Var = this.f6039f;
        if (p1Var != null) {
            return p1Var;
        }
        p1<K, V> p1Var2 = new p1<>(this.f6038e);
        this.f6039f = p1Var2;
        return p1Var2;
    }

    @Override // androidx.collection.n1
    @qd.l
    public Set<K> b() {
        c2<K, V> c2Var = this.f6040g;
        if (c2Var != null) {
            return c2Var;
        }
        c2<K, V> c2Var2 = new c2<>(this.f6038e);
        this.f6040g = c2Var2;
        return c2Var2;
    }

    @Override // androidx.collection.n1, java.util.Map
    public void clear() {
        this.f6038e.K();
    }

    @Override // androidx.collection.n1
    @qd.l
    public Collection<V> d() {
        u2<K, V> u2Var = this.f6041h;
        if (u2Var != null) {
            return u2Var;
        }
        u2<K, V> u2Var2 = new u2<>(this.f6038e);
        this.f6041h = u2Var2;
        return u2Var2;
    }

    @Override // androidx.collection.n1, java.util.Map
    @qd.m
    public V put(K k10, V v10) {
        return this.f6038e.f0(k10, v10);
    }

    @Override // androidx.collection.n1, java.util.Map
    public void putAll(@qd.l Map<? extends K, ? extends V> from) {
        Intrinsics.p(from, "from");
        for (Map.Entry<? extends K, ? extends V> entry : from.entrySet()) {
            this.f6038e.q0(entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.collection.n1, java.util.Map
    @qd.m
    public V remove(Object obj) {
        return this.f6038e.l0(obj);
    }
}