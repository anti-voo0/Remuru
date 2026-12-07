package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LongList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u0010\u001a\u00020\u00002\n\u0010\u000f\u001a\u00020\u000e\"\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0010\u0010\u0013\u001a\u00020\u0012H\u0086\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001d\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018\u001a%\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001c\u0010\u001b\u001a\u00020\u00122\n\u0010\u000f\u001a\u00020\u000e\"\u00020\u0004H\u0086\b¢\u0006\u0004\b\u001b\u0010\u001c\u001a9\u0010!\u001a\u00020\u00002\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0002\b\u001fH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b!\u0010\"\u001aA\u0010%\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0002\b\u001fH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b%\u0010&\"\u0014\u0010(\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010'\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006)"}, d2 = {"Landroidx/collection/z0;", "c", "()Landroidx/collection/z0;", "d", "", "element1", "e", "(J)Landroidx/collection/z0;", "element2", "f", "(JJ)Landroidx/collection/z0;", "element3", "g", "(JJJ)Landroidx/collection/z0;", "", "elements", "h", "([J)Landroidx/collection/z0;", "Landroidx/collection/f2;", "i", "()Landroidx/collection/f2;", "j", "(J)Landroidx/collection/f2;", "k", "(JJ)Landroidx/collection/f2;", "l", "(JJJ)Landroidx/collection/f2;", "m", "([J)Landroidx/collection/f2;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/collection/z0;", "", "initialCapacity", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/collection/z0;", "Landroidx/collection/z0;", "EmptyLongList", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLongList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongList.kt\nandroidx/collection/LongListKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 LongList.kt\nandroidx/collection/MutableLongList\n*L\n1#1,972:1\n1#2:973\n673#3,2:974\n713#3,2:976\n713#3,2:978\n713#3,2:980\n713#3,2:982\n713#3,2:984\n713#3,2:986\n673#3,2:988\n*S KotlinDebug\n*F\n+ 1 LongList.kt\nandroidx/collection/LongListKt\n*L\n905#1:974,2\n913#1:976,2\n920#1:978,2\n921#1:980,2\n931#1:982,2\n932#1:984,2\n933#1:986,2\n939#1:988,2\n*E\n"})
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final z0 f5902a = new f2(0, null);

    @qd.l
    public static final z0 a(int i10, @qd.l Function1<? super f2, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        f2 f2Var = new f2(i10, null);
        builderAction.invoke(f2Var);
        return f2Var;
    }

    @qd.l
    public static final z0 b(@qd.l Function1<? super f2, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        f2 f2Var = new f2(0, 1, null);
        builderAction.invoke(f2Var);
        return f2Var;
    }

    @qd.l
    public static final z0 c() {
        return f5902a;
    }

    @qd.l
    public static final z0 d() {
        return f5902a;
    }

    @qd.l
    public static final z0 e(long j10) {
        return j(j10);
    }

    @qd.l
    public static final z0 f(long j10, long j11) {
        return k(j10, j11);
    }

    @qd.l
    public static final z0 g(long j10, long j11, long j12) {
        return l(j10, j11, j12);
    }

    @qd.l
    public static final z0 h(@qd.l long... elements) {
        Intrinsics.p(elements, "elements");
        f2 f2Var = new f2(elements.length, null);
        f2Var.d0(f2Var.f6295b, elements);
        return f2Var;
    }

    @qd.l
    public static final f2 i() {
        return new f2(0, 1, null);
    }

    @qd.l
    public static final f2 j(long j10) {
        f2 f2Var = new f2(1, null);
        f2Var.b0(j10);
        return f2Var;
    }

    @qd.l
    public static final f2 k(long j10, long j11) {
        f2 f2Var = new f2(2, null);
        f2Var.b0(j10);
        f2Var.b0(j11);
        return f2Var;
    }

    @qd.l
    public static final f2 l(long j10, long j11, long j12) {
        f2 f2Var = new f2(3, null);
        f2Var.b0(j10);
        f2Var.b0(j11);
        f2Var.b0(j12);
        return f2Var;
    }

    @qd.l
    public static final f2 m(@qd.l long... elements) {
        Intrinsics.p(elements, "elements");
        f2 f2Var = new f2(elements.length, null);
        f2Var.d0(f2Var.f6295b, elements);
        return f2Var;
    }
}