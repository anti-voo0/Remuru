package androidx.compose.material.ripple;

import android.view.ViewGroup;
import androidx.compose.foundation.interaction.l;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.f7;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.y8;
import androidx.compose.ui.graphics.h0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.z1;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: Ripple.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B;\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\u0011*\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\"\u0010\u0013J\u000f\u0010#\u001a\u00020\u0011H\u0016¢\u0006\u0004\b#\u0010\u0013J\u000f\u0010$\u001a\u00020\u0011H\u0016¢\u0006\u0004\b$\u0010\u0013J\u000f\u0010%\u001a\u00020\u0011H\u0016¢\u0006\u0004\b%\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010(R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010*R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010.R/\u00107\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u0001008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R+\u0010<\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b8\u00102\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0016\u0010?\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010>R\u0016\u0010B\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010AR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00110C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006G"}, d2 = {"Landroidx/compose/material/ripple/b;", "Landroidx/compose/material/ripple/s;", "Landroidx/compose/runtime/f7;", "Landroidx/compose/material/ripple/o;", "", "bounded", "Landroidx/compose/ui/unit/i;", "radius", "Landroidx/compose/runtime/d9;", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/material/ripple/l;", "rippleAlpha", "Landroid/view/ViewGroup;", "view", "<init>", "(ZFLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroid/view/ViewGroup;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "i", "()V", "Landroidx/compose/material/ripple/RippleContainer;", "l", "()Landroidx/compose/material/ripple/RippleContainer;", "Landroidx/compose/ui/graphics/drawscope/c;", "a", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "Landroidx/compose/foundation/interaction/l$b;", "interaction", "Lkotlinx/coroutines/r0;", "scope", "c", "(Landroidx/compose/foundation/interaction/l$b;Lkotlinx/coroutines/r0;)V", "e", "(Landroidx/compose/foundation/interaction/l$b;)V", "j", "w", "q", "X9", "d", "Z", "F", "f", "Landroidx/compose/runtime/d9;", "g", "h", "Landroid/view/ViewGroup;", "Landroidx/compose/material/ripple/RippleContainer;", "rippleContainer", "Landroidx/compose/material/ripple/RippleHostView;", "<set-?>", "Landroidx/compose/runtime/e5;", "m", "()Landroidx/compose/material/ripple/RippleHostView;", "p", "(Landroidx/compose/material/ripple/RippleHostView;)V", "rippleHostView", "k", "()Z", "o", "(Z)V", "invalidateTick", "Lo0/n;", "J", "rippleSize", "", "I", "rippleRadius", "Lkotlin/Function0;", "n", "Lkotlin/jvm/functions/Function0;", "onInvalidateRipple", "material-ripple"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@Deprecated(message = "Replaced by the new RippleNode implementation")
@SourceDebugExtension({"SMAP\nRipple.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.android.kt\nandroidx/compose/material/ripple/AndroidRippleIndicationInstance\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,362:1\n85#2:363\n117#2,2:364\n85#2:366\n117#2,2:367\n132#3:369\n256#4:370\n1#5:371\n*S KotlinDebug\n*F\n+ 1 Ripple.android.kt\nandroidx/compose/material/ripple/AndroidRippleIndicationInstance\n*L\n215#1:363\n215#1:364,2\n223#1:366\n223#1:367,2\n244#1:369\n258#1:370\n*E\n"})
public final class b extends s implements f7, o {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f19084o = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f19085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f19086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final d9<h2> f19087f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final d9<l> f19088g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final ViewGroup f19089h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private RippleContainer f19090i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final e5 f19091j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final e5 f19092k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f19093l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f19094m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f19095n;

    public /* synthetic */ b(boolean z10, float f10, d9 d9Var, d9 d9Var2, ViewGroup viewGroup, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, f10, d9Var, d9Var2, viewGroup);
    }

    private final void i() {
        RippleContainer rippleContainer = this.f19090i;
        if (rippleContainer != null) {
            rippleContainer.a(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean k() {
        return ((Boolean) this.f19092k.getValue()).booleanValue();
    }

    private final RippleContainer l() {
        RippleContainer rippleContainer = this.f19090i;
        if (rippleContainer != null) {
            Intrinsics.m(rippleContainer);
            return rippleContainer;
        }
        RippleContainer rippleContainerC = y.c(this.f19089h);
        this.f19090i = rippleContainerC;
        Intrinsics.m(rippleContainerC);
        return rippleContainerC;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final RippleHostView m() {
        return (RippleHostView) this.f19091j.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(b bVar) {
        bVar.o(!bVar.k());
        return Unit.f107790a;
    }

    private final void o(boolean z10) {
        this.f19092k.setValue(Boolean.valueOf(z10));
    }

    private final void p(RippleHostView rippleHostView) {
        this.f19091j.setValue(rippleHostView);
    }

    @Override // androidx.compose.material.ripple.o
    public void X9() {
        p(null);
    }

    @Override // androidx.compose.foundation.x3
    public void a(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        this.f19093l = cVar.e();
        this.f19094m = Float.isNaN(this.f19086e) ? MathKt.L0(n.a(cVar, this.f19085d, cVar.e())) : cVar.f8(this.f19086e);
        long jM = this.f19087f.getValue().M();
        float fD = this.f19088g.getValue().d();
        cVar.d6();
        d(cVar, this.f19086e, jM);
        z1 z1VarG = cVar.j5().g();
        k();
        RippleHostView rippleHostViewM = m();
        if (rippleHostViewM != null) {
            rippleHostViewM.f(cVar.e(), this.f19094m, jM, fD);
            rippleHostViewM.draw(h0.e(z1VarG));
        }
    }

    @Override // androidx.compose.material.ripple.s
    public void c(@qd.l l.b bVar, @qd.l r0 r0Var) {
        RippleHostView rippleHostViewB = l().b(this);
        rippleHostViewB.b(bVar, this.f19085d, this.f19093l, this.f19094m, this.f19087f.getValue().M(), this.f19088g.getValue().d(), this.f19095n);
        p(rippleHostViewB);
    }

    @Override // androidx.compose.material.ripple.s
    public void e(@qd.l l.b bVar) {
        RippleHostView rippleHostViewM = m();
        if (rippleHostViewM != null) {
            rippleHostViewM.e();
        }
    }

    @Override // androidx.compose.runtime.f7
    public void j() {
    }

    @Override // androidx.compose.runtime.f7
    public void q() {
        i();
    }

    @Override // androidx.compose.runtime.f7
    public void w() {
        i();
    }

    private b(boolean z10, float f10, d9<h2> d9Var, d9<l> d9Var2, ViewGroup viewGroup) {
        super(z10, d9Var2);
        this.f19085d = z10;
        this.f19086e = f10;
        this.f19087f = d9Var;
        this.f19088g = d9Var2;
        this.f19089h = viewGroup;
        this.f19091j = y8.g(null, null, 2, null);
        this.f19092k = y8.g(Boolean.TRUE, null, 2, null);
        o0.n.f114514b.getClass();
        this.f19093l = o0.n.f114515c;
        this.f19094m = -1;
        this.f19095n = new Function0() { // from class: androidx.compose.material.ripple.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return b.n(this.f19080a);
            }
        };
    }
}