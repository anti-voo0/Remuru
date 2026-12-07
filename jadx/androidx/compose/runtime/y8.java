package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.SnapshotStateSet;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: SnapshotState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a3\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a6\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00072\b\u0010\t\u001a\u0004\u0018\u00010\b2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0086\n¢\u0006\u0004\b\f\u0010\r\u001a>\u0010\u000f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\u0001\u001a\u00028\u0000H\u0086\n¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0000H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a/\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0014\"\u00028\u0000H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a#\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0018¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d\"\u0004\b\u0000\u0010\u001b\"\u0004\b\u0001\u0010\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001aS\u0010\"\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d\"\u0004\b\u0000\u0010\u001b\"\u0004\b\u0001\u0010\u001c2*\u0010!\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010 0\u0014\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010 H\u0007¢\u0006\u0004\b\"\u0010#\u001a;\u0010%\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d\"\u0004\b\u0000\u0010\u001b\"\u0004\b\u0001\u0010\u001c*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010 0$¢\u0006\u0004\b%\u0010&\u001a\u001b\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000'\"\u0004\b\u0000\u0010\u0000H\u0007¢\u0006\u0004\b(\u0010)\u001a/\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000'\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0014\"\u00028\u0000H\u0007¢\u0006\u0004\b*\u0010+\u001a#\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00002\u0006\u0010,\u001a\u00028\u0000H\u0007¢\u0006\u0004\b-\u0010.¨\u0006/"}, d2 = {"T", "value", "Landroidx/compose/runtime/r8;", "policy", "Landroidx/compose/runtime/e5;", "f", "(Ljava/lang/Object;Landroidx/compose/runtime/r8;)Landroidx/compose/runtime/e5;", "Landroidx/compose/runtime/d9;", "", "thisObj", "Lkotlin/reflect/KProperty;", "property", "a", "(Landroidx/compose/runtime/d9;Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "", "k", "(Landroidx/compose/runtime/e5;Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "b", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "", "elements", "c", "([Ljava/lang/Object;)Landroidx/compose/runtime/snapshots/SnapshotStateList;", "", "l", "(Ljava/util/Collection;)Landroidx/compose/runtime/snapshots/SnapshotStateList;", "K", "V", "Landroidx/compose/runtime/snapshots/k0;", "d", "()Landroidx/compose/runtime/snapshots/k0;", "Lkotlin/Pair;", "pairs", "e", "([Lkotlin/Pair;)Landroidx/compose/runtime/snapshots/k0;", "", "m", "(Ljava/lang/Iterable;)Landroidx/compose/runtime/snapshots/k0;", "Landroidx/compose/runtime/snapshots/SnapshotStateSet;", "h", "()Landroidx/compose/runtime/snapshots/SnapshotStateSet;", "i", "([Ljava/lang/Object;)Landroidx/compose/runtime/snapshots/SnapshotStateSet;", "newValue", "j", "(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "runtime"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/compose/runtime/SnapshotStateKt")
@SourceDebugExtension({"SMAP\nSnapshotState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,342:1\n1#2:343\n1047#3,6:344\n*S KotlinDebug\n*F\n+ 1 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n341#1:344,6\n*E\n"})
public final /* synthetic */ class y8 {
    public static final <T> T a(@qd.l d9<? extends T> d9Var, @qd.m Object obj, @qd.l KProperty<?> kProperty) {
        return (T) d9Var.getValue();
    }

    @androidx.compose.runtime.snapshots.v0
    @qd.l
    public static final <T> SnapshotStateList<T> b() {
        return new SnapshotStateList<>();
    }

    @androidx.compose.runtime.snapshots.v0
    @qd.l
    public static final <T> SnapshotStateList<T> c(@qd.l T... tArr) {
        SnapshotStateList<T> snapshotStateList = new SnapshotStateList<>();
        snapshotStateList.addAll(ArraysKt.cz(tArr));
        return snapshotStateList;
    }

    @androidx.compose.runtime.snapshots.v0
    @qd.l
    public static final <K, V> androidx.compose.runtime.snapshots.k0<K, V> d() {
        return new androidx.compose.runtime.snapshots.k0<>();
    }

    @androidx.compose.runtime.snapshots.v0
    @qd.l
    public static final <K, V> androidx.compose.runtime.snapshots.k0<K, V> e(@qd.l Pair<? extends K, ? extends V>... pairArr) {
        androidx.compose.runtime.snapshots.k0<K, V> k0Var = new androidx.compose.runtime.snapshots.k0<>();
        k0Var.putAll(MapsKt.H0(pairArr));
        return k0Var;
    }

    @androidx.compose.runtime.snapshots.v0
    @qd.l
    public static final <T> e5<T> f(T t10, @qd.l r8<T> r8Var) {
        return new ParcelableSnapshotMutableState(t10, r8Var);
    }

    public static e5 g(Object obj, r8 r8Var, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            r8Var = x8.c();
        }
        return new ParcelableSnapshotMutableState(obj, r8Var);
    }

    @androidx.compose.runtime.snapshots.v0
    @qd.l
    public static final <T> SnapshotStateSet<T> h() {
        return new SnapshotStateSet<>();
    }

    @androidx.compose.runtime.snapshots.v0
    @qd.l
    public static final <T> SnapshotStateSet<T> i(@qd.l T... tArr) {
        SnapshotStateSet<T> snapshotStateSet = new SnapshotStateSet<>();
        snapshotStateSet.addAll(ArraysKt.Ez(tArr));
        return snapshotStateSet;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 12059, key = -1058319986, startOffset = 11937)
    @qd.l
    @q
    public static final <T> d9<T> j(T t10, @qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-1058319986, i10, -1, "androidx.compose.runtime.rememberUpdatedState (SnapshotState.kt:340)");
        }
        Object objR0 = h0Var.r0();
        if (objR0 == h0.f30440a.a()) {
            objR0 = g(t10, null, 2, null);
            h0Var.h0(objR0);
        }
        e5 e5Var = (e5) objR0;
        e5Var.setValue(t10);
        if (j0.G()) {
            j0.P();
        }
        return e5Var;
    }

    public static final <T> void k(@qd.l e5<T> e5Var, @qd.m Object obj, @qd.l KProperty<?> kProperty, T t10) {
        e5Var.setValue(t10);
    }

    @qd.l
    public static final <T> SnapshotStateList<T> l(@qd.l Collection<? extends T> collection) {
        SnapshotStateList<T> snapshotStateList = new SnapshotStateList<>();
        snapshotStateList.addAll(collection);
        return snapshotStateList;
    }

    @qd.l
    public static final <K, V> androidx.compose.runtime.snapshots.k0<K, V> m(@qd.l Iterable<? extends Pair<? extends K, ? extends V>> iterable) {
        androidx.compose.runtime.snapshots.k0<K, V> k0Var = new androidx.compose.runtime.snapshots.k0<>();
        k0Var.putAll(MapsKt.B0(iterable));
        return k0Var;
    }
}