package androidx.compose.material3.carousel;

import androidx.compose.material3.bb;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Keylines.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u001aK\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a/\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001aW\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a7\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a7\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001b\u0010\u001a\u001a'\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Landroidx/compose/ui/unit/e;", "density", "", "carouselMainAxisSize", "preferredItemSize", "itemSpacing", "", "itemCount", "minSmallItemSize", "maxSmallItemSize", "Landroidx/compose/material3/carousel/p0;", "j", "(Landroidx/compose/ui/unit/e;FFFIFF)Landroidx/compose/material3/carousel/p0;", "itemSize", "l", "(Landroidx/compose/ui/unit/e;FFF)Landroidx/compose/material3/carousel/p0;", "maxItemSize", "", "isCentered", "h", "(Landroidx/compose/ui/unit/e;FLjava/lang/Float;FIZFF)Landroidx/compose/material3/carousel/p0;", "leftAnchorSize", "rightAnchorSize", "Landroidx/compose/material3/carousel/a;", "arrangement", "f", "(FFFFLandroidx/compose/material3/carousel/a;)Landroidx/compose/material3/carousel/p0;", "d", "minimumMediumSize", "largeItemSize", "remainingSpace", "c", "(FFF)F", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKeylines.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Keylines.kt\nandroidx/compose/material3/carousel/KeylinesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,360:1\n1#2:361\n*E\n"})
public final class w0 {
    private static final float c(float f10, float f11, float f12) {
        float fMax = Math.max(1.5f * f12, f10);
        float f13 = 0.85f * f11;
        return fMax > f13 ? Math.min(Math.max(f13, f12 * 1.2f), f11) : fMax;
    }

