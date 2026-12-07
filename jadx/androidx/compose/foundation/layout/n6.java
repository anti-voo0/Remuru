package androidx.compose.foundation.layout;

import androidx.compose.ui.g0;
import androidx.compose.ui.node.r2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WindowInsetsPadding.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\b!\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0004R$\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/layout/n6;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/r2;", "<init>", "()V", "Landroidx/compose/foundation/layout/qa;", "ancestorConsumedInsets", "", "pc", "(Landroidx/compose/foundation/layout/qa;)V", "mc", "ic", "(Landroidx/compose/foundation/layout/qa;)Landroidx/compose/foundation/layout/qa;", "Pb", "Qb", "Rb", "lc", "value", "p", "Landroidx/compose/foundation/layout/qa;", "jc", "()Landroidx/compose/foundation/layout/qa;", "q", "kc", "consumedInsets", "", "v6", "()Ljava/lang/Object;", "traverseKey", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public abstract class n6 extends g0.d implements androidx.compose.ui.node.r2 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f10276r = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private qa f10277p = ya.a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private qa f10278q = ya.a();

    public static /* synthetic */ boolean gc(n6 n6Var, androidx.compose.ui.node.r2 r2Var) {
        oc(n6Var, r2Var);
        return false;
    }

    private final void mc() {
        androidx.compose.ui.node.s2.g(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new Function1() { // from class: androidx.compose.foundation.layout.l6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n6.nc(this.f10207a, (androidx.compose.ui.node.r2) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r2.a.EnumC0258a nc(n6 n6Var, androidx.compose.ui.node.r2 r2Var) {
        Intrinsics.n(r2Var, "null cannot be cast to non-null type androidx.compose.foundation.layout.InsetsConsumingModifierNode");
        ((n6) r2Var).pc(n6Var.f10278q);
        return r2.a.EnumC0258a.SkipSubtreeAndContinueTraversal;
    }

    private static final boolean oc(n6 n6Var, androidx.compose.ui.node.r2 r2Var) {
        Intrinsics.n(r2Var, "null cannot be cast to non-null type androidx.compose.foundation.layout.InsetsConsumingModifierNode");
        n6Var.f10277p = ((n6) r2Var).f10278q;
        return false;
    }

    private final void pc(qa qaVar) {
        if (Intrinsics.g(this.f10277p, qaVar)) {
            return;
        }
        this.f10277p = qaVar;
        lc();
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        androidx.compose.ui.node.s2.c(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new Function1() { // from class: androidx.compose.foundation.layout.m6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                n6.gc(this.f10240a, (androidx.compose.ui.node.r2) obj);
                return Boolean.FALSE;
            }
        });
        lc();
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        this.f10278q = this.f10277p;
        mc();
    }

    @Override // androidx.compose.ui.g0.d
    public void Rb() {
        this.f10277p = ya.a();
    }

    @qd.l
    public abstract qa ic(@qd.l qa qaVar);

    @qd.l
    public final qa jc() {
        return this.f10277p;
    }

    @qd.l
    public final qa kc() {
        return this.f10278q;
    }

    public void lc() {
        this.f10278q = ic(this.f10277p);
        mc();
    }

    @Override // androidx.compose.ui.node.r2
    @qd.l
    public Object v6() {
        return "androidx.compose.foundation.layout.ConsumedInsetsProvider";
    }
}