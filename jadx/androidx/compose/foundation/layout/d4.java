package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.p4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FlowLayoutBuildingBlocks.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u0001:\u0002 \u0016B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017JW\u0010 \u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000f¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\"R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\"R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\"¨\u0006)"}, d2 = {"Landroidx/compose/foundation/layout/d4;", "", "", "maxItemsInMainAxis", "Landroidx/compose/foundation/layout/t4;", "overflow", "Landroidx/compose/foundation/layout/w7;", "constraints", "maxLines", "mainAxisSpacing", "crossAxisSpacing", "<init>", "(ILandroidx/compose/foundation/layout/t4;JIIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/layout/d4$b;", "wrapInfo", "", "hasNext", "lastContentLineIndex", "totalCrossAxisSize", "leftOverMainAxis", "nextIndexInLine", "Landroidx/compose/foundation/layout/d4$a;", "a", "(Landroidx/compose/foundation/layout/d4$b;ZIIII)Landroidx/compose/foundation/layout/d4$a;", "nextItemHasNext", "Landroidx/collection/k0;", "leftOver", "nextSize", "lineIndex", "currentLineCrossAxisSize", "isWrappingRound", "isEllipsisWrap", "b", "(ZIJLandroidx/collection/k0;IIIZZ)Landroidx/compose/foundation/layout/d4$b;", "I", "Landroidx/compose/foundation/layout/t4;", "c", "J", "d", "e", "f", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nFlowLayoutBuildingBlocks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayoutBuildingBlocks.kt\nandroidx/compose/foundation/layout/FlowLayoutBuildingBlocks\n+ 2 RowColumnImpl.kt\nandroidx/compose/foundation/layout/OrientationIndependentConstraints\n*L\n1#1,183:1\n169#2:184\n169#2:185\n*S KotlinDebug\n*F\n+ 1 FlowLayoutBuildingBlocks.kt\nandroidx/compose/foundation/layout/FlowLayoutBuildingBlocks\n*L\n114#1:184\n161#1:185\n*E\n"})
public final class d4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f9844g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final t4 f9846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f9847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f9849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f9850f;

    /* JADX INFO: compiled from: FlowLayoutBuildingBlocks.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0013\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/layout/d4$a;", "", "Landroidx/compose/ui/layout/e1;", "ellipsis", "Landroidx/compose/ui/layout/t2;", "placeable", "Landroidx/collection/k0;", "ellipsisSize", "", "placeEllipsisOnLastContentLine", "<init>", "(Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/layout/t2;JZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "Landroidx/compose/ui/layout/e1;", "()Landroidx/compose/ui/layout/e1;", "b", "Landroidx/compose/ui/layout/t2;", "d", "()Landroidx/compose/ui/layout/t2;", "c", "J", "()J", "Z", "()Z", "e", "(Z)V", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f9851e = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final androidx.compose.ui.layout.e1 f9852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private final androidx.compose.ui.layout.t2 f9853b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f9854c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f9855d;

        public /* synthetic */ a(androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.layout.t2 t2Var, long j10, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(e1Var, t2Var, j10, (i10 & 8) != 0 ? true : z10);
        }

        @qd.l
        public final androidx.compose.ui.layout.e1 a() {
            return this.f9852a;
        }

        public final long b() {
            return this.f9854c;
        }

        public final boolean c() {
            return this.f9855d;
        }

        @qd.m
        public final androidx.compose.ui.layout.t2 d() {
            return this.f9853b;
        }

        public final void e(boolean z10) {
            this.f9855d = z10;
        }

        public /* synthetic */ a(androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.layout.t2 t2Var, long j10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(e1Var, t2Var, j10, z10);
        }

        private a(androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.layout.t2 t2Var, long j10, boolean z10) {
            this.f9852a = e1Var;
            this.f9853b = t2Var;
            this.f9854c = j10;
            this.f9855d = z10;
        }
    }

    /* JADX INFO: compiled from: FlowLayoutBuildingBlocks.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/layout/d4$b;", "", "", "isLastItemInLine", "isLastItemInContainer", "<init>", "(ZZ)V", "a", "Z", "b", "()Z", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    public static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f9856c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f9857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f9858b;

        /* JADX WARN: Illegal instructions before constructor call */
        public b() {
            boolean z10 = false;
            this(z10, z10, 3, null);
        }

        public final boolean a() {
            return this.f9858b;
        }

        public final boolean b() {
            return this.f9857a;
        }

        public b(boolean z10, boolean z11) {
            this.f9857a = z10;
            this.f9858b = z11;
        }

        public /* synthetic */ b(boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11);
        }
    }

    public /* synthetic */ d4(int i10, t4 t4Var, long j10, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, t4Var, j10, i11, i12, i13);
    }

    @qd.m
    public final a a(@qd.l b bVar, boolean z10, int i10, int i11, int i12, int i13) {
        a aVarH;
        if (!bVar.a() || (aVarH = this.f9846b.h(z10, i10, i11)) == null) {
            return null;
        }
        aVarH.e(i10 >= 0 && (i13 == 0 || (i12 - ((int) (aVarH.b() >> 32)) >= 0 && i13 < this.f9845a)));
        return aVarH;
    }

    @qd.l
    public final b b(boolean z10, int i10, long j10, @qd.m androidx.collection.k0 k0Var, int i11, int i12, int i13, boolean z11, boolean z12) {
        int i14 = i12 + i13;
        if (k0Var == null) {
            return new b(true, true);
        }
        if (this.f9846b.p() != p4.a.Visible && (i11 >= this.f9848d || ((int) (j10 & 4294967295L)) - ((int) (k0Var.f6037a & 4294967295L)) < 0)) {
            return new b(true, true);
        }
        if (i10 != 0 && (i10 >= this.f9845a || ((int) (j10 >> 32)) - ((int) (k0Var.f6037a >> 32)) < 0)) {
            if (z11) {
                return new b(true, true);
            }
            long jD = androidx.collection.k0.d(androidx.compose.ui.unit.c.p(this.f9847c), (((int) (j10 & 4294967295L)) - this.f9850f) - i13);
            long j11 = k0Var.f6037a;
            return new b(true, b(z10, 0, jD, androidx.collection.k0.a(androidx.collection.k0.d(((int) (j11 >> 32)) - this.f9849e, (int) (j11 & 4294967295L))), i11 + 1, i14, 0, true, false).a());
        }
        int iMax = Math.max(i13, (int) (k0Var.f6037a & 4294967295L)) + i12;
        androidx.collection.k0 k0VarI = z12 ? null : this.f9846b.i(z10, i11, iMax);
        if (k0VarI == null || (i10 + 1 < this.f9845a && ((((int) (j10 >> 32)) - ((int) (k0Var.f6037a >> 32))) - this.f9849e) - ((int) (k0VarI.f6037a >> 32)) >= 0)) {
            return new b(false, false);
        }
        if (z12) {
            return new b(true, true);
        }
        b bVarB = b(false, 0, androidx.collection.k0.d(androidx.compose.ui.unit.c.p(this.f9847c), (((int) (j10 & 4294967295L)) - this.f9850f) - Math.max(i13, (int) (4294967295L & k0Var.f6037a))), k0VarI, i11 + 1, iMax, 0, true, true);
        return new b(bVarB.a(), bVarB.a());
    }

    private d4(int i10, t4 t4Var, long j10, int i11, int i12, int i13) {
        this.f9845a = i10;
        this.f9846b = t4Var;
        this.f9847c = j10;
        this.f9848d = i11;
        this.f9849e = i12;
        this.f9850f = i13;
    }
}