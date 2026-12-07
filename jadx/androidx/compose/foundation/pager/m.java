package androidx.compose.foundation.pager;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LazyLayoutPager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/pager/m;", "Landroidx/compose/foundation/gestures/k0;", "Landroidx/compose/foundation/pager/o1;", "pagerState", "defaultBringIntoViewSpec", "<init>", "(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/gestures/k0;)V", "", "proposedOffsetMove", "f", "(F)F", "offset", "size", "containerSize", "b", "(FFF)F", "Landroidx/compose/foundation/pager/o1;", "e", "()Landroidx/compose/foundation/pager/o1;", "c", "Landroidx/compose/foundation/gestures/k0;", "d", "()Landroidx/compose/foundation/gestures/k0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class m implements androidx.compose.foundation.gestures.k0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final o1 f12475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.gestures.k0 f12476c;

    public m(@qd.l o1 o1Var, @qd.l androidx.compose.foundation.gestures.k0 k0Var) {
        this.f12475b = o1Var;
        this.f12476c = k0Var;
    }

    private final float f(float f10) {
        float fP = this.f12475b.P() * (-1);
        while (f10 > 0.0f && fP < f10) {
            fP += this.f12475b.f0();
        }
        while (f10 < 0.0f && fP > f10) {
            fP -= this.f12475b.f0();
        }
        return fP;
    }

    @Override // androidx.compose.foundation.gestures.k0
    public float b(float f10, float f11, float f12) {
        float fB = this.f12476c.b(f10, f11, f12);
        boolean z10 = false;
        if (f10 <= 0.0f ? f10 + f11 <= 0.0f : f10 + f11 > f12) {
            z10 = true;
        }
        if (Math.abs(fB) != 0.0f && z10) {
            return f(fB);
        }
        if (Math.abs(this.f12475b.P()) < 1.0E-6d) {
            return 0.0f;
        }
        float fP = this.f12475b.P() * (-1.0f);
        if (this.f12475b.k()) {
            fP += this.f12475b.f0();
        }
        return RangesKt.H(fP, -f12, f12);
    }

    @qd.l
    public final androidx.compose.foundation.gestures.k0 d() {
        return this.f12476c;
    }

    @qd.l
    public final o1 e() {
        return this.f12475b;
    }
}