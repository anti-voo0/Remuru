package androidx.compose.material.ripple;

import android.view.View;
import androidx.compose.foundation.interaction.l;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.h0;
import androidx.compose.ui.graphics.o2;
import androidx.compose.ui.graphics.z1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Ripple.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0014H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0014H\u0016¢\u0006\u0004\b#\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R(\u0010-\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010'8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Landroidx/compose/material/ripple/d;", "Landroidx/compose/material/ripple/u;", "Landroidx/compose/material/ripple/o;", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "", "bounded", "Landroidx/compose/ui/unit/i;", "radius", "Landroidx/compose/ui/graphics/o2;", "color", "Lkotlin/Function0;", "Landroidx/compose/material/ripple/l;", "rippleAlpha", "<init>", "(Landroidx/compose/foundation/interaction/h;ZFLandroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/material/ripple/RippleContainer;", "yc", "()Landroidx/compose/material/ripple/RippleContainer;", "Landroidx/compose/ui/graphics/drawscope/f;", "", "mc", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "Landroidx/compose/foundation/interaction/l$b;", "interaction", "Lo0/n;", "size", "", "targetRadius", "lc", "(Landroidx/compose/foundation/interaction/l$b;JF)V", "tc", "(Landroidx/compose/foundation/interaction/l$b;)V", "Qb", "()V", "X9", "B", "Landroidx/compose/material/ripple/RippleContainer;", "rippleContainer", "Landroidx/compose/material/ripple/RippleHostView;", "value", "C", "Landroidx/compose/material/ripple/RippleHostView;", "zc", "(Landroidx/compose/material/ripple/RippleHostView;)V", "rippleHostView", "material-ripple"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nRipple.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.android.kt\nandroidx/compose/material/ripple/AndroidRippleNode\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,362:1\n256#2:363\n1#3:364\n*S KotlinDebug\n*F\n+ 1 Ripple.android.kt\nandroidx/compose/material/ripple/AndroidRippleNode\n*L\n120#1:363\n*E\n"})
public final class d extends u implements o {
    public static final int D = 8;

    @qd.m
    private RippleContainer B;

    @qd.m
    private RippleHostView C;

    private d(androidx.compose.foundation.interaction.h hVar, boolean z10, float f10, o2 o2Var, Function0<l> function0) {
        super(hVar, z10, f10, o2Var, function0, null);
    }

    public static Unit wc(d dVar) {
        androidx.compose.ui.node.u.b(dVar);
        return Unit.f107790a;
    }

    private static final Unit xc(d dVar) {
        androidx.compose.ui.node.u.b(dVar);
        return Unit.f107790a;
    }

    private final RippleContainer yc() {
        RippleContainer rippleContainer = this.B;
        if (rippleContainer != null) {
            Intrinsics.m(rippleContainer);
            return rippleContainer;
        }
        RippleContainer rippleContainerC = y.c(y.e((View) androidx.compose.ui.node.i.a(this, AndroidCompositionLocals_androidKt.i())));
        this.B = rippleContainerC;
        Intrinsics.m(rippleContainerC);
        return rippleContainerC;
    }

    private final void zc(RippleHostView rippleHostView) {
        this.C = rippleHostView;
        androidx.compose.ui.node.u.b(this);
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        RippleContainer rippleContainer = this.B;
        if (rippleContainer != null) {
            rippleContainer.a(this);
        }
    }

    @Override // androidx.compose.material.ripple.o
    public void X9() {
        zc(null);
    }

    @Override // androidx.compose.material.ripple.u
    public void lc(@qd.l l.b bVar, long j10, float f10) {
        RippleHostView rippleHostViewB = yc().b(this);
        rippleHostViewB.b(bVar, nc(), j10, MathKt.L0(f10), pc(), oc().invoke().d(), new Function0() { // from class: androidx.compose.material.ripple.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                androidx.compose.ui.node.u.b(this.f19096a);
                return Unit.f107790a;
            }
        });
        zc(rippleHostViewB);
    }

    @Override // androidx.compose.material.ripple.u
    public void mc(@qd.l androidx.compose.ui.graphics.drawscope.f fVar) {
        z1 z1VarG = fVar.j5().g();
        RippleHostView rippleHostView = this.C;
        if (rippleHostView != null) {
            rippleHostView.f(qc(), MathKt.L0(rc()), pc(), oc().invoke().d());
            rippleHostView.draw(h0.e(z1VarG));
        }
    }

    @Override // androidx.compose.material.ripple.u
    public void tc(@qd.l l.b bVar) {
        RippleHostView rippleHostView = this.C;
        if (rippleHostView != null) {
            rippleHostView.e();
        }
    }

    public d(androidx.compose.foundation.interaction.h hVar, boolean z10, float f10, o2 o2Var, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        super(hVar, z10, f10, o2Var, function0, null);
    }
}