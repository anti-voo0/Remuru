package androidx.compose.ui.text.platform;

import android.graphics.Matrix;
import android.graphics.Shader;
import androidx.compose.ui.graphics.f5;
import androidx.compose.ui.graphics.h5;
import androidx.compose.ui.graphics.l5;
import androidx.compose.ui.graphics.n1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.graphics.y1;
import androidx.compose.ui.graphics.z1;
import androidx.compose.ui.text.g0;
import androidx.compose.ui.text.p0;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidMultiParagraphDraw.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a[\u0010\u0010\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001aQ\u0010\u0012\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/text/g0;", "Landroidx/compose/ui/graphics/z1;", "canvas", "Landroidx/compose/ui/graphics/x1;", "brush", "", "alpha", "Landroidx/compose/ui/graphics/h5;", "shadow", "Landroidx/compose/ui/text/style/n;", "decoration", "Landroidx/compose/ui/graphics/drawscope/i;", "drawStyle", "Landroidx/compose/ui/graphics/n1;", "blendMode", "", "a", "(Landroidx/compose/ui/text/g0;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V", "c", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidMultiParagraphDraw.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidMultiParagraphDraw.android.kt\nandroidx/compose/ui/text/platform/AndroidMultiParagraphDraw_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,95:1\n35#2,5:96\n35#2,5:105\n35#2,5:110\n33#3:101\n53#4,3:102\n*S KotlinDebug\n*F\n+ 1 AndroidMultiParagraphDraw.android.kt\nandroidx/compose/ui/text/platform/AndroidMultiParagraphDraw_androidKt\n*L\n53#1:96,5\n60#1:105,5\n90#1:110,5\n57#1:101\n57#1:102,3\n*E\n"})
public final class e {
    public static final void a(@qd.l g0 g0Var, @qd.l z1 z1Var, @qd.l x1 x1Var, float f10, @qd.m h5 h5Var, @qd.m androidx.compose.ui.text.style.n nVar, @qd.m androidx.compose.ui.graphics.drawscope.i iVar, int i10) {
        z1Var.I();
        if (g0Var.G().size() <= 1 || (x1Var instanceof l5)) {
            c(g0Var, z1Var, x1Var, f10, h5Var, nVar, iVar, i10);
        } else {
            if (!(x1Var instanceof f5)) {
                throw new NoWhenBranchMatchedException();
            }
            List<p0> listG = g0Var.G();
            int size = listG.size();
            float fMax = 0.0f;
            float height = 0.0f;
            for (int i11 = 0; i11 < size; i11++) {
                p0 p0Var = listG.get(i11);
                height += p0Var.n().getHeight();
                fMax = Math.max(fMax, p0Var.n().getWidth());
            }
            Shader shaderD = ((f5) x1Var).d((((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(height)) & 4294967295L));
            Matrix matrix = new Matrix();
            shaderD.getLocalMatrix(matrix);
            List<p0> listG2 = g0Var.G();
            int size2 = listG2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                p0 p0Var2 = listG2.get(i12);
                p0Var2.n().D(z1Var, y1.a(shaderD), f10, h5Var, nVar, iVar, i10);
                z1Var.c(0.0f, p0Var2.n().getHeight());
                matrix.setTranslate(0.0f, -p0Var2.n().getHeight());
                shaderD.setLocalMatrix(matrix);
            }
        }
        z1Var.x();
    }

    public static void b(g0 g0Var, z1 z1Var, x1 x1Var, float f10, h5 h5Var, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.graphics.drawscope.i iVar, int i10, int i11, Object obj) {
        int iB;
        if ((i11 & 4) != 0) {
            f10 = Float.NaN;
        }
        float f11 = f10;
        h5 h5Var2 = (i11 & 8) != 0 ? null : h5Var;
        androidx.compose.ui.text.style.n nVar2 = (i11 & 16) != 0 ? null : nVar;
        androidx.compose.ui.graphics.drawscope.i iVar2 = (i11 & 32) != 0 ? null : iVar;
        if ((i11 & 64) != 0) {
            n1.f32781b.getClass();
            iB = n1.B();
        } else {
            iB = i10;
        }
        a(g0Var, z1Var, x1Var, f11, h5Var2, nVar2, iVar2, iB);
    }

    private static final void c(g0 g0Var, z1 z1Var, x1 x1Var, float f10, h5 h5Var, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.graphics.drawscope.i iVar, int i10) {
        List<p0> listG = g0Var.G();
        int size = listG.size();
        for (int i11 = 0; i11 < size; i11++) {
            p0 p0Var = listG.get(i11);
            p0Var.n().D(z1Var, x1Var, f10, h5Var, nVar, iVar, i10);
            z1Var.c(0.0f, p0Var.n().getHeight());
        }
    }
}