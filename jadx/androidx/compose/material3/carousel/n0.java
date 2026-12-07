package androidx.compose.material3.carousel;

import androidx.compose.animation.core.h3;
import androidx.compose.foundation.gestures.d4;
import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.lazy.layout.x1;
import androidx.compose.foundation.pager.o1;
import androidx.compose.material3.af;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CarouselState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a'\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aY\u0010\u0014\u001a\u00020\u0011*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u001d\u0010\u0013\u001a\u0019\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u0012H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015\u001a#\u0010\u0017\u001a\u00020\u000b*\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a\"\u0014\u0010\u001d\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001a\"\u0014\u0010 \u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"", "initialItem", "Lkotlin/Function0;", "itemCount", "Landroidx/compose/material3/carousel/j0;", "g", "(ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/carousel/j0;", "Landroidx/compose/foundation/lazy/layout/x1;", "Landroidx/compose/foundation/pager/o1;", "pagerState", "targetPage", "", "targetPageOffsetToSnappedPosition", "Landroidx/compose/animation/core/n;", "animationSpec", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/d4;", "", "Lkotlin/ExtensionFunctionType;", "updateTargetPage", "d", "(Landroidx/compose/foundation/lazy/layout/x1;Landroidx/compose/foundation/pager/o1;IFLandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "currentPage", "f", "(Landroidx/compose/foundation/pager/o1;II)F", "a", "F", "MinPageOffset", "b", "MaxPageOffset", "c", "I", "MaxPagesForAnimateScroll", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCarouselState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarouselState.kt\nandroidx/compose/material3/carousel/CarouselStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,343:1\n1282#2,6:344\n1#3:350\n54#4:351\n59#4:353\n85#5:352\n90#5:354\n*S KotlinDebug\n*F\n+ 1 CarouselState.kt\nandroidx/compose/material3/carousel/CarouselStateKt\n*L\n153#1:344,6\n266#1:351\n267#1:353\n266#1:352\n267#1:354\n*E\n"})
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f20908a = -0.5f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f20909b = 0.5f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f20910c = 3;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(final x1 x1Var, o1 o1Var, int i10, float f10, androidx.compose.animation.core.n<Float> nVar, Function2<? super d4, ? super Integer, Unit> function2, Continuation<? super Unit> continuation) {
        int iC;
        function2.invoke(x1Var, new Integer(i10));
        boolean z10 = i10 > x1Var.c();
        int iD = (x1Var.d() - x1Var.c()) + 1;
        if (((z10 && i10 > x1Var.d()) || (!z10 && i10 < x1Var.c())) && Math.abs(i10 - x1Var.c()) >= 3) {
            if (z10) {
                iC = i10 - iD;
                int iC2 = x1Var.c();
                if (iC < iC2) {
                    iC = iC2;
                }
            } else {
                int i11 = iD + i10;
                iC = x1Var.c();
                if (i11 <= iC) {
                    iC = i11;
                }
            }
            x1Var.e(iC, 0);
        }
        float f11 = f(o1Var, o1Var.L(), i10) + f10;
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        Object objO = h3.o(0.0f, f11, 0.0f, nVar, new Function2() { // from class: androidx.compose.material3.carousel.m0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return n0.e(floatRef, x1Var, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
            }
        }, continuation, 4, null);
        return objO == CoroutineSingletons.COROUTINE_SUSPENDED ? objO : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Ref.FloatRef floatRef, x1 x1Var, float f10, float f11) {
        floatRef.f108333a += x1Var.f(f10 - floatRef.f108333a);
        return Unit.f107790a;
    }

    private static final float f(o1 o1Var, int i10, int i11) {
        int iB = (int) (o1Var.U().a() == u3.Horizontal ? o1Var.U().b() >> 32 : o1Var.U().b() & 4294967295L);
        return ((i11 - i10) * (o1Var.U().U() + o1Var.U().Y())) + (o1Var.U().V().a(iB, o1Var.U().U(), o1Var.U().g(), o1Var.U().c(), i10, o1Var.d0()) - o1Var.U().V().a(iB, o1Var.U().U(), o1Var.U().g(), o1Var.U().c(), i11, o1Var.d0()));
    }

    @qd.l
    @androidx.compose.runtime.q
    @af
    public static final j0 g(final int i10, @qd.l final Function0<Integer> function0, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        boolean z10 = true;
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-217285684, i11, -1, "androidx.compose.material3.carousel.rememberCarouselState (CarouselState.kt:151)");
        }
        Object[] objArr = new Object[0];
        j0.f20878b.getClass();
        androidx.compose.runtime.saveable.d0 d0Var = j0.f20880d;
        boolean z11 = (((i11 & 14) ^ 6) > 4 && h0Var.T(i10)) || (i11 & 6) == 4;
        if ((((i11 & org.objectweb.asm.w.Y1) ^ 48) <= 32 || !h0Var.M(function0)) && (i11 & 48) != 32) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new Function0() { // from class: androidx.compose.material3.carousel.l0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return n0.h(i10, function0);
                }
            };
            h0Var.h0(objR0);
        }
        j0 j0Var = (j0) androidx.compose.runtime.saveable.j.l(objArr, d0Var, (Function0) objR0, h0Var, 0);
        j0Var.y().h1().setValue(function0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(int i10, Function0 function0) {
        return new j0(i10, 0.0f, function0);
    }
}