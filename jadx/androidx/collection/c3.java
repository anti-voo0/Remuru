package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ObjectLongMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a)\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a9\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r\u001aI\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011\u001aY\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015\u001ai\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a)\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001e\u001a9\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010 \u001aI\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"\u001aY\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b#\u0010$\u001ai\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b%\u0010&\u001aK\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u001d\u0010*\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001a\u0012\u0004\u0012\u00020(0'¢\u0006\u0002\b)H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b+\u0010,\u001aS\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010.\u001a\u00020-2\u001d\u0010*\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001a\u0012\u0004\u0012\u00020(0'¢\u0006\u0002\b)H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b/\u00100\"\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00102\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00064"}, d2 = {"K", "Landroidx/collection/b3;", "c", "()Landroidx/collection/b3;", "j", "key1", "", "value1", "k", "(Ljava/lang/Object;J)Landroidx/collection/b3;", "key2", "value2", "l", "(Ljava/lang/Object;JLjava/lang/Object;J)Landroidx/collection/b3;", "key3", "value3", "m", "(Ljava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;J)Landroidx/collection/b3;", "key4", "value4", "n", "(Ljava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;J)Landroidx/collection/b3;", "key5", "value5", "o", "(Ljava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;J)Landroidx/collection/b3;", "Landroidx/collection/o2;", "d", "()Landroidx/collection/o2;", "e", "(Ljava/lang/Object;J)Landroidx/collection/o2;", "f", "(Ljava/lang/Object;JLjava/lang/Object;J)Landroidx/collection/o2;", "g", "(Ljava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;J)Landroidx/collection/o2;", "h", "(Ljava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;J)Landroidx/collection/o2;", "i", "(Ljava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;J)Landroidx/collection/o2;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/collection/b3;", "", "initialCapacity", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/collection/b3;", "", "Landroidx/collection/o2;", "EmptyObjectLongMap", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nObjectLongMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectLongMap.kt\nandroidx/collection/ObjectLongMapKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1051:1\n1#2:1052\n*E\n"})
public final class c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final o2<Object> f5936a = new o2<>(0);

    @qd.l
    public static final <K> b3<K> a(int i10, @qd.l Function1<? super o2<K>, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        o2 o2Var = new o2(i10);
        builderAction.invoke(o2Var);
        return o2Var;
    }

    @qd.l
    public static final <K> b3<K> b(@qd.l Function1<? super o2<K>, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        o2 o2Var = new o2(0, 1, null);
        builderAction.invoke(o2Var);
        return o2Var;
    }

    @qd.l
    public static final <K> b3<K> c() {
        o2<Object> o2Var = f5936a;
        Intrinsics.n(o2Var, "null cannot be cast to non-null type androidx.collection.ObjectLongMap<K of androidx.collection.ObjectLongMapKt.emptyObjectLongMap>");
        return o2Var;
    }

    @qd.l
    public static final <K> o2<K> d() {
        return new o2<>(0, 1, null);
    }

    @qd.l
    public static final <K> o2<K> e(K k10, long j10) {
        o2<K> o2Var = new o2<>(0, 1, null);
        o2Var.l0(k10, j10);
        return o2Var;
    }

    @qd.l
    public static final <K> o2<K> f(K k10, long j10, K k11, long j11) {
        o2<K> o2Var = new o2<>(0, 1, null);
        o2Var.l0(k10, j10);
        o2Var.l0(k11, j11);
        return o2Var;
    }

    @qd.l
    public static final <K> o2<K> g(K k10, long j10, K k11, long j11, K k12, long j12) {
        o2<K> o2Var = new o2<>(0, 1, null);
        o2Var.l0(k10, j10);
        o2Var.l0(k11, j11);
        o2Var.l0(k12, j12);
        return o2Var;
    }

    @qd.l
    public static final <K> o2<K> h(K k10, long j10, K k11, long j11, K k12, long j12, K k13, long j13) {
        o2<K> o2Var = new o2<>(0, 1, null);
        o2Var.l0(k10, j10);
        o2Var.l0(k11, j11);
        o2Var.l0(k12, j12);
        o2Var.l0(k13, j13);
        return o2Var;
    }

    @qd.l
    public static final <K> o2<K> i(K k10, long j10, K k11, long j11, K k12, long j12, K k13, long j13, K k14, long j14) {
        o2<K> o2Var = new o2<>(0, 1, null);
        o2Var.l0(k10, j10);
        o2Var.l0(k11, j11);
        o2Var.l0(k12, j12);
        o2Var.l0(k13, j13);
        o2Var.l0(k14, j14);
        return o2Var;
    }

    @qd.l
    public static final <K> b3<K> j() {
        o2<Object> o2Var = f5936a;
        Intrinsics.n(o2Var, "null cannot be cast to non-null type androidx.collection.ObjectLongMap<K of androidx.collection.ObjectLongMapKt.objectLongMap>");
        return o2Var;
    }

    @qd.l
    public static final <K> b3<K> k(K k10, long j10) {
        o2 o2Var = new o2(0, 1, null);
        o2Var.l0(k10, j10);
        return o2Var;
    }

    @qd.l
    public static final <K> b3<K> l(K k10, long j10, K k11, long j11) {
        o2 o2Var = new o2(0, 1, null);
        o2Var.l0(k10, j10);
        o2Var.l0(k11, j11);
        return o2Var;
    }

    @qd.l
    public static final <K> b3<K> m(K k10, long j10, K k11, long j11, K k12, long j12) {
        o2 o2Var = new o2(0, 1, null);
        o2Var.l0(k10, j10);
        o2Var.l0(k11, j11);
        o2Var.l0(k12, j12);
        return o2Var;
    }

    @qd.l
    public static final <K> b3<K> n(K k10, long j10, K k11, long j11, K k12, long j12, K k13, long j13) {
        o2 o2Var = new o2(0, 1, null);
        o2Var.l0(k10, j10);
        o2Var.l0(k11, j11);
        o2Var.l0(k12, j12);
        o2Var.l0(k13, j13);
        return o2Var;
    }

    @qd.l
    public static final <K> b3<K> o(K k10, long j10, K k11, long j11, K k12, long j12, K k13, long j13, K k14, long j14) {
        o2 o2Var = new o2(0, 1, null);
        o2Var.l0(k10, j10);
        o2Var.l0(k11, j11);
        o2Var.l0(k12, j12);
        o2Var.l0(k13, j13);
        o2Var.l0(k14, j14);
        return o2Var;
    }
}