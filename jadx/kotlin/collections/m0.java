package kotlin.collections;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MapWithDefault.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010'\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003B>\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001a\u0010\u0011J\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001c\u0010\u0011J\u001a\u0010\u001d\u001a\u0004\u0018\u00018\u00012\u0006\u0010\t\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u0004\u0018\u00018\u00012\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b!\u0010\u001eJ%\u0010%\u001a\u00020$2\u0014\u0010#\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020$H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00028\u00012\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b)\u0010\u001eR&\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R/\u0010\n\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00028\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00101\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0014R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00028\u0000028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u00103R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00028\u0001058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R&\u0010:\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000109028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u00103¨\u0006;"}, d2 = {"Lkotlin/collections/m0;", "K", "V", "Lkotlin/collections/l0;", "", "map", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "key", "default", "<init>", "(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "isEmpty", "()Z", "containsKey", "value", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove", "", "from", "", "putAll", "(Ljava/util/Map;)V", "clear", "()V", "Q1", "a", "Ljava/util/Map;", "getMap", "()Ljava/util/Map;", "b", "Lkotlin/jvm/functions/Function1;", "c", "size", "", "()Ljava/util/Set;", "keys", "", "d", "()Ljava/util/Collection;", "values", "", "entries", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMapWithDefault.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapWithDefault.kt\nkotlin/collections/MutableMapWithDefaultImpl\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,111:1\n348#2,6:112\n*S KotlinDebug\n*F\n+ 1 MapWithDefault.kt\nkotlin/collections/MutableMapWithDefaultImpl\n*L\n108#1:112,6\n*E\n"})
final class m0<K, V> implements l0<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Map<K, V> f107975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function1<K, V> f107976b;

    /* JADX WARN: Multi-variable type inference failed */
    public m0(@qd.l Map<K, V> map, @qd.l Function1<? super K, ? extends V> function1) {
        Intrinsics.p(map, "map");
        Intrinsics.p(function1, "default");
        this.f107975a = map;
        this.f107976b = function1;
    }

    @Override // kotlin.collections.e0
    public V Q1(K k10) {
        Map<K, V> map = this.f107975a;
        V v10 = map.get(k10);
        return (v10 != null || map.containsKey(k10)) ? v10 : this.f107976b.invoke(k10);
    }

    @qd.l
    public Set<Map.Entry<K, V>> a() {
        return this.f107975a.entrySet();
    }

    @qd.l
    public Set<K> b() {
        return this.f107975a.keySet();
    }

    public int c() {
        return this.f107975a.size();
    }

    @Override // java.util.Map
    public void clear() {
        this.f107975a.clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f107975a.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.f107975a.containsValue(obj);
    }

    @qd.l
    public Collection<V> d() {
        return this.f107975a.values();
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return this.f107975a.entrySet();
    }

    @Override // java.util.Map
    public boolean equals(@qd.m Object obj) {
        return this.f107975a.equals(obj);
    }

    @Override // java.util.Map
    @qd.m
    public V get(Object obj) {
        return this.f107975a.get(obj);
    }

    @Override // kotlin.collections.l0, kotlin.collections.e0
    @qd.l
    public Map<K, V> getMap() {
        return this.f107975a;
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.f107975a.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f107975a.isEmpty();
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        return this.f107975a.keySet();
    }

    @Override // java.util.Map
    @qd.m
    public V put(K k10, V v10) {
        return this.f107975a.put(k10, v10);
    }

    @Override // java.util.Map
    public void putAll(@qd.l Map<? extends K, ? extends V> from) {
        Intrinsics.p(from, "from");
        this.f107975a.putAll(from);
    }

    @Override // java.util.Map
    @qd.m
    public V remove(Object obj) {
        return this.f107975a.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        return this.f107975a.size();
    }

    @qd.l
    public String toString() {
        return this.f107975a.toString();
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        return this.f107975a.values();
    }
}