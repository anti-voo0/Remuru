package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.layout.d8;
import androidx.compose.foundation.layout.g8;
import androidx.compose.foundation.r1;
import androidx.compose.ui.graphics.f3;
import androidx.compose.ui.layout.g1;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyStaggeredGridMeasurePolicy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001ae\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a#\u0010\u0019\u001a\u00020\u000b*\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a+\u0010\u001b\u001a\u00020\u000b*\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a+\u0010\u001d\u001a\u00020\u000b*\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/a1;", "state", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/staggeredgrid/q;", "itemProviderLambda", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "", "reverseLayout", "Landroidx/compose/foundation/gestures/u3;", "orientation", "Landroidx/compose/ui/unit/i;", "mainAxisSpacing", "crossAxisSpacing", "Lkotlinx/coroutines/r0;", "coroutineScope", "Landroidx/compose/foundation/lazy/staggeredgrid/a;", "slots", "Landroidx/compose/ui/graphics/f3;", "graphicsContext", "Landroidx/compose/foundation/lazy/layout/f1;", "f", "(Landroidx/compose/foundation/lazy/staggeredgrid/a1;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/gestures/u3;FFLkotlinx/coroutines/r0;Landroidx/compose/foundation/lazy/staggeredgrid/a;Landroidx/compose/ui/graphics/f3;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/layout/f1;", "Landroidx/compose/ui/unit/x;", "layoutDirection", "g", "(Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/unit/x;)F", "e", "(Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/gestures/u3;ZLandroidx/compose/ui/unit/x;)F", "d", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyStaggeredGridMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasurePolicy.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasurePolicyKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,176:1\n1047#2,6:177\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasurePolicy.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasurePolicyKt\n*L\n51#1:177,6\n*E\n"})
public final class i0 {

    /* JADX INFO: compiled from: LazyStaggeredGridMeasurePolicy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12009a;

        static {
            int[] iArr = new int[u3.values().length];
            try {
                iArr[u3.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[u3.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12009a = iArr;
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridMeasurePolicy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasurePolicy.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,176:1\n32#2:177\n32#2:179\n80#3:178\n80#3:180\n49#4:181\n49#4:183\n1#5:182\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasurePolicy.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1\n*L\n85#1:177\n87#1:179\n85#1:178\n87#1:180\n93#1:181\n98#1:183\n*E\n"})
    static final class b implements androidx.compose.foundation.lazy.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a1 f12010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u3 f12011b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.lazy.staggeredgrid.a f12012c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function0<q> f12013d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ g8 f12014e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f12015f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ float f12016g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.r0 f12017h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ f3 f12018i;

        /* JADX WARN: Multi-variable type inference failed */
        b(a1 a1Var, u3 u3Var, androidx.compose.foundation.lazy.staggeredgrid.a aVar, Function0<? extends q> function0, g8 g8Var, boolean z10, float f10, kotlinx.coroutines.r0 r0Var, f3 f3Var) {
            this.f12010a = a1Var;
            this.f12011b = u3Var;
            this.f12012c = aVar;
            this.f12013d = function0;
            this.f12014e = g8Var;
            this.f12015f = z10;
            this.f12016g = f10;
            this.f12017h = r0Var;
            this.f12018i = f3Var;
        }

