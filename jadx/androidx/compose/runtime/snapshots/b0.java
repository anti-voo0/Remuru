package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.external.kotlinx.collections.immutable.h;
import androidx.compose.runtime.snapshots.k0;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: SnapshotStateMap.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022 \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0003B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000b\u001a\u00020\n2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u000f\u001a\u00020\n2\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0011H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0015\u001a\u00020\u00142\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0017\u001a\u00020\u00142\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u0019\u001a\u00020\u00142\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\rH\u0016¢\u0006\u0004\b\u0019\u0010\u0018J$\u0010\u001a\u001a\u00020\u00142\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u0016J)\u0010\u001b\u001a\u00020\u00142\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\rH\u0016¢\u0006\u0004\b\u001b\u0010\u0018¨\u0006\u001c"}, d2 = {"Landroidx/compose/runtime/snapshots/b0;", "K", "V", "Landroidx/compose/runtime/snapshots/d0;", "", "Landroidx/compose/runtime/snapshots/k0;", "map", "<init>", "(Landroidx/compose/runtime/snapshots/k0;)V", "element", "", "e", "(Ljava/util/Map$Entry;)Ljava/lang/Void;", "", "elements", "i", "(Ljava/util/Collection;)Ljava/lang/Void;", "", "iterator", "()Ljava/util/Iterator;", "", "l", "(Ljava/util/Map$Entry;)Z", "removeAll", "(Ljava/util/Collection;)Z", "retainAll", "j", "containsAll", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotStateMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/SnapshotMapEntrySet\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/SnapshotStateMap\n+ 4 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 5 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,416:1\n1193#2,2:417\n1267#2,4:419\n1740#2,3:459\n114#3,2:423\n157#3,5:425\n162#3:431\n150#3:432\n163#3,5:434\n116#3,7:439\n168#3,2:446\n154#3:448\n171#3:457\n123#3:458\n33#4:430\n2529#5:433\n2415#5,2:449\n1941#5:451\n2417#5,4:452\n1#6:456\n*S KotlinDebug\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/SnapshotMapEntrySet\n*L\n248#1:417,2\n248#1:419,4\n257#1:459,3\n249#1:423,2\n249#1:425,5\n249#1:431\n249#1:432\n249#1:434,5\n249#1:439,7\n249#1:446,2\n249#1:448\n249#1:457\n249#1:458\n249#1:430\n249#1:433\n249#1:449,2\n249#1:451\n249#1:452,4\n249#1:456\n*E\n"})
final class b0<K, V> extends d0<K, V, Map.Entry<K, V>> {
    public b0(@qd.l k0<K, V> k0Var) {
        super(k0Var);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(Object obj) {
        l0.b();
        throw null;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        l0.b();
        throw null;
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (TypeIntrinsics.I(obj)) {
            return j((Map.Entry) obj);
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(@qd.l Collection<?> collection) {
        Collection<?> collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    @qd.l
    public Void e(@qd.l Map.Entry<K, V> entry) {
        l0.b();
        throw null;
    }

    @qd.l
    public Void i(@qd.l Collection<? extends Map.Entry<K, V>> collection) {
        l0.b();
        throw null;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    @qd.l
    public Iterator<Map.Entry<K, V>> iterator() {
        return new y0(b(), ((androidx.compose.runtime.external.kotlinx.collections.immutable.e) b().n().k().entrySet()).iterator());
    }

    public boolean j(@qd.l Map.Entry<K, V> entry) {
        return Intrinsics.g(b().get(entry.getKey()), entry.getValue());
    }

    public boolean l(@qd.l Map.Entry<K, V> entry) {
        return b().remove(entry.getKey()) != null;
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean remove(Object obj) {
        if (TypeIntrinsics.I(obj)) {
            return l((Map.Entry) obj);
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(@qd.l Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (true) {
            boolean z10 = false;
            while (it.hasNext()) {
                if (b().remove(((Map.Entry) it.next()).getKey()) != null || z10) {
                    z10 = true;
                }
            }
            return z10;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(@qd.l Collection<?> collection) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, V> hVarK;
        int iL;
        m mVarL;
        boolean zE;
        Collection<?> collection2 = collection;
        int iJ = MapsKt.j(CollectionsKt.d0(collection2, 10));
        if (iJ < 16) {
            iJ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ);
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair pair = new Pair(entry.getKey(), entry.getValue());
            linkedHashMap.put(pair.e(), pair.f());
        }
        k0<K, V> k0VarB = b();
        boolean z10 = false;
        do {
            synchronized (l0.f31261a) {
                e1 e1VarM = k0VarB.M();
                Intrinsics.n(e1VarM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                k0.a aVar = (k0.a) a0.J((k0.a) e1VarM);
                hVarK = aVar.k();
                iL = aVar.l();
                Unit unit = Unit.f107790a;
            }
            Intrinsics.m(hVarK);
            h.a aVarBuilder = hVarK.builder();
            for (Map.Entry<K, V> entry2 : k0VarB.entrySet()) {
                if (!linkedHashMap.containsKey(entry2.getKey()) || !Intrinsics.g(linkedHashMap.get(entry2.getKey()), entry2.getValue())) {
                    aVarBuilder.remove(entry2.getKey());
                    z10 = true;
                }
            }
            Unit unit2 = Unit.f107790a;
            androidx.compose.runtime.external.kotlinx.collections.immutable.h hVarBuild2 = aVarBuilder.build2();
            if (Intrinsics.g(hVarBuild2, hVarK)) {
                break;
            }
            e1 e1VarM2 = k0VarB.M();
            Intrinsics.n(e1VarM2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            k0.a aVar2 = (k0.a) e1VarM2;
            synchronized (a0.O()) {
                m.f31262e.getClass();
                mVarL = a0.L();
                zE = k0VarB.e((k0.a) a0.y0(aVar2, k0VarB, mVarL), iL, hVarBuild2);
            }
            a0.a0(mVarL, k0VarB);
        } while (!zE);
        return z10;
    }
}