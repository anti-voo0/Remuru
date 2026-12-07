package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FloatList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u0010\u001a\u00020\u00002\n\u0010\u000f\u001a\u00020\u000e\"\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0010\u0010\u0013\u001a\u00020\u0012H\u0086\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001d\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018\u001a%\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001c\u0010\u001b\u001a\u00020\u00122\n\u0010\u000f\u001a\u00020\u000e\"\u00020\u0004H\u0086\b¢\u0006\u0004\b\u001b\u0010\u001c\u001a9\u0010!\u001a\u00020\u00002\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0002\b\u001fH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b!\u0010\"\u001aA\u0010%\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0002\b\u001fH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b%\u0010&\"\u0014\u0010(\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010'\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006)"}, d2 = {"Landroidx/collection/w;", "c", "()Landroidx/collection/w;", "d", "", "element1", "e", "(F)Landroidx/collection/w;", "element2", "f", "(FF)Landroidx/collection/w;", "element3", "g", "(FFF)Landroidx/collection/w;", "", "elements", "h", "([F)Landroidx/collection/w;", "Landroidx/collection/s1;", "i", "()Landroidx/collection/s1;", "j", "(F)Landroidx/collection/s1;", "k", "(FF)Landroidx/collection/s1;", "l", "(FFF)Landroidx/collection/s1;", "m", "([F)Landroidx/collection/s1;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/collection/w;", "", "initialCapacity", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/collection/w;", "Landroidx/collection/w;", "EmptyFloatList", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatList.kt\nandroidx/collection/FloatListKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FloatList.kt\nandroidx/collection/MutableFloatList\n*L\n1#1,976:1\n1#2:977\n675#3,2:978\n715#3,2:980\n715#3,2:982\n715#3,2:984\n715#3,2:986\n715#3,2:988\n715#3,2:990\n675#3,2:992\n*S KotlinDebug\n*F\n+ 1 FloatList.kt\nandroidx/collection/FloatListKt\n*L\n909#1:978,2\n917#1:980,2\n924#1:982,2\n925#1:984,2\n935#1:986,2\n936#1:988,2\n937#1:990,2\n943#1:992,2\n*E\n"})
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final w f6274a = new s1(0, null);

    @qd.l
    public static final w a(int i10, @qd.l Function1<? super s1, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        s1 s1Var = new s1(i10, null);
        builderAction.invoke(s1Var);
        return s1Var;
    }

    @qd.l
    public static final w b(@qd.l Function1<? super s1, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        s1 s1Var = new s1(0, 1, null);
        builderAction.invoke(s1Var);
        return s1Var;
    }

    @qd.l
    public static final w c() {
        return f6274a;
    }

    @qd.l
    public static final w d() {
        return f6274a;
    }

    @qd.l
    public static final w e(float f10) {
        return j(f10);
    }

    @qd.l
    public static final w f(float f10, float f11) {
        return k(f10, f11);
    }

    @qd.l
    public static final w g(float f10, float f11, float f12) {
        return l(f10, f11, f12);
    }

    @qd.l
    public static final w h(@qd.l float... elements) {
        Intrinsics.p(elements, "elements");
        s1 s1Var = new s1(elements.length, null);
        s1Var.d0(s1Var.f6270b, elements);
        return s1Var;
    }

    @qd.l
    public static final s1 i() {
        return new s1(0, 1, null);
    }

    @qd.l
    public static final s1 j(float f10) {
        s1 s1Var = new s1(1, null);
        s1Var.b0(f10);
        return s1Var;
    }

    @qd.l
    public static final s1 k(float f10, float f11) {
        s1 s1Var = new s1(2, null);
        s1Var.b0(f10);
        s1Var.b0(f11);
        return s1Var;
    }

    @qd.l
    public static final s1 l(float f10, float f11, float f12) {
        s1 s1Var = new s1(3, null);
        s1Var.b0(f10);
        s1Var.b0(f11);
        s1Var.b0(f12);
        return s1Var;
    }

    @qd.l
    public static final s1 m(@qd.l float... elements) {
        Intrinsics.p(elements, "elements");
        s1 s1Var = new s1(elements.length, null);
        s1Var.d0(s1Var.f6270b, elements);
        return s1Var;
    }
}