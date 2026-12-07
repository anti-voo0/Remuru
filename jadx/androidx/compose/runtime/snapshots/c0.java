package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.external.kotlinx.collections.immutable.h;
import androidx.compose.runtime.snapshots.k0;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SnapshotStateMap.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0003B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00132\u0006\u0010\b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u001d\u0010\u001a\u001a\u00020\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, d2 = {"Landroidx/compose/runtime/snapshots/c0;", "K", "V", "Landroidx/compose/runtime/snapshots/d0;", "Landroidx/compose/runtime/snapshots/k0;", "map", "<init>", "(Landroidx/compose/runtime/snapshots/k0;)V", "element", "", "e", "(Ljava/lang/Object;)Ljava/lang/Void;", "", "elements", "i", "(Ljava/util/Collection;)Ljava/lang/Void;", "Landroidx/compose/runtime/snapshots/a1;", "j", "()Landroidx/compose/runtime/snapshots/a1;", "", "remove", "(Ljava/lang/Object;)Z", "removeAll", "(Ljava/util/Collection;)Z", "retainAll", "contains", "containsAll", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotStateMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/SnapshotMapKeySet\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/SnapshotStateMap\n+ 4 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 5 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,416:1\n1869#2,2:417\n1740#2,3:455\n114#3,2:419\n157#3,5:421\n162#3:427\n150#3:428\n163#3,5:430\n116#3,7:435\n168#3,2:442\n154#3:444\n171#3:453\n123#3:454\n33#4:426\n2529#5:429\n2415#5,2:445\n1941#5:447\n2417#5,4:448\n1#6:452\n*S KotlinDebug\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/SnapshotMapKeySet\n*L\n272#1:417,2\n283#1:455,3\n278#1:419,2\n278#1:421,5\n278#1:427\n278#1:428\n278#1:430,5\n278#1:435,7\n278#1:442,2\n278#1:444\n278#1:453\n278#1:454\n278#1:426\n278#1:429\n278#1:445,2\n278#1:447\n278#1:448,4\n278#1:452\n*E\n"})
final class c0<K, V> extends d0<K, V, K> {
    public c0(@qd.l k0<K, V> k0Var) {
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
    public boolean contains(Object obj) {
        return b().containsKey(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(@qd.l Collection<?> collection) {
        Collection<?> collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            if (!b().containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    @qd.l
    public Void e(K k10) {
        l0.b();
        throw null;
    }

    @qd.l
    public Void i(@qd.l Collection<? extends K> collection) {
        l0.b();
        throw null;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    @qd.l
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public a1<K, V> iterator() {
        return new a1<>(b(), ((androidx.compose.runtime.external.kotlinx.collections.immutable.e) b().n().k().entrySet()).iterator());
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        return b().remove(obj) != null;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(@qd.l Collection<?> collection) {
        Iterator<T> it = collection.iterator();
        while (true) {
            boolean z10 = false;
            while (it.hasNext()) {
                if (b().remove(it.next()) != null || z10) {
                    z10 = true;
                }
            }
            return z10;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(@qd.l Collection<?> collection) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, V> hVarK;
        int iL;
        m mVarL;
        boolean zE;
        Set setF6 = CollectionsKt.f6(collection);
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
            for (Map.Entry<K, V> entry : k0VarB.entrySet()) {
                if (!setF6.contains(entry.getKey())) {
                    aVarBuilder.remove(entry.getKey());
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