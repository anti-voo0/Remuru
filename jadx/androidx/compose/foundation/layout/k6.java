package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.a2;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import kotlin.Metadata;

/* JADX INFO: compiled from: RowColumnImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n*\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0006¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/layout/k6;", "Landroidx/compose/ui/node/c2;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/e$b;", "horizontal", "<init>", "(Landroidx/compose/ui/e$b;)V", "Landroidx/compose/ui/unit/e;", "", "parentData", "Landroidx/compose/foundation/layout/b9;", "hc", "(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Landroidx/compose/foundation/layout/b9;", "p", "Landroidx/compose/ui/e$b;", "gc", "()Landroidx/compose/ui/e$b;", "ic", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class k6 extends g0.d implements androidx.compose.ui.node.c2 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f10118q = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private e.b f10119p;

    public k6(@qd.l e.b bVar) {
        this.f10119p = bVar;
    }

    @qd.l
    public final e.b gc() {
        return this.f10119p;
    }

    @Override // androidx.compose.ui.node.c2
    @qd.l
    /* JADX INFO: renamed from: hc, reason: merged with bridge method [inline-methods] */
    public b9 Z(@qd.l androidx.compose.ui.unit.e eVar, @qd.m Object obj) {
        b9 b9Var = obj instanceof b9 ? (b9) obj : null;
        if (b9Var == null) {
            b9Var = new b9(0.0f, false, null, null, 15, null);
        }
        a2.b bVar = a2.f9734a;
        e.b bVar2 = this.f10119p;
        bVar.getClass();
        b9Var.k(new a2.c(bVar2));
        return b9Var;
    }

    public final void ic(@qd.l e.b bVar) {
        this.f10119p = bVar;
    }
}