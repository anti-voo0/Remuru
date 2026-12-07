package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Draggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00016Bµ\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012<\u0010\u0016\u001a8\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00140\f¢\u0006\u0002\b\u0015\u0012<\u0010\u0019\u001a8\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00140\f¢\u0006\u0002\b\u0015\u0012\u0006\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u0013\u0010)\u001a\u00020\u0013*\u00020(H\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010+R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010/RJ\u0010\u0016\u001a8\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00140\f¢\u0006\u0002\b\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00103RJ\u0010\u0019\u001a8\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00140\f¢\u0006\u0002\b\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00103R\u0014\u0010\u001a\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010/¨\u00067"}, d2 = {"Landroidx/compose/foundation/gestures/s2;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/gestures/w2;", "Landroidx/compose/foundation/gestures/x2;", "state", "Landroidx/compose/foundation/gestures/u3;", "orientation", "", "enabled", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "startDragImmediately", "Lkotlin/Function3;", "Lkotlinx/coroutines/r0;", "Lo0/g;", "Lkotlin/ParameterName;", "name", "startedPosition", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "onDragStarted", "", "velocity", "onDragStopped", "reverseDirection", "<init>", "(Landroidx/compose/foundation/gestures/x2;Landroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Z)V", "h", "()Landroidx/compose/foundation/gestures/w2;", "node", "j", "(Landroidx/compose/foundation/gestures/w2;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "Landroidx/compose/foundation/gestures/x2;", "d", "Landroidx/compose/foundation/gestures/u3;", "e", "Z", "f", "Landroidx/compose/foundation/interaction/j;", "g", "Lkotlin/jvm/functions/Function3;", "i", "k", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class s2 extends androidx.compose.ui.node.g1<w2> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f9038l = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final x2 f9040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final u3 f9041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f9042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final androidx.compose.foundation.interaction.j f9043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f9044g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Function3<kotlinx.coroutines.r0, o0.g, Continuation<? super Unit>, Object> f9045h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final Function3<kotlinx.coroutines.r0, Float, Continuation<? super Unit>, Object> f9046i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f9047j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    public static final a f9037k = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final Function1<androidx.compose.ui.input.pointer.t0, Boolean> f9039m = new r2();

    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/gestures/s2$a;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/ui/input/pointer/t0;", "", "CanDrag", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final Function1<androidx.compose.ui.input.pointer.t0, Boolean> a() {
            return s2.f9039m;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public s2(@qd.l x2 x2Var, @qd.l u3 u3Var, boolean z10, @qd.m androidx.compose.foundation.interaction.j jVar, boolean z11, @qd.l Function3<? super kotlinx.coroutines.r0, ? super o0.g, ? super Continuation<? super Unit>, ? extends Object> function3, @qd.l Function3<? super kotlinx.coroutines.r0, ? super Float, ? super Continuation<? super Unit>, ? extends Object> function32, boolean z12) {
        this.f9040c = x2Var;
        this.f9041d = u3Var;
        this.f9042e = z10;
        this.f9043f = jVar;
        this.f9044g = z11;
        this.f9045h = function3;
        this.f9046i = function32;
        this.f9047j = z12;
    }

    public static /* synthetic */ boolean e(androidx.compose.ui.input.pointer.t0 t0Var) {
        return true;
    }

    private static final boolean f(androidx.compose.ui.input.pointer.t0 t0Var) {
        return true;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("draggable");
        n2Var.b().c("orientation", this.f9041d);
        androidx.compose.foundation.s1.a(this.f9047j, androidx.compose.foundation.s1.a(this.f9042e, n2Var.b(), "enabled", n2Var), "reverseDirection", n2Var).c("interactionSource", this.f9043f);
        androidx.compose.foundation.s1.a(this.f9044g, n2Var.b(), "startDragImmediately", n2Var).c("onDragStarted", this.f9045h);
        n2Var.b().c("onDragStopped", this.f9046i);
        n2Var.b().c("state", this.f9040c);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s2.class != obj.getClass()) {
            return false;
        }
        s2 s2Var = (s2) obj;
        return Intrinsics.g(this.f9040c, s2Var.f9040c) && this.f9041d == s2Var.f9041d && this.f9042e == s2Var.f9042e && Intrinsics.g(this.f9043f, s2Var.f9043f) && this.f9044g == s2Var.f9044g && Intrinsics.g(this.f9045h, s2Var.f9045h) && Intrinsics.g(this.f9046i, s2Var.f9046i) && this.f9047j == s2Var.f9047j;
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public w2 a() {
        return new w2(this.f9040c, f9039m, this.f9041d, this.f9042e, this.f9043f, this.f9044g, this.f9045h, this.f9046i, this.f9047j);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iA = androidx.compose.animation.y2.a(this.f9042e, (this.f9041d.hashCode() + (this.f9040c.hashCode() * 31)) * 31, 31);
        androidx.compose.foundation.interaction.j jVar = this.f9043f;
        return Boolean.hashCode(this.f9047j) + ((this.f9046i.hashCode() + ((this.f9045h.hashCode() + androidx.compose.animation.y2.a(this.f9044g, (iA + (jVar != null ? jVar.hashCode() : 0)) * 31, 31)) * 31)) * 31);
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l w2 w2Var) {
        w2Var.wd(this.f9040c, f9039m, this.f9041d, this.f9042e, this.f9043f, this.f9044g, this.f9045h, this.f9046i, this.f9047j);
    }
}