    @qd.l
    public static final p0 d(float f10, float f11, final float f12, final float f13, @qd.l final a aVar) {
        b.f20831b.getClass();
        return q0.c(f10, f11, b.a(), new Function1() { // from class: androidx.compose.material3.carousel.v0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return w0.e(f12, aVar, f13, (r0) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(float f10, a aVar, float f11, r0 r0Var) {
        r0Var.a(f10, true);
        int iG = aVar.g() / 2;
        for (int i10 = 0; i10 < iG; i10++) {
            r0.b(r0Var, aVar.h(), false, 2, null);
        }
        int iE = aVar.e() / 2;
        for (int i11 = 0; i11 < iE; i11++) {
            r0.b(r0Var, aVar.f(), false, 2, null);
        }
        int iC = aVar.c();
        for (int i12 = 0; i12 < iC; i12++) {
            r0.b(r0Var, aVar.d(), false, 2, null);
        }
        int iE2 = aVar.e() / 2;
        for (int i13 = 0; i13 < iE2; i13++) {
            r0.b(r0Var, aVar.f(), false, 2, null);
        }
        int iG2 = aVar.g() / 2;
        for (int i14 = 0; i14 < iG2; i14++) {
            r0.b(r0Var, aVar.h(), false, 2, null);
        }
        r0Var.a(f11, true);
        return Unit.f107790a;
    }

    @qd.l
    public static final p0 f(float f10, float f11, final float f12, final float f13, @qd.l final a aVar) {
        b.f20831b.getClass();
        return q0.c(f10, f11, b.c(), new Function1() { // from class: androidx.compose.material3.carousel.u0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return w0.g(f12, aVar, f13, (r0) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(float f10, a aVar, float f11, r0 r0Var) {
        r0Var.a(f10, true);
        int iC = aVar.c();
        for (int i10 = 0; i10 < iC; i10++) {
            r0.b(r0Var, aVar.d(), false, 2, null);
        }
        int iE = aVar.e();
        for (int i11 = 0; i11 < iE; i11++) {
            r0.b(r0Var, aVar.f(), false, 2, null);
        }
        int iG = aVar.g();
        for (int i12 = 0; i12 < iG; i12++) {
            r0.b(r0Var, aVar.h(), false, 2, null);
        }
        r0Var.a(f11, true);
        return Unit.f107790a;
    }

    @qd.l
    public static final p0 h(@qd.l androidx.compose.ui.unit.e eVar, float f10, @qd.m Float f11, float f12, int i10, boolean z10, float f13, float f14) {
        if (f10 == 0.0f) {
            return q0.a();
        }
        boolean z11 = z10 && i10 >= 3;
        int[] iArr = new int[1];
        if (z11) {
            iArr[0] = 2;
        } else {
            iArr[0] = 1;
        }
        float fMin = Math.min(f11 != null ? f11.floatValue() : f10, f10);
        float fH = RangesKt.H(fMin / 3.0f, f13, f14);
        if (f10 < (1.25f * f13) + (ArraysKt.pl(iArr) * f13)) {
            iArr = new int[]{0};
        }
        int iCeil = (int) Math.ceil(f10 / fMin);
        int iMax = (iCeil - Math.max(1, (int) Math.floor(bb.a(f13, ArraysKt.pl(iArr), f10, fMin)))) + 1;
        int[] iArr2 = new int[iMax];
        for (int i11 = 0; i11 < iMax; i11++) {
            iArr2[i11] = iCeil - i11;
        }
        float fVa = eVar.va(c.f20841a.a());
        a aVarB = a.f20818h.b(f10, f12, fH, f13, f14, iArr, 0.0f, new int[]{0}, fMin, iArr2);
        return aVarB == null ? q0.a() : (!z11 || i10 < aVarB.j()) ? f(f10, f12, fVa, fVa, aVarB) : d(f10, f12, fVa, fVa, aVarB);
    }

    public static /* synthetic */ p0 i(androidx.compose.ui.unit.e eVar, float f10, Float f11, float f12, int i10, boolean z10, float f13, float f14, int i11, Object obj) {
        if ((i11 & 32) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i11 & 64) != 0) {
            f13 = eVar.va(c.f20841a.c());
        }
        float f15 = f13;
        if ((i11 & 128) != 0) {
            f14 = eVar.va(c.f20841a.b());
        }
        return h(eVar, f10, f11, f12, i10, z11, f15, f14);
    }

    @qd.l
    public static final p0 j(@qd.l androidx.compose.ui.unit.e eVar, float f10, float f11, float f12, int i10, float f13, float f14) {
        float f15;
        if (f10 == 0.0f || f11 == 0.0f) {
            return q0.a();
        }
        int[] iArr = {1};
        int[] iArr2 = {1, 0};
        float fMin = Math.min(f11, f10);
        float fH = RangesKt.H(fMin / 3.0f, f13, f14);
        float f16 = (fMin + fH) / 2.0f;
        if (f10 < 2 * f13) {
            iArr = new int[]{0};
        }
        int[] iArr3 = iArr;
        int iCeil = (int) Math.ceil(f10 / fMin);
        int iMax = (iCeil - Math.max(1, (int) Math.floor(bb.a(f14, ArraysKt.pl(iArr3), f10 - (ArraysKt.pl(iArr2) * f16), fMin)))) + 1;
        int[] iArr4 = new int[iMax];
        for (int i11 = 0; i11 < iMax; i11++) {
            iArr4[i11] = iCeil - i11;
        }
        float fVa = eVar.va(c.f20841a.a());
        a aVarB = a.f20818h.b(f10, f12, fH, f13, f14, iArr3, f16, iArr2, fMin, iArr4);
        if (aVarB == null || aVarB.j() <= i10) {
            f15 = f10;
        } else {
            int iG = aVarB.g();
            int iE = aVarB.e();
            for (int iJ = aVarB.j() - i10; iJ > 0; iJ--) {
                if (iG > 0) {
                    iG--;
                } else if (iE > 1) {
                    iE--;
                }
            }
            f15 = f10;
            aVarB = a.f20818h.b(f15, f12, fH, f13, f14, new int[]{iG}, f16, new int[]{iE}, fMin, iArr4);
        }
        return aVarB == null ? q0.a() : f(f15, f12, fVa, fVa, aVarB);
    }

    public static /* synthetic */ p0 k(androidx.compose.ui.unit.e eVar, float f10, float f11, float f12, int i10, float f13, float f14, int i11, Object obj) {
        if ((i11 & 32) != 0) {
            f13 = eVar.va(c.f20841a.c());
        }
        float f15 = f13;
        if ((i11 & 64) != 0) {
            f14 = eVar.va(c.f20841a.b());
        }
        return j(eVar, f10, f11, f12, i10, f15, f14);
    }

    @qd.l
    public static final p0 l(@qd.l androidx.compose.ui.unit.e eVar, float f10, float f11, float f12) {
        if (f10 == 0.0f || f11 == 0.0f) {
            return q0.a();
        }
        float fMin = Math.min(f11 + f12, f10);
        int iMax = Math.max(1, (int) Math.floor(f10 / fMin));
        float f13 = f10 - (iMax * fMin);
        int i10 = f13 <= 0.0f ? 0 : 1;
        float fVa = eVar.va(c.f20841a.a());
        float fC = c(fVa, fMin, f13);
        return f(f10, f12, Math.max(Math.min(fVa, f11), fC * 0.5f), fVa, new a(0, 0.0f, 0, fC, i10, fMin, iMax));
    }
}