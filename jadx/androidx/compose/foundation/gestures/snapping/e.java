package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.gestures.l5;
import androidx.compose.foundation.gestures.snapping.o;
import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.gestures.y2;
import androidx.compose.foundation.lazy.grid.o0;
import androidx.compose.foundation.lazy.grid.x;
import androidx.compose.foundation.lazy.grid.y1;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyGridSnapLayoutInfoProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\u000e\u001a\u00020\r*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0010\u001a\u00020\r*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0010\u0010\u000f\"\u0018\u0010\u0014\u001a\u00020\r*\u00020\u00118@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/lazy/grid/y1;", "lazyGridState", "Landroidx/compose/foundation/gestures/snapping/o;", "snapPosition", "Landroidx/compose/foundation/gestures/snapping/n;", "a", "(Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/gestures/snapping/o;)Landroidx/compose/foundation/gestures/snapping/n;", "Landroidx/compose/foundation/gestures/y2;", "e", "(Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/gestures/y2;", "Landroidx/compose/foundation/lazy/grid/x;", "Landroidx/compose/foundation/gestures/u3;", "orientation", "", "f", "(Landroidx/compose/foundation/lazy/grid/x;Landroidx/compose/foundation/gestures/u3;)I", "d", "Landroidx/compose/foundation/lazy/grid/o0;", "c", "(Landroidx/compose/foundation/lazy/grid/o0;)I", "singleAxisViewportSize", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridSnapLayoutInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyGridSnapLayoutInfoProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,145:1\n1047#2,6:146\n59#3:152\n54#3:154\n59#3:156\n54#3:158\n90#4:153\n85#4:155\n90#4:157\n85#4:159\n*S KotlinDebug\n*F\n+ 1 LazyGridSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyGridSnapLayoutInfoProviderKt\n*L\n118#1:146,6\n125#1:152\n127#1:154\n132#1:156\n134#1:158\n125#1:153\n127#1:155\n132#1:157\n134#1:159\n*E\n"})
public final class e {

    /* JADX INFO: compiled from: LazyGridSnapLayoutInfoProvider.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"androidx/compose/foundation/gestures/snapping/e$a", "Landroidx/compose/foundation/gestures/snapping/n;", "", "velocity", "decayOffset", "b", "(FF)F", "a", "(F)F", "Landroidx/compose/foundation/lazy/grid/o0;", "d", "()Landroidx/compose/foundation/lazy/grid/o0;", "layoutInfo", "", "c", "()I", "averageItemSize", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyGridSnapLayoutInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyGridSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n134#2,2:146\n35#2,5:148\n136#2:153\n35#2,5:154\n1#3:159\n*S KotlinDebug\n*F\n+ 1 LazyGridSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyGridSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n*L\n55#1:146,2\n55#1:148,5\n55#1:153\n70#1:154,5\n*E\n"})
    public static final class a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ y1 f9059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o f9060b;

        a(y1 y1Var, o oVar) {
            this.f9059a = y1Var;
            this.f9060b = oVar;
        }

        private final int c() {
            o0 o0VarP = this.f9059a.P();
            if (o0VarP.i().isEmpty()) {
                return 0;
            }
            int size = o0VarP.i().size();
            List<x> listI = o0VarP.i();
            int size2 = listI.size();
            int iF = 0;
            for (int i10 = 0; i10 < size2; i10++) {
                iF += e.f(listI.get(i10), o0VarP.a());
            }
            return iF / size;
        }

        private final o0 d() {
            return this.f9059a.P();
        }

        @Override // androidx.compose.foundation.gestures.snapping.n
        public float a(float f10) {
            List<x> listI = this.f9059a.P().i();
            o oVar = this.f9060b;
            int size = listI.size();
            float f11 = Float.NEGATIVE_INFINITY;
            float f12 = Float.POSITIVE_INFINITY;
            for (int i10 = 0; i10 < size; i10++) {
                x xVar = listI.get(i10);
                float fA = p.a(e.c(this.f9059a.P()), this.f9059a.P().g(), this.f9059a.P().c(), e.f(xVar, this.f9059a.P().a()), e.d(xVar, this.f9059a.P().a()), xVar.getIndex(), oVar, this.f9059a.P().d());
                if (fA <= 0.0f && fA > f11) {
                    f11 = fA;
                }
                if (fA >= 0.0f && fA < f12) {
                    f12 = fA;
                }
            }
            return m.l(f.c(this.f9059a.I(), f10), f11, f12);
        }

        @Override // androidx.compose.foundation.gestures.snapping.n
        public float b(float f10, float f11) {
            float fAbs = Math.abs(f11) - c();
            if (fAbs < 0.0f) {
                fAbs = 0.0f;
            }
            return Math.signum(f11) * fAbs;
        }
    }

    @qd.l
    public static final n a(@qd.l y1 y1Var, @qd.l o oVar) {
        return new a(y1Var, oVar);
    }

    public static n b(y1 y1Var, o oVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            oVar = o.a.f9114a;
        }
        return new a(y1Var, oVar);
    }

    public static final int c(@qd.l o0 o0Var) {
        return (int) (o0Var.a() == u3.Vertical ? o0Var.b() & 4294967295L : o0Var.b() >> 32);
    }

    public static final int d(@qd.l x xVar, @qd.l u3 u3Var) {
        return (int) (u3Var == u3.Vertical ? xVar.c() & 4294967295L : xVar.c() >> 32);
    }

    @k0(endOffset = 5091, key = -234434234, startOffset = 4786)
    @qd.l
    @androidx.compose.runtime.q
    public static final y2 e(@qd.l y1 y1Var, @qd.m o oVar, @qd.m h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            oVar = o.a.f9114a;
        }
        if (j0.G()) {
            j0.Q(-234434234, i10, -1, "androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior (LazyGridSnapLayoutInfoProvider.kt:115)");
        }
        boolean z10 = (((i10 & 14) ^ 6) > 4 && h0Var.M(y1Var)) || (i10 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == h0.f30440a.a()) {
            objR0 = new a(y1Var, oVar);
            h0Var.h0(objR0);
        }
        l5 l5VarS = m.s((n) objR0, h0Var, 0);
        if (j0.G()) {
            j0.P();
        }
        return l5VarS;
    }

    public static final int f(@qd.l x xVar, @qd.l u3 u3Var) {
        return (int) (u3Var == u3.Vertical ? xVar.b() & 4294967295L : xVar.b() >> 32);
    }
}