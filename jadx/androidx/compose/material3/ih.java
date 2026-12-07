package androidx.compose.material3;

import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: HorizontalCenterOptically.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a/\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a/\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\b2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\u000e\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/shape/e;", "shape", "Landroidx/compose/ui/unit/i;", "maxStartOffset", "maxEndOffset", "e", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/shape/e;FF)Landroidx/compose/ui/g0;", "Landroidx/compose/material3/ax;", "f", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/ax;FF)Landroidx/compose/ui/g0;", "", "a", "F", "CenterOpticallyCoefficient", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHorizontalCenterOptically.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HorizontalCenterOptically.kt\nandroidx/compose/material3/HorizontalCenterOpticallyKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,90:1\n113#2:91\n113#2:92\n113#2:93\n113#2:94\n33#3:95\n53#4,3:96\n*S KotlinDebug\n*F\n+ 1 HorizontalCenterOptically.kt\nandroidx/compose/material3/HorizontalCenterOpticallyKt\n*L\n43#1:91\n44#1:92\n70#1:93\n71#1:94\n50#1:95\n50#1:96,3\n*E\n"})
public final class ih {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f22934a = 0.11f;

    @qd.l
    public static final androidx.compose.ui.g0 e(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final androidx.compose.foundation.shape.e eVar, final float f10, final float f11) {
        return androidx.compose.ui.layout.v0.a(g0Var, new Function3() { // from class: androidx.compose.material3.gh
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return ih.i(f10, f11, eVar, (androidx.compose.ui.layout.h1) obj, (androidx.compose.ui.layout.e1) obj2, (androidx.compose.ui.unit.c) obj3);
            }
        });
    }

    @qd.l
    public static final androidx.compose.ui.g0 f(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final ax axVar, final float f10, final float f11) {
        return androidx.compose.ui.layout.v0.a(g0Var, new Function3() { // from class: androidx.compose.material3.hh
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return ih.k(f10, f11, axVar, (androidx.compose.ui.layout.h1) obj, (androidx.compose.ui.layout.e1) obj2, (androidx.compose.ui.unit.c) obj3);
            }
        });
    }

    public static androidx.compose.ui.g0 g(androidx.compose.ui.g0 g0Var, androidx.compose.foundation.shape.e eVar, float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 0;
        }
        if ((i10 & 4) != 0) {
            f11 = 0;
        }
        return e(g0Var, eVar, f10, f11);
    }

    public static androidx.compose.ui.g0 h(androidx.compose.ui.g0 g0Var, ax axVar, float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 0;
        }
        if ((i10 & 4) != 0) {
            f11 = 0;
        }
        return f(g0Var, axVar, f10, f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 i(float f10, float f11, androidx.compose.foundation.shape.e eVar, androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(cVar.x());
        int iW1 = t2VarZ0.w1();
        int iT1 = t2VarZ0.t1();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(iW1)) << 32) | (((long) Float.floatToRawIntBits(iT1)) & 4294967295L);
        final float f12 = -h1Var.va(f10);
        final float fVa = h1Var.va(f11);
        float fA = eVar.j().a(jFloatToRawIntBits, h1Var);
        float fA2 = eVar.i().a(jFloatToRawIntBits, h1Var);
        float fA3 = eVar.h().a(jFloatToRawIntBits, h1Var);
        float fA4 = eVar.g().a(jFloatToRawIntBits, h1Var);
        float f13 = 2;
        final float f14 = (((fA + fA3) / f13) - ((fA2 + fA4) / f13)) * 0.11f;
        return androidx.compose.ui.layout.h1.h8(h1Var, iW1, iT1, null, new Function1() { // from class: androidx.compose.material3.fh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ih.j(f14, f12, fVa, t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(float f10, float f11, float f12, androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        t2.a.P(aVar, t2Var, MathKt.L0(RangesKt.H(f10, f11, f12)), 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 k(float f10, float f11, final ax axVar, androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(cVar.x());
        int iW1 = t2VarZ0.w1();
        int iT1 = t2VarZ0.t1();
        final float f12 = -h1Var.va(f10);
        final float fVa = h1Var.va(f11);
        return androidx.compose.ui.layout.h1.h8(h1Var, iW1, iT1, null, new Function1() { // from class: androidx.compose.material3.eh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ih.l(axVar, f12, fVa, t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(ax axVar, float f10, float f11, androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        t2.a.P(aVar, t2Var, MathKt.L0(RangesKt.H(axVar.offset(), f10, f11)), 0, 0.0f, 4, null);
        return Unit.f107790a;
    }
}