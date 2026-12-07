package androidx.compose.foundation.layout;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AlignmentLine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ#\u0010\u0010\u001a\u00020\u000f*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001d¨\u0006!"}, d2 = {"Landroidx/compose/foundation/layout/g;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/layout/a;", "alignmentLine", "Landroidx/compose/ui/unit/a0;", "before", "after", "<init>", "(Landroidx/compose/ui/layout/a;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "p", "Landroidx/compose/ui/layout/a;", "hc", "()Landroidx/compose/ui/layout/a;", "kc", "(Landroidx/compose/ui/layout/a;)V", "q", "J", "ic", "()J", "lc", "(J)V", "r", "gc", "jc", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlignmentLine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlignmentLine.kt\nandroidx/compose/foundation/layout/AlignmentLineOffsetTextUnitNode\n+ 2 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n*L\n1#1,364:1\n252#2:365\n252#2:366\n*S KotlinDebug\n*F\n+ 1 AlignmentLine.kt\nandroidx/compose/foundation/layout/AlignmentLineOffsetTextUnitNode\n*L\n296#1:365\n297#1:366\n*E\n"})
final class g extends g0.d implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.layout.a f9943p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f9944q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f9945r;

    public /* synthetic */ g(androidx.compose.ui.layout.a aVar, long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, j10, j11);
    }

    public final long gc() {
        return this.f9945r;
    }

    @qd.l
    public final androidx.compose.ui.layout.a hc() {
        return this.f9943p;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        float fH;
        float fH2;
        androidx.compose.ui.layout.a aVar = this.f9943p;
        if (androidx.compose.ui.unit.a0.l(this.f9944q) == 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            fH = androidx.compose.ui.unit.i.f37238e;
        } else {
            fH = h1Var.H(this.f9944q);
        }
        float f10 = fH;
        long j11 = this.f9945r;
        if ((1095216660480L & j11) == 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            fH2 = androidx.compose.ui.unit.i.f37238e;
        } else {
            fH2 = h1Var.H(j11);
        }
        return c.b(h1Var, aVar, f10, fH2, e1Var, j10);
    }

    public final long ic() {
        return this.f9944q;
    }

    public final void jc(long j10) {
        this.f9945r = j10;
    }

    public final void kc(@qd.l androidx.compose.ui.layout.a aVar) {
        this.f9943p = aVar;
    }

    public final void lc(long j10) {
        this.f9944q = j10;
    }

    private g(androidx.compose.ui.layout.a aVar, long j10, long j11) {
        this.f9943p = aVar;
        this.f9944q = j10;
        this.f9945r = j11;
    }
}