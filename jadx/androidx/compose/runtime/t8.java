package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.SnapshotStateSet;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"androidx/compose/runtime/u8", "androidx/compose/runtime/v8", "androidx/compose/runtime/w8", "androidx/compose/runtime/x8", "androidx/compose/runtime/y8"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class t8 {
    @qd.l
    public static final <T> r8<T> A() {
        return x8.c();
    }

    @qd.l
    public static final <T> SnapshotStateList<T> B(@qd.l Collection<? extends T> collection) {
        return y8.l(collection);
    }

    @qd.l
    public static final <K, V> androidx.compose.runtime.snapshots.k0<K, V> C(@qd.l Iterable<? extends Pair<? extends K, ? extends V>> iterable) {
        return y8.m(iterable);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 2948, key = -606625098, startOffset = 2630)
    @qd.l
    @q
    public static final <T extends R, R> d9<R> a(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, R r10, @qd.m CoroutineContext coroutineContext, @qd.m h0 h0Var, int i10, int i11) {
        return w8.a(iVar, r10, coroutineContext, h0Var, i10, i11);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 2147, key = -1439883919, startOffset = 2012)
    @qd.l
    @q
    public static final <T> d9<T> b(@qd.l kotlinx.coroutines.flow.x0<? extends T> x0Var, @qd.m CoroutineContext coroutineContext, @qd.m h0 h0Var, int i10, int i11) {
        return w8.b(x0Var, coroutineContext, h0Var, i10, i11);
    }

    @qd.l
    public static final androidx.compose.runtime.collection.d<o1> c() {
        return u8.b();
    }

    @androidx.compose.runtime.snapshots.v0
    @qd.l
    public static final <T> d9<T> d(@qd.l r8<T> r8Var, @qd.l Function0<? extends T> function0) {
        return u8.c(r8Var, function0);
    }

    @androidx.compose.runtime.snapshots.v0
    @qd.l
    public static final <T> d9<T> e(@qd.l Function0<? extends T> function0) {
        return u8.d(function0);
    }

    public static final <T> T f(@qd.l d9<? extends T> d9Var, @qd.m Object obj, @qd.l KProperty<?> kProperty) {
        return d9Var.getValue();
    }

    @androidx.compose.runtime.snapshots.v0
    @qd.l
    public static final <T> SnapshotStateList<T> g() {
        return new SnapshotStateList<>();
    }

    @androidx.compose.runtime.snapshots.v0
    @qd.l
    public static final <T> SnapshotStateList<T> h(@qd.l T... tArr) {
        return y8.c(tArr);
    }

    @androidx.compose.runtime.snapshots.v0
    @qd.l
    public static final <K, V> androidx.compose.runtime.snapshots.k0<K, V> i() {
        return new androidx.compose.runtime.snapshots.k0<>();
    }

    @androidx.compose.runtime.snapshots.v0
    @qd.l
    public static final <K, V> androidx.compose.runtime.snapshots.k0<K, V> j(@qd.l Pair<? extends K, ? extends V>... pairArr) {
        return y8.e(pairArr);
    }

    @androidx.compose.runtime.snapshots.v0
    @qd.l
    public static final <T> e5<T> k(T t10, @qd.l r8<T> r8Var) {
        return new ParcelableSnapshotMutableState(t10, r8Var);
    }

    @androidx.compose.runtime.snapshots.v0
    @qd.l
    public static final <T> SnapshotStateSet<T> m() {
        return new SnapshotStateSet<>();
    }

    @androidx.compose.runtime.snapshots.v0
    @qd.l
    public static final <T> SnapshotStateSet<T> n(@qd.l T... tArr) {
        return y8.i(tArr);
    }

    @qd.l
    public static final <T> r8<T> o() {
        return x8.a();
    }

    public static final <R> void p(@qd.l o1 o1Var, @qd.l Function0<? extends R> function0) {
        u8.f(o1Var, function0);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 7112, key = 1807205155, startOffset = 6774)
    @qd.l
    @q
    public static final <T> d9<T> q(T t10, @qd.m Object obj, @qd.m Object obj2, @qd.m Object obj3, @qd.l Function2<? super e6<T>, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.m h0 h0Var, int i10) {
        return v8.a(t10, obj, obj2, obj3, function2, h0Var, i10);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 5728, key = -1703169085, startOffset = 5412)
    @qd.l
    @q
    public static final <T> d9<T> r(T t10, @qd.m Object obj, @qd.m Object obj2, @qd.l Function2<? super e6<T>, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.m h0 h0Var, int i10) {
        return v8.b(t10, obj, obj2, function2, h0Var, i10);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 4381, key = -1928268701, startOffset = 4087)
    @qd.l
    @q
    public static final <T> d9<T> s(T t10, @qd.m Object obj, @qd.l Function2<? super e6<T>, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.m h0 h0Var, int i10) {
        return v8.c(t10, obj, function2, h0Var, i10);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 3076, key = 10454275, startOffset = 2798)
    @qd.l
    @q
    public static final <T> d9<T> t(T t10, @qd.l Function2<? super e6<T>, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.m h0 h0Var, int i10) {
        return v8.d(t10, function2, h0Var, i10);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 8500, key = 490154582, startOffset = 8122)
    @qd.l
    @q
    public static final <T> d9<T> u(T t10, @qd.l Object[] objArr, @qd.l Function2<? super e6<T>, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.m h0 h0Var, int i10) {
        return v8.e(t10, objArr, function2, h0Var, i10);
    }

    @qd.l
    public static final <T> r8<T> v() {
        return x8.b();
    }

    @androidx.compose.runtime.internal.k0(endOffset = 12059, key = -1058319986, startOffset = 11937)
    @qd.l
    @q
    public static final <T> d9<T> w(T t10, @qd.m h0 h0Var, int i10) {
        return y8.j(t10, h0Var, i10);
    }

    public static final <T> void x(@qd.l e5<T> e5Var, @qd.m Object obj, @qd.l KProperty<?> kProperty, T t10) {
        e5Var.setValue(t10);
    }

    @a2
    @qd.l
    public static final <T> kotlinx.coroutines.flow.i<T> y(@qd.l z7 z7Var, @qd.l Function0<? extends T> function0) {
        return w8.c(z7Var, function0);
    }

    @qd.l
    public static final <T> kotlinx.coroutines.flow.i<T> z(@qd.l Function0<? extends T> function0) {
        return w8.d(function0);
    }
}