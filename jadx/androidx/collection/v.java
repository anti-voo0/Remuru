package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FloatIntMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u001d\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r\u001a=\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011\u001aM\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015\u001a]\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019\u001a\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001d\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001e\u001a-\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010 \u001a=\u0010!\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"\u001aM\u0010#\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b#\u0010$\u001a]\u0010%\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b%\u0010&\u001a9\u0010+\u001a\u00020\u00002\u0017\u0010*\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020(0'¢\u0006\u0002\b)H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b+\u0010,\u001aA\u0010.\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u00062\u0017\u0010*\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020(0'¢\u0006\u0002\b)H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b.\u0010/\"\u0014\u00101\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00100\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00062"}, d2 = {"Landroidx/collection/u;", "c", "()Landroidx/collection/u;", "d", "", "key1", "", "value1", "e", "(FI)Landroidx/collection/u;", "key2", "value2", "f", "(FIFI)Landroidx/collection/u;", "key3", "value3", "g", "(FIFIFI)Landroidx/collection/u;", "key4", "value4", "h", "(FIFIFIFI)Landroidx/collection/u;", "key5", "value5", "i", "(FIFIFIFIFI)Landroidx/collection/u;", "Landroidx/collection/r1;", "j", "()Landroidx/collection/r1;", "k", "(FI)Landroidx/collection/r1;", "l", "(FIFI)Landroidx/collection/r1;", "m", "(FIFIFI)Landroidx/collection/r1;", "n", "(FIFIFIFI)Landroidx/collection/r1;", "o", "(FIFIFIFIFI)Landroidx/collection/r1;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/collection/u;", "initialCapacity", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/collection/u;", "Landroidx/collection/r1;", "EmptyFloatIntMap", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatIntMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatIntMap.kt\nandroidx/collection/FloatIntMapKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1034:1\n1#2:1035\n*E\n"})
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final r1 f6257a = new r1(0);

    @qd.l
    public static final u a(int i10, @qd.l Function1<? super r1, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        r1 r1Var = new r1(i10);
        builderAction.invoke(r1Var);
        return r1Var;
    }

    @qd.l
    public static final u b(@qd.l Function1<? super r1, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        r1 r1Var = new r1(0, 1, null);
        builderAction.invoke(r1Var);
        return r1Var;
    }

    @qd.l
    public static final u c() {
        return f6257a;
    }

    @qd.l
    public static final u d() {
        return f6257a;
    }

    @qd.l
    public static final u e(float f10, int i10) {
        r1 r1Var = new r1(0, 1, null);
        r1Var.k0(f10, i10);
        return r1Var;
    }

    @qd.l
    public static final u f(float f10, int i10, float f11, int i11) {
        r1 r1Var = new r1(0, 1, null);
        r1Var.k0(f10, i10);
        r1Var.k0(f11, i11);
        return r1Var;
    }

    @qd.l
    public static final u g(float f10, int i10, float f11, int i11, float f12, int i12) {
        r1 r1Var = new r1(0, 1, null);
        r1Var.k0(f10, i10);
        r1Var.k0(f11, i11);
        r1Var.k0(f12, i12);
        return r1Var;
    }

    @qd.l
    public static final u h(float f10, int i10, float f11, int i11, float f12, int i12, float f13, int i13) {
        r1 r1Var = new r1(0, 1, null);
        r1Var.k0(f10, i10);
        r1Var.k0(f11, i11);
        r1Var.k0(f12, i12);
        r1Var.k0(f13, i13);
        return r1Var;
    }

    @qd.l
    public static final u i(float f10, int i10, float f11, int i11, float f12, int i12, float f13, int i13, float f14, int i14) {
        r1 r1Var = new r1(0, 1, null);
        r1Var.k0(f10, i10);
        r1Var.k0(f11, i11);
        r1Var.k0(f12, i12);
        r1Var.k0(f13, i13);
        r1Var.k0(f14, i14);
        return r1Var;
    }

    @qd.l
    public static final r1 j() {
        return new r1(0, 1, null);
    }

    @qd.l
    public static final r1 k(float f10, int i10) {
        r1 r1Var = new r1(0, 1, null);
        r1Var.k0(f10, i10);
        return r1Var;
    }

    @qd.l
    public static final r1 l(float f10, int i10, float f11, int i11) {
        r1 r1Var = new r1(0, 1, null);
        r1Var.k0(f10, i10);
        r1Var.k0(f11, i11);
        return r1Var;
    }

    @qd.l
    public static final r1 m(float f10, int i10, float f11, int i11, float f12, int i12) {
        r1 r1Var = new r1(0, 1, null);
        r1Var.k0(f10, i10);
        r1Var.k0(f11, i11);
        r1Var.k0(f12, i12);
        return r1Var;
    }

    @qd.l
    public static final r1 n(float f10, int i10, float f11, int i11, float f12, int i12, float f13, int i13) {
        r1 r1Var = new r1(0, 1, null);
        r1Var.k0(f10, i10);
        r1Var.k0(f11, i11);
        r1Var.k0(f12, i12);
        r1Var.k0(f13, i13);
        return r1Var;
    }

    @qd.l
    public static final r1 o(float f10, int i10, float f11, int i11, float f12, int i12, float f13, int i13, float f14, int i14) {
        r1 r1Var = new r1(0, 1, null);
        r1Var.k0(f10, i10);
        r1Var.k0(f11, i11);
        r1Var.k0(f12, i12);
        r1Var.k0(f13, i13);
        r1Var.k0(f14, i14);
        return r1Var;
    }
}