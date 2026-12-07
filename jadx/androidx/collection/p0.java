package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IntLongMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u001d\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r\u001a=\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011\u001aM\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015\u001a]\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019\u001a\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001d\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001e\u001a-\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010 \u001a=\u0010!\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"\u001aM\u0010#\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b#\u0010$\u001a]\u0010%\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b%\u0010&\u001a9\u0010+\u001a\u00020\u00002\u0017\u0010*\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020(0'¢\u0006\u0002\b)H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b+\u0010,\u001aA\u0010.\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u00042\u0017\u0010*\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020(0'¢\u0006\u0002\b)H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b.\u0010/\"\u0014\u00101\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00100\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00062"}, d2 = {"Landroidx/collection/o0;", "c", "()Landroidx/collection/o0;", "d", "", "key1", "", "value1", "e", "(IJ)Landroidx/collection/o0;", "key2", "value2", "f", "(IJIJ)Landroidx/collection/o0;", "key3", "value3", "g", "(IJIJIJ)Landroidx/collection/o0;", "key4", "value4", "h", "(IJIJIJIJ)Landroidx/collection/o0;", "key5", "value5", "i", "(IJIJIJIJIJ)Landroidx/collection/o0;", "Landroidx/collection/z1;", "j", "()Landroidx/collection/z1;", "k", "(IJ)Landroidx/collection/z1;", "l", "(IJIJ)Landroidx/collection/z1;", "m", "(IJIJIJ)Landroidx/collection/z1;", "n", "(IJIJIJIJ)Landroidx/collection/z1;", "o", "(IJIJIJIJIJ)Landroidx/collection/z1;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/collection/o0;", "initialCapacity", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/collection/o0;", "Landroidx/collection/z1;", "EmptyIntLongMap", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIntLongMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntLongMap.kt\nandroidx/collection/IntLongMapKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1034:1\n1#2:1035\n*E\n"})
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final z1 f6133a = new z1(0);

    @qd.l
    public static final o0 a(int i10, @qd.l Function1<? super z1, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        z1 z1Var = new z1(i10);
        builderAction.invoke(z1Var);
        return z1Var;
    }

    @qd.l
    public static final o0 b(@qd.l Function1<? super z1, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        z1 z1Var = new z1(0, 1, null);
        builderAction.invoke(z1Var);
        return z1Var;
    }

    @qd.l
    public static final o0 c() {
        return f6133a;
    }

    @qd.l
    public static final o0 d() {
        return f6133a;
    }

    @qd.l
    public static final o0 e(int i10, long j10) {
        z1 z1Var = new z1(0, 1, null);
        z1Var.k0(i10, j10);
        return z1Var;
    }

    @qd.l
    public static final o0 f(int i10, long j10, int i11, long j11) {
        z1 z1Var = new z1(0, 1, null);
        z1Var.k0(i10, j10);
        z1Var.k0(i11, j11);
        return z1Var;
    }

    @qd.l
    public static final o0 g(int i10, long j10, int i11, long j11, int i12, long j12) {
        z1 z1Var = new z1(0, 1, null);
        z1Var.k0(i10, j10);
        z1Var.k0(i11, j11);
        z1Var.k0(i12, j12);
        return z1Var;
    }

    @qd.l
    public static final o0 h(int i10, long j10, int i11, long j11, int i12, long j12, int i13, long j13) {
        z1 z1Var = new z1(0, 1, null);
        z1Var.k0(i10, j10);
        z1Var.k0(i11, j11);
        z1Var.k0(i12, j12);
        z1Var.k0(i13, j13);
        return z1Var;
    }

    @qd.l
    public static final o0 i(int i10, long j10, int i11, long j11, int i12, long j12, int i13, long j13, int i14, long j14) {
        z1 z1Var = new z1(0, 1, null);
        z1Var.k0(i10, j10);
        z1Var.k0(i11, j11);
        z1Var.k0(i12, j12);
        z1Var.k0(i13, j13);
        z1Var.k0(i14, j14);
        return z1Var;
    }

    @qd.l
    public static final z1 j() {
        return new z1(0, 1, null);
    }

    @qd.l
    public static final z1 k(int i10, long j10) {
        z1 z1Var = new z1(0, 1, null);
        z1Var.k0(i10, j10);
        return z1Var;
    }

    @qd.l
    public static final z1 l(int i10, long j10, int i11, long j11) {
        z1 z1Var = new z1(0, 1, null);
        z1Var.k0(i10, j10);
        z1Var.k0(i11, j11);
        return z1Var;
    }

    @qd.l
    public static final z1 m(int i10, long j10, int i11, long j11, int i12, long j12) {
        z1 z1Var = new z1(0, 1, null);
        z1Var.k0(i10, j10);
        z1Var.k0(i11, j11);
        z1Var.k0(i12, j12);
        return z1Var;
    }

    @qd.l
    public static final z1 n(int i10, long j10, int i11, long j11, int i12, long j12, int i13, long j13) {
        z1 z1Var = new z1(0, 1, null);
        z1Var.k0(i10, j10);
        z1Var.k0(i11, j11);
        z1Var.k0(i12, j12);
        z1Var.k0(i13, j13);
        return z1Var;
    }

    @qd.l
    public static final z1 o(int i10, long j10, int i11, long j11, int i12, long j12, int i13, long j13, int i14, long j14) {
        z1 z1Var = new z1(0, 1, null);
        z1Var.k0(i10, j10);
        z1Var.k0(i11, j11);
        z1Var.k0(i12, j12);
        z1Var.k0(i13, j13);
        z1Var.k0(i14, j14);
        return z1Var;
    }
}