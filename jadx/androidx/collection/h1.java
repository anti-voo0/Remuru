package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LongSet.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u0010\u001a\u00020\u00002\n\u0010\u000f\u001a\u00020\u000e\"\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011\u001a\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001d\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018\u001a%\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0019\u0010\u001b\u001a\u00020\u00122\n\u0010\u000f\u001a\u00020\u000e\"\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001c\u001a9\u0010!\u001a\u00020\u00002\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0002\b\u001fH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b!\u0010\"\u001aA\u0010%\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0002\b\u001fH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b%\u0010&\u001a\u0018\u0010'\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020\u0004H\u0080\b¢\u0006\u0004\b'\u0010(\"\u0014\u0010*\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010)\"\u001a\u0010.\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010+\u001a\u0004\b,\u0010-\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006/"}, d2 = {"Landroidx/collection/g1;", "c", "()Landroidx/collection/g1;", "f", "", "element1", "g", "(J)Landroidx/collection/g1;", "element2", "h", "(JJ)Landroidx/collection/g1;", "element3", "i", "(JJJ)Landroidx/collection/g1;", "", "elements", "j", "([J)Landroidx/collection/g1;", "Landroidx/collection/i2;", "k", "()Landroidx/collection/i2;", "l", "(J)Landroidx/collection/i2;", "m", "(JJ)Landroidx/collection/i2;", "n", "(JJJ)Landroidx/collection/i2;", "o", "([J)Landroidx/collection/i2;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/collection/g1;", "", "initialCapacity", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/collection/g1;", "e", "(J)I", "Landroidx/collection/i2;", "EmptyLongSet", "[J", "d", "()[J", "EmptyLongArray", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLongSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongSet.kt\nandroidx/collection/LongSetKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,885:1\n1#2:886\n*E\n"})
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final i2 f5997a = new i2(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final long[] f5998b = new long[0];

    @qd.l
    public static final g1 a(int i10, @qd.l Function1<? super i2, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        i2 i2Var = new i2(i10);
        builderAction.invoke(i2Var);
        return i2Var;
    }

    @qd.l
    public static final g1 b(@qd.l Function1<? super i2, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        i2 i2Var = new i2(0, 1, null);
        builderAction.invoke(i2Var);
        return i2Var;
    }

    @qd.l
    public static final g1 c() {
        return f5997a;
    }

    @qd.l
    public static final long[] d() {
        return f5998b;
    }

    public static final int e(long j10) {
        int iHashCode = Long.hashCode(j10) * i3.f6021j;
        return iHashCode ^ (iHashCode << 16);
    }

    @qd.l
    public static final g1 f() {
        return f5997a;
    }

    @qd.l
    public static final g1 g(long j10) {
        return l(j10);
    }

    @qd.l
    public static final g1 h(long j10, long j11) {
        return m(j10, j11);
    }

    @qd.l
    public static final g1 i(long j10, long j11, long j12) {
        return n(j10, j11, j12);
    }

    @qd.l
    public static final g1 j(@qd.l long... elements) {
        Intrinsics.p(elements, "elements");
        i2 i2Var = new i2(elements.length);
        i2Var.W(elements);
        return i2Var;
    }

    @qd.l
    public static final i2 k() {
        return new i2(0, 1, null);
    }

    @qd.l
    public static final i2 l(long j10) {
        i2 i2Var = new i2(1);
        i2Var.U(j10);
        return i2Var;
    }

    @qd.l
    public static final i2 m(long j10, long j11) {
        i2 i2Var = new i2(2);
        i2Var.U(j10);
        i2Var.U(j11);
        return i2Var;
    }

    @qd.l
    public static final i2 n(long j10, long j11, long j12) {
        i2 i2Var = new i2(3);
        i2Var.U(j10);
        i2Var.U(j11);
        i2Var.U(j12);
        return i2Var;
    }

    @qd.l
    public static final i2 o(@qd.l long... elements) {
        Intrinsics.p(elements, "elements");
        i2 i2Var = new i2(elements.length);
        i2Var.W(elements);
        return i2Var;
    }
}