package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FloatLongMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u001d\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r\u001a=\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011\u001aM\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015\u001a]\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019\u001a\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001d\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001e\u001a-\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010 \u001a=\u0010!\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"\u001aM\u0010#\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b#\u0010$\u001a]\u0010%\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b%\u0010&\u001a9\u0010+\u001a\u00020\u00002\u0017\u0010*\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020(0'¢\u0006\u0002\b)H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b+\u0010,\u001aA\u0010/\u001a\u00020\u00002\u0006\u0010.\u001a\u00020-2\u0017\u0010*\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020(0'¢\u0006\u0002\b)H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b/\u00100\"\u0014\u00102\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00101\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00063"}, d2 = {"Landroidx/collection/y;", "c", "()Landroidx/collection/y;", "d", "", "key1", "", "value1", "e", "(FJ)Landroidx/collection/y;", "key2", "value2", "f", "(FJFJ)Landroidx/collection/y;", "key3", "value3", "g", "(FJFJFJ)Landroidx/collection/y;", "key4", "value4", "h", "(FJFJFJFJ)Landroidx/collection/y;", "key5", "value5", "i", "(FJFJFJFJFJ)Landroidx/collection/y;", "Landroidx/collection/t1;", "j", "()Landroidx/collection/t1;", "k", "(FJ)Landroidx/collection/t1;", "l", "(FJFJ)Landroidx/collection/t1;", "m", "(FJFJFJ)Landroidx/collection/t1;", "n", "(FJFJFJFJ)Landroidx/collection/t1;", "o", "(FJFJFJFJFJ)Landroidx/collection/t1;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/collection/y;", "", "initialCapacity", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/collection/y;", "Landroidx/collection/t1;", "EmptyFloatLongMap", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatLongMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatLongMap.kt\nandroidx/collection/FloatLongMapKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1036:1\n1#2:1037\n*E\n"})
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final t1 f6293a = new t1(0);

    @qd.l
    public static final y a(int i10, @qd.l Function1<? super t1, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        t1 t1Var = new t1(i10);
        builderAction.invoke(t1Var);
        return t1Var;
    }

    @qd.l
    public static final y b(@qd.l Function1<? super t1, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        t1 t1Var = new t1(0, 1, null);
        builderAction.invoke(t1Var);
        return t1Var;
    }

    @qd.l
    public static final y c() {
        return f6293a;
    }

    @qd.l
    public static final y d() {
        return f6293a;
    }

    @qd.l
    public static final y e(float f10, long j10) {
        t1 t1Var = new t1(0, 1, null);
        t1Var.k0(f10, j10);
        return t1Var;
    }

    @qd.l
    public static final y f(float f10, long j10, float f11, long j11) {
        t1 t1Var = new t1(0, 1, null);
        t1Var.k0(f10, j10);
        t1Var.k0(f11, j11);
        return t1Var;
    }

    @qd.l
    public static final y g(float f10, long j10, float f11, long j11, float f12, long j12) {
        t1 t1Var = new t1(0, 1, null);
        t1Var.k0(f10, j10);
        t1Var.k0(f11, j11);
        t1Var.k0(f12, j12);
        return t1Var;
    }

    @qd.l
    public static final y h(float f10, long j10, float f11, long j11, float f12, long j12, float f13, long j13) {
        t1 t1Var = new t1(0, 1, null);
        t1Var.k0(f10, j10);
        t1Var.k0(f11, j11);
        t1Var.k0(f12, j12);
        t1Var.k0(f13, j13);
        return t1Var;
    }

    @qd.l
    public static final y i(float f10, long j10, float f11, long j11, float f12, long j12, float f13, long j13, float f14, long j14) {
        t1 t1Var = new t1(0, 1, null);
        t1Var.k0(f10, j10);
        t1Var.k0(f11, j11);
        t1Var.k0(f12, j12);
        t1Var.k0(f13, j13);
        t1Var.k0(f14, j14);
        return t1Var;
    }

    @qd.l
    public static final t1 j() {
        return new t1(0, 1, null);
    }

    @qd.l
    public static final t1 k(float f10, long j10) {
        t1 t1Var = new t1(0, 1, null);
        t1Var.k0(f10, j10);
        return t1Var;
    }

    @qd.l
    public static final t1 l(float f10, long j10, float f11, long j11) {
        t1 t1Var = new t1(0, 1, null);
        t1Var.k0(f10, j10);
        t1Var.k0(f11, j11);
        return t1Var;
    }

    @qd.l
    public static final t1 m(float f10, long j10, float f11, long j11, float f12, long j12) {
        t1 t1Var = new t1(0, 1, null);
        t1Var.k0(f10, j10);
        t1Var.k0(f11, j11);
        t1Var.k0(f12, j12);
        return t1Var;
    }

    @qd.l
    public static final t1 n(float f10, long j10, float f11, long j11, float f12, long j12, float f13, long j13) {
        t1 t1Var = new t1(0, 1, null);
        t1Var.k0(f10, j10);
        t1Var.k0(f11, j11);
        t1Var.k0(f12, j12);
        t1Var.k0(f13, j13);
        return t1Var;
    }

    @qd.l
    public static final t1 o(float f10, long j10, float f11, long j11, float f12, long j12, float f13, long j13, float f14, long j14) {
        t1 t1Var = new t1(0, 1, null);
        t1Var.k0(f10, j10);
        t1Var.k0(f11, j11);
        t1Var.k0(f12, j12);
        t1Var.k0(f13, j13);
        t1Var.k0(f14, j14);
        return t1Var;
    }
}