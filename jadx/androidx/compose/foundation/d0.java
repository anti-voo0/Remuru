package androidx.compose.foundation;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BasicMarquee.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aO\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aE\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u00122\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a-\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u00152\u0006\u0010\n\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0015\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/g0;", "", "iterations", "Landroidx/compose/foundation/p4;", "animationMode", "repeatDelayMillis", "initialDelayMillis", "Landroidx/compose/foundation/y4;", "spacing", "Landroidx/compose/ui/unit/i;", "velocity", "e", "(Landroidx/compose/ui/g0;IIIILandroidx/compose/foundation/y4;F)Landroidx/compose/ui/g0;", "", "targetValue", "delayMillis", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/animation/core/n;", "g", "(IFIIFLandroidx/compose/ui/unit/e;)Landroidx/compose/animation/core/n;", "Landroidx/compose/animation/core/a4;", "h", "(FFI)Landroidx/compose/animation/core/a4;", "b", "(F)Landroidx/compose/foundation/y4;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicMarquee.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicMarquee.kt\nandroidx/compose/foundation/BasicMarqueeKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,546:1\n1#2:547\n*E\n"})
public final class d0 {
    public static int a(float f10, androidx.compose.ui.unit.e eVar, int i10, int i11) {
        return eVar.f8(f10);
    }

    @qd.l
    public static final y4 b(final float f10) {
        return new y4() { // from class: androidx.compose.foundation.c0
            @Override // androidx.compose.foundation.y4
            public final int a(androidx.compose.ui.unit.e eVar, int i10, int i11) {
                return eVar.f8(f10);
            }
        };
    }

    private static final int c(float f10, androidx.compose.ui.unit.e eVar, int i10, int i11) {
        return eVar.f8(f10);
    }

    @a9
    @qd.l
    public static final androidx.compose.ui.g0 e(@qd.l androidx.compose.ui.g0 g0Var, int i10, int i11, int i12, int i13, @qd.l y4 y4Var, float f10) {
        return g0Var.w3(new r4(i10, i11, i12, i13, y4Var, f10, null));
    }

    public static androidx.compose.ui.g0 f(androidx.compose.ui.g0 g0Var, int i10, int i11, int i12, int i13, y4 y4Var, float f10, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = q4.f12697a.a();
        }
        if ((i14 & 2) != 0) {
            p4.f12320b.getClass();
            i11 = p4.f12321c;
        }
        if ((i14 & 4) != 0) {
            i12 = q4.f12697a.c();
        }
        if ((i14 & 8) != 0) {
            p4.f12320b.getClass();
            i13 = i11 == p4.f12321c ? i12 : 0;
        }
        if ((i14 & 16) != 0) {
            y4Var = q4.f12697a.e();
        }
        if ((i14 & 32) != 0) {
            f10 = q4.f12697a.f();
        }
        return e(g0Var, i10, i11, i12, i13, y4Var, f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.core.n<Float> g(int i10, float f10, int i11, int i12, float f11, androidx.compose.ui.unit.e eVar) {
        androidx.compose.animation.core.a4<Float> a4VarH = h(Math.abs(eVar.va(f11)), f10, i12);
        long jD = androidx.compose.animation.core.v2.d((-i12) + i11, 0, 2, null);
        return i10 == Integer.MAX_VALUE ? androidx.compose.animation.core.o.g(a4VarH, null, jD, 2, null) : androidx.compose.animation.core.o.n(i10, a4VarH, null, jD, 4, null);
    }

    private static final androidx.compose.animation.core.a4<Float> h(float f10, float f11, int i10) {
        return new androidx.compose.animation.core.a4<>((int) Math.ceil(f11 / (f10 / 1000.0f)), i10, androidx.compose.animation.core.v0.e());
    }
}