package o0;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RoundRect.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0016\u001a=\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a5\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013\u001a=\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001c\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001d\u001a%\u0010!\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0000¢\u0006\u0004\b!\u0010\"\"\u0015\u0010%\u001a\u00020\u000e*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b#\u0010$\"\u0015\u0010'\u001a\u00020\u000e*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b&\u0010$\"\u0015\u0010+\u001a\u00020(*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b)\u0010*\"\u0015\u0010-\u001a\u00020(*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b,\u0010*\"\u0015\u0010/\u001a\u00020(*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b.\u0010*\"\u0015\u00101\u001a\u00020(*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b0\u0010*\"\u0015\u00103\u001a\u00020(*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b2\u0010*\"\u0015\u00106\u001a\u00020\u0000*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b4\u00105\"\u0015\u00108\u001a\u00020\u0000*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b7\u00105\"\u0015\u0010;\u001a\u00020\u001a*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b9\u0010:\"\u0015\u0010=\u001a\u00020(*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b<\u0010*¨\u0006>"}, d2 = {"", "left", "top", "right", "bottom", "radiusX", "radiusY", "Lo0/l;", "a", "(FFFFFF)Lo0/l;", "Lo0/a;", "cornerRadius", "e", "(FFFFJ)Lo0/l;", "Lo0/j;", "rect", "b", "(Lo0/j;FF)Lo0/l;", "f", "(Lo0/j;J)Lo0/l;", "topLeft", "topRight", "bottomRight", "bottomLeft", "c", "(Lo0/j;JJJJ)Lo0/l;", "Lo0/g;", "offset", "s", "(Lo0/l;J)Lo0/l;", "start", "stop", "fraction", "r", "(Lo0/l;Lo0/l;F)Lo0/l;", "g", "(Lo0/l;)Lo0/j;", "boundingRect", "k", "safeInnerRect", "", "n", "(Lo0/l;)Z", "isEmpty", "o", "isFinite", "p", "isRect", "m", "isEllipse", "l", "isCircle", "j", "(Lo0/l;)F", "minDimension", "i", "maxDimension", "h", "(Lo0/l;)J", "center", "q", "isSimple", "ui-geometry"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRoundRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoundRect.kt\nandroidx/compose/ui/geometry/RoundRectKt\n+ 2 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,423:1\n33#2:424\n53#3,3:425\n60#3:429\n70#3:432\n60#3:434\n70#3:437\n60#3:439\n70#3:442\n60#3:445\n70#3:448\n60#3:451\n70#3:454\n60#3:457\n70#3:460\n60#3:472\n70#3:475\n53#3,3:478\n48#4:428\n53#4:431\n48#4:433\n53#4:436\n48#4:450\n53#4:453\n48#4:456\n53#4:459\n79#4,2:463\n79#4,2:465\n79#4,2:467\n79#4,2:469\n48#4:471\n53#4:474\n86#4:481\n23#5:430\n23#5:435\n23#5:440\n23#5:443\n23#5:446\n23#5:449\n23#5:452\n23#5:455\n23#5:458\n23#5:461\n23#5:473\n23#5:476\n65#6:438\n69#6:441\n65#6:444\n69#6:447\n139#7:462\n30#8:477\n*S KotlinDebug\n*F\n+ 1 RoundRect.kt\nandroidx/compose/ui/geometry/RoundRectKt\n*L\n235#1:424\n235#1:425,3\n253#1:429\n253#1:432\n273#1:434\n273#1:437\n302#1:439\n303#1:442\n304#1:445\n305#1:448\n325#1:451\n326#1:454\n327#1:457\n328#1:460\n361#1:472\n362#1:475\n383#1:478,3\n253#1:428\n253#1:431\n273#1:433\n273#1:436\n325#1:450\n326#1:453\n327#1:456\n328#1:459\n350#1:463,2\n351#1:465,2\n352#1:467,2\n353#1:469,2\n361#1:471\n362#1:474\n391#1:481\n253#1:430\n273#1:435\n302#1:440\n303#1:443\n304#1:446\n305#1:449\n325#1:452\n326#1:455\n327#1:458\n328#1:461\n361#1:473\n362#1:476\n302#1:438\n303#1:441\n304#1:444\n305#1:447\n345#1:462\n383#1:477\n*E\n"})
public final class m {
    @qd.l
    public static final l a(float f10, float f11, float f12, float f13, float f14, float f15) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f14)) << 32) | (((long) Float.floatToRawIntBits(f15)) & 4294967295L);
        return new l(f10, f11, f12, f13, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, null);
    }

    @qd.l
    public static final l b(@qd.l j jVar, float f10, float f11) {
        return a(jVar.t(), jVar.B(), jVar.x(), jVar.j(), f10, f11);
    }

    @qd.l
    public static final l c(@qd.l j jVar, long j10, long j11, long j12, long j13) {
        return new l(jVar.t(), jVar.B(), jVar.x(), jVar.j(), j10, j11, j12, j13, null);
    }

    public static l d(j jVar, long j10, long j11, long j12, long j13, int i10, Object obj) {
        long jA;
        long jA2;
        long jA3;
        long jA4;
        if ((i10 & 2) != 0) {
            a.f114473b.getClass();
            jA = a.a();
        } else {
            jA = j10;
        }
        if ((i10 & 4) != 0) {
            a.f114473b.getClass();
            jA2 = a.a();
        } else {
            jA2 = j11;
        }
        if ((i10 & 8) != 0) {
            a.f114473b.getClass();
            jA3 = a.a();
        } else {
            jA3 = j12;
        }
        if ((i10 & 16) != 0) {
            a.f114473b.getClass();
            jA4 = a.a();
        } else {
            jA4 = j13;
        }
        return c(jVar, jA, jA2, jA3, jA4);
    }

    @qd.l
    public static final l e(float f10, float f11, float f12, float f13, long j10) {
        return a(f10, f11, f12, f13, Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    @qd.l
    public static final l f(@qd.l j jVar, long j10) {
        return b(jVar, Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    @qd.l
    public static final j g(@qd.l l lVar) {
        return new j(lVar.q(), lVar.s(), lVar.r(), lVar.m());
    }

    public static final long h(@qd.l l lVar) {
        float fV = (lVar.v() / 2.0f) + lVar.q();
        float fP = (lVar.p() / 2.0f) + lVar.s();
        return (((long) Float.floatToRawIntBits(fV)) << 32) | (((long) Float.floatToRawIntBits(fP)) & 4294967295L);
    }

    public static final float i(@qd.l l lVar) {
        return Math.max(Math.abs(lVar.v()), Math.abs(lVar.p()));
    }

    public static final float j(@qd.l l lVar) {
        return Math.min(Math.abs(lVar.v()), Math.abs(lVar.p()));
    }

    @qd.l
    public static final j k(@qd.l l lVar) {
        float fMax = Math.max(Float.intBitsToFloat((int) (lVar.n() >> 32)), Float.intBitsToFloat((int) (lVar.t() >> 32)));
        float fMax2 = Math.max(Float.intBitsToFloat((int) (lVar.t() & 4294967295L)), Float.intBitsToFloat((int) (lVar.u() & 4294967295L)));
        return new j((fMax * 0.29289323f) + lVar.q(), (fMax2 * 0.29289323f) + lVar.s(), lVar.r() - (Math.max(Float.intBitsToFloat((int) (lVar.u() >> 32)), Float.intBitsToFloat((int) (lVar.o() >> 32))) * 0.29289323f), lVar.m() - (Math.max(Float.intBitsToFloat((int) (lVar.o() & 4294967295L)), Float.intBitsToFloat((int) (lVar.n() & 4294967295L))) * 0.29289323f));
    }

    public static final boolean l(@qd.l l lVar) {
        return lVar.v() == lVar.p() && m(lVar);
    }

    public static final boolean m(@qd.l l lVar) {
        return lVar.t() == lVar.u() && lVar.u() == lVar.o() && lVar.o() == lVar.n() && ((double) lVar.v()) <= ((double) Float.intBitsToFloat((int) (lVar.t() >> 32))) * 2.0d && ((double) lVar.p()) <= ((double) Float.intBitsToFloat((int) (lVar.t() & 4294967295L))) * 2.0d;
    }

    public static final boolean n(@qd.l l lVar) {
        return lVar.q() >= lVar.r() || lVar.s() >= lVar.m();
    }

    public static final boolean o(@qd.l l lVar) {
        return (Float.floatToRawIntBits(lVar.q()) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(lVar.s()) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(lVar.r()) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(lVar.m()) & Integer.MAX_VALUE) < 2139095040;
    }

    public static final boolean p(@qd.l l lVar) {
        long jT = lVar.t() & 9223372034707292159L;
        if (((~jT) & (jT - 4294967297L) & (-9223372034707292160L)) == 0) {
            return false;
        }
        long jU = lVar.u() & 9223372034707292159L;
        if (((~jU) & (jU - 4294967297L) & (-9223372034707292160L)) == 0) {
            return false;
        }
        long jN = lVar.n() & 9223372034707292159L;
        if (((~jN) & (jN - 4294967297L) & (-9223372034707292160L)) == 0) {
            return false;
        }
        long jO = lVar.o() & 9223372034707292159L;
        return (((~jO) & (jO - 4294967297L)) & (-9223372034707292160L)) != 0;
    }

    public static final boolean q(@qd.l l lVar) {
        long jT = lVar.t();
        return (jT >>> 32) == (jT & 4294967295L) && lVar.t() == lVar.u() && lVar.t() == lVar.o() && lVar.t() == lVar.n();
    }

    @qd.l
    public static final l r(@qd.l l lVar, @qd.l l lVar2, float f10) {
        return new l(androidx.compose.ui.util.f.r(lVar.q(), lVar2.q(), f10), androidx.compose.ui.util.f.r(lVar.s(), lVar2.s(), f10), androidx.compose.ui.util.f.r(lVar.r(), lVar2.r(), f10), androidx.compose.ui.util.f.r(lVar.m(), lVar2.m(), f10), b.c(lVar.t(), lVar2.t(), f10), b.c(lVar.u(), lVar2.u(), f10), b.c(lVar.o(), lVar2.o(), f10), b.c(lVar.n(), lVar2.n(), f10), null);
    }

    @qd.l
    public static final l s(@qd.l l lVar, long j10) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (4294967295L & j10);
        return new l(lVar.q() + Float.intBitsToFloat(i10), Float.intBitsToFloat(i11) + lVar.s(), lVar.r() + Float.intBitsToFloat(i10), Float.intBitsToFloat(i11) + lVar.m(), lVar.t(), lVar.u(), lVar.o(), lVar.n(), null);
    }
}