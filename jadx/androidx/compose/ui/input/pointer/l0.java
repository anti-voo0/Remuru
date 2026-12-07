package androidx.compose.ui.input.pointer;

import androidx.compose.ui.input.pointer.p0;
import kotlin.Metadata;

/* JADX INFO: compiled from: PointerEvent.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u0003R$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001c\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001f\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0019R\u0014\u0010\"\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0019¨\u0006#"}, d2 = {"Landroidx/compose/ui/input/pointer/l0;", "", "<init>", "()V", "Landroidx/compose/ui/input/pointer/s;", "pointerEvent", "Landroidx/compose/ui/input/pointer/u;", "pass", "Landroidx/compose/ui/unit/v;", "bounds", "", "g", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V", "f", "Landroidx/compose/ui/layout/j0;", "a", "Landroidx/compose/ui/layout/j0;", "b", "()Landroidx/compose/ui/layout/j0;", "i", "(Landroidx/compose/ui/layout/j0;)V", "layoutCoordinates", "", "Z", "e", "()Z", "h", "(Z)V", "isAttached", "d", "()J", "size", "interceptOutOfBoundsChildEvents", "c", "shareWithSiblings", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public abstract class l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f33905c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.layout.j0 f33906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f33907b;

    public boolean a() {
        return false;
    }

    @qd.m
    public final androidx.compose.ui.layout.j0 b() {
        return this.f33906a;
    }

    public boolean c() {
        return this instanceof p0.b;
    }

    public final long d() {
        androidx.compose.ui.layout.j0 j0Var = this.f33906a;
        if (j0Var != null) {
            return j0Var.b();
        }
        androidx.compose.ui.unit.v.f37266b.getClass();
        return androidx.compose.ui.unit.v.f37267c;
    }

    public final boolean e() {
        return this.f33907b;
    }

    public abstract void f();

    public abstract void g(@qd.l s sVar, @qd.l u uVar, long j10);

    public final void h(boolean z10) {
        this.f33907b = z10;
    }

    public final void i(@qd.m androidx.compose.ui.layout.j0 j0Var) {
        this.f33906a = j0Var;
    }
}