package androidx.compose.foundation.layout;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Offset.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B(\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ.\u0010\r\u001a\u00020\f2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000bJ#\u0010\u0014\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R3\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010$\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f¨\u0006%"}, d2 = {"Landroidx/compose/foundation/layout/v7;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/g0$d;", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/e;", "Landroidx/compose/ui/unit/r;", "Lkotlin/ExtensionFunctionType;", "offset", "", "rtlAware", "<init>", "(Lkotlin/jvm/functions/Function1;Z)V", "", "mc", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "p", "Lkotlin/jvm/functions/Function1;", "hc", "()Lkotlin/jvm/functions/Function1;", "kc", "(Lkotlin/jvm/functions/Function1;)V", "q", "Z", "ic", "()Z", "lc", "(Z)V", "r", "Ib", "shouldAutoInvalidate", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class v7 extends g0.d implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private Function1<? super androidx.compose.ui.unit.e, androidx.compose.ui.unit.r> f10589p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f10590q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f10591r;

    public v7(@qd.l Function1<? super androidx.compose.ui.unit.e, androidx.compose.ui.unit.r> function1, boolean z10) {
        this.f10589p = function1;
        this.f10590q = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit jc(v7 v7Var, androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        long jX = v7Var.f10589p.invoke(aVar).x();
        if (v7Var.f10590q) {
            t2.a.r0(aVar, t2Var, (int) (jX >> 32), (int) (jX & 4294967295L), 0.0f, null, 12, null);
        } else {
            t2.a.F0(aVar, t2Var, (int) (jX >> 32), (int) (jX & 4294967295L), 0.0f, null, 12, null);
        }
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return this.f10591r;
    }

    @qd.l
    public final Function1<androidx.compose.ui.unit.e, androidx.compose.ui.unit.r> hc() {
        return this.f10589p;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.foundation.layout.u7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return v7.jc(this.f10503a, t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    public final boolean ic() {
        return this.f10590q;
    }

    public final void kc(@qd.l Function1<? super androidx.compose.ui.unit.e, androidx.compose.ui.unit.r> function1) {
        this.f10589p = function1;
    }

    public final void lc(boolean z10) {
        this.f10590q = z10;
    }

    public final void mc(@qd.l Function1<? super androidx.compose.ui.unit.e, androidx.compose.ui.unit.r> function1, boolean z10) {
        if (this.f10589p != function1 || this.f10590q != z10) {
            androidx.compose.ui.node.j0.c(this);
        }
        this.f10589p = function1;
        this.f10590q = z10;
    }
}