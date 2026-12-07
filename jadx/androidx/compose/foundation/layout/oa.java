package androidx.compose.foundation.layout;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Visible.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000e\u001a\u00020\r*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R*\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u0007R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/compose/foundation/layout/oa;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/node/k2;", "Landroidx/compose/ui/g0$d;", "", "visible", "<init>", "(Z)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/semantics/k0;", "", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "value", "p", "Z", "ic", "()Z", "kc", "Landroidx/compose/ui/semantics/j0;", "q", "Landroidx/compose/ui/semantics/j0;", "hc", "()Landroidx/compose/ui/semantics/j0;", "Visible", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class oa extends g0.d implements androidx.compose.ui.node.g0, androidx.compose.ui.node.k2 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f10310p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.semantics.j0<Boolean> f10311q = new androidx.compose.ui.semantics.j0<>("Visible", (Function2) null, 2, (DefaultConstructorMarker) (0 == true ? 1 : 0));

    /* JADX WARN: Multi-variable type inference failed */
    public oa(boolean z10) {
        this.f10310p = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit jc(oa oaVar, androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        if (oaVar.f10310p) {
            t2.a.P(aVar, t2Var, 0, 0, 0.0f, 4, null);
        }
        return Unit.f107790a;
    }

    @qd.l
    public final androidx.compose.ui.semantics.j0<Boolean> hc() {
        return this.f10311q;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.foundation.layout.na
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return oa.jc(this.f10282a, t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    public final boolean ic() {
        return this.f10310p;
    }

    public final void kc(boolean z10) throws Throwable {
        if (this.f10310p != z10) {
            this.f10310p = z10;
            if (z10) {
                return;
            }
            androidx.compose.ui.node.j0.c(this);
            androidx.compose.ui.node.k.z(this).i1();
        }
    }

    @Override // androidx.compose.ui.node.k2
    public void w0(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
        k0Var.b(this.f10311q, Boolean.valueOf(this.f10310p));
        if (this.f10310p) {
            return;
        }
        androidx.compose.ui.semantics.h0.J1(k0Var, false);
    }
}