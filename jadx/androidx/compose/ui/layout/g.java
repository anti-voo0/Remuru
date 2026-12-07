package androidx.compose.ui.layout;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: LookaheadScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B}\u0012A\u0010\r\u001a=\u0012\u0004\u0012\u00020\u0004\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0003¢\u0006\u0002\b\f\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e\u0012\u001d\u0010\u0015\u001a\u0019\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\u0002\b\f¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001c\u001a\u00020\u0010*\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001e\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR]\u0010\r\u001a=\u0012\u0004\u0012\u00020\u0004\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0003¢\u0006\u0002\b\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R.\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R9\u0010\u0015\u001a\u0019\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\u0002\b\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00062"}, d2 = {"Landroidx/compose/ui/layout/g;", "Landroidx/compose/ui/layout/f;", "Landroidx/compose/ui/g0$d;", "Lkotlin/Function3;", "Landroidx/compose/ui/layout/h;", "Landroidx/compose/ui/layout/e1;", "Lkotlin/ParameterName;", "name", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "Lkotlin/ExtensionFunctionType;", "measureBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/v;", "", "isMeasurementApproachInProgress", "Lkotlin/Function2;", "Landroidx/compose/ui/layout/t2$a;", "Landroidx/compose/ui/layout/j0;", "isPlacementApproachInProgress", "<init>", "(Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "lookaheadSize", "T8", "(J)Z", "lookaheadCoordinates", "ub", "(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/j0;)Z", "b3", "(Landroidx/compose/ui/layout/h;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "p", "Lkotlin/jvm/functions/Function3;", "gc", "()Lkotlin/jvm/functions/Function3;", "jc", "(Lkotlin/jvm/functions/Function3;)V", "q", "Lkotlin/jvm/functions/Function1;", "hc", "()Lkotlin/jvm/functions/Function1;", "kc", "(Lkotlin/jvm/functions/Function1;)V", "r", "Lkotlin/jvm/functions/Function2;", "ic", "()Lkotlin/jvm/functions/Function2;", "lc", "(Lkotlin/jvm/functions/Function2;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class g extends g0.d implements f {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private Function3<? super h, ? super e1, ? super androidx.compose.ui.unit.c, ? extends g1> f34110p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private Function1<? super androidx.compose.ui.unit.v, Boolean> f34111q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private Function2<? super t2.a, ? super j0, Boolean> f34112r;

    public g(@qd.l Function3<? super h, ? super e1, ? super androidx.compose.ui.unit.c, ? extends g1> function3, @qd.l Function1<? super androidx.compose.ui.unit.v, Boolean> function1, @qd.l Function2<? super t2.a, ? super j0, Boolean> function2) {
        this.f34110p = function3;
        this.f34111q = function1;
        this.f34112r = function2;
    }

    @Override // androidx.compose.ui.layout.f
    public boolean T8(long j10) {
        return this.f34111q.invoke(androidx.compose.ui.unit.v.b(j10)).booleanValue();
    }

    @Override // androidx.compose.ui.layout.f
    @qd.l
    public g1 b3(@qd.l h hVar, @qd.l e1 e1Var, long j10) {
        return this.f34110p.r(hVar, e1Var, androidx.compose.ui.unit.c.a(j10));
    }

    @qd.l
    public final Function3<h, e1, androidx.compose.ui.unit.c, g1> gc() {
        return this.f34110p;
    }

    @qd.l
    public final Function1<androidx.compose.ui.unit.v, Boolean> hc() {
        return this.f34111q;
    }

    @qd.l
    public final Function2<t2.a, j0, Boolean> ic() {
        return this.f34112r;
    }

    public final void jc(@qd.l Function3<? super h, ? super e1, ? super androidx.compose.ui.unit.c, ? extends g1> function3) {
        this.f34110p = function3;
    }

    public final void kc(@qd.l Function1<? super androidx.compose.ui.unit.v, Boolean> function1) {
        this.f34111q = function1;
    }

    public final void lc(@qd.l Function2<? super t2.a, ? super j0, Boolean> function2) {
        this.f34112r = function2;
    }

    @Override // androidx.compose.ui.layout.f
    public boolean ub(@qd.l t2.a aVar, @qd.l j0 j0Var) {
        return this.f34112r.invoke(aVar, j0Var).booleanValue();
    }
}