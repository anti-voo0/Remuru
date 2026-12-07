package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FloatFloatMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u001d\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f\u001a=\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010\u001aM\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014\u001a]\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018\u001a\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001d\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001d\u001a-\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001f\u001a=\u0010 \u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b \u0010!\u001aM\u0010\"\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#\u001a]\u0010$\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b$\u0010%\u001a9\u0010*\u001a\u00020\u00002\u0017\u0010)\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020'0&¢\u0006\u0002\b(H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b*\u0010+\u001aA\u0010.\u001a\u00020\u00002\u0006\u0010-\u001a\u00020,2\u0017\u0010)\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020'0&¢\u0006\u0002\b(H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b.\u0010/\"\u0014\u00101\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00100\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00062"}, d2 = {"Landroidx/collection/r;", "c", "()Landroidx/collection/r;", "d", "", "key1", "value1", "e", "(FF)Landroidx/collection/r;", "key2", "value2", "f", "(FFFF)Landroidx/collection/r;", "key3", "value3", "g", "(FFFFFF)Landroidx/collection/r;", "key4", "value4", "h", "(FFFFFFFF)Landroidx/collection/r;", "key5", "value5", "i", "(FFFFFFFFFF)Landroidx/collection/r;", "Landroidx/collection/q1;", "j", "()Landroidx/collection/q1;", "k", "(FF)Landroidx/collection/q1;", "l", "(FFFF)Landroidx/collection/q1;", "m", "(FFFFFF)Landroidx/collection/q1;", "n", "(FFFFFFFF)Landroidx/collection/q1;", "o", "(FFFFFFFFFF)Landroidx/collection/q1;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/collection/r;", "", "initialCapacity", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/collection/r;", "Landroidx/collection/q1;", "EmptyFloatFloatMap", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatFloatMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatFloatMap.kt\nandroidx/collection/FloatFloatMapKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1036:1\n1#2:1037\n*E\n"})
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final q1 f6186a = new q1(0);

    @qd.l
    public static final r a(int i10, @qd.l Function1<? super q1, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        q1 q1Var = new q1(i10);
        builderAction.invoke(q1Var);
        return q1Var;
    }

    @qd.l
    public static final r b(@qd.l Function1<? super q1, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        q1 q1Var = new q1(0, 1, null);
        builderAction.invoke(q1Var);
        return q1Var;
    }

    @qd.l
    public static final r c() {
        return f6186a;
    }

    @qd.l
    public static final r d() {
        return f6186a;
    }

    @qd.l
    public static final r e(float f10, float f11) {
        q1 q1Var = new q1(0, 1, null);
        q1Var.k0(f10, f11);
        return q1Var;
    }

    @qd.l
    public static final r f(float f10, float f11, float f12, float f13) {
        q1 q1Var = new q1(0, 1, null);
        q1Var.k0(f10, f11);
        q1Var.k0(f12, f13);
        return q1Var;
    }

    @qd.l
    public static final r g(float f10, float f11, float f12, float f13, float f14, float f15) {
        q1 q1Var = new q1(0, 1, null);
        q1Var.k0(f10, f11);
        q1Var.k0(f12, f13);
        q1Var.k0(f14, f15);
        return q1Var;
    }

    @qd.l
    public static final r h(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        q1 q1Var = new q1(0, 1, null);
        q1Var.k0(f10, f11);
        q1Var.k0(f12, f13);
        q1Var.k0(f14, f15);
        q1Var.k0(f16, f17);
        return q1Var;
    }

    @qd.l
    public static final r i(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19) {
        q1 q1Var = new q1(0, 1, null);
        q1Var.k0(f10, f11);
        q1Var.k0(f12, f13);
        q1Var.k0(f14, f15);
        q1Var.k0(f16, f17);
        q1Var.k0(f18, f19);
        return q1Var;
    }

    @qd.l
    public static final q1 j() {
        return new q1(0, 1, null);
    }

    @qd.l
    public static final q1 k(float f10, float f11) {
        q1 q1Var = new q1(0, 1, null);
        q1Var.k0(f10, f11);
        return q1Var;
    }

    @qd.l
    public static final q1 l(float f10, float f11, float f12, float f13) {
        q1 q1Var = new q1(0, 1, null);
        q1Var.k0(f10, f11);
        q1Var.k0(f12, f13);
        return q1Var;
    }

    @qd.l
    public static final q1 m(float f10, float f11, float f12, float f13, float f14, float f15) {
        q1 q1Var = new q1(0, 1, null);
        q1Var.k0(f10, f11);
        q1Var.k0(f12, f13);
        q1Var.k0(f14, f15);
        return q1Var;
    }

    @qd.l
    public static final q1 n(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        q1 q1Var = new q1(0, 1, null);
        q1Var.k0(f10, f11);
        q1Var.k0(f12, f13);
        q1Var.k0(f14, f15);
        q1Var.k0(f16, f17);
        return q1Var;
    }

    @qd.l
    public static final q1 o(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19) {
        q1 q1Var = new q1(0, 1, null);
        q1Var.k0(f10, f11);
        q1Var.k0(f12, f13);
        q1Var.k0(f14, f15);
        q1Var.k0(f16, f17);
        q1Var.k0(f18, f19);
        return q1Var;
    }
}