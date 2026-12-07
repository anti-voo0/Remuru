package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LongObjectMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a)\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\t\u001a9\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\r\u001aI\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001aY\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001ai\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00028\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a)\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a9\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\u001f\u0010 \u001aI\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0004\b!\u0010\"\u001aY\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0004\b#\u0010$\u001ai\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00028\u0000¢\u0006\u0004\b%\u0010&\u001aK\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u001d\u0010*\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001a\u0012\u0004\u0012\u00020(0'¢\u0006\u0002\b)H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b+\u0010,\u001aS\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010.\u001a\u00020-2\u001d\u0010*\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001a\u0012\u0004\u0012\u00020(0'¢\u0006\u0002\b)H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b/\u00100\"\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00102\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00064"}, d2 = {"V", "Landroidx/collection/e1;", "c", "()Landroidx/collection/e1;", "d", "", "key1", "value1", "e", "(JLjava/lang/Object;)Landroidx/collection/e1;", "key2", "value2", "f", "(JLjava/lang/Object;JLjava/lang/Object;)Landroidx/collection/e1;", "key3", "value3", "g", "(JLjava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;)Landroidx/collection/e1;", "key4", "value4", "h", "(JLjava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;)Landroidx/collection/e1;", "key5", "value5", "i", "(JLjava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;)Landroidx/collection/e1;", "Landroidx/collection/h2;", "j", "()Landroidx/collection/h2;", "k", "(JLjava/lang/Object;)Landroidx/collection/h2;", "l", "(JLjava/lang/Object;JLjava/lang/Object;)Landroidx/collection/h2;", "m", "(JLjava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;)Landroidx/collection/h2;", "n", "(JLjava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;)Landroidx/collection/h2;", "o", "(JLjava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;JLjava/lang/Object;)Landroidx/collection/h2;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/collection/e1;", "", "initialCapacity", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/collection/e1;", "", "Landroidx/collection/h2;", "EmptyLongObjectMap", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLongObjectMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongObjectMap.kt\nandroidx/collection/LongObjectMapKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1017:1\n1#2:1018\n*E\n"})
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final h2 f5970a = new h2(0);

    @qd.l
    public static final <V> e1<V> a(int i10, @qd.l Function1<? super h2<V>, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        h2 h2Var = new h2(i10);
        builderAction.invoke(h2Var);
        return h2Var;
    }

    @qd.l
    public static final <V> e1<V> b(@qd.l Function1<? super h2<V>, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        h2 h2Var = new h2(0, 1, null);
        builderAction.invoke(h2Var);
        return h2Var;
    }

    @qd.l
    public static final <V> e1<V> c() {
        h2 h2Var = f5970a;
        Intrinsics.n(h2Var, "null cannot be cast to non-null type androidx.collection.LongObjectMap<V of androidx.collection.LongObjectMapKt.emptyLongObjectMap>");
        return h2Var;
    }

    @qd.l
    public static final <V> e1<V> d() {
        h2 h2Var = f5970a;
        Intrinsics.n(h2Var, "null cannot be cast to non-null type androidx.collection.LongObjectMap<V of androidx.collection.LongObjectMapKt.longObjectMapOf>");
        return h2Var;
    }

    @qd.l
    public static final <V> e1<V> e(long j10, V v10) {
        h2 h2Var = new h2(0, 1, null);
        h2Var.j0(j10, v10);
        return h2Var;
    }

    @qd.l
    public static final <V> e1<V> f(long j10, V v10, long j11, V v11) {
        h2 h2Var = new h2(0, 1, null);
        h2Var.j0(j10, v10);
        h2Var.j0(j11, v11);
        return h2Var;
    }

    @qd.l
    public static final <V> e1<V> g(long j10, V v10, long j11, V v11, long j12, V v12) {
        h2 h2Var = new h2(0, 1, null);
        h2Var.j0(j10, v10);
        h2Var.j0(j11, v11);
        h2Var.j0(j12, v12);
        return h2Var;
    }

    @qd.l
    public static final <V> e1<V> h(long j10, V v10, long j11, V v11, long j12, V v12, long j13, V v13) {
        h2 h2Var = new h2(0, 1, null);
        h2Var.j0(j10, v10);
        h2Var.j0(j11, v11);
        h2Var.j0(j12, v12);
        h2Var.j0(j13, v13);
        return h2Var;
    }

    @qd.l
    public static final <V> e1<V> i(long j10, V v10, long j11, V v11, long j12, V v12, long j13, V v13, long j14, V v14) {
        h2 h2Var = new h2(0, 1, null);
        h2Var.j0(j10, v10);
        h2Var.j0(j11, v11);
        h2Var.j0(j12, v12);
        h2Var.j0(j13, v13);
        h2Var.j0(j14, v14);
        return h2Var;
    }

    @qd.l
    public static final <V> h2<V> j() {
        return new h2<>(0, 1, null);
    }

    @qd.l
    public static final <V> h2<V> k(long j10, V v10) {
        h2<V> h2Var = new h2<>(0, 1, null);
        h2Var.j0(j10, v10);
        return h2Var;
    }

    @qd.l
    public static final <V> h2<V> l(long j10, V v10, long j11, V v11) {
        h2<V> h2Var = new h2<>(0, 1, null);
        h2Var.j0(j10, v10);
        h2Var.j0(j11, v11);
        return h2Var;
    }

    @qd.l
    public static final <V> h2<V> m(long j10, V v10, long j11, V v11, long j12, V v12) {
        h2<V> h2Var = new h2<>(0, 1, null);
        h2Var.j0(j10, v10);
        h2Var.j0(j11, v11);
        h2Var.j0(j12, v12);
        return h2Var;
    }

    @qd.l
    public static final <V> h2<V> n(long j10, V v10, long j11, V v11, long j12, V v12, long j13, V v13) {
        h2<V> h2Var = new h2<>(0, 1, null);
        h2Var.j0(j10, v10);
        h2Var.j0(j11, v11);
        h2Var.j0(j12, v12);
        h2Var.j0(j13, v13);
        return h2Var;
    }

    @qd.l
    public static final <V> h2<V> o(long j10, V v10, long j11, V v11, long j12, V v12, long j13, V v13, long j14, V v14) {
        h2<V> h2Var = new h2<>(0, 1, null);
        h2Var.j0(j10, v10);
        h2Var.j0(j11, v11);
        h2Var.j0(j12, v12);
        h2Var.j0(j13, v13);
        h2Var.j0(j14, v14);
        return h2Var;
    }
}