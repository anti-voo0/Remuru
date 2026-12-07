package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IntFloatMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u001d\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r\u001a=\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011\u001aM\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015\u001a]\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019\u001a\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001d\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001e\u001a-\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010 \u001a=\u0010!\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"\u001aM\u0010#\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b#\u0010$\u001a]\u0010%\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b%\u0010&\u001a9\u0010+\u001a\u00020\u00002\u0017\u0010*\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020(0'¢\u0006\u0002\b)H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b+\u0010,\u001aA\u0010.\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u00042\u0017\u0010*\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020(0'¢\u0006\u0002\b)H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b.\u0010/\"\u0014\u00101\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00100\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00062"}, d2 = {"Landroidx/collection/f0;", "c", "()Landroidx/collection/f0;", "d", "", "key1", "", "value1", "e", "(IF)Landroidx/collection/f0;", "key2", "value2", "f", "(IFIF)Landroidx/collection/f0;", "key3", "value3", "g", "(IFIFIF)Landroidx/collection/f0;", "key4", "value4", "h", "(IFIFIFIF)Landroidx/collection/f0;", "key5", "value5", "i", "(IFIFIFIFIF)Landroidx/collection/f0;", "Landroidx/collection/w1;", "j", "()Landroidx/collection/w1;", "k", "(IF)Landroidx/collection/w1;", "l", "(IFIF)Landroidx/collection/w1;", "m", "(IFIFIF)Landroidx/collection/w1;", "n", "(IFIFIFIF)Landroidx/collection/w1;", "o", "(IFIFIFIFIF)Landroidx/collection/w1;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/collection/f0;", "initialCapacity", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/collection/f0;", "Landroidx/collection/w1;", "EmptyIntFloatMap", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIntFloatMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntFloatMap.kt\nandroidx/collection/IntFloatMapKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1034:1\n1#2:1035\n*E\n"})
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final w1 f5982a = new w1(0);

    @qd.l
    public static final f0 a(int i10, @qd.l Function1<? super w1, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        w1 w1Var = new w1(i10);
        builderAction.invoke(w1Var);
        return w1Var;
    }

    @qd.l
    public static final f0 b(@qd.l Function1<? super w1, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        w1 w1Var = new w1(0, 1, null);
        builderAction.invoke(w1Var);
        return w1Var;
    }

    @qd.l
    public static final f0 c() {
        return f5982a;
    }

    @qd.l
    public static final f0 d() {
        return f5982a;
    }

    @qd.l
    public static final f0 e(int i10, float f10) {
        w1 w1Var = new w1(0, 1, null);
        w1Var.k0(i10, f10);
        return w1Var;
    }

    @qd.l
    public static final f0 f(int i10, float f10, int i11, float f11) {
        w1 w1Var = new w1(0, 1, null);
        w1Var.k0(i10, f10);
        w1Var.k0(i11, f11);
        return w1Var;
    }

    @qd.l
    public static final f0 g(int i10, float f10, int i11, float f11, int i12, float f12) {
        w1 w1Var = new w1(0, 1, null);
        w1Var.k0(i10, f10);
        w1Var.k0(i11, f11);
        w1Var.k0(i12, f12);
        return w1Var;
    }

    @qd.l
    public static final f0 h(int i10, float f10, int i11, float f11, int i12, float f12, int i13, float f13) {
        w1 w1Var = new w1(0, 1, null);
        w1Var.k0(i10, f10);
        w1Var.k0(i11, f11);
        w1Var.k0(i12, f12);
        w1Var.k0(i13, f13);
        return w1Var;
    }

    @qd.l
    public static final f0 i(int i10, float f10, int i11, float f11, int i12, float f12, int i13, float f13, int i14, float f14) {
        w1 w1Var = new w1(0, 1, null);
        w1Var.k0(i10, f10);
        w1Var.k0(i11, f11);
        w1Var.k0(i12, f12);
        w1Var.k0(i13, f13);
        w1Var.k0(i14, f14);
        return w1Var;
    }

    @qd.l
    public static final w1 j() {
        return new w1(0, 1, null);
    }

    @qd.l
    public static final w1 k(int i10, float f10) {
        w1 w1Var = new w1(0, 1, null);
        w1Var.k0(i10, f10);
        return w1Var;
    }

    @qd.l
    public static final w1 l(int i10, float f10, int i11, float f11) {
        w1 w1Var = new w1(0, 1, null);
        w1Var.k0(i10, f10);
        w1Var.k0(i11, f11);
        return w1Var;
    }

    @qd.l
    public static final w1 m(int i10, float f10, int i11, float f11, int i12, float f12) {
        w1 w1Var = new w1(0, 1, null);
        w1Var.k0(i10, f10);
        w1Var.k0(i11, f11);
        w1Var.k0(i12, f12);
        return w1Var;
    }

    @qd.l
    public static final w1 n(int i10, float f10, int i11, float f11, int i12, float f12, int i13, float f13) {
        w1 w1Var = new w1(0, 1, null);
        w1Var.k0(i10, f10);
        w1Var.k0(i11, f11);
        w1Var.k0(i12, f12);
        w1Var.k0(i13, f13);
        return w1Var;
    }

    @qd.l
    public static final w1 o(int i10, float f10, int i11, float f11, int i12, float f12, int i13, float f13, int i14, float f14) {
        w1 w1Var = new w1(0, 1, null);
        w1Var.k0(i10, f10);
        w1Var.k0(i11, f11);
        w1Var.k0(i12, f12);
        w1Var.k0(i13, f13);
        w1Var.k0(i14, f14);
        return w1Var;
    }
}