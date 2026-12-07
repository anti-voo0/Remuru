package androidx.compose.foundation.layout;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Offset.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0013\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010&\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!¨\u0006'"}, d2 = {"Landroidx/compose/foundation/layout/s7;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/unit/i;", "x", "y", "", "rtlAware", "<init>", "(FFZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "oc", "(FFZ)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "p", "F", "ic", "()F", "mc", "(F)V", "q", "jc", "nc", "r", "Z", "hc", "()Z", "lc", "(Z)V", "s", "Ib", "shouldAutoInvalidate", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class s7 extends g0.d implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f10404p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f10405q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f10406r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f10407s;

    public /* synthetic */ s7(float f10, float f11, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit kc(s7 s7Var, androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        if (s7Var.f10406r) {
            t2.a.e0(aVar, t2Var, aVar.f8(s7Var.f10404p), aVar.f8(s7Var.f10405q), 0.0f, 4, null);
        } else {
            t2.a.P(aVar, t2Var, aVar.f8(s7Var.f10404p), aVar.f8(s7Var.f10405q), 0.0f, 4, null);
        }
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return this.f10407s;
    }

    public final boolean hc() {
        return this.f10406r;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.foundation.layout.r7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return s7.kc(this.f10386a, t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    public final float ic() {
        return this.f10404p;
    }

    public final float jc() {
        return this.f10405q;
    }

    public final void lc(boolean z10) {
        this.f10406r = z10;
    }

    public final void mc(float f10) {
        this.f10404p = f10;
    }

    public final void nc(float f10) {
        this.f10405q = f10;
    }

    public final void oc(float f10, float f11, boolean z10) {
        if (!androidx.compose.ui.unit.i.l(this.f10404p, f10) || !androidx.compose.ui.unit.i.l(this.f10405q, f11) || this.f10406r != z10) {
            androidx.compose.ui.node.j0.c(this);
        }
        this.f10404p = f10;
        this.f10405q = f11;
        this.f10406r = z10;
    }

    private s7(float f10, float f11, boolean z10) {
        this.f10404p = f10;
        this.f10405q = f11;
        this.f10406r = z10;
    }
}