package androidx.compose.foundation.pager;

import androidx.compose.animation.core.l5;
import androidx.compose.foundation.gestures.u3;
import kotlin.Metadata;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LazyLayoutPager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u00020\u001d*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010$\u001a\u00020!*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Landroidx/compose/foundation/pager/t;", "Landroidx/compose/foundation/gestures/k0;", "Landroidx/compose/foundation/pager/o1;", "pagerState", "defaultBringIntoViewSpec", "Landroidx/compose/ui/unit/x;", "layoutDirection", "<init>", "(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/gestures/k0;Landroidx/compose/ui/unit/x;)V", "", "containerSize", "j", "(F)F", "proposedOffsetMove", "i", "offset", "size", "b", "(FFF)F", "Landroidx/compose/foundation/pager/o1;", "g", "()Landroidx/compose/foundation/pager/o1;", "c", "Landroidx/compose/foundation/gestures/k0;", "d", "()Landroidx/compose/foundation/gestures/k0;", "Landroidx/compose/ui/unit/x;", "f", "()Landroidx/compose/ui/unit/x;", "", "h", "(Landroidx/compose/foundation/pager/o1;)Z", "shouldChangeScrollDirection", "", "e", "(Landroidx/compose/foundation/pager/o1;)I", "layoutAwareFirstOffset", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class t implements androidx.compose.foundation.gestures.k0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final o1 f12596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.gestures.k0 f12597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.x f12598d;

    public t(@qd.l o1 o1Var, @qd.l androidx.compose.foundation.gestures.k0 k0Var, @qd.l androidx.compose.ui.unit.x xVar) {
        this.f12596b = o1Var;
        this.f12597c = k0Var;
        this.f12598d = xVar;
    }

    private final boolean h(o1 o1Var) {
        return this.f12598d == androidx.compose.ui.unit.x.Rtl && o1Var.U().a() == u3.Horizontal;
    }

    private final float i(float f10) {
        float fE = e(this.f12596b) * (-1);
        while (f10 > 0.0f && fE < f10) {
            fE += this.f12596b.f0();
        }
        while (f10 < 0.0f && fE > f10) {
            fE -= this.f12596b.f0();
        }
        return fE;
    }

    private final float j(float f10) {
        int iF0;
        float fE = e(this.f12596b) * (-1.0f);
        if (h(this.f12596b)) {
            if (!this.f12596b.k()) {
                iF0 = this.f12596b.f0();
                fE += iF0;
            }
        } else if (this.f12596b.k()) {
            iF0 = this.f12596b.f0();
            fE += iF0;
        }
        return RangesKt.H(fE, -f10, f10);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    @Override // androidx.compose.foundation.gestures.k0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float b(float f10, float f11, float f12) {
        float fB = this.f12597c.b(f10, f11, f12);
        boolean z10 = false;
        if (f10 <= 0.0f) {
            float f13 = f10 + f11;
            l5.b(IntCompanionObject.f108310a);
            if (f13 <= 1) {
            }
        } else if (f10 + f11 > f12) {
            z10 = true;
        }
        if (Math.abs(fB) != 0.0f && z10) {
            return i(fB);
        }
        if (Math.abs(this.f12596b.P()) < 1.0E-6d) {
            return 0.0f;
        }
        return j(f12);
    }

    @qd.l
    public final androidx.compose.foundation.gestures.k0 d() {
        return this.f12597c;
    }

    public final int e(@qd.l o1 o1Var) {
        if (!h(o1Var)) {
            return o1Var.P();
        }
        return o1Var.f0() + (-o1Var.P());
    }

    @qd.l
    public final androidx.compose.ui.unit.x f() {
        return this.f12598d;
    }

    @qd.l
    public final o1 g() {
        return this.f12596b;
    }
}