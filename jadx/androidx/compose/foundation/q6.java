package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ScrollableArea.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BW\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u000f\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u0018J\u000f\u0010\u001d\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u0018J]\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\b¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0016H\u0016¢\u0006\u0004\b#\u0010\u0018R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\n\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010)R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u0011\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010)R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u00106\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b4\u0010)\u001a\u0004\b5\u0010\"R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010D\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00103R\u0016\u0010F\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010)¨\u0006G"}, d2 = {"Landroidx/compose/foundation/q6;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/node/s1;", "Landroidx/compose/foundation/gestures/b5;", "state", "Landroidx/compose/foundation/gestures/u3;", "orientation", "", "enabled", "reverseScrolling", "Landroidx/compose/foundation/gestures/y2;", "flingBehavior", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/foundation/gestures/k0;", "bringIntoViewSpec", "useLocalOverscrollFactory", "Landroidx/compose/foundation/f5;", "userProvidedOverscrollEffect", "<init>", "(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/gestures/u3;ZZLandroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/k0;ZLandroidx/compose/foundation/f5;)V", "", "sc", "()V", "uc", "()Landroidx/compose/foundation/f5;", "Pb", "Qb", "u7", "overscrollEffect", "wc", "(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/f5;ZZLandroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/k0;)V", "vc", "()Z", "X7", "s", "Landroidx/compose/foundation/gestures/b5;", "t", "Landroidx/compose/foundation/gestures/u3;", "u", "Z", "v", "w", "Landroidx/compose/foundation/gestures/y2;", "x", "Landroidx/compose/foundation/interaction/j;", "y", "Landroidx/compose/foundation/gestures/k0;", "z", "A", "Landroidx/compose/foundation/f5;", "B", "Ib", "shouldAutoInvalidate", "Landroidx/compose/foundation/gestures/a5;", "C", "Landroidx/compose/foundation/gestures/a5;", "scrollableNode", "Landroidx/compose/ui/node/j;", "D", "Landroidx/compose/ui/node/j;", "overscrollNode", "Landroidx/compose/foundation/g5;", "E", "Landroidx/compose/foundation/g5;", "localOverscrollFactory", "F", "localOverscrollFactoryCreatedOverscrollEffect", "G", "shouldReverseDirection", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScrollableArea.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScrollableArea.kt\nandroidx/compose/foundation/ScrollableAreaNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,480:1\n1#2:481\n*E\n"})
final class q6 extends androidx.compose.ui.node.m implements androidx.compose.ui.node.h, androidx.compose.ui.node.s1 {

    @qd.m
    private f5 A;
    private final boolean B;

    @qd.m
    private androidx.compose.foundation.gestures.a5 C;

    @qd.m
    private androidx.compose.ui.node.j D;

    @qd.m
    private g5 E;

    @qd.m
    private f5 F;
    private boolean G;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private androidx.compose.foundation.gestures.b5 f12703s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private androidx.compose.foundation.gestures.u3 f12704t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f12705u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f12706v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private androidx.compose.foundation.gestures.y2 f12707w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.m
    private androidx.compose.foundation.interaction.j f12708x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.m
    private androidx.compose.foundation.gestures.k0 f12709y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f12710z;

    public q6(@qd.l androidx.compose.foundation.gestures.b5 b5Var, @qd.l androidx.compose.foundation.gestures.u3 u3Var, boolean z10, boolean z11, @qd.m androidx.compose.foundation.gestures.y2 y2Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.foundation.gestures.k0 k0Var, boolean z12, @qd.m f5 f5Var) {
        this.f12703s = b5Var;
        this.f12704t = u3Var;
        this.f12705u = z10;
        this.f12706v = z11;
        this.f12707w = y2Var;
        this.f12708x = jVar;
        this.f12709y = k0Var;
        this.f12710z = z12;
        this.A = f5Var;
    }

