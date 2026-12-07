package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.gestures.l5;
import androidx.compose.foundation.gestures.snapping.o;
import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.gestures.y2;
import androidx.compose.foundation.lazy.i0;
import androidx.compose.foundation.lazy.layout.j1;
import androidx.compose.foundation.lazy.o1;
import androidx.compose.foundation.lazy.x;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyListSnapLayoutInfoProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\u000e\u001a\u00020\r*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\"\u0018\u0010\u0014\u001a\u00020\u0011*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/lazy/o1;", "lazyListState", "Landroidx/compose/foundation/gestures/snapping/o;", "snapPosition", "Landroidx/compose/foundation/gestures/snapping/n;", "a", "(Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/gestures/snapping/o;)Landroidx/compose/foundation/gestures/snapping/n;", "Landroidx/compose/foundation/gestures/y2;", "e", "(Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/gestures/y2;", "Landroidx/compose/ui/unit/e;", "", "velocity", "Landroidx/compose/foundation/gestures/snapping/d;", "c", "(Landroidx/compose/ui/unit/e;F)I", "Landroidx/compose/foundation/lazy/i0;", "", "d", "(Landroidx/compose/foundation/lazy/i0;)I", "singleAxisViewportSize", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyListSnapLayoutInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyListSnapLayoutInfoProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,146:1\n1047#2,6:147\n59#3:153\n54#3:155\n90#4:154\n85#4:156\n*S KotlinDebug\n*F\n+ 1 LazyListSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyListSnapLayoutInfoProviderKt\n*L\n119#1:147,6\n124#1:153\n124#1:155\n124#1:154\n124#1:156\n*E\n"})
public final class f {

    /* JADX INFO: compiled from: LazyListSnapLayoutInfoProvider.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"androidx/compose/foundation/gestures/snapping/f$a", "Landroidx/compose/foundation/gestures/snapping/n;", "", "velocity", "decayOffset", "b", "(FF)F", "a", "(F)F", "Landroidx/compose/foundation/lazy/i0;", "d", "()Landroidx/compose/foundation/lazy/i0;", "layoutInfo", "", "c", "()I", "averageItemSize", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyListSnapLayoutInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyListSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n134#2,2:147\n35#2,5:149\n136#2:154\n35#2,5:155\n1#3:160\n*S KotlinDebug\n*F\n+ 1 LazyListSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyListSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n*L\n57#1:147,2\n57#1:149,5\n57#1:154\n70#1:155,5\n*E\n"})
    public static final class a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o1 f9061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o f9062b;

        a(o1 o1Var, o oVar) {
            this.f9061a = o1Var;
            this.f9062b = oVar;
        }

        private final int c() {
            i0 i0VarO = this.f9061a.O();
            if (i0VarO.i().isEmpty()) {
                return 0;
            }
            int size = i0VarO.i().size();
            List<x> listI = i0VarO.i();
            int size2 = listI.size();
            int iM = 0;
            for (int i10 = 0; i10 < size2; i10++) {
                iM += listI.get(i10).m();
            }
            return iM / size;
        }

        private final i0 d() {
            return this.f9061a.O();
        }

        @Override // androidx.compose.foundation.gestures.snapping.n
        public float a(float f10) {
            List<x> listI = this.f9061a.O().i();
            o oVar = this.f9062b;
            int size = listI.size();
            float f11 = Float.NEGATIVE_INFINITY;
            float f12 = Float.POSITIVE_INFINITY;
            for (int i10 = 0; i10 < size; i10++) {
                x xVar = listI.get(i10);
                j1 j1Var = xVar instanceof j1 ? (j1) xVar : null;
                if (j1Var == null || !j1Var.g()) {
                    float fA = p.a(f.d(this.f9061a.O()), this.f9061a.O().g(), this.f9061a.O().c(), xVar.m(), xVar.b(), xVar.getIndex(), oVar, this.f9061a.O().d());
                    if (fA <= 0.0f && fA > f11) {
                        f11 = fA;
                    }
                    if (fA >= 0.0f && fA < f12) {
                        f12 = fA;
                    }
                }
            }
            return m.l(f.c(this.f9061a.H(), f10), f11, f12);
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
    public static final n a(@qd.l o1 o1Var, @qd.l o oVar) {
        return new a(o1Var, oVar);
    }

    public static n b(o1 o1Var, o oVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            oVar = o.a.f9114a;
        }
        return new a(o1Var, oVar);
    }

    public static final int c(@qd.l androidx.compose.ui.unit.e eVar, float f10) {
        if (Math.abs(f10) < eVar.va(m.r())) {
            d.f9054b.getClass();
            return d.a();
        }
        if (f10 > 0.0f) {
            d.f9054b.getClass();
            return d.b();
        }
        d.f9054b.getClass();
        return d.c();
    }

    public static final int d(@qd.l i0 i0Var) {
        return (int) (i0Var.a() == u3.Vertical ? i0Var.b() & 4294967295L : i0Var.b() >> 32);
    }

    @k0(endOffset = 4974, key = -338621290, startOffset = 4669)
    @qd.l
    @androidx.compose.runtime.q
    public static final y2 e(@qd.l o1 o1Var, @qd.m o oVar, @qd.m h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            oVar = o.a.f9114a;
        }
        if (j0.G()) {
            j0.Q(-338621290, i10, -1, "androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior (LazyListSnapLayoutInfoProvider.kt:116)");
        }
        boolean z10 = (((i10 & 14) ^ 6) > 4 && h0Var.M(o1Var)) || (i10 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == h0.f30440a.a()) {
            objR0 = new a(o1Var, oVar);
            h0Var.h0(objR0);
        }
        l5 l5VarS = m.s((n) objR0, h0Var, 0);
        if (j0.G()) {
            j0.P();
        }
        return l5VarS;
    }
}