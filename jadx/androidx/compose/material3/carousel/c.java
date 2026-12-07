package androidx.compose.material3.carousel;

import androidx.compose.animation.v2;
import androidx.compose.foundation.gestures.l5;
import androidx.compose.foundation.pager.g1;
import androidx.compose.material3.af;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Carousel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0018\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00078\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014¨\u0006\u001c"}, d2 = {"Landroidx/compose/material3/carousel/c;", "", "<init>", "()V", "Landroidx/compose/material3/carousel/j0;", "state", "Landroidx/compose/animation/core/n;", "", "snapAnimationSpec", "Landroidx/compose/foundation/gestures/l5;", "f", "(Landroidx/compose/material3/carousel/j0;Landroidx/compose/animation/core/n;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/gestures/l5;", "Landroidx/compose/animation/core/g0;", "decayAnimationSpec", "d", "(Landroidx/compose/material3/carousel/j0;Landroidx/compose/animation/core/g0;Landroidx/compose/animation/core/n;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/gestures/l5;", "e", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/l5;", "Landroidx/compose/ui/unit/i;", "b", "F", "c", "()F", "MinSmallItemSize", "MaxSmallItemSize", "a", "AnchorSize", "MediumLargeItemDiffThreshold", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@af
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nCarousel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Carousel.kt\nandroidx/compose/material3/carousel/CarouselDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,865:1\n1282#2,6:866\n113#3:872\n113#3:873\n113#3:874\n*S KotlinDebug\n*F\n+ 1 Carousel.kt\nandroidx/compose/material3/carousel/CarouselDefaults\n*L\n847#1:866,6\n857#1:872\n860#1:873\n862#1:874\n*E\n"})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final c f20841a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f20842b = 40;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f20843c = 56;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f20844d = 10;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f20845e = 0.85f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f20846f = 0;

    /* JADX INFO: compiled from: Carousel.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J7\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"androidx/compose/material3/carousel/c$a", "Landroidx/compose/foundation/pager/g1;", "", "startPage", "suggestedTargetPage", "", "velocity", "pageSize", "pageSpacing", "a", "(IIFII)I", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements g1 {
        a() {
        }

        @Override // androidx.compose.foundation.pager.g1
        public int a(int i10, int i11, float f10, int i12, int i13) {
            return i11;
        }
    }

    /* JADX INFO: compiled from: Carousel.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"androidx/compose/material3/carousel/c$b", "Landroidx/compose/foundation/gestures/snapping/n;", "", "velocity", "a", "(F)F", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements androidx.compose.foundation.gestures.snapping.n {
        b() {
        }

        @Override // androidx.compose.foundation.gestures.snapping.n
        public float a(float f10) {
            return 0.0f;
        }
    }

    private c() {
    }

    public final float a() {
        return f20844d;
    }

    public final float b() {
        return f20843c;
    }

    public final float c() {
        return f20842b;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final l5 d(@qd.l j0 j0Var, @qd.m androidx.compose.animation.core.g0<Float> g0Var, @qd.m androidx.compose.animation.core.n<Float> nVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            g0Var = v2.b(h0Var, 0);
        }
        androidx.compose.animation.core.g0<Float> g0Var2 = g0Var;
        if ((i11 & 4) != 0) {
            nVar = androidx.compose.animation.core.o.r(0.0f, 400.0f, null, 5, null);
        }
        androidx.compose.animation.core.n<Float> nVar2 = nVar;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1105043293, i10, -1, "androidx.compose.material3.carousel.CarouselDefaults.multiBrowseFlingBehavior (Carousel.kt:816)");
        }
        l5 l5VarB = androidx.compose.foundation.pager.z.f12660a.b(j0Var.y(), new a(), g0Var2, nVar2, 0.0f, h0Var, ((i10 << 3) & 8064) | (androidx.compose.foundation.pager.z.f12662c << 15), 16);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return l5VarB;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final l5 e(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-418415756, i10, -1, "androidx.compose.material3.carousel.CarouselDefaults.noSnapFlingBehavior (Carousel.kt:845)");
        }
        Object objR0 = h0Var.r0();
        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new b();
            h0Var.h0(objR0);
        }
        l5 l5VarS = androidx.compose.foundation.gestures.snapping.m.s((b) objR0, h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return l5VarS;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final l5 f(@qd.l j0 j0Var, @qd.m androidx.compose.animation.core.n<Float> nVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            nVar = androidx.compose.animation.core.o.r(0.0f, 400.0f, null, 5, null);
        }
        androidx.compose.animation.core.n<Float> nVar2 = nVar;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1701587199, i10, -1, "androidx.compose.material3.carousel.CarouselDefaults.singleAdvanceFlingBehavior (Carousel.kt:783)");
        }
        l5 l5VarB = androidx.compose.foundation.pager.z.f12660a.b(j0Var.y(), g1.f12375a.a(1), null, nVar2, 0.0f, h0Var, ((i10 << 6) & 7168) | (androidx.compose.foundation.pager.z.f12662c << 15), 20);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return l5VarB;
    }
}