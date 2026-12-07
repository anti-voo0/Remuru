package androidx.compose.material3.carousel;

import androidx.compose.foundation.c1;
import androidx.compose.foundation.l1;
import androidx.compose.material3.af;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.graphics.z3;
import androidx.compose.ui.platform.o1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CarouselItemScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\t\u0010\nJ#\u0010\r\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/compose/material3/carousel/h;", "Landroidx/compose/material3/carousel/f;", "Landroidx/compose/material3/carousel/d;", "itemInfo", "<init>", "(Landroidx/compose/material3/carousel/d;)V", "Landroidx/compose/ui/g0;", "Landroidx/compose/ui/graphics/j5;", "shape", "a", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/l1;", "border", "d", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/l1;Landroidx/compose/ui/graphics/j5;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/shape/k;", "b", "(Landroidx/compose/ui/graphics/j5;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/shape/k;", "Landroidx/compose/material3/carousel/d;", "c", "()Landroidx/compose/material3/carousel/d;", "carouselItemDrawInfo", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@af
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nCarouselItemScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarouselItemScope.kt\nandroidx/compose/material3/carousel/CarouselItemScopeImpl\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,100:1\n75#2:101\n1282#3,6:102\n30#4:108\n53#5,3:109\n*S KotlinDebug\n*F\n+ 1 CarouselItemScope.kt\nandroidx/compose/material3/carousel/CarouselItemScopeImpl\n*L\n90#1:101\n91#1:102,6\n95#1:108\n95#1:109,3\n*E\n"})
public final class h implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f20857b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final d f20858a;

    public h(@qd.l d dVar) {
        this.f20858a = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(h hVar, j5 j5Var, androidx.compose.ui.unit.e eVar, d4 d4Var, o0.n nVar, androidx.compose.ui.unit.x xVar) {
        o0.j jVarK = hVar.f20858a.c().K(o0.o.m(nVar.y()));
        z3.a(d4Var, j5Var.a(jVarK.z(), xVar, eVar));
        float fT = jVarK.t();
        float fB = jVarK.B();
        d4Var.m((((long) Float.floatToRawIntBits(fT)) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L));
        return Unit.f107790a;
    }

    @Override // androidx.compose.material3.carousel.f
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.ui.g0 a(@qd.l androidx.compose.ui.g0 g0Var, @qd.l j5 j5Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(440683050);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(440683050, i10, -1, "androidx.compose.material3.carousel.CarouselItemScopeImpl.maskClip (CarouselItemScope.kt:81)");
        }
        androidx.compose.ui.g0 g0VarA = androidx.compose.ui.draw.l.a(g0Var, b(j5Var, h0Var, (i10 >> 3) & 126));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return g0VarA;
    }

    @Override // androidx.compose.material3.carousel.f
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.foundation.shape.k b(@qd.l final j5 j5Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(152582312);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(152582312, i10, -1, "androidx.compose.material3.carousel.CarouselItemScopeImpl.rememberMaskShape (CarouselItemScope.kt:88)");
        }
        final androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(o1.m());
        boolean zM = h0Var.M(this.f20858a) | h0Var.M(eVar);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new androidx.compose.foundation.shape.k(new Function3() { // from class: androidx.compose.material3.carousel.g
                @Override // kotlin.jvm.functions.Function3
                public final Object r(Object obj, Object obj2, Object obj3) {
                    return h.f(this.f20853a, j5Var, eVar, (d4) obj, (o0.n) obj2, (androidx.compose.ui.unit.x) obj3);
                }
            });
            h0Var.h0(objR0);
        }
        androidx.compose.foundation.shape.k kVar = (androidx.compose.foundation.shape.k) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return kVar;
    }

    @Override // androidx.compose.material3.carousel.f
    @qd.l
    public d c() {
        return this.f20858a;
    }

    @Override // androidx.compose.material3.carousel.f
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.ui.g0 d(@qd.l androidx.compose.ui.g0 g0Var, @qd.l l1 l1Var, @qd.l j5 j5Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(610897768);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(610897768, i10, -1, "androidx.compose.material3.carousel.CarouselItemScopeImpl.maskBorder (CarouselItemScope.kt:85)");
        }
        androidx.compose.ui.g0 g0VarG = c1.g(g0Var, l1Var, b(j5Var, h0Var, (i10 >> 6) & 126));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return g0VarG;
    }
}