        @Override // androidx.compose.foundation.lazy.layout.f1
        public final g1 a(androidx.compose.foundation.lazy.layout.g1 g1Var, long j10) {
            this.f12010a.R().getValue();
            boolean z10 = this.f12010a.K() || g1Var.M7();
            r1.a(j10, this.f12011b);
            v0 v0VarA = this.f12012c.a(g1Var, j10);
            boolean z11 = this.f12011b == u3.Vertical;
            q qVarInvoke = this.f12013d.invoke();
            int iF8 = g1Var.f8(i0.e(this.f12014e, this.f12011b, this.f12015f, g1Var.getLayoutDirection()));
            int iF82 = g1Var.f8(i0.d(this.f12014e, this.f12011b, this.f12015f, g1Var.getLayoutDirection()));
            int iF83 = g1Var.f8(i0.g(this.f12014e, this.f12011b, g1Var.getLayoutDirection()));
            int iO = ((z11 ? androidx.compose.ui.unit.c.o(j10) : androidx.compose.ui.unit.c.p(j10)) - iF8) - iF82;
            long j11 = z11 ? (((long) iF8) & 4294967295L) | (((long) iF83) << 32) : (((long) iF8) << 32) | (((long) iF83) & 4294967295L);
            g8 g8Var = this.f12014e;
            int iF84 = g1Var.f8(d8.n(g8Var, g1Var.getLayoutDirection()) + d8.o(g8Var, g1Var.getLayoutDirection()));
            g8 g8Var2 = this.f12014e;
            k0 k0VarA = h0.A(g1Var, this.f12010a, androidx.compose.foundation.lazy.layout.a0.a(qVarInvoke, this.f12010a.V(), this.f12010a.H()), qVarInvoke, v0VarA, androidx.compose.ui.unit.c.d(j10, androidx.compose.ui.unit.d.i(j10, iF84), 0, androidx.compose.ui.unit.d.h(j10, g1Var.f8(g8Var2.a() + g8Var2.d())), 0, 10, null), z11, this.f12015f, j11, iO, g1Var.f8(this.f12016g), iF8, iF82, this.f12017h, z10, g1Var.M7(), this.f12010a.F(), this.f12018i);
            a1.A(this.f12010a, k0VarA, g1Var.M7(), false, 4, null);
            return k0VarA;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float d(g8 g8Var, u3 u3Var, boolean z10, androidx.compose.ui.unit.x xVar) {
        int i10 = a.f12009a[u3Var.ordinal()];
        if (i10 == 1) {
            return z10 ? g8Var.d() : g8Var.a();
        }
        if (i10 == 2) {
            return z10 ? d8.o(g8Var, xVar) : d8.n(g8Var, xVar);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float e(g8 g8Var, u3 u3Var, boolean z10, androidx.compose.ui.unit.x xVar) {
        int i10 = a.f12009a[u3Var.ordinal()];
        if (i10 == 1) {
            return z10 ? g8Var.a() : g8Var.d();
        }
        if (i10 == 2) {
            return z10 ? d8.n(g8Var, xVar) : d8.o(g8Var, xVar);
        }
        throw new NoWhenBranchMatchedException();
    }

    @androidx.compose.runtime.internal.k0(endOffset = 5816, key = 234882793, startOffset = 1654)
    @qd.l
    @androidx.compose.runtime.q
    public static final androidx.compose.foundation.lazy.layout.f1 f(@qd.l a1 a1Var, @qd.l Function0<? extends q> function0, @qd.l g8 g8Var, boolean z10, @qd.l u3 u3Var, float f10, float f11, @qd.l kotlinx.coroutines.r0 r0Var, @qd.l androidx.compose.foundation.lazy.staggeredgrid.a aVar, @qd.l f3 f3Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(234882793, i10, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberStaggeredGridMeasurePolicy (LazyStaggeredGridMeasurePolicy.kt:50)");
        }
        boolean zM = ((((i10 & 14) ^ 6) > 4 && h0Var.M(a1Var)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(function0)) || (i10 & 48) == 32) | ((((i10 & 896) ^ i5.R0) > 256 && h0Var.M(g8Var)) || (i10 & i5.R0) == 256) | ((((i10 & 7168) ^ 3072) > 2048 && h0Var.P(z10)) || (i10 & 3072) == 2048) | ((((57344 & i10) ^ 24576) > 16384 && h0Var.T(u3Var.ordinal())) || (i10 & 24576) == 16384) | ((((458752 & i10) ^ n.c.f61245m) > 131072 && h0Var.R(f10)) || (i10 & n.c.f61245m) == 131072) | ((((3670016 & i10) ^ 1572864) > 1048576 && h0Var.R(f11)) || (i10 & 1572864) == 1048576) | ((((234881024 & i10) ^ 100663296) > 67108864 && h0Var.M(aVar)) || (i10 & 100663296) == 67108864) | h0Var.M(f3Var);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            b bVar = new b(a1Var, u3Var, aVar, function0, g8Var, z10, f10, r0Var, f3Var);
            h0Var.h0(bVar);
            objR0 = bVar;
        }
        androidx.compose.foundation.lazy.layout.f1 f1Var = (androidx.compose.foundation.lazy.layout.f1) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return f1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float g(g8 g8Var, u3 u3Var, androidx.compose.ui.unit.x xVar) {
        int i10 = a.f12009a[u3Var.ordinal()];
        if (i10 == 1) {
            return d8.o(g8Var, xVar);
        }
        if (i10 == 2) {
            return g8Var.d();
        }
        throw new NoWhenBranchMatchedException();
    }
}