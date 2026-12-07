package androidx.compose.ui.focus;

import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: FocusOrderModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Use FocusProperties instead")
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR$\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR$\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\f\"\u0004\b\u0016\u0010\u000eR$\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u0019\u0010\u000eR$\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\f\"\u0004\b\u001c\u0010\u000eR$\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010\u000eR$\u0010 \u001a\u00020\t2\u0006\u0010 \u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010\u000e¨\u0006#"}, d2 = {"Landroidx/compose/ui/focus/u;", "", "Landroidx/compose/ui/focus/c0;", "focusProperties", "<init>", "(Landroidx/compose/ui/focus/c0;)V", "()V", "a", "Landroidx/compose/ui/focus/c0;", "Landroidx/compose/ui/focus/k0;", "next", "d", "()Landroidx/compose/ui/focus/k0;", "l", "(Landroidx/compose/ui/focus/k0;)V", "previous", "e", "m", "up", "h", "p", "down", "i", "left", "c", "k", "right", "f", "n", "start", "g", "o", "end", "b", "j", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f32121b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final c0 f32122a;

    public u(@qd.l c0 c0Var) {
        this.f32122a = c0Var;
    }

    @qd.l
    public final k0 a() {
        return this.f32122a.L();
    }

    @qd.l
    public final k0 b() {
        return this.f32122a.E();
    }

    @qd.l
    public final k0 c() {
        return this.f32122a.H();
    }

    @qd.l
    public final k0 d() {
        return this.f32122a.F();
    }

    @qd.l
    public final k0 e() {
        return this.f32122a.Q();
    }

    @qd.l
    public final k0 f() {
        return this.f32122a.G();
    }

    @qd.l
    public final k0 g() {
        return this.f32122a.B();
    }

    @qd.l
    public final k0 h() {
        return this.f32122a.I();
    }

    public final void i(@qd.l k0 k0Var) {
        this.f32122a.N(k0Var);
    }

    public final void j(@qd.l k0 k0Var) {
        this.f32122a.V(k0Var);
    }

    public final void k(@qd.l k0 k0Var) {
        this.f32122a.W(k0Var);
    }

    public final void l(@qd.l k0 k0Var) {
        this.f32122a.f0(k0Var);
    }

    public final void m(@qd.l k0 k0Var) {
        this.f32122a.S(k0Var);
    }

    public final void n(@qd.l k0 k0Var) {
        this.f32122a.Y(k0Var);
    }

    public final void o(@qd.l k0 k0Var) {
        this.f32122a.P(k0Var);
    }

    public final void p(@qd.l k0 k0Var) {
        this.f32122a.K(k0Var);
    }

    public u() {
        this(new e0());
    }
}