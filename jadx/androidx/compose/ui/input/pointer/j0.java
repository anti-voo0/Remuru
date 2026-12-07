package androidx.compose.ui.input.pointer;

import kotlin.Metadata;

/* JADX INFO: compiled from: PointerInputEventProcessor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010 ¨\u0006\""}, d2 = {"Landroidx/compose/ui/input/pointer/j0;", "", "Landroidx/compose/ui/node/l0;", "root", "<init>", "(Landroidx/compose/ui/node/l0;)V", "Landroidx/compose/ui/input/pointer/h0;", "pointerEvent", "Landroidx/compose/ui/input/pointer/u0;", "positionCalculator", "", "isInBounds", "Landroidx/compose/ui/input/pointer/v0;", "c", "(Landroidx/compose/ui/input/pointer/h0;Landroidx/compose/ui/input/pointer/u0;Z)I", "", "e", "()V", "a", "Landroidx/compose/ui/node/l0;", "b", "()Landroidx/compose/ui/node/l0;", "Landroidx/compose/ui/input/pointer/f;", "Landroidx/compose/ui/input/pointer/f;", "hitPathTracker", "Landroidx/compose/ui/input/pointer/g0;", "Landroidx/compose/ui/input/pointer/g0;", "pointerInputChangeEventProducer", "Landroidx/compose/ui/node/w;", "d", "Landroidx/compose/ui/node/w;", "hitResult", "Z", "isProcessing", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class j0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f33899f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.node.l0 f33900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final f f33901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final g0 f33902c = new g0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.node.w f33903d = new androidx.compose.ui.node.w();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f33904e;

    public j0(@qd.l androidx.compose.ui.node.l0 l0Var) {
        this.f33900a = l0Var;
        this.f33901b = new f(l0Var.X());
    }

    public static /* synthetic */ int d(j0 j0Var, h0 h0Var, u0 u0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return j0Var.c(h0Var, u0Var, z10);
    }

    public final void a() {
        this.f33901b.d();
    }

    @qd.l
    public final androidx.compose.ui.node.l0 b() {
        return this.f33900a;
    }

    public final int c(@qd.l h0 h0Var, @qd.l u0 u0Var, boolean z10) {
        boolean z11;
        boolean z12;
        if (this.f33904e) {
            return k0.a(false, false, false);
        }
        boolean z13 = true;
        try {
            this.f33904e = true;
            h hVarB = this.f33902c.b(h0Var, u0Var);
            int iV = hVarB.b().v();
            for (int i10 = 0; i10 < iV; i10++) {
                f0 f0Var = (f0) hVarB.b().w(i10);
                if (!f0Var.z() && !f0Var.C()) {
                }
                z11 = false;
                break;
            }
            z11 = true;
            int iV2 = hVarB.b().v();
            for (int i11 = 0; i11 < iV2; i11++) {
                f0 f0Var2 = (f0) hVarB.b().w(i11);
                if (z11 || t.c(f0Var2)) {
                    androidx.compose.ui.node.l0.V0(this.f33900a, f0Var2.x(), this.f33903d, f0Var2.G(), false, 8, null);
                    if (!this.f33903d.isEmpty()) {
                        this.f33901b.b(f0Var2.u(), this.f33903d, t.c(f0Var2));
                        this.f33903d.clear();
                    }
                }
            }
            boolean zE = this.f33901b.e(hVarB, z10);
            if (hVarB.e()) {
                z12 = false;
            } else {
                int iV3 = hVarB.b().v();
                for (int i12 = 0; i12 < iV3; i12++) {
                    f0 f0Var3 = (f0) hVarB.b().w(i12);
                    if (t.q(f0Var3) && f0Var3.J()) {
                        z12 = true;
                        break;
                    }
                }
                z12 = false;
            }
            int iV4 = hVarB.b().v();
            int i13 = 0;
            while (true) {
                if (i13 >= iV4) {
                    z13 = false;
                    break;
                }
                if (((f0) hVarB.b().w(i13)).J()) {
                    break;
                }
                i13++;
            }
            int iA = k0.a(zE, z12, z13);
            this.f33904e = false;
            return iA;
        } catch (Throwable th) {
            this.f33904e = false;
            throw th;
        }
    }

    public final void e() {
        if (this.f33904e) {
            return;
        }
        this.f33902c.a();
        this.f33901b.h();
    }
}