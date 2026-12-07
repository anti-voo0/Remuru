package androidx.collection;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: compiled from: ScatterMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003B/\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00028\u00012\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0015\u001a\u0004\b\u000f\u0010\u0016R\u001a\u0010\u001a\u001a\u00028\u00008VX\u0096\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\u00028\u00018VX\u0096\u0004¢\u0006\f\u0012\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001b\u0010\u0018¨\u0006\u001e"}, d2 = {"Landroidx/collection/j2;", "K", "V", "", "", "", "keys", "values", "", "index", "<init>", "([Ljava/lang/Object;[Ljava/lang/Object;I)V", "newValue", "setValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "a", "[Ljava/lang/Object;", "c", "()[Ljava/lang/Object;", "b", "e", "I", "()I", "getKey", "()Ljava/lang/Object;", "()V", "key", "getValue", "d", "value", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class j2<K, V> implements Map.Entry<K, V>, KMutableMap.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Object[] f6029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Object[] f6030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6031c;

    public j2(@qd.l Object[] keys, @qd.l Object[] values, int i10) {
        Intrinsics.p(keys, "keys");
        Intrinsics.p(values, "values");
        this.f6029a = keys;
        this.f6030b = values;
        this.f6031c = i10;
    }

    public static /* synthetic */ void b() {
    }

    public static /* synthetic */ void d() {
    }

    public final int a() {
        return this.f6031c;
    }

    @qd.l
    public final Object[] c() {
        return this.f6029a;
    }

    @qd.l
    public final Object[] e() {
        return this.f6030b;
    }

    @Override // java.util.Map.Entry
    public K getKey() {
        return (K) this.f6029a[this.f6031c];
    }

    @Override // java.util.Map.Entry
    public V getValue() {
        return (V) this.f6030b[this.f6031c];
    }

    @Override // java.util.Map.Entry
    public V setValue(V v10) {
        Object[] objArr = this.f6030b;
        int i10 = this.f6031c;
        V v11 = (V) objArr[i10];
        objArr[i10] = v10;
        return v11;
    }
}