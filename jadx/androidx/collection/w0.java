package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LongFloatMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u001d\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r\u001a=\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011\u001aM\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015\u001a]\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019\u001a\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001d\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001e\u001a-\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010 \u001a=\u0010!\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"\u001aM\u0010#\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b#\u0010$\u001a]\u0010%\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b%\u0010&\u001a9\u0010+\u001a\u00020\u00002\u0017\u0010*\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020(0'¢\u0006\u0002\b)H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b+\u0010,\u001aA\u0010/\u001a\u00020\u00002\u0006\u0010.\u001a\u00020-2\u0017\u0010*\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020(0'¢\u0006\u0002\b)H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b/\u00100\"\u0014\u00102\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00101\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00063"}, d2 = {"Landroidx/collection/v0;", "c", "()Landroidx/collection/v0;", "d", "", "key1", "", "value1", "e", "(JF)Landroidx/collection/v0;", "key2", "value2", "f", "(JFJF)Landroidx/collection/v0;", "key3", "value3", "g", "(JFJFJF)Landroidx/collection/v0;", "key4", "value4", "h", "(JFJFJFJF)Landroidx/collection/v0;", "key5", "value5", "i", "(JFJFJFJFJF)Landroidx/collection/v0;", "Landroidx/collection/d2;", "j", "()Landroidx/collection/d2;", "k", "(JF)Landroidx/collection/d2;", "l", "(JFJF)Landroidx/collection/d2;", "m", "(JFJFJF)Landroidx/collection/d2;", "n", "(JFJFJFJF)Landroidx/collection/d2;", "o", "(JFJFJFJFJF)Landroidx/collection/d2;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/collection/v0;", "", "initialCapacity", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/collection/v0;", "Landroidx/collection/d2;", "EmptyLongFloatMap", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLongFloatMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongFloatMap.kt\nandroidx/collection/LongFloatMapKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1036:1\n1#2:1037\n*E\n"})
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final d2 f6271a = new d2(0);

    @qd.l
    public static final v0 a(int i10, @qd.l Function1<? super d2, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        d2 d2Var = new d2(i10);
        builderAction.invoke(d2Var);
        return d2Var;
    }

    @qd.l
    public static final v0 b(@qd.l Function1<? super d2, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        d2 d2Var = new d2(0, 1, null);
        builderAction.invoke(d2Var);
        return d2Var;
    }

    @qd.l
    public static final v0 c() {
        return f6271a;
    }

    @qd.l
    public static final v0 d() {
        return f6271a;
    }

    @qd.l
    public static final v0 e(long j10, float f10) {
        d2 d2Var = new d2(0, 1, null);
        d2Var.k0(j10, f10);
        return d2Var;
    }

    @qd.l
    public static final v0 f(long j10, float f10, long j11, float f11) {
        d2 d2Var = new d2(0, 1, null);
        d2Var.k0(j10, f10);
        d2Var.k0(j11, f11);
        return d2Var;
    }

    @qd.l
    public static final v0 g(long j10, float f10, long j11, float f11, long j12, float f12) {
        d2 d2Var = new d2(0, 1, null);
        d2Var.k0(j10, f10);
        d2Var.k0(j11, f11);
        d2Var.k0(j12, f12);
        return d2Var;
    }

    @qd.l
    public static final v0 h(long j10, float f10, long j11, float f11, long j12, float f12, long j13, float f13) {
        d2 d2Var = new d2(0, 1, null);
        d2Var.k0(j10, f10);
        d2Var.k0(j11, f11);
        d2Var.k0(j12, f12);
        d2Var.k0(j13, f13);
        return d2Var;
    }

    @qd.l
    public static final v0 i(long j10, float f10, long j11, float f11, long j12, float f12, long j13, float f13, long j14, float f14) {
        d2 d2Var = new d2(0, 1, null);
        d2Var.k0(j10, f10);
        d2Var.k0(j11, f11);
        d2Var.k0(j12, f12);
        d2Var.k0(j13, f13);
        d2Var.k0(j14, f14);
        return d2Var;
    }

    @qd.l
    public static final d2 j() {
        return new d2(0, 1, null);
    }

    @qd.l
    public static final d2 k(long j10, float f10) {
        d2 d2Var = new d2(0, 1, null);
        d2Var.k0(j10, f10);
        return d2Var;
    }

    @qd.l
    public static final d2 l(long j10, float f10, long j11, float f11) {
        d2 d2Var = new d2(0, 1, null);
        d2Var.k0(j10, f10);
        d2Var.k0(j11, f11);
        return d2Var;
    }

    @qd.l
    public static final d2 m(long j10, float f10, long j11, float f11, long j12, float f12) {
        d2 d2Var = new d2(0, 1, null);
        d2Var.k0(j10, f10);
        d2Var.k0(j11, f11);
        d2Var.k0(j12, f12);
        return d2Var;
    }

    @qd.l
    public static final d2 n(long j10, float f10, long j11, float f11, long j12, float f12, long j13, float f13) {
        d2 d2Var = new d2(0, 1, null);
        d2Var.k0(j10, f10);
        d2Var.k0(j11, f11);
        d2Var.k0(j12, f12);
        d2Var.k0(j13, f13);
        return d2Var;
    }

    @qd.l
    public static final d2 o(long j10, float f10, long j11, float f11, long j12, float f12, long j13, float f13, long j14, float f14) {
        d2 d2Var = new d2(0, 1, null);
        d2Var.k0(j10, f10);
        d2Var.k0(j11, f11);
        d2Var.k0(j12, f12);
        d2Var.k0(j13, f13);
        d2Var.k0(j14, f14);
        return d2Var;
    }
}