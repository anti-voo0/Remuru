package androidx.compose.ui.graphics;

import android.graphics.ComposePathEffect;
import android.graphics.CornerPathEffect;
import android.graphics.DashPathEffect;
import android.graphics.PathDashPathEffect;
import android.graphics.PathEffect;
import androidx.compose.ui.graphics.m5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidPathEffect.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\r\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a/\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001b\u001a\u00020\u001a*\u00020\u0016H\u0000¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/graphics/e4;", "Landroid/graphics/PathEffect;", "e", "(Landroidx/compose/ui/graphics/e4;)Landroid/graphics/PathEffect;", "g", "(Landroid/graphics/PathEffect;)Landroidx/compose/ui/graphics/e4;", "", "radius", "b", "(F)Landroidx/compose/ui/graphics/e4;", "", "intervals", "phase", "c", "([FF)Landroidx/compose/ui/graphics/e4;", "outer", "inner", "a", "(Landroidx/compose/ui/graphics/e4;Landroidx/compose/ui/graphics/e4;)Landroidx/compose/ui/graphics/e4;", "Landroidx/compose/ui/graphics/d4;", "shape", "advance", "Landroidx/compose/ui/graphics/m5;", "style", "d", "(Landroidx/compose/ui/graphics/d4;FFI)Landroidx/compose/ui/graphics/e4;", "Landroid/graphics/PathDashPathEffect$Style;", "f", "(I)Landroid/graphics/PathDashPathEffect$Style;", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidPathEffect.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPathEffect.android.kt\nandroidx/compose/ui/graphics/AndroidPathEffect_androidKt\n+ 2 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n*L\n1#1,65:1\n36#2,5:66\n*S KotlinDebug\n*F\n+ 1 AndroidPathEffect.android.kt\nandroidx/compose/ui/graphics/AndroidPathEffect_androidKt\n*L\n51#1:66,5\n*E\n"})
public final class x0 {
    @qd.l
    public static final e4 a(@qd.l e4 e4Var, @qd.l e4 e4Var2) {
        Intrinsics.n(e4Var, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidPathEffect");
        PathEffect pathEffectA = ((w0) e4Var).a();
        Intrinsics.n(e4Var2, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidPathEffect");
        return new w0(new ComposePathEffect(pathEffectA, ((w0) e4Var2).a()));
    }

    @qd.l
    public static final e4 b(float f10) {
        return new w0(new CornerPathEffect(f10));
    }

    @qd.l
    public static final e4 c(@qd.l float[] fArr, float f10) {
        return new w0(new DashPathEffect(fArr, f10));
    }

    @qd.l
    public static final e4 d(@qd.l d4 d4Var, float f10, float f11, int i10) {
        if (d4Var instanceof v0) {
            return new w0(new PathDashPathEffect(((v0) d4Var).Y(), f10, f11, f(i10)));
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @qd.l
    public static final PathEffect e(@qd.l e4 e4Var) {
        Intrinsics.n(e4Var, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidPathEffect");
        return ((w0) e4Var).a();
    }

    @qd.l
    public static final PathDashPathEffect.Style f(int i10) {
        m5.a aVar = m5.f32765b;
        aVar.getClass();
        if (i10 == m5.f32768e) {
            return PathDashPathEffect.Style.MORPH;
        }
        aVar.getClass();
        if (i10 == m5.f32767d) {
            return PathDashPathEffect.Style.ROTATE;
        }
        aVar.getClass();
        return i10 == m5.f32766c ? PathDashPathEffect.Style.TRANSLATE : PathDashPathEffect.Style.TRANSLATE;
    }

    @qd.l
    public static final e4 g(@qd.l PathEffect pathEffect) {
        return new w0(pathEffect);
    }
}