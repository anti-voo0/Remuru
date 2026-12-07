package androidx.compose.foundation.text.selection;

import kotlin.Metadata;

/* JADX INFO: compiled from: SelectionGestures.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\"\u0010\u001a\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u0015\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/text/selection/o;", "", "Landroidx/compose/ui/platform/l5;", "viewConfiguration", "<init>", "(Landroidx/compose/ui/platform/l5;)V", "Landroidx/compose/ui/input/pointer/s;", "event", "", "g", "(Landroidx/compose/ui/input/pointer/s;)V", "Landroidx/compose/ui/input/pointer/f0;", "prevClick", "newClick", "", "f", "(Landroidx/compose/ui/input/pointer/f0;Landroidx/compose/ui/input/pointer/f0;)Z", "c", "a", "Landroidx/compose/ui/platform/l5;", "", "b", "I", "()I", "d", "(I)V", "clicks", "Landroidx/compose/ui/input/pointer/f0;", "()Landroidx/compose/ui/input/pointer/f0;", "e", "(Landroidx/compose/ui/input/pointer/f0;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f15553d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.platform.l5 f15554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.input.pointer.f0 f15556c;

    public o(@qd.l androidx.compose.ui.platform.l5 l5Var) {
        this.f15554a = l5Var;
    }

    public final int a() {
        return this.f15555b;
    }

    @qd.m
    public final androidx.compose.ui.input.pointer.f0 b() {
        return this.f15556c;
    }

    public final boolean c(@qd.l androidx.compose.ui.input.pointer.f0 f0Var, @qd.l androidx.compose.ui.input.pointer.f0 f0Var2) {
        return y1.j(this.f15554a, f0Var, f0Var2);
    }

    public final void d(int i10) {
        this.f15555b = i10;
    }

    public final void e(@qd.m androidx.compose.ui.input.pointer.f0 f0Var) {
        this.f15556c = f0Var;
    }

    public final boolean f(@qd.l androidx.compose.ui.input.pointer.f0 f0Var, @qd.l androidx.compose.ui.input.pointer.f0 f0Var2) {
        return f0Var2.H() - f0Var.H() < this.f15554a.i();
    }

    public final void g(@qd.l androidx.compose.ui.input.pointer.s sVar) {
        androidx.compose.ui.input.pointer.f0 f0Var = this.f15556c;
        androidx.compose.ui.input.pointer.f0 f0Var2 = sVar.e().get(0);
        if (f0Var != null && f(f0Var, f0Var2) && y1.j(this.f15554a, f0Var, f0Var2)) {
            this.f15555b++;
        } else {
            this.f15555b = 1;
        }
        this.f15556c = f0Var2;
    }
}