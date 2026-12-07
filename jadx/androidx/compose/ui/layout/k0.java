package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LayoutCoordinates.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0006*\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\b\u001a\u001b\u0010\f\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000e\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u0003\u001a\u0011\u0010\u000f\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u000f\u0010\b\u001a\u0011\u0010\u0010\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/layout/j0;", "Lo0/g;", "h", "(Landroidx/compose/ui/layout/j0;)J", "i", "j", "Lo0/j;", "b", "(Landroidx/compose/ui/layout/j0;)Lo0/j;", "c", "", "clipBounds", "d", "(Landroidx/compose/ui/layout/j0;Z)Lo0/j;", "g", "a", "f", "(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/layout/j0;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLayoutCoordinates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutCoordinates.kt\nandroidx/compose/ui/layout/LayoutCoordinatesKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,282:1\n54#2:283\n59#2:285\n54#2:371\n59#2:373\n85#3:284\n90#3:286\n53#3,3:328\n53#3,3:332\n53#3,3:336\n53#3,3:340\n60#3:344\n60#3:347\n60#3:350\n60#3:353\n70#3:358\n70#3:361\n70#3:364\n70#3:367\n85#3:372\n90#3:374\n65#4,10:287\n65#4,10:297\n65#4,10:307\n65#4,10:317\n46#4:355\n56#4:356\n46#4:369\n56#4:370\n30#5:327\n30#5:331\n30#5:335\n30#5:339\n65#6:343\n65#6:346\n65#6:349\n65#6:352\n69#6:357\n69#6:360\n69#6:363\n69#6:366\n23#7:345\n23#7:348\n23#7:351\n23#7:354\n23#7:359\n23#7:362\n23#7:365\n23#7:368\n*S KotlinDebug\n*F\n+ 1 LayoutCoordinates.kt\nandroidx/compose/ui/layout/LayoutCoordinatesKt\n*L\n211#1:283\n212#1:285\n259#1:371\n259#1:373\n211#1:284\n212#1:286\n224#1:328,3\n225#1:332,3\n226#1:336,3\n227#1:340,3\n229#1:344\n230#1:347\n231#1:350\n232#1:353\n237#1:358\n238#1:361\n239#1:364\n240#1:367\n259#1:372\n259#1:374\n215#1:287,10\n216#1:297,10\n217#1:307,10\n218#1:317,10\n234#1:355\n235#1:356\n242#1:369\n243#1:370\n224#1:327\n225#1:331\n226#1:335\n227#1:339\n229#1:343\n230#1:346\n231#1:349\n232#1:352\n237#1:357\n238#1:360\n239#1:363\n240#1:366\n229#1:345\n230#1:348\n231#1:351\n232#1:354\n237#1:359\n238#1:362\n239#1:365\n240#1:368\n*E\n"})
public final class k0 {
    @qd.l
    public static final o0.j a(@qd.l j0 j0Var) {
        o0.j jVarT;
        j0 j0VarH0 = j0Var.h0();
        return (j0VarH0 == null || (jVarT = j0.T(j0VarH0, j0Var, false, 2, null)) == null) ? new o0.j(0.0f, 0.0f, (int) (j0Var.b() >> 32), (int) (j0Var.b() & 4294967295L)) : jVarT;
    }

    @qd.l
    public static final o0.j b(@qd.l j0 j0Var) {
        return j0.T(f(j0Var), j0Var, false, 2, null);
    }

    @qd.l
    public static final o0.j d(@qd.l j0 j0Var, boolean z10) {
        j0 j0VarF = f(j0Var);
        float fB = (int) (j0VarF.b() >> 32);
        float fB2 = (int) (j0VarF.b() & 4294967295L);
        o0.j jVarC0 = j0VarF.c0(j0Var, z10);
        float fT = jVarC0.t();
        if (z10) {
            if (fT < 0.0f) {
                fT = 0.0f;
            }
            if (fT > fB) {
                fT = fB;
            }
        }
        float fB3 = jVarC0.B();
        if (z10) {
            if (fB3 < 0.0f) {
                fB3 = 0.0f;
            }
            if (fB3 > fB2) {
                fB3 = fB2;
            }
        }
        if (z10) {
            float fX = jVarC0.x();
            if (fX < 0.0f) {
                fX = 0.0f;
            }
            if (fX <= fB) {
                fB = fX;
            }
        } else {
            fB = jVarC0.x();
        }
        if (z10) {
            float fJ = jVarC0.j();
            float f10 = fJ >= 0.0f ? fJ : 0.0f;
            if (f10 <= fB2) {
                fB2 = f10;
            }
        } else {
            fB2 = jVarC0.j();
        }
        if (fT == fB || fB3 == fB2) {
            o0.j.f114495e.getClass();
            return o0.j.f114497g;
        }
        long jB0 = j0VarF.b0((((long) Float.floatToRawIntBits(fT)) << 32) | (((long) Float.floatToRawIntBits(fB3)) & 4294967295L));
        long jB02 = j0VarF.b0((((long) Float.floatToRawIntBits(fB)) << 32) | (((long) Float.floatToRawIntBits(fB3)) & 4294967295L));
        long jB03 = j0VarF.b0((((long) Float.floatToRawIntBits(fB)) << 32) | (((long) Float.floatToRawIntBits(fB2)) & 4294967295L));
        long jB04 = j0VarF.b0((((long) Float.floatToRawIntBits(fB2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fT)) << 32));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jB0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jB02 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jB04 >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jB03 >> 32));
        float fMin = Math.min(fIntBitsToFloat, Math.min(fIntBitsToFloat2, Math.min(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fMax = Math.max(fIntBitsToFloat, Math.max(fIntBitsToFloat2, Math.max(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jB0 & 4294967295L));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jB02 & 4294967295L));
        float fIntBitsToFloat7 = Float.intBitsToFloat((int) (jB04 & 4294967295L));
        float fIntBitsToFloat8 = Float.intBitsToFloat((int) (jB03 & 4294967295L));
        return new o0.j(fMin, Math.min(fIntBitsToFloat5, Math.min(fIntBitsToFloat6, Math.min(fIntBitsToFloat7, fIntBitsToFloat8))), fMax, Math.max(fIntBitsToFloat5, Math.max(fIntBitsToFloat6, Math.max(fIntBitsToFloat7, fIntBitsToFloat8))));
    }

    public static /* synthetic */ o0.j e(j0 j0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return d(j0Var, z10);
    }

    @qd.l
    public static final j0 f(@qd.l j0 j0Var) {
        j0 j0Var2;
        j0 j0VarH0 = j0Var.h0();
        while (true) {
            j0 j0Var3 = j0VarH0;
            j0Var2 = j0Var;
            j0Var = j0Var3;
            if (j0Var == null) {
                break;
            }
            j0VarH0 = j0Var.h0();
        }
        androidx.compose.ui.node.m1 m1Var = j0Var2 instanceof androidx.compose.ui.node.m1 ? (androidx.compose.ui.node.m1) j0Var2 : null;
        if (m1Var == null) {
            return j0Var2;
        }
        androidx.compose.ui.node.m1 m1VarY6 = m1Var.y6();
        while (true) {
            androidx.compose.ui.node.m1 m1Var2 = m1VarY6;
            androidx.compose.ui.node.m1 m1Var3 = m1Var;
            m1Var = m1Var2;
            if (m1Var == null) {
                return m1Var3;
            }
            m1VarY6 = m1Var.y6();
        }
    }

    public static final long g(@qd.l j0 j0Var) {
        j0 j0VarH0 = j0Var.h0();
        if (j0VarH0 != null) {
            o0.g.f114490b.getClass();
            return j0VarH0.w0(j0Var, o0.g.f114491c);
        }
        o0.g.f114490b.getClass();
        return o0.g.f114491c;
    }

    public static final long h(@qd.l j0 j0Var) {
        o0.g.f114490b.getClass();
        return j0Var.j0(o0.g.f114491c);
    }

    public static final long i(@qd.l j0 j0Var) {
        o0.g.f114490b.getClass();
        return j0Var.b0(o0.g.f114491c);
    }

    public static final long j(@qd.l j0 j0Var) {
        o0.g.f114490b.getClass();
        return j0Var.G(o0.g.f114491c);
    }
}