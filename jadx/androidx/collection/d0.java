package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FloatSet.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u0010\u001a\u00020\u00002\n\u0010\u000f\u001a\u00020\u000e\"\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011\u001a\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001d\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018\u001a%\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0019\u0010\u001b\u001a\u00020\u00122\n\u0010\u000f\u001a\u00020\u000e\"\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001c\u001a9\u0010!\u001a\u00020\u00002\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0002\b\u001fH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b!\u0010\"\u001aA\u0010%\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0002\b\u001fH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b%\u0010&\u001a\u0018\u0010'\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020\u0004H\u0080\b¢\u0006\u0004\b'\u0010(\"\u0014\u0010*\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010)\"\u001a\u0010.\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010+\u001a\u0004\b,\u0010-\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006/"}, d2 = {"Landroidx/collection/c0;", "c", "()Landroidx/collection/c0;", "d", "", "element1", "e", "(F)Landroidx/collection/c0;", "element2", "f", "(FF)Landroidx/collection/c0;", "element3", "g", "(FFF)Landroidx/collection/c0;", "", "elements", "h", "([F)Landroidx/collection/c0;", "Landroidx/collection/v1;", "k", "()Landroidx/collection/v1;", "l", "(F)Landroidx/collection/v1;", "m", "(FF)Landroidx/collection/v1;", "n", "(FFF)Landroidx/collection/v1;", "o", "([F)Landroidx/collection/v1;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/collection/c0;", "", "initialCapacity", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/collection/c0;", "j", "(F)I", "Landroidx/collection/v1;", "EmptyFloatSet", "[F", "i", "()[F", "EmptyFloatArray", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatSet.kt\nandroidx/collection/FloatSetKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,886:1\n1#2:887\n*E\n"})
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final v1 f5941a = new v1(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final float[] f5942b = new float[0];

    @qd.l
    public static final c0 a(int i10, @qd.l Function1<? super v1, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        v1 v1Var = new v1(i10);
        builderAction.invoke(v1Var);
        return v1Var;
    }

    @qd.l
    public static final c0 b(@qd.l Function1<? super v1, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        v1 v1Var = new v1(0, 1, null);
        builderAction.invoke(v1Var);
        return v1Var;
    }

    @qd.l
    public static final c0 c() {
        return f5941a;
    }

    @qd.l
    public static final c0 d() {
        return f5941a;
    }

    @qd.l
    public static final c0 e(float f10) {
        return l(f10);
    }

    @qd.l
    public static final c0 f(float f10, float f11) {
        return m(f10, f11);
    }

    @qd.l
    public static final c0 g(float f10, float f11, float f12) {
        return n(f10, f11, f12);
    }

    @qd.l
    public static final c0 h(@qd.l float... elements) {
        Intrinsics.p(elements, "elements");
        v1 v1Var = new v1(elements.length);
        v1Var.W(elements);
        return v1Var;
    }

    @qd.l
    public static final float[] i() {
        return f5942b;
    }

    public static final int j(float f10) {
        int iHashCode = Float.hashCode(f10) * i3.f6021j;
        return iHashCode ^ (iHashCode << 16);
    }

    @qd.l
    public static final v1 k() {
        return new v1(0, 1, null);
    }

    @qd.l
    public static final v1 l(float f10) {
        v1 v1Var = new v1(1);
        v1Var.U(f10);
        return v1Var;
    }

    @qd.l
    public static final v1 m(float f10, float f11) {
        v1 v1Var = new v1(2);
        v1Var.U(f10);
        v1Var.U(f11);
        return v1Var;
    }

    @qd.l
    public static final v1 n(float f10, float f11, float f12) {
        v1 v1Var = new v1(3);
        v1Var.U(f10);
        v1Var.U(f11);
        v1Var.U(f12);
        return v1Var;
    }

    @qd.l
    public static final v1 o(@qd.l float... elements) {
        Intrinsics.p(elements, "elements");
        v1 v1Var = new v1(elements.length);
        v1Var.W(elements);
        return v1Var;
    }
}