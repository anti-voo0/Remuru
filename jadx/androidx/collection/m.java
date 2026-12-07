package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DoubleList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u0013\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u0010\u001a\u00020\u00002\n\u0010\u000f\u001a\u00020\u000e\"\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0010\u0010\u0013\u001a\u00020\u0012H\u0086\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001d\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018\u001a%\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001c\u0010\u001b\u001a\u00020\u00122\n\u0010\u000f\u001a\u00020\u000e\"\u00020\u0004H\u0086\b¢\u0006\u0004\b\u001b\u0010\u001c\u001a9\u0010!\u001a\u00020\u00002\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0002\b\u001fH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b!\u0010\"\u001aA\u0010%\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0002\b\u001fH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b%\u0010&\"\u0014\u0010(\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010'\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006)"}, d2 = {"Landroidx/collection/l;", "h", "()Landroidx/collection/l;", "c", "", "element1", "d", "(D)Landroidx/collection/l;", "element2", "e", "(DD)Landroidx/collection/l;", "element3", "f", "(DDD)Landroidx/collection/l;", "", "elements", "g", "([D)Landroidx/collection/l;", "Landroidx/collection/o1;", "i", "()Landroidx/collection/o1;", "j", "(D)Landroidx/collection/o1;", "k", "(DD)Landroidx/collection/o1;", "l", "(DDD)Landroidx/collection/o1;", "m", "([D)Landroidx/collection/o1;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/collection/l;", "", "initialCapacity", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/collection/l;", "Landroidx/collection/l;", "EmptyDoubleList", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDoubleList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DoubleList.kt\nandroidx/collection/DoubleListKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DoubleList.kt\nandroidx/collection/MutableDoubleList\n*L\n1#1,983:1\n1#2:984\n678#3,2:985\n718#3,2:987\n718#3,2:989\n718#3,2:991\n718#3,2:993\n718#3,2:995\n718#3,2:997\n678#3,2:999\n*S KotlinDebug\n*F\n+ 1 DoubleList.kt\nandroidx/collection/DoubleListKt\n*L\n912#1:985,2\n920#1:987,2\n927#1:989,2\n928#1:991,2\n942#1:993,2\n943#1:995,2\n944#1:997,2\n950#1:999,2\n*E\n"})
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final l f6064a = new o1(0, null);

    @qd.l
    public static final l a(int i10, @qd.l Function1<? super o1, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        o1 o1Var = new o1(i10, null);
        builderAction.invoke(o1Var);
        return o1Var;
    }

    @qd.l
    public static final l b(@qd.l Function1<? super o1, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        o1 o1Var = new o1(0, 1, null);
        builderAction.invoke(o1Var);
        return o1Var;
    }

    @qd.l
    public static final l c() {
        return f6064a;
    }

    @qd.l
    public static final l d(double d10) {
        return j(d10);
    }

    @qd.l
    public static final l e(double d10, double d11) {
        return k(d10, d11);
    }

    @qd.l
    public static final l f(double d10, double d11, double d12) {
        return l(d10, d11, d12);
    }

    @qd.l
    public static final l g(@qd.l double... elements) {
        Intrinsics.p(elements, "elements");
        o1 o1Var = new o1(elements.length, null);
        o1Var.d0(o1Var.f6044b, elements);
        return o1Var;
    }

    @qd.l
    public static final l h() {
        return f6064a;
    }

    @qd.l
    public static final o1 i() {
        return new o1(0, 1, null);
    }

    @qd.l
    public static final o1 j(double d10) {
        o1 o1Var = new o1(1, null);
        o1Var.b0(d10);
        return o1Var;
    }

    @qd.l
    public static final o1 k(double d10, double d11) {
        o1 o1Var = new o1(2, null);
        o1Var.b0(d10);
        o1Var.b0(d11);
        return o1Var;
    }

    @qd.l
    public static final o1 l(double d10, double d11, double d12) {
        o1 o1Var = new o1(3, null);
        o1Var.b0(d10);
        o1Var.b0(d11);
        o1Var.b0(d12);
        return o1Var;
    }

    @qd.l
    public static final o1 m(@qd.l double... elements) {
        Intrinsics.p(elements, "elements");
        o1 o1Var = new o1(elements.length, null);
        o1Var.d0(o1Var.f6044b, elements);
        return o1Var;
    }
}