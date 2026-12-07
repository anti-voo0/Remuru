package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IntObjectMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a)\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\t\u001a9\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\r\u001aI\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001aY\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001ai\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00028\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a)\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a9\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\u001f\u0010 \u001aI\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0004\b!\u0010\"\u001aY\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0004\b#\u0010$\u001ai\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00028\u0000¢\u0006\u0004\b%\u0010&\u001aK\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u001d\u0010*\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001a\u0012\u0004\u0012\u00020(0'¢\u0006\u0002\b)H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b+\u0010,\u001aS\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010-\u001a\u00020\u00052\u001d\u0010*\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001a\u0012\u0004\u0012\u00020(0'¢\u0006\u0002\b)H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b.\u0010/\"\u001a\u00102\u001a\b\u0012\u0004\u0012\u0002000\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00101\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00063"}, d2 = {"V", "Landroidx/collection/q0;", "c", "()Landroidx/collection/q0;", "d", "", "key1", "value1", "e", "(ILjava/lang/Object;)Landroidx/collection/q0;", "key2", "value2", "f", "(ILjava/lang/Object;ILjava/lang/Object;)Landroidx/collection/q0;", "key3", "value3", "g", "(ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;)Landroidx/collection/q0;", "key4", "value4", "h", "(ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;)Landroidx/collection/q0;", "key5", "value5", "i", "(ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;)Landroidx/collection/q0;", "Landroidx/collection/a2;", "j", "()Landroidx/collection/a2;", "k", "(ILjava/lang/Object;)Landroidx/collection/a2;", "l", "(ILjava/lang/Object;ILjava/lang/Object;)Landroidx/collection/a2;", "m", "(ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;)Landroidx/collection/a2;", "n", "(ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;)Landroidx/collection/a2;", "o", "(ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;)Landroidx/collection/a2;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/collection/q0;", "initialCapacity", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/collection/q0;", "", "Landroidx/collection/a2;", "EmptyIntObjectMap", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIntObjectMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntObjectMap.kt\nandroidx/collection/IntObjectMapKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1017:1\n1#2:1018\n*E\n"})
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final a2 f6182a = new a2(0);

    @qd.l
    public static final <V> q0<V> a(int i10, @qd.l Function1<? super a2<V>, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        a2 a2Var = new a2(i10);
        builderAction.invoke(a2Var);
        return a2Var;
    }

    @qd.l
    public static final <V> q0<V> b(@qd.l Function1<? super a2<V>, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        a2 a2Var = new a2(0, 1, null);
        builderAction.invoke(a2Var);
        return a2Var;
    }

    @qd.l
    public static final <V> q0<V> c() {
        a2 a2Var = f6182a;
        Intrinsics.n(a2Var, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.emptyIntObjectMap>");
        return a2Var;
    }

    @qd.l
    public static final <V> q0<V> d() {
        a2 a2Var = f6182a;
        Intrinsics.n(a2Var, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        return a2Var;
    }

    @qd.l
    public static final <V> q0<V> e(int i10, V v10) {
        a2 a2Var = new a2(0, 1, null);
        a2Var.j0(i10, v10);
        return a2Var;
    }

    @qd.l
    public static final <V> q0<V> f(int i10, V v10, int i11, V v11) {
        a2 a2Var = new a2(0, 1, null);
        a2Var.j0(i10, v10);
        a2Var.j0(i11, v11);
        return a2Var;
    }

    @qd.l
    public static final <V> q0<V> g(int i10, V v10, int i11, V v11, int i12, V v12) {
        a2 a2Var = new a2(0, 1, null);
        a2Var.j0(i10, v10);
        a2Var.j0(i11, v11);
        a2Var.j0(i12, v12);
        return a2Var;
    }

    @qd.l
    public static final <V> q0<V> h(int i10, V v10, int i11, V v11, int i12, V v12, int i13, V v13) {
        a2 a2Var = new a2(0, 1, null);
        a2Var.j0(i10, v10);
        a2Var.j0(i11, v11);
        a2Var.j0(i12, v12);
        a2Var.j0(i13, v13);
        return a2Var;
    }

    @qd.l
    public static final <V> q0<V> i(int i10, V v10, int i11, V v11, int i12, V v12, int i13, V v13, int i14, V v14) {
        a2 a2Var = new a2(0, 1, null);
        a2Var.j0(i10, v10);
        a2Var.j0(i11, v11);
        a2Var.j0(i12, v12);
        a2Var.j0(i13, v13);
        a2Var.j0(i14, v14);
        return a2Var;
    }

    @qd.l
    public static final <V> a2<V> j() {
        return new a2<>(0, 1, null);
    }

    @qd.l
    public static final <V> a2<V> k(int i10, V v10) {
        a2<V> a2Var = new a2<>(0, 1, null);
        a2Var.j0(i10, v10);
        return a2Var;
    }

    @qd.l
    public static final <V> a2<V> l(int i10, V v10, int i11, V v11) {
        a2<V> a2Var = new a2<>(0, 1, null);
        a2Var.j0(i10, v10);
        a2Var.j0(i11, v11);
        return a2Var;
    }

    @qd.l
    public static final <V> a2<V> m(int i10, V v10, int i11, V v11, int i12, V v12) {
        a2<V> a2Var = new a2<>(0, 1, null);
        a2Var.j0(i10, v10);
        a2Var.j0(i11, v11);
        a2Var.j0(i12, v12);
        return a2Var;
    }

    @qd.l
    public static final <V> a2<V> n(int i10, V v10, int i11, V v11, int i12, V v12, int i13, V v13) {
        a2<V> a2Var = new a2<>(0, 1, null);
        a2Var.j0(i10, v10);
        a2Var.j0(i11, v11);
        a2Var.j0(i12, v12);
        a2Var.j0(i13, v13);
        return a2Var;
    }

    @qd.l
    public static final <V> a2<V> o(int i10, V v10, int i11, V v11, int i12, V v12, int i13, V v13, int i14, V v14) {
        a2<V> a2Var = new a2<>(0, 1, null);
        a2Var.j0(i10, v10);
        a2Var.j0(i11, v11);
        a2Var.j0(i12, v12);
        a2Var.j0(i13, v13);
        a2Var.j0(i14, v14);
        return a2Var;
    }
}