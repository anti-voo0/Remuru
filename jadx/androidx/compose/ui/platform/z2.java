package androidx.compose.ui.platform;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: NestedScrollInteropConnection.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0000*\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\u0002\u001a/\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0014\u001a\u00020\u0003*\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0018\u001a\u00020\u0003*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\"\u0014\u0010!\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 \"\u0018\u0010$\u001a\u00020\u0003*\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"", "e", "(F)F", "", "g", "(F)I", "offset", "f", "j", "(I)F", "n", "dx", "dy", "", "consumed", "Lo0/g;", "available", "l", "(II[IJ)J", "Landroidx/compose/ui/input/nestedscroll/g;", "m", "(I)I", "Landroidx/compose/ui/unit/d0;", "minFlingVelocity", "k", "(JF)I", "Landroid/view/View;", "hostView", "Landroidx/compose/ui/input/nestedscroll/a;", "i", "(Landroid/view/View;Landroidx/compose/runtime/h0;II)Landroidx/compose/ui/input/nestedscroll/a;", "a", "F", "ScrollingAxesThreshold", "h", "(J)I", "scrollAxes", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "NestedScrollInteropConnectionKt")
@SourceDebugExtension({"SMAP\nNestedScrollInteropConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NestedScrollInteropConnection.android.kt\nandroidx/compose/ui/platform/NestedScrollInteropConnectionKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,285:1\n65#2:286\n69#2:289\n65#2:292\n65#2:295\n65#2:298\n69#2:301\n69#2:304\n69#2:307\n65#2:314\n69#2:317\n60#3:287\n70#3:290\n60#3:293\n60#3:296\n60#3:299\n70#3:302\n70#3:305\n70#3:308\n53#3,3:311\n60#3:315\n70#3:318\n23#4:288\n23#4:291\n23#4:294\n23#4:297\n23#4:300\n23#4:303\n23#4:306\n23#4:309\n23#4:316\n23#4:319\n30#5:310\n75#6:320\n75#6:321\n1047#7,6:322\n*S KotlinDebug\n*F\n+ 1 NestedScrollInteropConnection.android.kt\nandroidx/compose/ui/platform/NestedScrollInteropConnectionKt\n*L\n194#1:286\n201#1:289\n205#1:292\n206#1:295\n208#1:298\n212#1:301\n213#1:304\n215#1:307\n237#1:314\n240#1:317\n194#1:287\n201#1:290\n205#1:293\n206#1:296\n208#1:299\n212#1:302\n213#1:305\n215#1:308\n218#1:311,3\n237#1:315\n240#1:318\n194#1:288\n201#1:291\n205#1:294\n206#1:297\n208#1:300\n212#1:303\n213#1:306\n215#1:309\n237#1:316\n240#1:319\n218#1:310\n278#1:320\n280#1:321\n281#1:322,6\n*E\n"})
public final class z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f35813a = 0.5f;

    public static final float d(float f10) {
        return f10 * (-1.0f);
    }

    private static final float e(float f10) {
        return (float) (f10 >= 0.0f ? Math.ceil(f10) : Math.floor(f10));
    }

    public static final int f(float f10) {
        return MathKt.L0(f10) * (-1);
    }

    private static final int g(float f10) {
        return MathKt.L0(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int h(long j10) {
        int i10 = Math.abs(Float.intBitsToFloat((int) (j10 >> 32))) >= 0.5f ? 1 : 0;
        return Math.abs(Float.intBitsToFloat((int) (j10 & 4294967295L))) >= 0.5f ? i10 | 2 : i10;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 10745, key = 1075877987, startOffset = 10430)
    @qd.l
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.input.nestedscroll.a i(@qd.m View view, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            view = (View) h0Var.f0(AndroidCompositionLocals_androidKt.i());
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1075877987, i10, -1, "androidx.compose.ui.platform.rememberNestedScrollInteropConnection (NestedScrollInteropConnection.android.kt:278)");
        }
        l5 l5Var = (l5) h0Var.f0(o1.G());
        boolean zM = h0Var.M(view) | h0Var.M(l5Var);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new y2(view, l5Var.k());
            h0Var.h0(objR0);
        }
        y2 y2Var = (y2) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return y2Var;
    }

    private static final float j(int i10) {
        return i10 * (-1.0f);
    }

    private static final int k(long j10, float f10) {
        int i10 = Math.abs(androidx.compose.ui.unit.d0.l(j10)) >= f10 ? 1 : 0;
        return Math.abs(androidx.compose.ui.unit.d0.n(j10)) >= f10 ? i10 | 2 : i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004c A[PHI: r11
      0x004c: PHI (r11v11 float) = (r11v4 float), (r11v12 float) binds: [B:16:0x0059, B:13:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0073 A[PHI: r11
      0x0073: PHI (r11v9 float) = (r11v6 float), (r11v10 float) binds: [B:24:0x0080, B:21:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long l(int i10, int i11, int[] iArr, long j10) {
        float f10;
        float fIntBitsToFloat;
        float f11;
        float fIntBitsToFloat2;
        float fIntBitsToFloat3 = Math.abs(iArr[0]) == 0 ? 0.0f : Float.intBitsToFloat((int) (j10 >> 32)) - (i10 * (-1.0f));
        float fIntBitsToFloat4 = Math.abs(iArr[1]) == 0 ? 0.0f : Float.intBitsToFloat((int) (j10 & 4294967295L)) - (i11 * (-1.0f));
        int i12 = (int) (j10 >> 32);
        if (Float.intBitsToFloat(i12) >= 0.0f) {
            f10 = (iArr[0] * (-1.0f)) + fIntBitsToFloat3;
            fIntBitsToFloat = Float.intBitsToFloat(i12);
            if (f10 > fIntBitsToFloat) {
                f10 = fIntBitsToFloat;
            }
        } else {
            f10 = (iArr[0] * (-1.0f)) + fIntBitsToFloat3;
            fIntBitsToFloat = Float.intBitsToFloat(i12);
            if (f10 < fIntBitsToFloat) {
            }
        }
        int i13 = (int) (j10 & 4294967295L);
        if (Float.intBitsToFloat(i13) >= 0.0f) {
            f11 = (iArr[1] * (-1.0f)) + fIntBitsToFloat4;
            fIntBitsToFloat2 = Float.intBitsToFloat(i13);
            if (f11 > fIntBitsToFloat2) {
                f11 = fIntBitsToFloat2;
            }
        } else {
            f11 = (iArr[1] * (-1.0f)) + fIntBitsToFloat4;
            fIntBitsToFloat2 = Float.intBitsToFloat(i13);
            if (f11 < fIntBitsToFloat2) {
            }
        }
        return (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int m(int i10) {
        androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
        return (i10 == androidx.compose.ui.input.nestedscroll.g.e() ? 1 : 0) ^ 1;
    }

    private static final float n(float f10) {
        return f10 * (-1.0f);
    }
}