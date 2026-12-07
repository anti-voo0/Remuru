package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap;

import androidx.compose.runtime.external.kotlinx.collections.immutable.h;
import androidx.compose.runtime.internal.y0;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PersistentOrderedMapBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\u0003\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0010\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR(\u0010!\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001c8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001eR,\u0010*\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010%0$8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010,R&\u00101\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010/0.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u00100R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00028\u00000.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u00100R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00028\u0001038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u00104¨\u00066"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/d;", "K", "V", "Lkotlin/collections/AbstractMutableMap;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/h$a;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/c;", "map", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/c;)V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/h;", "build", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/h;", "key", "", "containsKey", "(Ljava/lang/Object;)Z", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "value", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "", "clear", "()V", "a", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/c;", "", "b", "Ljava/lang/Object;", "e", "()Ljava/lang/Object;", "firstKey", "c", "lastKey", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/f;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/a;", "d", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/f;", "g", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/f;", "hashMapBuilder", "", "()I", "size", "", "", "()Ljava/util/Set;", "entries", "keys", "", "()Ljava/util/Collection;", "values", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class d<K, V> extends AbstractMutableMap<K, V> implements h.a<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f30371e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private c<K, V> f30372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private Object f30373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private Object f30374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.f<K, a<V>> f30375d;

    public d(@qd.l c<K, V> cVar) {
        this.f30372a = cVar;
        this.f30373b = cVar.q();
        this.f30374c = this.f30372a.s();
        this.f30375d = this.f30372a.r().builder();
    }

    @Override // kotlin.collections.AbstractMutableMap
    @qd.l
    public Set<Map.Entry<K, V>> a() {
        return new e(this);
    }

    @Override // kotlin.collections.AbstractMutableMap
    @qd.l
    public Set<K> b() {
        return new g(this);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.h.a
    @qd.l
    /* JADX INFO: renamed from: build */
    public androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, V> build2() {
        c<K, V> cVar;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.d<K, a<V>> dVarBuild = this.f30375d.build2();
        if (dVarBuild == this.f30372a.r()) {
            this.f30372a.q();
            this.f30372a.s();
            cVar = this.f30372a;
        } else {
            cVar = new c<>(this.f30373b, this.f30374c, dVarBuild);
        }
        this.f30372a = cVar;
        return cVar;
    }

    @Override // kotlin.collections.AbstractMutableMap
    public int c() {
        return this.f30375d.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f30375d.clear();
        i0.c cVar = i0.c.f98396a;
        this.f30373b = cVar;
        this.f30374c = cVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.f30375d.containsKey(obj);
    }

    @Override // kotlin.collections.AbstractMutableMap
    @qd.l
    public Collection<V> d() {
        return new j(this);
    }

    @qd.m
    public final Object e() {
        return this.f30373b;
    }

    @qd.l
    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.f<K, a<V>> g() {
        return this.f30375d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @qd.m
    public V get(Object obj) {
        a<V> aVar = this.f30375d.get(obj);
        if (aVar != null) {
            return aVar.e();
        }
        return null;
    }

    @Override // kotlin.collections.AbstractMutableMap, java.util.AbstractMap, java.util.Map
    @qd.m
    public V put(K k10, V v10) {
        a<V> aVar = this.f30375d.get(k10);
        if (aVar != null) {
            if (aVar.e() == v10) {
                return v10;
            }
            this.f30375d.put(k10, aVar.h(v10));
            return aVar.e();
        }
        if (isEmpty()) {
            this.f30373b = k10;
            this.f30374c = k10;
            this.f30375d.put(k10, new a<>(v10));
            return null;
        }
        Object obj = this.f30374c;
        a<V> aVar2 = this.f30375d.get(obj);
        Intrinsics.m(aVar2);
        a<V> aVar3 = aVar2;
        aVar3.a();
        this.f30375d.put((K) obj, aVar3.f(k10));
        this.f30375d.put(k10, new a<>(v10, obj));
        this.f30374c = k10;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @qd.m
    public V remove(Object obj) {
        a<V> aVarRemove = this.f30375d.remove(obj);
        if (aVarRemove == null) {
            return null;
        }
        if (aVarRemove.b()) {
            a<V> aVar = this.f30375d.get(aVarRemove.d());
            Intrinsics.m(aVar);
            this.f30375d.put((K) aVarRemove.d(), aVar.f(aVarRemove.c()));
        } else {
            this.f30373b = aVarRemove.c();
        }
        if (aVarRemove.a()) {
            a<V> aVar2 = this.f30375d.get(aVarRemove.c());
            Intrinsics.m(aVar2);
            this.f30375d.put((K) aVarRemove.c(), aVar2.g(aVarRemove.d()));
        } else {
            this.f30374c = aVarRemove.d();
        }
        return aVarRemove.e();
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        a<V> aVar = this.f30375d.get(obj);
        if (aVar == null || !Intrinsics.g(aVar.e(), obj2)) {
            return false;
        }
        remove(obj);
        return true;
    }
}