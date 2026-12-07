package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IntList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u0010\u001a\u00020\u00002\n\u0010\u000f\u001a\u00020\u000e\"\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0010\u0010\u0013\u001a\u00020\u0012H\u0086\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001d\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018\u001a%\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001c\u0010\u001b\u001a\u00020\u00122\n\u0010\u000f\u001a\u00020\u000e\"\u00020\u0004H\u0086\b¢\u0006\u0004\b\u001b\u0010\u001c\u001a9\u0010!\u001a\u00020\u00002\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0002\b\u001fH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b!\u0010\"\u001aA\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u00042\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0002\b\u001fH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b$\u0010%\"\u0014\u0010'\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010&\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006("}, d2 = {"Landroidx/collection/m0;", "c", "()Landroidx/collection/m0;", "d", "", "element1", "e", "(I)Landroidx/collection/m0;", "element2", "f", "(II)Landroidx/collection/m0;", "element3", "g", "(III)Landroidx/collection/m0;", "", "elements", "h", "([I)Landroidx/collection/m0;", "Landroidx/collection/y1;", "i", "()Landroidx/collection/y1;", "j", "(I)Landroidx/collection/y1;", "k", "(II)Landroidx/collection/y1;", "l", "(III)Landroidx/collection/y1;", "m", "([I)Landroidx/collection/y1;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/collection/m0;", "initialCapacity", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/collection/m0;", "Landroidx/collection/m0;", "EmptyIntList", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIntList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntList.kt\nandroidx/collection/IntListKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntList.kt\nandroidx/collection/MutableIntList\n*L\n1#1,968:1\n1#2:969\n672#3,2:970\n712#3,2:972\n712#3,2:974\n712#3,2:976\n712#3,2:978\n712#3,2:980\n712#3,2:982\n672#3,2:984\n*S KotlinDebug\n*F\n+ 1 IntList.kt\nandroidx/collection/IntListKt\n*L\n902#1:970,2\n910#1:972,2\n917#1:974,2\n918#1:976,2\n927#1:978,2\n928#1:980,2\n929#1:982,2\n935#1:984,2\n*E\n"})
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final m0 f6089a = new y1(0, null);

    @qd.l
    public static final m0 a(int i10, @qd.l Function1<? super y1, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        y1 y1Var = new y1(i10, null);
        builderAction.invoke(y1Var);
        return y1Var;
    }

    @qd.l
    public static final m0 b(@qd.l Function1<? super y1, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        y1 y1Var = new y1(0, 1, null);
        builderAction.invoke(y1Var);
        return y1Var;
    }

    @qd.l
    public static final m0 c() {
        return f6089a;
    }

    @qd.l
    public static final m0 d() {
        return f6089a;
    }

    @qd.l
    public static final m0 e(int i10) {
        return j(i10);
    }

    @qd.l
    public static final m0 f(int i10, int i11) {
        return k(i10, i11);
    }

    @qd.l
    public static final m0 g(int i10, int i11, int i12) {
        return l(i10, i11, i12);
    }

    @qd.l
    public static final m0 h(@qd.l int... elements) {
        Intrinsics.p(elements, "elements");
        y1 y1Var = new y1(elements.length, null);
        y1Var.d0(y1Var.f6066b, elements);
        return y1Var;
    }

    @qd.l
    public static final y1 i() {
        return new y1(0, 1, null);
    }

    @qd.l
    public static final y1 j(int i10) {
        y1 y1Var = new y1(1, null);
        y1Var.b0(i10);
        return y1Var;
    }

    @qd.l
    public static final y1 k(int i10, int i11) {
        y1 y1Var = new y1(2, null);
        y1Var.b0(i10);
        y1Var.b0(i11);
        return y1Var;
    }

    @qd.l
    public static final y1 l(int i10, int i11, int i12) {
        y1 y1Var = new y1(3, null);
        y1Var.b0(i10);
        y1Var.b0(i11);
        y1Var.b0(i12);
        return y1Var;
    }

    @qd.l
    public static final y1 m(@qd.l int... elements) {
        Intrinsics.p(elements, "elements");
        y1 y1Var = new y1(elements.length, null);
        y1Var.d0(y1Var.f6066b, elements);
        return y1Var;
    }
}