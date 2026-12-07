package androidx.compose.ui.focus;

import androidx.compose.ui.g0;
import kotlin.Metadata;

/* JADX INFO: compiled from: FocusProperties.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0006¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/focus/i0;", "Landroidx/compose/ui/focus/g0;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/focus/j0;", "focusPropertiesScope", "<init>", "(Landroidx/compose/ui/focus/j0;)V", "Landroidx/compose/ui/focus/c0;", "focusProperties", "", "u9", "(Landroidx/compose/ui/focus/c0;)V", "p", "Landroidx/compose/ui/focus/j0;", "gc", "()Landroidx/compose/ui/focus/j0;", "hc", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class i0 extends g0.d implements g0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private j0 f32086p;

    public i0(@qd.l j0 j0Var) {
        this.f32086p = j0Var;
    }

    @qd.l
    public final j0 gc() {
        return this.f32086p;
    }

    public final void hc(@qd.l j0 j0Var) {
        this.f32086p = j0Var;
    }

    @Override // androidx.compose.ui.focus.g0
    public void u9(@qd.l c0 c0Var) {
        this.f32086p.a(c0Var);
    }
}