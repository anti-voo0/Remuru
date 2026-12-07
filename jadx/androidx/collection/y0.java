package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LongIntMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u001d\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r\u001a=\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011\u001aM\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015\u001a]\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019\u001a\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001d\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001e\u001a-\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010 \u001a=\u0010!\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"\u001aM\u0010#\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b#\u0010$\u001a]\u0010%\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b%\u0010&\u001a9\u0010+\u001a\u00020\u00002\u0017\u0010*\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020(0'¢\u0006\u0002\b)H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b+\u0010,\u001aA\u0010.\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u00062\u0017\u0010*\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020(0'¢\u0006\u0002\b)H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b.\u0010/\"\u0014\u00101\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00100\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00062"}, d2 = {"Landroidx/collection/x0;", "c", "()Landroidx/collection/x0;", "d", "", "key1", "", "value1", "e", "(JI)Landroidx/collection/x0;", "key2", "value2", "f", "(JIJI)Landroidx/collection/x0;", "key3", "value3", "g", "(JIJIJI)Landroidx/collection/x0;", "key4", "value4", "h", "(JIJIJIJI)Landroidx/collection/x0;", "key5", "value5", "i", "(JIJIJIJIJI)Landroidx/collection/x0;", "Landroidx/collection/e2;", "j", "()Landroidx/collection/e2;", "k", "(JI)Landroidx/collection/e2;", "l", "(JIJI)Landroidx/collection/e2;", "m", "(JIJIJI)Landroidx/collection/e2;", "n", "(JIJIJIJI)Landroidx/collection/e2;", "o", "(JIJIJIJIJI)Landroidx/collection/e2;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/collection/x0;", "initialCapacity", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/collection/x0;", "Landroidx/collection/e2;", "EmptyLongIntMap", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLongIntMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongIntMap.kt\nandroidx/collection/LongIntMapKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1034:1\n1#2:1035\n*E\n"})
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final e2 f6291a = new e2(0);

    @qd.l
    public static final x0 a(int i10, @qd.l Function1<? super e2, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        e2 e2Var = new e2(i10);
        builderAction.invoke(e2Var);
        return e2Var;
    }

    @qd.l
    public static final x0 b(@qd.l Function1<? super e2, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        e2 e2Var = new e2(0, 1, null);
        builderAction.invoke(e2Var);
        return e2Var;
    }

    @qd.l
    public static final x0 c() {
        return f6291a;
    }

    @qd.l
    public static final x0 d() {
        return f6291a;
    }

    @qd.l
    public static final x0 e(long j10, int i10) {
        e2 e2Var = new e2(0, 1, null);
        e2Var.k0(j10, i10);
        return e2Var;
    }

    @qd.l
    public static final x0 f(long j10, int i10, long j11, int i11) {
        e2 e2Var = new e2(0, 1, null);
        e2Var.k0(j10, i10);
        e2Var.k0(j11, i11);
        return e2Var;
    }

    @qd.l
    public static final x0 g(long j10, int i10, long j11, int i11, long j12, int i12) {
        e2 e2Var = new e2(0, 1, null);
        e2Var.k0(j10, i10);
        e2Var.k0(j11, i11);
        e2Var.k0(j12, i12);
        return e2Var;
    }

    @qd.l
    public static final x0 h(long j10, int i10, long j11, int i11, long j12, int i12, long j13, int i13) {
        e2 e2Var = new e2(0, 1, null);
        e2Var.k0(j10, i10);
        e2Var.k0(j11, i11);
        e2Var.k0(j12, i12);
        e2Var.k0(j13, i13);
        return e2Var;
    }

    @qd.l
    public static final x0 i(long j10, int i10, long j11, int i11, long j12, int i12, long j13, int i13, long j14, int i14) {
        e2 e2Var = new e2(0, 1, null);
        e2Var.k0(j10, i10);
        e2Var.k0(j11, i11);
        e2Var.k0(j12, i12);
        e2Var.k0(j13, i13);
        e2Var.k0(j14, i14);
        return e2Var;
    }

    @qd.l
    public static final e2 j() {
        return new e2(0, 1, null);
    }

    @qd.l
    public static final e2 k(long j10, int i10) {
        e2 e2Var = new e2(0, 1, null);
        e2Var.k0(j10, i10);
        return e2Var;
    }

    @qd.l
    public static final e2 l(long j10, int i10, long j11, int i11) {
        e2 e2Var = new e2(0, 1, null);
        e2Var.k0(j10, i10);
        e2Var.k0(j11, i11);
        return e2Var;
    }

    @qd.l
    public static final e2 m(long j10, int i10, long j11, int i11, long j12, int i12) {
        e2 e2Var = new e2(0, 1, null);
        e2Var.k0(j10, i10);
        e2Var.k0(j11, i11);
        e2Var.k0(j12, i12);
        return e2Var;
    }

    @qd.l
    public static final e2 n(long j10, int i10, long j11, int i11, long j12, int i12, long j13, int i13) {
        e2 e2Var = new e2(0, 1, null);
        e2Var.k0(j10, i10);
        e2Var.k0(j11, i11);
        e2Var.k0(j12, i12);
        e2Var.k0(j13, i13);
        return e2Var;
    }

    @qd.l
    public static final e2 o(long j10, int i10, long j11, int i11, long j12, int i12, long j13, int i13, long j14, int i14) {
        e2 e2Var = new e2(0, 1, null);
        e2Var.k0(j10, i10);
        e2Var.k0(j11, i11);
        e2Var.k0(j12, i12);
        e2Var.k0(j13, i13);
        e2Var.k0(j14, i14);
        return e2Var;
    }
}