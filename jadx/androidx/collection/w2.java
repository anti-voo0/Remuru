package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ObjectFloatMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a)\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a9\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r\u001aI\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011\u001aY\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015\u001ai\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a)\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001e\u001a9\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010 \u001aI\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"\u001aY\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b#\u0010$\u001ai\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b%\u0010&\u001aK\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u001d\u0010*\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001a\u0012\u0004\u0012\u00020(0'¢\u0006\u0002\b)H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b+\u0010,\u001aS\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010.\u001a\u00020-2\u001d\u0010*\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001a\u0012\u0004\u0012\u00020(0'¢\u0006\u0002\b)H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b/\u00100\"\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00102\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00064"}, d2 = {"K", "Landroidx/collection/v2;", "c", "()Landroidx/collection/v2;", "j", "key1", "", "value1", "k", "(Ljava/lang/Object;F)Landroidx/collection/v2;", "key2", "value2", "l", "(Ljava/lang/Object;FLjava/lang/Object;F)Landroidx/collection/v2;", "key3", "value3", "m", "(Ljava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;F)Landroidx/collection/v2;", "key4", "value4", "n", "(Ljava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;F)Landroidx/collection/v2;", "key5", "value5", "o", "(Ljava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;F)Landroidx/collection/v2;", "Landroidx/collection/l2;", "d", "()Landroidx/collection/l2;", "e", "(Ljava/lang/Object;F)Landroidx/collection/l2;", "f", "(Ljava/lang/Object;FLjava/lang/Object;F)Landroidx/collection/l2;", "g", "(Ljava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;F)Landroidx/collection/l2;", "h", "(Ljava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;F)Landroidx/collection/l2;", "i", "(Ljava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;FLjava/lang/Object;F)Landroidx/collection/l2;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/collection/v2;", "", "initialCapacity", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/collection/v2;", "", "Landroidx/collection/l2;", "EmptyObjectFloatMap", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nObjectFloatMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectFloatMap.kt\nandroidx/collection/ObjectFloatMapKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1051:1\n1#2:1052\n*E\n"})
public final class w2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final l2<Object> f6273a = new l2<>(0);

    @qd.l
    public static final <K> v2<K> a(int i10, @qd.l Function1<? super l2<K>, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        l2 l2Var = new l2(i10);
        builderAction.invoke(l2Var);
        return l2Var;
    }

    @qd.l
    public static final <K> v2<K> b(@qd.l Function1<? super l2<K>, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        l2 l2Var = new l2(0, 1, null);
        builderAction.invoke(l2Var);
        return l2Var;
    }

    @qd.l
    public static final <K> v2<K> c() {
        l2<Object> l2Var = f6273a;
        Intrinsics.n(l2Var, "null cannot be cast to non-null type androidx.collection.ObjectFloatMap<K of androidx.collection.ObjectFloatMapKt.emptyObjectFloatMap>");
        return l2Var;
    }

    @qd.l
    public static final <K> l2<K> d() {
        return new l2<>(0, 1, null);
    }

    @qd.l
    public static final <K> l2<K> e(K k10, float f10) {
        l2<K> l2Var = new l2<>(0, 1, null);
        l2Var.l0(k10, f10);
        return l2Var;
    }

    @qd.l
    public static final <K> l2<K> f(K k10, float f10, K k11, float f11) {
        l2<K> l2Var = new l2<>(0, 1, null);
        l2Var.l0(k10, f10);
        l2Var.l0(k11, f11);
        return l2Var;
    }

    @qd.l
    public static final <K> l2<K> g(K k10, float f10, K k11, float f11, K k12, float f12) {
        l2<K> l2Var = new l2<>(0, 1, null);
        l2Var.l0(k10, f10);
        l2Var.l0(k11, f11);
        l2Var.l0(k12, f12);
        return l2Var;
    }

    @qd.l
    public static final <K> l2<K> h(K k10, float f10, K k11, float f11, K k12, float f12, K k13, float f13) {
        l2<K> l2Var = new l2<>(0, 1, null);
        l2Var.l0(k10, f10);
        l2Var.l0(k11, f11);
        l2Var.l0(k12, f12);
        l2Var.l0(k13, f13);
        return l2Var;
    }

    @qd.l
    public static final <K> l2<K> i(K k10, float f10, K k11, float f11, K k12, float f12, K k13, float f13, K k14, float f14) {
        l2<K> l2Var = new l2<>(0, 1, null);
        l2Var.l0(k10, f10);
        l2Var.l0(k11, f11);
        l2Var.l0(k12, f12);
        l2Var.l0(k13, f13);
        l2Var.l0(k14, f14);
        return l2Var;
    }

    @qd.l
    public static final <K> v2<K> j() {
        l2<Object> l2Var = f6273a;
        Intrinsics.n(l2Var, "null cannot be cast to non-null type androidx.collection.ObjectFloatMap<K of androidx.collection.ObjectFloatMapKt.objectFloatMap>");
        return l2Var;
    }

    @qd.l
    public static final <K> v2<K> k(K k10, float f10) {
        l2 l2Var = new l2(0, 1, null);
        l2Var.l0(k10, f10);
        return l2Var;
    }

    @qd.l
    public static final <K> v2<K> l(K k10, float f10, K k11, float f11) {
        l2 l2Var = new l2(0, 1, null);
        l2Var.l0(k10, f10);
        l2Var.l0(k11, f11);
        return l2Var;
    }

    @qd.l
    public static final <K> v2<K> m(K k10, float f10, K k11, float f11, K k12, float f12) {
        l2 l2Var = new l2(0, 1, null);
        l2Var.l0(k10, f10);
        l2Var.l0(k11, f11);
        l2Var.l0(k12, f12);
        return l2Var;
    }

    @qd.l
    public static final <K> v2<K> n(K k10, float f10, K k11, float f11, K k12, float f12, K k13, float f13) {
        l2 l2Var = new l2(0, 1, null);
        l2Var.l0(k10, f10);
        l2Var.l0(k11, f11);
        l2Var.l0(k12, f12);
        l2Var.l0(k13, f13);
        return l2Var;
    }

    @qd.l
    public static final <K> v2<K> o(K k10, float f10, K k11, float f11, K k12, float f12, K k13, float f13, K k14, float f14) {
        l2 l2Var = new l2(0, 1, null);
        l2Var.l0(k10, f10);
        l2Var.l0(k11, f11);
        l2Var.l0(k12, f12);
        l2Var.l0(k13, f13);
        l2Var.l0(k14, f14);
        return l2Var;
    }
}