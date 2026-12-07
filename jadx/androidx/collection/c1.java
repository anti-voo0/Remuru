package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LongLongMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u001d\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f\u001a=\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010\u001aM\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014\u001a]\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018\u001a\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001d\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001d\u001a-\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001f\u001a=\u0010 \u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b \u0010!\u001aM\u0010\"\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#\u001a]\u0010$\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b$\u0010%\u001a9\u0010*\u001a\u00020\u00002\u0017\u0010)\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020'0&¢\u0006\u0002\b(H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b*\u0010+\u001aA\u0010.\u001a\u00020\u00002\u0006\u0010-\u001a\u00020,2\u0017\u0010)\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020'0&¢\u0006\u0002\b(H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b.\u0010/\"\u0014\u00101\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00100\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00062"}, d2 = {"Landroidx/collection/b1;", "c", "()Landroidx/collection/b1;", "d", "", "key1", "value1", "e", "(JJ)Landroidx/collection/b1;", "key2", "value2", "f", "(JJJJ)Landroidx/collection/b1;", "key3", "value3", "g", "(JJJJJJ)Landroidx/collection/b1;", "key4", "value4", "h", "(JJJJJJJJ)Landroidx/collection/b1;", "key5", "value5", "i", "(JJJJJJJJJJ)Landroidx/collection/b1;", "Landroidx/collection/g2;", "j", "()Landroidx/collection/g2;", "k", "(JJ)Landroidx/collection/g2;", "l", "(JJJJ)Landroidx/collection/g2;", "m", "(JJJJJJ)Landroidx/collection/g2;", "n", "(JJJJJJJJ)Landroidx/collection/g2;", "o", "(JJJJJJJJJJ)Landroidx/collection/g2;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/collection/b1;", "", "initialCapacity", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/collection/b1;", "Landroidx/collection/g2;", "EmptyLongLongMap", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLongLongMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongLongMap.kt\nandroidx/collection/LongLongMapKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1034:1\n1#2:1035\n*E\n"})
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final g2 f5922a = new g2(0);

    @qd.l
    public static final b1 a(int i10, @qd.l Function1<? super g2, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        g2 g2Var = new g2(i10);
        builderAction.invoke(g2Var);
        return g2Var;
    }

    @qd.l
    public static final b1 b(@qd.l Function1<? super g2, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        g2 g2Var = new g2(0, 1, null);
        builderAction.invoke(g2Var);
        return g2Var;
    }

    @qd.l
    public static final b1 c() {
        return f5922a;
    }

    @qd.l
    public static final b1 d() {
        return f5922a;
    }

    @qd.l
    public static final b1 e(long j10, long j11) {
        g2 g2Var = new g2(0, 1, null);
        g2Var.k0(j10, j11);
        return g2Var;
    }

    @qd.l
    public static final b1 f(long j10, long j11, long j12, long j13) {
        g2 g2Var = new g2(0, 1, null);
        g2Var.k0(j10, j11);
        g2Var.k0(j12, j13);
        return g2Var;
    }

    @qd.l
    public static final b1 g(long j10, long j11, long j12, long j13, long j14, long j15) {
        g2 g2Var = new g2(0, 1, null);
        g2Var.k0(j10, j11);
        g2Var.k0(j12, j13);
        g2Var.k0(j14, j15);
        return g2Var;
    }

    @qd.l
    public static final b1 h(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17) {
        g2 g2Var = new g2(0, 1, null);
        g2Var.k0(j10, j11);
        g2Var.k0(j12, j13);
        g2Var.k0(j14, j15);
        g2Var.k0(j16, j17);
        return g2Var;
    }

    @qd.l
    public static final b1 i(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19) {
        g2 g2Var = new g2(0, 1, null);
        g2Var.k0(j10, j11);
        g2Var.k0(j12, j13);
        g2Var.k0(j14, j15);
        g2Var.k0(j16, j17);
        g2Var.k0(j18, j19);
        return g2Var;
    }

    @qd.l
    public static final g2 j() {
        return new g2(0, 1, null);
    }

    @qd.l
    public static final g2 k(long j10, long j11) {
        g2 g2Var = new g2(0, 1, null);
        g2Var.k0(j10, j11);
        return g2Var;
    }

    @qd.l
    public static final g2 l(long j10, long j11, long j12, long j13) {
        g2 g2Var = new g2(0, 1, null);
        g2Var.k0(j10, j11);
        g2Var.k0(j12, j13);
        return g2Var;
    }

    @qd.l
    public static final g2 m(long j10, long j11, long j12, long j13, long j14, long j15) {
        g2 g2Var = new g2(0, 1, null);
        g2Var.k0(j10, j11);
        g2Var.k0(j12, j13);
        g2Var.k0(j14, j15);
        return g2Var;
    }

    @qd.l
    public static final g2 n(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17) {
        g2 g2Var = new g2(0, 1, null);
        g2Var.k0(j10, j11);
        g2Var.k0(j12, j13);
        g2Var.k0(j14, j15);
        g2Var.k0(j16, j17);
        return g2Var;
    }

    @qd.l
    public static final g2 o(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19) {
        g2 g2Var = new g2(0, 1, null);
        g2Var.k0(j10, j11);
        g2Var.k0(j12, j13);
        g2Var.k0(j14, j15);
        g2Var.k0(j16, j17);
        g2Var.k0(j18, j19);
        return g2Var;
    }
}