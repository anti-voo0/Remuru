package androidx.compose.ui.unit;

import androidx.camera.camera2.internal.y4;
import androidx.compose.runtime.a9;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Constraints.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\t\n\u0002\b\u0013\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0018\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0082\b¢\u0006\u0004\b\u0013\u0010\u0012\u001a7\u0010\u0014\u001a\u00020\u000e2\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0010\u001a\u0019\u0010\u0016\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0019\u001a\u00020\u0018*\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u0017\u001a\u001b\u0010\u001b\u001a\u00020\u0000*\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001b\u0010\u001e\u001a\u00020\u0000*\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u001e\u0010\u001c\u001a\u001b\u0010 \u001a\u00020\u001f*\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0018H\u0007¢\u0006\u0004\b \u0010!\u001a'\u0010$\u001a\u00020\u000e*\u00020\u000e2\b\b\u0002\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u0000H\u0007¢\u0006\u0004\b$\u0010%\u001a \u0010(\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u0000H\u0082\b¢\u0006\u0004\b(\u0010)\u001a\u0018\u0010+\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\u0000H\u0082\b¢\u0006\u0004\b+\u0010\u0012\u001a\u0018\u0010-\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u0000H\u0082\b¢\u0006\u0004\b-\u0010\u0012\u001a\u0018\u0010/\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u0000H\u0082\b¢\u0006\u0004\b/\u0010\u0012\u001a\u0018\u00100\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u0000H\u0082\b¢\u0006\u0004\b0\u0010\u0012\u001a\u0018\u00101\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u0000H\u0082\b¢\u0006\u0004\b1\u0010\u0012\"\u0014\u00103\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u00102\"\u0014\u00107\u001a\u0002048\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u00106\"\u0014\u00108\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u00102\"\u0014\u00109\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u00102\"\u0014\u0010:\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u00102\"\u0014\u0010;\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u00102\"\u0014\u0010<\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u00102\"\u0014\u0010=\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u00102\"\u0014\u0010>\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u00102\"\u0014\u0010?\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u00102\"\u0014\u0010A\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b@\u00102\"\u0014\u0010B\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b1\u00102\"\u0014\u0010C\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u00102\"\u0014\u0010D\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u00102\"\u001a\u0010F\u001a\u0002048\u0000X\u0081T¢\u0006\f\n\u0004\b\u0013\u00106\u0012\u0004\b@\u0010E¨\u0006G"}, d2 = {"", "widthVal", "heightVal", "", "s", "(II)V", "size", "", "t", "(I)Ljava/lang/Void;", "minWidth", "maxWidth", "minHeight", "maxHeight", "Landroidx/compose/ui/unit/c;", "j", "(IIII)J", "e", "(I)I", "o", "a", "otherConstraints", "g", "(JJ)J", "Landroidx/compose/ui/unit/v;", "f", "width", "i", "(JI)I", "height", "h", "", "n", "(JJ)Z", "horizontal", "vertical", "q", "(JII)J", "max", "value", "c", "(II)I", "index", "m", "bits", "d", "bitOffset", "p", "u", "l", "I", "Infinity", "", "b", "J", "FocusMask", "MinFocusBits", "MaxAllowedForMinFocusBits", "MinFocusMask", "MinNonFocusBits", "MaxAllowedForMinNonFocusBits", "MinNonFocusMask", "MaxFocusBits", "MaxAllowedForMaxFocusBits", "k", "MaxFocusMask", "MaxNonFocusBits", "MaxAllowedForMaxNonFocusBits", "MaxNonFocusMask", "()V", "MaxDimensionsAndFocusMask", "ui-unit"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConstraints.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Constraints.kt\nandroidx/compose/ui/unit/ConstraintsKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/unit/InlineClassHelperKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,634:1\n621#1:635\n627#1:636\n552#1,4:732\n552#1,4:738\n38#2,4:637\n101#3,10:641\n101#3,10:651\n101#3,10:661\n101#3,10:671\n101#3,10:683\n101#3,10:695\n101#3,10:707\n101#3,10:717\n105#3:731\n105#3:736\n105#3:737\n105#3:742\n105#3:743\n54#4:681\n59#4:693\n54#4:727\n59#4:729\n85#5:682\n90#5:694\n80#5:706\n85#5:728\n90#5:730\n30#6:705\n*S KotlinDebug\n*F\n+ 1 Constraints.kt\nandroidx/compose/ui/unit/ConstraintsKt\n*L\n440#1:635\n442#1:636\n546#1:732,4\n548#1:738,4\n486#1:637,4\n514#1:641,10\n515#1:651,10\n516#1:661,10\n517#1:671,10\n525#1:683,10\n526#1:695,10\n530#1:707,10\n533#1:717,10\n545#1:731\n546#1:736\n547#1:737\n548#1:742\n555#1:743\n525#1:681\n526#1:693\n538#1:727\n538#1:729\n525#1:682\n526#1:694\n524#1:706\n538#1:728\n538#1:730\n524#1:705\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f37212a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f37213b = 3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f37214c = 16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f37215d = 32766;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f37216e = 65535;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f37217f = 15;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f37218g = 65534;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f37219h = 32767;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f37220i = 18;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f37221j = 8190;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f37222k = 262143;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f37223l = 13;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f37224m = 262142;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f37225n = 8191;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final long f37226o = -8589934589L;

    @a9
    public static final long a(int i10, int i11, int i12, int i13) {
        if (!((i12 >= 0) & (i11 >= i10) & (i13 >= i12) & (i10 >= 0))) {
            q.c("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return j(i10, i11, i12, i13);
    }

    public static /* synthetic */ long b(int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = 0;
        }
        if ((i14 & 2) != 0) {
            i11 = Integer.MAX_VALUE;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = Integer.MAX_VALUE;
        }
        return a(i10, i11, i12, i13);
    }

    private static final int c(int i10, int i11) {
        if (i10 == Integer.MAX_VALUE) {
            return i10;
        }
        int i12 = i10 + i11;
        if (i12 < 0) {
            return 0;
        }
        return i12;
    }

    private static final int d(int i10) {
        return (i10 >> 1) + (i10 & 1);
    }

    public static final int e(int i10) {
        if (i10 < f37225n) {
            return 13;
        }
        if (i10 < 32767) {
            return 15;
        }
        if (i10 < 65535) {
            return 16;
        }
        return i10 < f37222k ? 18 : 255;
    }

    @a9
    public static final long f(long j10, long j11) {
        int i10 = (int) (j11 >> 32);
        int iR = c.r(j10);
        int iP = c.p(j10);
        if (i10 < iR) {
            i10 = iR;
        }
        if (i10 <= iP) {
            iP = i10;
        }
        int i11 = (int) (j11 & 4294967295L);
        int iQ = c.q(j10);
        int iO = c.o(j10);
        if (i11 < iQ) {
            i11 = iQ;
        }
        if (i11 <= iO) {
            iO = i11;
        }
        return (((long) iP) << 32) | (((long) iO) & 4294967295L);
    }

    public static final long g(long j10, long j11) {
        int iR = c.r(j10);
        int iP = c.p(j10);
        int iQ = c.q(j10);
        int iO = c.o(j10);
        int iR2 = c.r(j11);
        if (iR2 < iR) {
            iR2 = iR;
        }
        if (iR2 > iP) {
            iR2 = iP;
        }
        int iP2 = c.p(j11);
        if (iP2 >= iR) {
            iR = iP2;
        }
        if (iR <= iP) {
            iP = iR;
        }
        int iQ2 = c.q(j11);
        if (iQ2 < iQ) {
            iQ2 = iQ;
        }
        if (iQ2 > iO) {
            iQ2 = iO;
        }
        int iO2 = c.o(j11);
        if (iO2 >= iQ) {
            iQ = iO2;
        }
        if (iQ <= iO) {
            iO = iQ;
        }
        return a(iR2, iP, iQ2, iO);
    }

    @a9
    public static final int h(long j10, int i10) {
        int iQ = c.q(j10);
        int iO = c.o(j10);
        if (i10 < iQ) {
            i10 = iQ;
        }
        return i10 > iO ? iO : i10;
    }

    @a9
    public static final int i(long j10, int i10) {
        int iR = c.r(j10);
        int iP = c.p(j10);
        if (i10 < iR) {
            i10 = iR;
        }
        return i10 > iP ? iP : i10;
    }

    public static final long j(int i10, int i11, int i12, int i13) {
        int i14 = i13 == Integer.MAX_VALUE ? i12 : i13;
        int iE = e(i14);
        int i15 = i11 == Integer.MAX_VALUE ? i10 : i11;
        int iE2 = e(i15);
        if (iE + iE2 > 31) {
            s(i15, i14);
        }
        int i16 = i11 + 1;
        int i17 = i13 + 1;
        int i18 = iE2 - 13;
        return (((long) (i16 & (~(i16 >> 31)))) << 33) | ((long) ((i18 >> 1) + (i18 & 1))) | (((long) i10) << 2) | (((long) i12) << (iE2 + 2)) | (((long) (i17 & (~(i17 >> 31)))) << (iE2 + 33));
    }

    @PublishedApi
    public static /* synthetic */ void k() {
    }

    private static final int l(int i10) {
        return (1 << (18 - i10)) - 1;
    }

    private static final int m(int i10) {
        return (((i10 & 2) >> 1) * 3) + ((i10 & 1) << 1);
    }

    @a9
    public static final boolean n(long j10, long j11) {
        int iR = c.r(j10);
        int iP = c.p(j10);
        int i10 = (int) (j11 >> 32);
        if (iR > i10 || i10 > iP) {
            return false;
        }
        int i11 = (int) (j11 & 4294967295L);
        return c.q(j10) <= i11 && i11 <= c.o(j10);
    }

    private static final int o(int i10) {
        if (i10 < f37225n) {
            return f37224m;
        }
        if (i10 < 32767) {
            return 65534;
        }
        if (i10 < 65535) {
            return f37215d;
        }
        if (i10 < f37222k) {
            return f37221j;
        }
        t(i10);
        throw new KotlinNothingValueException();
    }

    private static final int p(int i10) {
        return i10 + 15;
    }

    @a9
    public static final long q(long j10, int i10, int i11) {
        int iR = c.r(j10) + i10;
        if (iR < 0) {
            iR = 0;
        }
        int iP = c.p(j10);
        if (iP != Integer.MAX_VALUE && (iP = iP + i10) < 0) {
            iP = 0;
        }
        int iQ = c.q(j10) + i11;
        if (iQ < 0) {
            iQ = 0;
        }
        int iO = c.o(j10);
        return a(iR, iP, iQ, (iO == Integer.MAX_VALUE || (iO = iO + i11) >= 0) ? iO : 0);
    }

    public static /* synthetic */ long r(long j10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return q(j10, i10, i11);
    }

    public static final void s(int i10, int i11) {
        throw new IllegalArgumentException(androidx.compose.runtime.collection.e.a("Can't represent a width of ", i10, " and height of ", i11, " in Constraints"));
    }

    @qd.l
    public static final Void t(int i10) {
        throw new IllegalArgumentException(y4.a("Can't represent a size of ", i10, " in Constraints"));
    }

    private static final int u(int i10) {
        return (1 << (i10 + 13)) - 1;
    }
}