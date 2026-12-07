package androidx.compose.runtime.snapshots;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: compiled from: SnapshotStateMap.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0010&\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u0004B5\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/runtime/snapshots/y0;", "K", "V", "Landroidx/compose/runtime/snapshots/z0;", "", "", "Landroidx/compose/runtime/snapshots/k0;", "map", "", "", "iterator", "<init>", "(Landroidx/compose/runtime/snapshots/k0;Ljava/util/Iterator;)V", "o", "()Ljava/util/Map$Entry;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class y0<K, V> extends z0<K, V> implements Iterator<Map.Entry<K, V>>, KMutableIterator {

    /* JADX INFO: compiled from: SnapshotStateMap.kt */
    @Metadata(d1 = {"\u0000\r\n\u0000\n\u0002\u0010'\n\u0002\b\r*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u0017\u0010\u0003\u001a\u00028\u00012\u0006\u0010\u0002\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\t\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\"\u0010\r\u001a\u00028\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\b\"\u0004\b\u0005\u0010\f¨\u0006\u000e"}, d2 = {"androidx/compose/runtime/snapshots/y0$a", "", "newValue", "setValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "a", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "key", "b", "getValue", "(Ljava/lang/Object;)V", "value", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnapshotStateMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/StateMapMutableEntriesIterator$next$1\n+ 2 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/StateMapMutableIterator\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,416:1\n360#2,4:417\n1#3:421\n*S KotlinDebug\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/StateMapMutableEntriesIterator$next$1\n*L\n378#1:417,4\n378#1:421\n*E\n"})
    public static final class a implements Map.Entry<K, V>, KMutableMap.Entry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K f31352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private V f31353b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ y0<K, V> f31354c;

        a(y0<K, V> y0Var) {
            this.f31354c = y0Var;
            Map.Entry<K, V> entryD = y0Var.d();
            Intrinsics.m(entryD);
            this.f31352a = entryD.getKey();
            Map.Entry<K, V> entryD2 = y0Var.d();
            Intrinsics.m(entryD2);
            this.f31353b = entryD2.getValue();
        }

        public void a(V v10) {
            this.f31353b = v10;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f31352a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f31353b;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            y0<K, V> y0Var = this.f31354c;
            if (y0Var.g().m() != ((z0) y0Var).f31358c) {
                throw new ConcurrentModificationException();
            }
            V v11 = this.f31353b;
            y0Var.g().put(this.f31352a, v10);
            this.f31353b = v10;
            return v11;
        }
    }

    public y0(@qd.l k0<K, V> k0Var, @qd.l Iterator<? extends Map.Entry<? extends K, ? extends V>> it) {
        super(k0Var, it);
    }

    @Override // java.util.Iterator
    @qd.l
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Map.Entry<K, V> next() {
        c();
        if (d() != null) {
            return new a(this);
        }
        throw new IllegalStateException();
    }
}