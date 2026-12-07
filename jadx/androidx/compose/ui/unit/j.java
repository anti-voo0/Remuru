package androidx.compose.ui.unit;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Dp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\n\u001a\"\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001H\u0086\b¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001c\u0010\u0007\u001a\u00020\u0000*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u0007\u0010\b\u001a\u001c\u0010\n\u001a\u00020\u0000*\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\n\u0010\u000b\u001a\u001c\u0010\r\u001a\u00020\u0000*\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\r\u0010\u000e\u001a \u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0011\u0010\b\u001a \u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0012\u0010\b\u001a$\u0010\u0015\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001c\u0010\u0017\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0017\u0010\b\u001a\u001c\u0010\u0018\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0018\u0010\b\u001a'\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u001c\u0010\u0016\u001a \u0010\u000f\u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b\u000f\u0010 \u001a\"\u0010!\u001a\u00020\u001f*\u00020\u001f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0001H\u0086\b¢\u0006\u0004\b!\u0010\"\u001a'\u0010#\u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u0005H\u0007¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010\u0010\u001a\u00020'2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0010\u0010 \u001a\"\u0010(\u001a\u00020'*\u00020'2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020'0\u0001H\u0086\b¢\u0006\u0004\b(\u0010\"\u001a\u001c\u0010*\u001a\u00020'*\u00020\f2\u0006\u0010)\u001a\u00020'H\u0087\n¢\u0006\u0004\b*\u0010+\u001a\u001c\u0010,\u001a\u00020'*\u00020\u00052\u0006\u0010)\u001a\u00020'H\u0087\n¢\u0006\u0004\b,\u0010-\u001a'\u0010.\u001a\u00020'2\u0006\u0010\u0019\u001a\u00020'2\u0006\u0010\u001a\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020\u0005H\u0007¢\u0006\u0004\b.\u0010$\"\u001f\u00104\u001a\u00020/*\u00020\u00008Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b2\u00103\u001a\u0004\b0\u00101\"\u001f\u00107\u001a\u00020/*\u00020\u00008Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b6\u00103\u001a\u0004\b5\u00101\"\u001f\u0010<\u001a\u00020\u0000*\u00020\f8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b:\u0010;\u001a\u0004\b8\u00109\"\u001f\u0010<\u001a\u00020\u0000*\u00020\t8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b?\u0010@\u001a\u0004\b=\u0010>\"\u001f\u0010<\u001a\u00020\u0000*\u00020\u00058Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\bC\u00103\u001a\u0004\bA\u0010B\"\u001f\u0010F\u001a\u00020/*\u00020\u00008Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\bE\u00103\u001a\u0004\bD\u00101\"\u001f\u00104\u001a\u00020/*\u00020\u001f8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\bI\u0010J\u001a\u0004\bG\u0010H\"\u001f\u00107\u001a\u00020/*\u00020\u001f8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\bL\u0010J\u001a\u0004\bK\u0010H\"\u001f\u00104\u001a\u00020/*\u00020'8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001e\u0010J\u001a\u0004\b\u001d\u0010H\"\u001f\u00107\u001a\u00020/*\u00020'8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\bN\u0010J\u001a\u0004\bM\u0010H\"\u001e\u0010R\u001a\u00020\u001f*\u00020'8FX\u0087\u0004¢\u0006\f\u0012\u0004\bQ\u0010J\u001a\u0004\bO\u0010P\"\u001f\u0010%\u001a\u00020\u0000*\u00020S8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\bV\u0010W\u001a\u0004\bT\u0010U\"\u001f\u0010&\u001a\u00020\u0000*\u00020S8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\bY\u0010W\u001a\u0004\bX\u0010U\"\u001f\u0010)\u001a\u00020'*\u00020S8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\\\u0010W\u001a\u0004\bZ\u0010[¨\u0006]"}, d2 = {"Landroidx/compose/ui/unit/i;", "Lkotlin/Function0;", "block", "M", "(FLkotlin/jvm/functions/Function0;)F", "", "other", "Q", "(FF)F", "", "P", "(DF)F", "", "R", "(IF)F", "a", "b", "L", "K", "minimumValue", "maximumValue", "e", "(FFF)F", "c", "d", "start", "stop", "fraction", "I", "x", "y", "Landroidx/compose/ui/unit/k;", "(FF)J", "N", "(JLkotlin/jvm/functions/Function0;)J", "J", "(JJF)J", "width", "height", "Landroidx/compose/ui/unit/m;", "O", "size", "T", "(IJ)J", "S", "(FJ)J", "H", "", "v", "(F)Z", "w", "(F)V", "isSpecified", "B", "C", "isUnspecified", "j", "(I)F", "m", "(I)V", "dp", "h", "(D)F", "k", "(D)V", "i", "(F)F", "l", "t", "u", "isFinite", "z", "(J)Z", "A", "(J)V", "F", "G", "D", "E", "f", "(J)J", "g", "center", "Landroidx/compose/ui/unit/l;", "r", "(Landroidx/compose/ui/unit/l;)F", "s", "(Landroidx/compose/ui/unit/l;)V", "n", "o", "p", "(Landroidx/compose/ui/unit/l;)J", "q", "ui-unit"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,440:1\n102#1:441\n259#1:446\n368#1:453\n429#1:463\n434#1:465\n139#2:442\n53#3,3:443\n53#3,3:447\n53#3,3:450\n53#3,3:455\n53#3,3:458\n58#4:454\n52#4:461\n52#4:462\n52#4:464\n*S KotlinDebug\n*F\n+ 1 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n113#1:441\n270#1:446\n379#1:453\n439#1:463\n439#1:465\n171#1:442\n193#1:443,3\n285#1:447,3\n292#1:450,3\n384#1:455,3\n402#1:458,3\n384#1:454\n429#1:461\n434#1:462\n439#1:464\n*E\n"})
public final class j {
    @a9
    public static /* synthetic */ void A(long j10) {
    }

    public static final boolean B(float f10) {
        return Float.isNaN(f10);
    }

    @a9
    public static /* synthetic */ void C(float f10) {
    }

    public static final boolean D(long j10) {
        return j10 == o0.d.f114479d;
    }

    @a9
    public static /* synthetic */ void E(long j10) {
    }

    public static final boolean F(long j10) {
        return j10 == o0.d.f114479d;
    }

    @a9
    public static /* synthetic */ void G(long j10) {
    }

    @a9
    public static final long H(long j10, long j11, float f10) {
        float fR = androidx.compose.ui.util.f.r(m.p(j10), m.p(j11), f10);
        float fR2 = androidx.compose.ui.util.f.r(m.m(j10), m.m(j11), f10);
        return (((long) Float.floatToRawIntBits(fR)) << 32) | (((long) Float.floatToRawIntBits(fR2)) & 4294967295L);
    }

    @a9
    public static final float I(float f10, float f11, float f12) {
        return androidx.compose.ui.util.f.r(f10, f11, f12);
    }

    @a9
    public static final long J(long j10, long j11, float f10) {
        float fR = androidx.compose.ui.util.f.r(k.j(j10), k.j(j11), f10);
        float fR2 = androidx.compose.ui.util.f.r(k.l(j10), k.l(j11), f10);
        return (((long) Float.floatToRawIntBits(fR)) << 32) | (((long) Float.floatToRawIntBits(fR2)) & 4294967295L);
    }

    @a9
    public static final float K(float f10, float f11) {
        return Math.max(f10, f11);
    }

    @a9
    public static final float L(float f10, float f11) {
        return Math.min(f10, f11);
    }

    public static final float M(float f10, @qd.l Function0<i> function0) {
        return !Float.isNaN(f10) ? f10 : function0.invoke().u();
    }

    public static final long N(long j10, @qd.l Function0<k> function0) {
        return j10 != o0.d.f114479d ? j10 : function0.invoke().r();
    }

    public static final long O(long j10, @qd.l Function0<m> function0) {
        return j10 != o0.d.f114479d ? j10 : function0.invoke().x();
    }

    @a9
    public static final float P(double d10, float f10) {
        return ((float) d10) * f10;
    }

    @a9
    public static final float Q(float f10, float f11) {
        return f10 * f11;
    }

    @a9
    public static final float R(int i10, float f10) {
        return i10 * f10;
    }

    @a9
    public static final long S(float f10, long j10) {
        return m.u(j10, f10);
    }

    @a9
    public static final long T(int i10, long j10) {
        return m.v(j10, i10);
    }

    @a9
    public static final long a(float f10, float f11) {
        return (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    @a9
    public static final long b(float f10, float f11) {
        return (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    @a9
    public static final float c(float f10, float f11) {
        return f10 < f11 ? f11 : f10;
    }

    @a9
    public static final float d(float f10, float f11) {
        return f10 > f11 ? f11 : f10;
    }

    @a9
    public static final float e(float f10, float f11, float f12) {
        return RangesKt.H(f10, f11, f12);
    }

    public static final long f(long j10) {
        float fP = m.p(j10) / 2.0f;
        return (((long) Float.floatToRawIntBits(m.m(j10) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fP) << 32);
    }

    @a9
    public static /* synthetic */ void g(long j10) {
    }

    public static final float h(double d10) {
        return (float) d10;
    }

    public static final float i(float f10) {
        return f10;
    }

    public static final float j(int i10) {
        return i10;
    }

    @a9
    public static /* synthetic */ void k(double d10) {
    }

    @a9
    public static /* synthetic */ void l(float f10) {
    }

    @a9
    public static /* synthetic */ void m(int i10) {
    }

    public static final float n(@qd.l l lVar) {
        return lVar.g() - lVar.m();
    }

    @a9
    public static /* synthetic */ void o(l lVar) {
    }

    public static final long p(@qd.l l lVar) {
        return b(lVar.k() - lVar.i(), lVar.g() - lVar.m());
    }

    @a9
    public static /* synthetic */ void q(l lVar) {
    }

    public static final float r(@qd.l l lVar) {
        return lVar.k() - lVar.i();
    }

    @a9
    public static /* synthetic */ void s(l lVar) {
    }

    public static final boolean t(float f10) {
        return (Float.floatToRawIntBits(f10) & Integer.MAX_VALUE) < 2139095040;
    }

    @a9
    public static /* synthetic */ void u(float f10) {
    }

    public static final boolean v(float f10) {
        return !Float.isNaN(f10);
    }

    @a9
    public static /* synthetic */ void w(float f10) {
    }

    public static final boolean x(long j10) {
        return j10 != o0.d.f114479d;
    }

    @a9
    public static /* synthetic */ void y(long j10) {
    }

    public static final boolean z(long j10) {
        return j10 != o0.d.f114479d;
    }
}