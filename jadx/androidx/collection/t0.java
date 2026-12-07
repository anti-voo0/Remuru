package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IntSet.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u0010\u001a\u00020\u00002\n\u0010\u000f\u001a\u00020\u000e\"\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011\u001a\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001d\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018\u001a%\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0019\u0010\u001b\u001a\u00020\u00122\n\u0010\u000f\u001a\u00020\u000e\"\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001c\u001a9\u0010!\u001a\u00020\u00002\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0002\b\u001fH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b!\u0010\"\u001aA\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u00042\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0002\b\u001fH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b$\u0010%\u001a\u0018\u0010&\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0080\b¢\u0006\u0004\b&\u0010'\"\u0014\u0010)\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010(\"\u001a\u0010-\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010*\u001a\u0004\b+\u0010,\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006."}, d2 = {"Landroidx/collection/s0;", "c", "()Landroidx/collection/s0;", "f", "", "element1", "g", "(I)Landroidx/collection/s0;", "element2", "h", "(II)Landroidx/collection/s0;", "element3", "i", "(III)Landroidx/collection/s0;", "", "elements", "j", "([I)Landroidx/collection/s0;", "Landroidx/collection/b2;", "k", "()Landroidx/collection/b2;", "l", "(I)Landroidx/collection/b2;", "m", "(II)Landroidx/collection/b2;", "n", "(III)Landroidx/collection/b2;", "o", "([I)Landroidx/collection/b2;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/collection/s0;", "initialCapacity", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/collection/s0;", "e", "(I)I", "Landroidx/collection/b2;", "EmptyIntSet", "[I", "d", "()[I", "EmptyIntArray", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIntSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntSet.kt\nandroidx/collection/IntSetKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,884:1\n1#2:885\n*E\n"})
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final b2 f6197a = new b2(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final int[] f6198b = new int[0];

    @qd.l
    public static final s0 a(int i10, @qd.l Function1<? super b2, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        b2 b2Var = new b2(i10);
        builderAction.invoke(b2Var);
        return b2Var;
    }

    @qd.l
    public static final s0 b(@qd.l Function1<? super b2, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        b2 b2Var = new b2(0, 1, null);
        builderAction.invoke(b2Var);
        return b2Var;
    }

    @qd.l
    public static final s0 c() {
        return f6197a;
    }

    @qd.l
    public static final int[] d() {
        return f6198b;
    }

    public static final int e(int i10) {
        int iHashCode = Integer.hashCode(i10) * i3.f6021j;
        return iHashCode ^ (iHashCode << 16);
    }

    @qd.l
    public static final s0 f() {
        return f6197a;
    }

    @qd.l
    public static final s0 g(int i10) {
        return l(i10);
    }

    @qd.l
    public static final s0 h(int i10, int i11) {
        return m(i10, i11);
    }

    @qd.l
    public static final s0 i(int i10, int i11, int i12) {
        return n(i10, i11, i12);
    }

    @qd.l
    public static final s0 j(@qd.l int... elements) {
        Intrinsics.p(elements, "elements");
        b2 b2Var = new b2(elements.length);
        b2Var.W(elements);
        return b2Var;
    }

    @qd.l
    public static final b2 k() {
        return new b2(0, 1, null);
    }

    @qd.l
    public static final b2 l(int i10) {
        b2 b2Var = new b2(1);
        b2Var.U(i10);
        return b2Var;
    }

    @qd.l
    public static final b2 m(int i10, int i11) {
        b2 b2Var = new b2(2);
        b2Var.U(i10);
        b2Var.U(i11);
        return b2Var;
    }

    @qd.l
    public static final b2 n(int i10, int i11, int i12) {
        b2 b2Var = new b2(3);
        b2Var.U(i10);
        b2Var.U(i11);
        b2Var.U(i12);
        return b2Var;
    }

    @qd.l
    public static final b2 o(@qd.l int... elements) {
        Intrinsics.p(elements, "elements");
        b2 b2Var = new b2(elements.length);
        b2Var.W(elements);
        return b2Var;
    }
}