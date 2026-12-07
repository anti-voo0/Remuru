package androidx.compose.foundation.text.selection;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SelectionLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJU\u0010&\u001a\u00020%2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010(\u001a\u0004\b+\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b)\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b+\u00102\u001a\u0004\b3\u00104R'\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r8\u0006¢\u0006\f\n\u0004\b3\u00105\u001a\u0004\b6\u00107R\u0014\u0010:\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00109R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020%0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010<R\u0016\u0010?\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010>R\u0016\u0010A\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010>R\u0016\u0010C\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010>¨\u0006D"}, d2 = {"Landroidx/compose/foundation/text/selection/g2;", "", "Lo0/g;", "currentPosition", "previousHandlePosition", "Landroidx/compose/ui/layout/j0;", "containerCoordinates", "", "isStartHandle", "Landroidx/compose/foundation/text/selection/w0;", "previousSelection", "Ljava/util/Comparator;", "", "Lkotlin/Comparator;", "selectableIdOrderingComparator", "<init>", "(JJLandroidx/compose/ui/layout/j0;ZLandroidx/compose/foundation/text/selection/w0;Ljava/util/Comparator;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "slot", "Landroidx/compose/foundation/text/selection/r;", "xPositionDirection", "yPositionDirection", "i", "(ILandroidx/compose/foundation/text/selection/r;Landroidx/compose/foundation/text/selection/r;)I", "Landroidx/compose/foundation/text/selection/f2;", "b", "()Landroidx/compose/foundation/text/selection/f2;", "selectableId", "rawStartHandleOffset", "startXHandleDirection", "startYHandleDirection", "rawEndHandleOffset", "endXHandleDirection", "endYHandleDirection", "rawPreviousHandleOffset", "Landroidx/compose/ui/text/m4;", "textLayoutResult", "Landroidx/compose/foundation/text/selection/u0;", "a", "(JILandroidx/compose/foundation/text/selection/r;Landroidx/compose/foundation/text/selection/r;ILandroidx/compose/foundation/text/selection/r;Landroidx/compose/foundation/text/selection/r;ILandroidx/compose/ui/text/m4;)Landroidx/compose/foundation/text/selection/u0;", "J", "d", "()J", "e", "c", "Landroidx/compose/ui/layout/j0;", "()Landroidx/compose/ui/layout/j0;", "Z", "h", "()Z", "Landroidx/compose/foundation/text/selection/w0;", "f", "()Landroidx/compose/foundation/text/selection/w0;", "Ljava/util/Comparator;", "g", "()Ljava/util/Comparator;", "Landroidx/collection/e2;", "Landroidx/collection/e2;", "selectableIdToInfoListIndex", "", "Ljava/util/List;", "infoList", "I", "startSlot", "j", "endSlot", "k", "currentSlot", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class g2 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f15424l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f15425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f15426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.layout.j0 f15427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f15428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final w0 f15429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Comparator<Long> f15430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.collection.e2 f15431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final List<u0> f15432h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f15433i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f15434j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f15435k;

    /* JADX INFO: compiled from: SelectionLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15436a;

        static {
            int[] iArr = new int[r.values().length];
            try {
                iArr[r.BEFORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r.ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[r.AFTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f15436a = iArr;
        }
    }

    public /* synthetic */ g2(long j10, long j11, androidx.compose.ui.layout.j0 j0Var, boolean z10, w0 w0Var, Comparator comparator, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j0Var, z10, w0Var, comparator);
    }

    private final int i(int i10, r rVar, r rVar2) {
        if (i10 == -1) {
            int i11 = a.f15436a[i2.e(rVar, rVar2).ordinal()];
            if (i11 == 1) {
                return this.f15435k - 1;
            }
            if (i11 == 2) {
                return this.f15435k;
            }
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return i10;
    }

    @qd.l
    public final u0 a(long j10, int i10, @qd.l r rVar, @qd.l r rVar2, int i11, @qd.l r rVar3, @qd.l r rVar4, int i12, @qd.l androidx.compose.ui.text.m4 m4Var) {
        this.f15435k += 2;
        u0 u0Var = new u0(j10, this.f15435k, i10, i11, i12, m4Var);
        this.f15433i = i(this.f15433i, rVar, rVar2);
        this.f15434j = i(this.f15434j, rVar3, rVar4);
        this.f15431g.k0(j10, this.f15432h.size());
        this.f15432h.add(u0Var);
        return u0Var;
    }

    @qd.m
    public final f2 b() {
        int i10 = this.f15435k + 1;
        int size = this.f15432h.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            u0 u0Var = (u0) CollectionsKt.m5(this.f15432h);
            int i11 = this.f15433i;
            int i12 = i11 == -1 ? i10 : i11;
            int i13 = this.f15434j;
            return new i4(this.f15428d, i12, i13 == -1 ? i10 : i13, this.f15429e, u0Var);
        }
        androidx.collection.e2 e2Var = this.f15431g;
        List<u0> list = this.f15432h;
        int i14 = this.f15433i;
        int i15 = i14 == -1 ? i10 : i14;
        int i16 = this.f15434j;
        return new x(e2Var, list, i15, i16 == -1 ? i10 : i16, this.f15428d, this.f15429e);
    }

    @qd.l
    public final androidx.compose.ui.layout.j0 c() {
        return this.f15427c;
    }

    public final long d() {
        return this.f15425a;
    }

    public final long e() {
        return this.f15426b;
    }

    @qd.m
    public final w0 f() {
        return this.f15429e;
    }

    @qd.l
    public final Comparator<Long> g() {
        return this.f15430f;
    }

    public final boolean h() {
        return this.f15428d;
    }

    private g2(long j10, long j11, androidx.compose.ui.layout.j0 j0Var, boolean z10, w0 w0Var, Comparator<Long> comparator) {
        this.f15425a = j10;
        this.f15426b = j11;
        this.f15427c = j0Var;
        this.f15428d = z10;
        this.f15429e = w0Var;
        this.f15430f = comparator;
        this.f15431g = androidx.collection.y0.j();
        this.f15432h = new ArrayList();
        this.f15433i = -1;
        this.f15434j = -1;
        this.f15435k = -1;
    }
}