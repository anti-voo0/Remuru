package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IntIntMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u001d\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f\u001a=\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010\u001aM\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014\u001a]\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018\u001a\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001d\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001d\u001a-\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001f\u001a=\u0010 \u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b \u0010!\u001aM\u0010\"\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#\u001a]\u0010$\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b$\u0010%\u001a9\u0010*\u001a\u00020\u00002\u0017\u0010)\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020'0&¢\u0006\u0002\b(H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b*\u0010+\u001aA\u0010-\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u00042\u0017\u0010)\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020'0&¢\u0006\u0002\b(H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b-\u0010.\"\u0014\u00100\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010/\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00061"}, d2 = {"Landroidx/collection/h0;", "c", "()Landroidx/collection/h0;", "d", "", "key1", "value1", "e", "(II)Landroidx/collection/h0;", "key2", "value2", "f", "(IIII)Landroidx/collection/h0;", "key3", "value3", "g", "(IIIIII)Landroidx/collection/h0;", "key4", "value4", "h", "(IIIIIIII)Landroidx/collection/h0;", "key5", "value5", "i", "(IIIIIIIIII)Landroidx/collection/h0;", "Landroidx/collection/x1;", "j", "()Landroidx/collection/x1;", "k", "(II)Landroidx/collection/x1;", "l", "(IIII)Landroidx/collection/x1;", "m", "(IIIIII)Landroidx/collection/x1;", "n", "(IIIIIIII)Landroidx/collection/x1;", "o", "(IIIIIIIIII)Landroidx/collection/x1;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/collection/h0;", "initialCapacity", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/collection/h0;", "Landroidx/collection/x1;", "EmptyIntIntMap", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIntIntMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntIntMap.kt\nandroidx/collection/IntIntMapKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1034:1\n1#2:1035\n*E\n"})
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final x1 f6006a = new x1(0);

    @qd.l
    public static final h0 a(int i10, @qd.l Function1<? super x1, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        x1 x1Var = new x1(i10);
        builderAction.invoke(x1Var);
        return x1Var;
    }

    @qd.l
    public static final h0 b(@qd.l Function1<? super x1, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        x1 x1Var = new x1(0, 1, null);
        builderAction.invoke(x1Var);
        return x1Var;
    }

    @qd.l
    public static final h0 c() {
        return f6006a;
    }

    @qd.l
    public static final h0 d() {
        return f6006a;
    }

    @qd.l
    public static final h0 e(int i10, int i11) {
        x1 x1Var = new x1(0, 1, null);
        x1Var.k0(i10, i11);
        return x1Var;
    }

    @qd.l
    public static final h0 f(int i10, int i11, int i12, int i13) {
        x1 x1Var = new x1(0, 1, null);
        x1Var.k0(i10, i11);
        x1Var.k0(i12, i13);
        return x1Var;
    }

    @qd.l
    public static final h0 g(int i10, int i11, int i12, int i13, int i14, int i15) {
        x1 x1Var = new x1(0, 1, null);
        x1Var.k0(i10, i11);
        x1Var.k0(i12, i13);
        x1Var.k0(i14, i15);
        return x1Var;
    }

    @qd.l
    public static final h0 h(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        x1 x1Var = new x1(0, 1, null);
        x1Var.k0(i10, i11);
        x1Var.k0(i12, i13);
        x1Var.k0(i14, i15);
        x1Var.k0(i16, i17);
        return x1Var;
    }

    @qd.l
    public static final h0 i(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
        x1 x1Var = new x1(0, 1, null);
        x1Var.k0(i10, i11);
        x1Var.k0(i12, i13);
        x1Var.k0(i14, i15);
        x1Var.k0(i16, i17);
        x1Var.k0(i18, i19);
        return x1Var;
    }

    @qd.l
    public static final x1 j() {
        return new x1(0, 1, null);
    }

    @qd.l
    public static final x1 k(int i10, int i11) {
        x1 x1Var = new x1(0, 1, null);
        x1Var.k0(i10, i11);
        return x1Var;
    }

    @qd.l
    public static final x1 l(int i10, int i11, int i12, int i13) {
        x1 x1Var = new x1(0, 1, null);
        x1Var.k0(i10, i11);
        x1Var.k0(i12, i13);
        return x1Var;
    }

    @qd.l
    public static final x1 m(int i10, int i11, int i12, int i13, int i14, int i15) {
        x1 x1Var = new x1(0, 1, null);
        x1Var.k0(i10, i11);
        x1Var.k0(i12, i13);
        x1Var.k0(i14, i15);
        return x1Var;
    }

    @qd.l
    public static final x1 n(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        x1 x1Var = new x1(0, 1, null);
        x1Var.k0(i10, i11);
        x1Var.k0(i12, i13);
        x1Var.k0(i14, i15);
        x1Var.k0(i16, i17);
        return x1Var;
    }

    @qd.l
    public static final x1 o(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
        x1 x1Var = new x1(0, 1, null);
        x1Var.k0(i10, i11);
        x1Var.k0(i12, i13);
        x1Var.k0(i14, i15);
        x1Var.k0(i16, i17);
        x1Var.k0(i18, i19);
        return x1Var;
    }
}