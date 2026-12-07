package c1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import androidx.compose.ui.graphics.c1;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.drawscope.i;
import androidx.compose.ui.graphics.drawscope.n;
import androidx.compose.ui.graphics.e4;
import androidx.compose.ui.graphics.f5;
import androidx.compose.ui.graphics.j2;
import androidx.compose.ui.graphics.l5;
import androidx.compose.ui.graphics.v0;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.graphics.y3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.j;
import o0.m;

/* JADX INFO: compiled from: BulletSpan.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a;\u0010\u000f\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a;\u0010\u0018\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroid/graphics/Paint;", "Landroidx/compose/ui/graphics/drawscope/i;", "value", "", "f", "(Landroid/graphics/Paint;Landroidx/compose/ui/graphics/drawscope/i;)V", "Landroidx/compose/ui/graphics/y3;", "Landroid/graphics/Canvas;", "canvas", "paint", "", "xStart", "yCenter", "", "dir", "d", "(Landroidx/compose/ui/graphics/y3;Landroid/graphics/Canvas;Landroid/graphics/Paint;FFI)V", "Landroidx/compose/ui/graphics/x1;", "brush", "alpha", "Lo0/n;", "size", "Lkotlin/Function0;", "draw", "e", "(Landroid/graphics/Paint;Landroidx/compose/ui/graphics/x1;FJLkotlin/jvm/functions/Function0;)V", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBulletSpan.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BulletSpan.android.kt\nandroidx/compose/ui/text/platform/style/BulletSpan_androidKt\n+ 2 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 3 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,206:1\n62#2:207\n62#2:222\n57#2:223\n62#2:224\n36#3,5:208\n36#3,5:214\n1#4:213\n48#5:219\n60#6:220\n23#7:221\n*S KotlinDebug\n*F\n+ 1 BulletSpan.android.kt\nandroidx/compose/ui/text/platform/style/BulletSpan_androidKt\n*L\n135#1:207\n163#1:222\n164#1:223\n165#1:224\n136#1:208,5\n144#1:214,5\n148#1:219\n148#1:220\n148#1:221\n*E\n"})
public final class a {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(y3 y3Var, Canvas canvas, Paint paint, float f10, float f11, int i10) {
        if (y3Var instanceof y3.a) {
            canvas.save();
            y3.a aVar = (y3.a) y3Var;
            j jVarA = aVar.a();
            canvas.translate(f10, f11 - ((jVarA.j() - jVarA.B()) / 2.0f));
            d4 d4VarB = aVar.b();
            if (!(d4VarB instanceof v0)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            canvas.drawPath(((v0) d4VarB).Y(), paint);
            canvas.restore();
            return;
        }
        if (!(y3Var instanceof y3.c)) {
            if (!(y3Var instanceof y3.b)) {
                throw new NoWhenBranchMatchedException();
            }
            y3.b bVar = (y3.b) y3Var;
            j jVarB = bVar.b();
            float fJ = f11 - ((jVarB.j() - jVarB.B()) / 2.0f);
            float f12 = i10;
            j jVarB2 = bVar.b();
            float fX = ((jVarB2.x() - jVarB2.t()) * f12) + f10;
            j jVarB3 = bVar.b();
            canvas.drawRect(f10, fJ, fX, f11 + ((jVarB3.j() - jVarB3.B()) / 2.0f), paint);
            return;
        }
        y3.c cVar = (y3.c) y3Var;
        if (m.q(cVar.b())) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (cVar.b().t() >> 32));
            canvas.drawRoundRect(f10, f11 - (cVar.b().p() / 2.0f), (cVar.b().v() * i10) + f10, (cVar.b().p() / 2.0f) + f11, fIntBitsToFloat, fIntBitsToFloat, paint);
            return;
        }
        d4 d4VarA = c1.a();
        d4.A(d4VarA, cVar.b(), null, 2, null);
        canvas.save();
        canvas.translate(f10, f11 - (cVar.b().p() / 2.0f));
        canvas.drawPath(((v0) d4VarA).Y(), paint);
        canvas.restore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(Paint paint, x1 x1Var, float f10, long j10, Function0<Unit> function0) {
        Integer numValueOf = null;
        if (x1Var == null) {
            if (!Float.isNaN(f10)) {
                numValueOf = Integer.valueOf(paint.getAlpha());
                paint.setAlpha((int) Math.rint(f10 * 255.0f));
            }
            function0.invoke();
            if (numValueOf != null) {
                paint.setAlpha(numValueOf.intValue());
                return;
            }
            return;
        }
        if (x1Var instanceof l5) {
            int color = paint.getColor();
            if (!Float.isNaN(f10)) {
                numValueOf = Integer.valueOf(paint.getAlpha());
                paint.setAlpha((int) Math.rint(f10 * 255.0f));
            }
            paint.setColor(j2.t(((l5) x1Var).d()));
            function0.invoke();
            paint.setColor(color);
            if (numValueOf != null) {
                paint.setAlpha(numValueOf.intValue());
                return;
            }
            return;
        }
        if (!(x1Var instanceof f5)) {
            throw new NoWhenBranchMatchedException();
        }
        Shader shader = paint.getShader();
        if (!Float.isNaN(f10)) {
            numValueOf = Integer.valueOf(paint.getAlpha());
            paint.setAlpha((int) Math.rint(f10 * 255.0f));
        }
        paint.setShader(((f5) x1Var).d(j10));
        function0.invoke();
        paint.setShader(shader);
        if (numValueOf != null) {
            paint.setAlpha(numValueOf.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(Paint paint, i iVar) {
        if (Intrinsics.g(iVar, androidx.compose.ui.graphics.drawscope.m.f32414b)) {
            paint.setStyle(Paint.Style.FILL);
            return;
        }
        if (!(iVar instanceof n)) {
            throw new NoWhenBranchMatchedException();
        }
        paint.setStyle(Paint.Style.STROKE);
        n nVar = (n) iVar;
        paint.setStrokeWidth(nVar.g());
        paint.setStrokeMiter(nVar.e());
        paint.setStrokeCap(e.a(nVar.c()));
        paint.setStrokeJoin(e.b(nVar.d()));
        e4 e4VarF = nVar.f();
        paint.setPathEffect(e4VarF != null ? x0.e(e4VarF) : null);
    }
}