    private final void sc() {
        androidx.compose.ui.node.j jVar = this.D;
        if (jVar != null) {
            if (jVar.z().Lb()) {
                return;
            }
            gc(jVar);
            return;
        }
        if (this.f12710z) {
            androidx.compose.ui.node.t1.a(this, new Function0() { // from class: androidx.compose.foundation.p6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return q6.tc(this.f12325a);
                }
            });
        }
        f5 f5VarUc = uc();
        if (f5VarUc != null) {
            androidx.compose.ui.node.j jVarZ = f5VarUc.z();
            if (jVarZ.z().Lb()) {
                return;
            }
            gc(jVarZ);
            this.D = jVarZ;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tc(q6 q6Var) {
        g5 g5Var = (g5) androidx.compose.ui.node.i.a(q6Var, i5.c());
        q6Var.E = g5Var;
        q6Var.F = g5Var != null ? g5Var.a() : null;
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return this.B;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        this.G = vc();
        sc();
        if (this.C == null) {
            androidx.compose.foundation.gestures.a5 a5Var = new androidx.compose.foundation.gestures.a5(this.f12703s, uc(), this.f12707w, this.f12704t, this.f12705u, this.G, this.f12708x, this.f12709y);
            gc(a5Var);
            this.C = a5Var;
        }
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        androidx.compose.ui.node.j jVar = this.D;
        if (jVar != null) {
            nc(jVar);
        }
    }

    @Override // androidx.compose.ui.node.s1
    public void X7() throws Throwable {
        g5 g5Var = (g5) androidx.compose.ui.node.i.a(this, i5.c());
        if (Intrinsics.g(g5Var, this.E)) {
            return;
        }
        this.E = g5Var;
        this.F = null;
        androidx.compose.ui.node.j jVar = this.D;
        if (jVar != null) {
            nc(jVar);
        }
        this.D = null;
        sc();
        androidx.compose.foundation.gestures.a5 a5Var = this.C;
        if (a5Var != null) {
            a5Var.Gd(this.f12703s, this.f12704t, uc(), this.f12705u, this.G, this.f12707w, this.f12708x, this.f12709y);
        }
    }

    @Override // androidx.compose.ui.node.j
    public void u7() throws Throwable {
        boolean zVc = vc();
        if (this.G != zVc) {
            this.G = zVc;
            wc(this.f12703s, this.f12704t, this.f12710z, uc(), this.f12705u, this.f12706v, this.f12707w, this.f12708x, this.f12709y);
        }
    }

    @qd.m
    public final f5 uc() {
        return this.f12710z ? this.F : this.A;
    }

    public final boolean vc() {
        androidx.compose.ui.unit.x layoutDirection = androidx.compose.ui.unit.x.Ltr;
        if (Lb()) {
            layoutDirection = androidx.compose.ui.node.k.z(this).getLayoutDirection();
        }
        return androidx.compose.foundation.gestures.q4.f8984a.c(layoutDirection, this.f12704t, this.f12706v);
    }

    public final void wc(@qd.l androidx.compose.foundation.gestures.b5 b5Var, @qd.l androidx.compose.foundation.gestures.u3 u3Var, boolean z10, @qd.m f5 f5Var, boolean z11, boolean z12, @qd.m androidx.compose.foundation.gestures.y2 y2Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.foundation.gestures.k0 k0Var) throws Throwable {
        boolean z13;
        this.f12703s = b5Var;
        this.f12704t = u3Var;
        boolean z14 = true;
        if (this.f12710z != z10) {
            this.f12710z = z10;
            z13 = true;
        } else {
            z13 = false;
        }
        if (Intrinsics.g(this.A, f5Var)) {
            z14 = false;
        } else {
            this.A = f5Var;
        }
        if (z13 || (z14 && !z10)) {
            androidx.compose.ui.node.j jVar2 = this.D;
            if (jVar2 != null) {
                nc(jVar2);
            }
            this.D = null;
            sc();
        }
        this.f12705u = z11;
        this.f12706v = z12;
        this.f12707w = y2Var;
        this.f12708x = jVar;
        this.f12709y = k0Var;
        this.G = vc();
        androidx.compose.foundation.gestures.a5 a5Var = this.C;
        if (a5Var != null) {
            a5Var.Gd(b5Var, u3Var, uc(), z11, this.G, y2Var, jVar, k0Var);
        }
    }
}