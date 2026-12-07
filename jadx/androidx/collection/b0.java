package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FloatObjectMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a)\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\t\u001a9\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\r\u001aI\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001aY\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001ai\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00028\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a)\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a9\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\u001f\u0010 \u001aI\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0004\b!\u0010\"\u001aY\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0004\b#\u0010$\u001ai\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00028\u0000¢\u0006\u0004\b%\u0010&\u001aK\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u001d\u0010*\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001a\u0012\u0004\u0012\u00020(0'¢\u0006\u0002\b)H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b+\u0010,\u001aS\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010.\u001a\u00020-2\u001d\u0010*\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001a\u0012\u0004\u0012\u00020(0'¢\u0006\u0002\b)H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b/\u00100\"\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00102\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00064"}, d2 = {"V", "Landroidx/collection/a0;", "c", "()Landroidx/collection/a0;", "d", "", "key1", "value1", "e", "(FLjava/lang/Object;)Landroidx/collection/a0;", "key2", "value2", "f", "(FLjava/lang/Object;FLjava/lang/Object;)Landroidx/collection/a0;", "key3", "value3", "g", "(FLjava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;)Landroidx/collection/a0;", "key4", "value4", "h", "(FLjava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;)Landroidx/collection/a0;", "key5", "value5", "i", "(FLjava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;)Landroidx/collection/a0;", "Landroidx/collection/u1;", "j", "()Landroidx/collection/u1;", "k", "(FLjava/lang/Object;)Landroidx/collection/u1;", "l", "(FLjava/lang/Object;FLjava/lang/Object;)Landroidx/collection/u1;", "m", "(FLjava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;)Landroidx/collection/u1;", "n", "(FLjava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;)Landroidx/collection/u1;", "o", "(FLjava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;)Landroidx/collection/u1;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/collection/a0;", "", "initialCapacity", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/collection/a0;", "", "Landroidx/collection/u1;", "EmptyFloatObjectMap", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatObjectMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatObjectMap.kt\nandroidx/collection/FloatObjectMapKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1017:1\n1#2:1018\n*E\n"})
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final u1 f5906a = new u1(0);

    @qd.l
    public static final <V> a0<V> a(int i10, @qd.l Function1<? super u1<V>, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        u1 u1Var = new u1(i10);
        builderAction.invoke(u1Var);
        return u1Var;
    }

    @qd.l
    public static final <V> a0<V> b(@qd.l Function1<? super u1<V>, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        u1 u1Var = new u1(0, 1, null);
        builderAction.invoke(u1Var);
        return u1Var;
    }

    @qd.l
    public static final <V> a0<V> c() {
        u1 u1Var = f5906a;
        Intrinsics.n(u1Var, "null cannot be cast to non-null type androidx.collection.FloatObjectMap<V of androidx.collection.FloatObjectMapKt.emptyFloatObjectMap>");
        return u1Var;
    }

    @qd.l
    public static final <V> a0<V> d() {
        u1 u1Var = f5906a;
        Intrinsics.n(u1Var, "null cannot be cast to non-null type androidx.collection.FloatObjectMap<V of androidx.collection.FloatObjectMapKt.floatObjectMapOf>");
        return u1Var;
    }

    @qd.l
    public static final <V> a0<V> e(float f10, V v10) {
        u1 u1Var = new u1(0, 1, null);
        u1Var.j0(f10, v10);
        return u1Var;
    }

    @qd.l
    public static final <V> a0<V> f(float f10, V v10, float f11, V v11) {
        u1 u1Var = new u1(0, 1, null);
        u1Var.j0(f10, v10);
        u1Var.j0(f11, v11);
        return u1Var;
    }

    @qd.l
    public static final <V> a0<V> g(float f10, V v10, float f11, V v11, float f12, V v12) {
        u1 u1Var = new u1(0, 1, null);
        u1Var.j0(f10, v10);
        u1Var.j0(f11, v11);
        u1Var.j0(f12, v12);
        return u1Var;
    }

    @qd.l
    public static final <V> a0<V> h(float f10, V v10, float f11, V v11, float f12, V v12, float f13, V v13) {
        u1 u1Var = new u1(0, 1, null);
        u1Var.j0(f10, v10);
        u1Var.j0(f11, v11);
        u1Var.j0(f12, v12);
        u1Var.j0(f13, v13);
        return u1Var;
    }

    @qd.l
    public static final <V> a0<V> i(float f10, V v10, float f11, V v11, float f12, V v12, float f13, V v13, float f14, V v14) {
        u1 u1Var = new u1(0, 1, null);
        u1Var.j0(f10, v10);
        u1Var.j0(f11, v11);
        u1Var.j0(f12, v12);
        u1Var.j0(f13, v13);
        u1Var.j0(f14, v14);
        return u1Var;
    }

    @qd.l
    public static final <V> u1<V> j() {
        return new u1<>(0, 1, null);
    }

    @qd.l
    public static final <V> u1<V> k(float f10, V v10) {
        u1<V> u1Var = new u1<>(0, 1, null);
        u1Var.j0(f10, v10);
        return u1Var;
    }

    @qd.l
    public static final <V> u1<V> l(float f10, V v10, float f11, V v11) {
        u1<V> u1Var = new u1<>(0, 1, null);
        u1Var.j0(f10, v10);
        u1Var.j0(f11, v11);
        return u1Var;
    }

    @qd.l
    public static final <V> u1<V> m(float f10, V v10, float f11, V v11, float f12, V v12) {
        u1<V> u1Var = new u1<>(0, 1, null);
        u1Var.j0(f10, v10);
        u1Var.j0(f11, v11);
        u1Var.j0(f12, v12);
        return u1Var;
    }

    @qd.l
    public static final <V> u1<V> n(float f10, V v10, float f11, V v11, float f12, V v12, float f13, V v13) {
        u1<V> u1Var = new u1<>(0, 1, null);
        u1Var.j0(f10, v10);
        u1Var.j0(f11, v11);
        u1Var.j0(f12, v12);
        u1Var.j0(f13, v13);
        return u1Var;
    }

    @qd.l
    public static final <V> u1<V> o(float f10, V v10, float f11, V v11, float f12, V v12, float f13, V v13, float f14, V v14) {
        u1<V> u1Var = new u1<>(0, 1, null);
        u1Var.j0(f10, v10);
        u1Var.j0(f11, v11);
        u1Var.j0(f12, v12);
        u1Var.j0(f13, v13);
        u1Var.j0(f14, v14);
        return u1Var;
    }
}