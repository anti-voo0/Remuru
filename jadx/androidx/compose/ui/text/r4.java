package androidx.compose.ui.text;

import androidx.compose.ui.graphics.h5;
import androidx.compose.ui.text.style.t;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextPainter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/text/r4;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/z1;", "canvas", "Landroidx/compose/ui/text/m4;", "textLayoutResult", "", "a", "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/text/m4;)V", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nTextPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPainter.kt\nandroidx/compose/ui/text/TextPainter\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,389:1\n54#2:390\n59#2:392\n85#3:391\n90#3:393\n53#3,3:395\n33#4:394\n*S KotlinDebug\n*F\n+ 1 TextPainter.kt\nandroidx/compose/ui/text/TextPainter\n*L\n57#1:390\n58#1:392\n57#1:391\n58#1:393\n59#1:395,3\n59#1:394\n*E\n"})
public final class r4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final r4 f36982a = new r4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f36983b = 0;

    private r4() {
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(@qd.l androidx.compose.ui.graphics.z1 z1Var, @qd.l m4 m4Var) {
        boolean z10;
        androidx.compose.ui.graphics.z1 z1Var2;
        Throwable th;
        long jL;
        float alpha;
        if (m4Var.i()) {
            int iH = m4Var.l().h();
            androidx.compose.ui.text.style.z.f37097b.getClass();
            z10 = iH != androidx.compose.ui.text.style.z.f37100e;
        }
        if (z10) {
            float fC = (int) (m4Var.C() >> 32);
            float fC2 = (int) (m4Var.C() & 4294967295L);
            o0.g.f114490b.getClass();
            o0.j jVarC = o0.k.c(o0.g.f114491c, (((long) Float.floatToRawIntBits(fC2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fC)) << 32));
            z1Var.I();
            z1Var2 = null;
            androidx.compose.ui.graphics.z1.f(z1Var, jVarC, 0, 2, null);
        }
        z3 z3VarO = m4Var.l().m().O();
        androidx.compose.ui.text.style.n nVarY = z3VarO.y();
        if (nVarY == null) {
            androidx.compose.ui.text.style.n.f37056b.getClass();
            nVarY = androidx.compose.ui.text.style.n.f37058d;
        }
        androidx.compose.ui.text.style.n nVar = nVarY;
        h5 h5VarX = z3VarO.x();
        if (h5VarX == null) {
            h5.f32536d.getClass();
            h5VarX = h5.f32538f;
        }
        h5 h5Var = h5VarX;
        androidx.compose.ui.graphics.drawscope.i iVarN = z3VarO.n();
        if (iVarN == null) {
            iVarN = androidx.compose.ui.graphics.drawscope.m.f32414b;
        }
        androidx.compose.ui.graphics.drawscope.i iVar = iVarN;
        try {
            androidx.compose.ui.graphics.x1 x1VarL = z3VarO.l();
            try {
                if (x1VarL != null) {
                    if (z3VarO.z() != t.b.f37074b) {
                        try {
                            alpha = z3VarO.z().getAlpha();
                        } catch (Throwable th2) {
                            th = th2;
                            z1Var2 = z1Var;
                        }
                    } else {
                        alpha = 1.0f;
                    }
                    z1Var2 = z1Var;
                    g0.T(m4Var.x(), z1Var2, x1VarL, alpha, h5Var, nVar, iVar, 0, 64, null);
                    if (z10) {
                        return;
                    }
                    z1Var2.x();
                    return;
                }
                z1Var2 = z1Var;
                if (z3VarO.z() != t.b.f37074b) {
                    jL = z3VarO.z().l();
                } else {
                    try {
                        androidx.compose.ui.graphics.h2.f32494b.getClass();
                        jL = androidx.compose.ui.graphics.h2.f32495c;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                g0.P(m4Var.x(), z1Var2, jL, h5Var, nVar, iVar, 0, 32, null);
                if (z10) {
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
            }
        } catch (Throwable th5) {
            th = th5;
            z1Var2 = z1Var;
        }
        th = th;
        if (!z10) {
            throw th;
        }
        z1Var2.x();
        throw th;
    }
}