package androidx.compose.ui.input.pointer;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PointerEvent.kt */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Use PointerInputChange.isConsumed and PointerInputChange.consume() instead")
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR0\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00028F@FX\u0087\u000e¢\u0006\u0018\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R0\u0010\u0004\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00028F@FX\u0087\u000e¢\u0006\u0018\n\u0004\b\u000f\u0010\u000e\u0012\u0004\b\r\u0010\u0014\u001a\u0004\b\n\u0010\u0010\"\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/input/pointer/d;", "", "", "positionChange", "downChange", "<init>", "(ZZ)V", "Landroidx/compose/ui/input/pointer/f0;", "change", "(Landroidx/compose/ui/input/pointer/f0;)V", "a", "Landroidx/compose/ui/input/pointer/f0;", "value", "b", "Z", "c", "()Z", "f", "(Z)V", "d", "()V", "e", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f33786d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private f0 f33787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f33788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33789c;

    /* JADX WARN: Illegal instructions before constructor call */
    public d() {
        boolean z10 = false;
        this(z10, z10, 3, null);
    }

    @Deprecated(message = "Partial consumption was deprecated. Use PointerEvent.isConsumed and PointerEvent.consume() instead.")
    public static /* synthetic */ void b() {
    }

    @Deprecated(message = "Partial consumption was deprecated. Use PointerEvent.isConsumed and PointerEvent.consume() instead.")
    public static /* synthetic */ void d() {
    }

    public final boolean a() {
        f0 f0VarR;
        f0 f0Var = this.f33787a;
        if (f0Var != null && (f0VarR = f0Var.r()) != null) {
            return f0VarR.s();
        }
        f0 f0Var2 = this.f33787a;
        return f0Var2 != null ? f0Var2.s() : this.f33789c;
    }

    public final boolean c() {
        f0 f0VarR;
        f0 f0Var = this.f33787a;
        if (f0Var != null && (f0VarR = f0Var.r()) != null) {
            return f0VarR.y();
        }
        f0 f0Var2 = this.f33787a;
        return f0Var2 != null ? f0Var2.y() : this.f33788b;
    }

    public final void e(boolean z10) {
        f0 f0VarR;
        f0 f0Var = this.f33787a;
        if (f0Var != null && (f0VarR = f0Var.r()) != null) {
            f0VarR.L(z10);
        }
        f0 f0Var2 = this.f33787a;
        if (f0Var2 != null) {
            f0Var2.L(z10);
        }
        this.f33789c = z10;
    }

    public final void f(boolean z10) {
        f0 f0VarR;
        f0 f0Var = this.f33787a;
        if (f0Var != null && (f0VarR = f0Var.r()) != null) {
            f0VarR.N(z10);
        }
        f0 f0Var2 = this.f33787a;
        if (f0Var2 != null) {
            f0Var2.N(z10);
        }
        this.f33788b = z10;
    }

    public d(boolean z10, boolean z11) {
        this.f33788b = z10;
        this.f33789c = z11;
    }

    public /* synthetic */ d(boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11);
    }

    public d(@qd.l f0 f0Var) {
        this(f0Var.y(), f0Var.s());
        this.f33787a = f0Var;
    }
}