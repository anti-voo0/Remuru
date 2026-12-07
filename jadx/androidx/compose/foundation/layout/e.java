package androidx.compose.foundation.layout;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AlignmentLine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ#\u0010\u0010\u001a\u00020\u000f*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001d¨\u0006!"}, d2 = {"Landroidx/compose/foundation/layout/e;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/layout/a;", "alignmentLine", "Landroidx/compose/ui/unit/i;", "before", "after", "<init>", "(Landroidx/compose/ui/layout/a;FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "p", "Landroidx/compose/ui/layout/a;", "hc", "()Landroidx/compose/ui/layout/a;", "kc", "(Landroidx/compose/ui/layout/a;)V", "q", "F", "ic", "()F", "lc", "(F)V", "r", "gc", "jc", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class e extends g0.d implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.layout.a f9886p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f9887q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f9888r;

    public /* synthetic */ e(androidx.compose.ui.layout.a aVar, float f10, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, f10, f11);
    }

    public final float gc() {
        return this.f9888r;
    }

    @qd.l
    public final androidx.compose.ui.layout.a hc() {
        return this.f9886p;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        return c.b(h1Var, this.f9886p, this.f9887q, this.f9888r, e1Var, j10);
    }

    public final float ic() {
        return this.f9887q;
    }

    public final void jc(float f10) {
        this.f9888r = f10;
    }

    public final void kc(@qd.l androidx.compose.ui.layout.a aVar) {
        this.f9886p = aVar;
    }

    public final void lc(float f10) {
        this.f9887q = f10;
    }

    private e(androidx.compose.ui.layout.a aVar, float f10, float f11) {
        this.f9886p = aVar;
        this.f9887q = f10;
        this.f9888r = f11;
    }
}