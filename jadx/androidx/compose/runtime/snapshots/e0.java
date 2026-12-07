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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00010\u0003B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00132\u0006\u0010\b\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u001d\u0010\u001a\u001a\u00020\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\fH\u0016¢\u0006\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, d2 = {"Landroidx/compose/runtime/snapshots/e0;", "K", "V", "Landroidx/compose/runtime/snapshots/d0;", "Landroidx/compose/runtime/snapshots/k0;", "map", "<init>", "(Landroidx/compose/runtime/snapshots/k0;)V", "element", "", "e", "(Ljava/lang/Object;)Ljava/lang/Void;", "", "elements", "i", "(Ljava/util/Collection;)Ljava/lang/Void;", "Landroidx/compose/runtime/snapshots/b1;", "j", "()Landroidx/compose/runtime/snapshots/b1;", "", "remove", "(Ljava/lang/Object;)Z", "removeAll", "(Ljava/util/Collection;)Z", "retainAll", "contains", "containsAll", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotStateMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/SnapshotMapValueSet\n+ 2 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/SnapshotStateMap\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,416:1\n114#2,2:417\n157#2,5:419\n162#2:425\n150#2:426\n163#2,5:428\n116#2,7:433\n168#2,2:440\n154#2:442\n171#2:451\n123#2:452\n114#2,2:453\n157#2,5:455\n162#2:461\n150#2:462\n163#2,5:464\n116#2,7:469\n168#2,2:476\n154#2:478\n171#2:487\n123#2:488\n33#3:424\n33#3:460\n2529#4:427\n2415#4,2:443\n1941#4:445\n2417#4,4:446\n2529#4:463\n2415#4,2:479\n1941#4:481\n2417#4,4:482\n1#5:450\n1#5:486\n1740#6,3:489\n*S KotlinDebug\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/SnapshotMapValueSet\n*L\n299#1:417,2\n299#1:419,5\n299#1:425\n299#1:426\n299#1:428,5\n299#1:433,7\n299#1:440,2\n299#1:442\n299#1:451\n299#1:452\n304#1:453,2\n304#1:455,5\n304#1:461\n304#1:462\n304#1:464,5\n304#1:469,7\n304#1:476,2\n304#1:478\n304#1:487\n304#1:488\n299#1:424\n304#1:460\n299#1:427\n299#1:443,2\n299#1:445\n299#1:446,4\n304#1:463\n304#1:479,2\n304#1:481\n304#1:482,4\n299#1:450\n304#1:486\n310#1:489,3\n*E\n"})
final class e0<K, V> extends d0<K, V, V> {
    public e0(@qd.l k0<K, V> k0Var) {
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
        return b().containsValue(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(@qd.l Collection<?> collection) {
        Collection<?> collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            if (!b().containsValue(it.next())) {
                return false;
            }
        }
        return true;
    }

    @qd.l
    public Void e(V v10) {
        l0.b();
        throw null;
    }

    @qd.l
    public Void i(@qd.l Collection<? extends V> collection) {
        l0.b();
        throw null;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    @qd.l
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public b1<K, V> iterator() {
        return new b1<>(b(), ((androidx.compose.runtime.external.kotlinx.collections.immutable.e) b().n().k().entrySet()).iterator());
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        return b().t(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(@qd.l Collection<?> collection) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, V> hVarK;
        int iL;
        m mVarL;
        boolean zE;
        Set setF6 = CollectionsKt.f6(collection);
        k0 k0VarB = b();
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
                if (setF6.contains(entry.getValue())) {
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

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(@qd.l Collection<?> collection) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.h<K, V> hVarK;
        int iL;
        m mVarL;
        boolean zE;
        Set setF6 = CollectionsKt.f6(collection);
        k0 k0VarB = b();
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
                if (!setF6.contains(entry.getValue())) {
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