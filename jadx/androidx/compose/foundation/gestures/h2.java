package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Draggable2D.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001/Bw\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\n\u0012!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000f0\n\u0012\u0006\u0010\u0014\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0013\u0010$\u001a\u00020\u000f*\u00020#H\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010&R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010(R/\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R/\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010-R\u0014\u0010\u0014\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010(¨\u00060"}, d2 = {"Landroidx/compose/foundation/gestures/h2;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/gestures/n2;", "Landroidx/compose/foundation/gestures/o2;", "state", "", "enabled", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "startDragImmediately", "Lkotlin/Function1;", "Lo0/g;", "Lkotlin/ParameterName;", "name", "startedPosition", "", "onDragStarted", "Landroidx/compose/ui/unit/d0;", "velocity", "onDragStopped", "reverseDirection", "<init>", "(Landroidx/compose/foundation/gestures/o2;ZLandroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)V", "h", "()Landroidx/compose/foundation/gestures/n2;", "node", "j", "(Landroidx/compose/foundation/gestures/n2;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "Landroidx/compose/foundation/gestures/o2;", "d", "Z", "e", "Landroidx/compose/foundation/interaction/j;", "f", "g", "Lkotlin/jvm/functions/Function1;", "i", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class h2 extends androidx.compose.ui.node.g1<n2> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f8544k = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final o2 f8546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f8547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final androidx.compose.foundation.interaction.j f8548e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f8549f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Function1<o0.g, Unit> f8550g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.unit.d0, Unit> f8551h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f8552i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    public static final a f8543j = new a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final Function1<androidx.compose.ui.input.pointer.t0, Boolean> f8545l = new g2();

    /* JADX INFO: compiled from: Draggable2D.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/gestures/h2$a;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/ui/input/pointer/t0;", "", "CanDrag", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final Function1<androidx.compose.ui.input.pointer.t0, Boolean> a() {
            return h2.f8545l;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h2(@qd.l o2 o2Var, boolean z10, @qd.m androidx.compose.foundation.interaction.j jVar, boolean z11, @qd.l Function1<? super o0.g, Unit> function1, @qd.l Function1<? super androidx.compose.ui.unit.d0, Unit> function12, boolean z12) {
        this.f8546c = o2Var;
        this.f8547d = z10;
        this.f8548e = jVar;
        this.f8549f = z11;
        this.f8550g = function1;
        this.f8551h = function12;
        this.f8552i = z12;
    }

    public static /* synthetic */ boolean e(androidx.compose.ui.input.pointer.t0 t0Var) {
        return true;
    }

    private static final boolean f(androidx.compose.ui.input.pointer.t0 t0Var) {
        return true;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("draggable2D");
        androidx.compose.foundation.s1.a(this.f8547d, n2Var.b(), "enabled", n2Var).c("interactionSource", this.f8548e);
        androidx.compose.foundation.s1.a(this.f8549f, n2Var.b(), "startDragImmediately", n2Var).c("onDragStarted", this.f8550g);
        n2Var.b().c("onDragStopped", this.f8551h);
        androidx.compose.foundation.s1.a(this.f8552i, n2Var.b(), "reverseDirection", n2Var).c("state", this.f8546c);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h2.class != obj.getClass()) {
            return false;
        }
        h2 h2Var = (h2) obj;
        return Intrinsics.g(this.f8546c, h2Var.f8546c) && this.f8547d == h2Var.f8547d && Intrinsics.g(this.f8548e, h2Var.f8548e) && this.f8549f == h2Var.f8549f && this.f8550g == h2Var.f8550g && this.f8551h == h2Var.f8551h && this.f8552i == h2Var.f8552i;
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public n2 a() {
        return new n2(this.f8546c, f8545l, this.f8547d, this.f8548e, this.f8549f, this.f8552i, this.f8550g, this.f8551h);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iA = androidx.compose.animation.y2.a(this.f8547d, this.f8546c.hashCode() * 31, 31);
        androidx.compose.foundation.interaction.j jVar = this.f8548e;
        return Boolean.hashCode(this.f8552i) + ((this.f8551h.hashCode() + ((this.f8550g.hashCode() + androidx.compose.animation.y2.a(this.f8549f, (iA + (jVar != null ? jVar.hashCode() : 0)) * 31, 31)) * 31)) * 31);
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l n2 n2Var) {
        n2Var.rd(this.f8546c, f8545l, this.f8547d, this.f8548e, this.f8549f, this.f8552i, this.f8550g, this.f8551h);
    }
}