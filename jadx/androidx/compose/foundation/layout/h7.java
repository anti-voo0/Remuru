package androidx.compose.foundation.layout;

import androidx.compose.ui.g0;
import kotlin.Metadata;

/* JADX INFO: compiled from: RowColumnImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f*\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/layout/h7;", "Landroidx/compose/ui/node/c2;", "Landroidx/compose/ui/g0$d;", "", "weight", "", "fill", "<init>", "(FZ)V", "Landroidx/compose/ui/unit/e;", "", "parentData", "Landroidx/compose/foundation/layout/b9;", "ic", "(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Landroidx/compose/foundation/layout/b9;", "p", "F", "hc", "()F", "kc", "(F)V", "q", "Z", "gc", "()Z", "jc", "(Z)V", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class h7 extends g0.d implements androidx.compose.ui.node.c2 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f10029r = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f10030p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f10031q;

    public h7(float f10, boolean z10) {
        this.f10030p = f10;
        this.f10031q = z10;
    }

    public final boolean gc() {
        return this.f10031q;
    }

    public final float hc() {
        return this.f10030p;
    }

    @Override // androidx.compose.ui.node.c2
    @qd.l
    /* JADX INFO: renamed from: ic, reason: merged with bridge method [inline-methods] */
    public b9 Z(@qd.l androidx.compose.ui.unit.e eVar, @qd.m Object obj) {
        b9 b9Var = obj instanceof b9 ? (b9) obj : null;
        if (b9Var == null) {
            b9Var = new b9(0.0f, false, null, null, 15, null);
        }
        b9Var.n(this.f10030p);
        b9Var.l(this.f10031q);
        return b9Var;
    }

    public final void jc(boolean z10) {
        this.f10031q = z10;
    }

    public final void kc(float f10) {
        this.f10030p = f10;
    }
}