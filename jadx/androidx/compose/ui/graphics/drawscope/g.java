package androidx.compose.ui.graphics.drawscope;

import androidx.compose.animation.f1;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.g2;
import androidx.compose.ui.graphics.z1;
import androidx.compose.ui.unit.x;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DrawScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aM\u0010\n\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0086\b¢\u0006\u0004\b\n\u0010\u000b\u001a5\u0010\r\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\f\u001a\u00020\u00012\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0086\b¢\u0006\u0004\b\r\u0010\u000e\u001aA\u0010\u0011\u001a\u00020\u0007*\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u00012\b\b\u0002\u0010\u0010\u001a\u00020\u00012\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0086\b¢\u0006\u0004\b\u0011\u0010\u0012\u001aA\u0010\u0013\u001a\u00020\u0007*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0086\b¢\u0006\u0004\b\u0013\u0010\u0012\u001a?\u0010\u0017\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0086\b¢\u0006\u0004\b\u0017\u0010\u0018\u001a?\u0010\u001a\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0086\b¢\u0006\u0004\b\u001a\u0010\u0018\u001aG\u0010\u001d\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0086\b¢\u0006\u0004\b\u001d\u0010\u001e\u001a?\u0010 \u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0086\b¢\u0006\u0004\b \u0010\u0018\u001a_\u0010#\u001a\u00020\u0007*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\"\u001a\u00020!2\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0086\b¢\u0006\u0004\b#\u0010$\u001a?\u0010'\u001a\u00020\u0007*\u00020\u00002\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010\"\u001a\u00020!2\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0086\b¢\u0006\u0004\b'\u0010(\u001a(\u0010*\u001a\u00020\u0007*\u00020\u00002\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00070\u0006H\u0086\b¢\u0006\u0004\b*\u0010+\u001aF\u0010/\u001a\u00020\u0007*\u00020\u00002\u0017\u0010-\u001a\u0013\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\b2\u0017\u0010.\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0086\b¢\u0006\u0004\b/\u00100\u001aM\u00108\u001a\u00020\u0007*\u00020\u00002\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020)2\u0006\u00107\u001a\u0002062\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0087\b¢\u0006\u0004\b8\u00109\u001aY\u0010<\u001a\u00020\u0007*\u00020\u00002\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020)2\u0006\u00107\u001a\u0002062\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:2\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0086\b¢\u0006\u0004\b<\u0010=¨\u0006>"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "", "left", "top", "right", "bottom", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "block", "i", "(Landroidx/compose/ui/graphics/drawscope/f;FFFFLkotlin/jvm/functions/Function1;)V", "inset", "k", "(Landroidx/compose/ui/graphics/drawscope/f;FLkotlin/jvm/functions/Function1;)V", "horizontal", "vertical", "j", "(Landroidx/compose/ui/graphics/drawscope/f;FFLkotlin/jvm/functions/Function1;)V", "u", "degrees", "Lo0/g;", "pivot", "m", "(Landroidx/compose/ui/graphics/drawscope/f;FJLkotlin/jvm/functions/Function1;)V", "radians", "o", "scaleX", "scaleY", "q", "(Landroidx/compose/ui/graphics/drawscope/f;FFJLkotlin/jvm/functions/Function1;)V", "scale", "s", "Landroidx/compose/ui/graphics/g2;", "clipOp", "c", "(Landroidx/compose/ui/graphics/drawscope/f;FFFFILkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/d4;", "path", "a", "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;ILkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/z1;", "h", "(Landroidx/compose/ui/graphics/drawscope/f;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/drawscope/j;", "transformBlock", "drawBlock", "w", "(Landroidx/compose/ui/graphics/drawscope/f;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "layoutDirection", "canvas", "Lo0/n;", "size", "e", "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/graphics/z1;JLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/layer/c;", "graphicsLayer", "f", "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/layer/c;Lkotlin/jvm/functions/Function1;)V", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1008:1\n68#1,7:1009\n249#1,14:1016\n249#1,14:1030\n249#1,14:1044\n249#1,14:1058\n249#1,14:1072\n249#1,14:1092\n305#1,26:1106\n57#2:1086\n61#2:1089\n60#3:1087\n70#3:1090\n23#4:1088\n23#4:1091\n*S KotlinDebug\n*F\n+ 1 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n108#1:1009,7\n138#1:1016,14\n153#1:1030,14\n172#1:1044,14\n185#1:1058,14\n209#1:1072,14\n225#1:1092,14\n275#1:1106,26\n205#1:1086\n206#1:1089\n205#1:1087\n206#1:1090\n205#1:1088\n206#1:1091\n*E\n"})
public final class g {
    public static final void a(@qd.l f fVar, @qd.l d4 d4Var, int i10, @qd.l Function1<? super f, Unit> function1) {
        d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().d(d4Var, i10);
            function1.invoke(fVar);
        } finally {
            f1.a(dVarJ5, jE);
        }
    }

    public static void b(f fVar, d4 d4Var, int i10, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            g2.f32486b.getClass();
            i10 = g2.f32488d;
        }
        d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().d(d4Var, i10);
            function1.invoke(fVar);
        } finally {
            f1.a(dVarJ5, jE);
        }
    }

    public static final void c(@qd.l f fVar, float f10, float f11, float f12, float f13, int i10, @qd.l Function1<? super f, Unit> function1) {
        d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().b(f10, f11, f12, f13, i10);
            function1.invoke(fVar);
        } finally {
            f1.a(dVarJ5, jE);
        }
    }

    public static void d(f fVar, float f10, float f11, float f12, float f13, int i10, Function1 function1, int i11, Object obj) {
        float f14 = (i11 & 1) != 0 ? 0.0f : f10;
        float f15 = (i11 & 2) != 0 ? 0.0f : f11;
        if ((i11 & 4) != 0) {
            f12 = Float.intBitsToFloat((int) (fVar.e() >> 32));
        }
        float f16 = f12;
        if ((i11 & 8) != 0) {
            f13 = Float.intBitsToFloat((int) (fVar.e() & 4294967295L));
        }
        float f17 = f13;
        if ((i11 & 16) != 0) {
            g2.f32486b.getClass();
            i10 = g2.f32488d;
        }
        int i12 = i10;
        d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().b(f14, f15, f16, f17, i12);
            function1.invoke(fVar);
        } finally {
            f1.a(dVarJ5, jE);
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Please use a new overload accepting nullable GraphicsLayer")
    public static final /* synthetic */ void e(f fVar, androidx.compose.ui.unit.e eVar, x xVar, z1 z1Var, long j10, Function1<? super f, Unit> function1) {
        androidx.compose.ui.unit.e eVarA = fVar.j5().a();
        x layoutDirection = fVar.j5().getLayoutDirection();
        z1 z1VarG = fVar.j5().g();
        long jE = fVar.j5().e();
        androidx.compose.ui.graphics.layer.c cVarI = fVar.j5().i();
        d dVarJ5 = fVar.j5();
        dVarJ5.f(eVar);
        dVarJ5.d(xVar);
        dVarJ5.l(z1Var);
        dVarJ5.h(j10);
        dVarJ5.k(null);
        z1Var.I();
        try {
            function1.invoke(fVar);
        } finally {
            z1Var.x();
            d dVarJ52 = fVar.j5();
            dVarJ52.f(eVarA);
            dVarJ52.d(layoutDirection);
            dVarJ52.l(z1VarG);
            dVarJ52.h(jE);
            dVarJ52.k(cVarI);
        }
    }

    public static final void f(@qd.l f fVar, @qd.l androidx.compose.ui.unit.e eVar, @qd.l x xVar, @qd.l z1 z1Var, long j10, @qd.m androidx.compose.ui.graphics.layer.c cVar, @qd.l Function1<? super f, Unit> function1) {
        androidx.compose.ui.unit.e eVarA = fVar.j5().a();
        x layoutDirection = fVar.j5().getLayoutDirection();
        z1 z1VarG = fVar.j5().g();
        long jE = fVar.j5().e();
        androidx.compose.ui.graphics.layer.c cVarI = fVar.j5().i();
        d dVarJ5 = fVar.j5();
        dVarJ5.f(eVar);
        dVarJ5.d(xVar);
        dVarJ5.l(z1Var);
        dVarJ5.h(j10);
        dVarJ5.k(cVar);
        z1Var.I();
        try {
            function1.invoke(fVar);
        } finally {
            z1Var.x();
            d dVarJ52 = fVar.j5();
            dVarJ52.f(eVarA);
            dVarJ52.d(layoutDirection);
            dVarJ52.l(z1VarG);
            dVarJ52.h(jE);
            dVarJ52.k(cVarI);
        }
    }

    public static /* synthetic */ void g(f fVar, androidx.compose.ui.unit.e eVar, x xVar, z1 z1Var, long j10, androidx.compose.ui.graphics.layer.c cVar, Function1 function1, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            cVar = null;
        }
        androidx.compose.ui.unit.e eVarA = fVar.j5().a();
        x layoutDirection = fVar.j5().getLayoutDirection();
        z1 z1VarG = fVar.j5().g();
        long jE = fVar.j5().e();
        androidx.compose.ui.graphics.layer.c cVarI = fVar.j5().i();
        d dVarJ5 = fVar.j5();
        dVarJ5.f(eVar);
        dVarJ5.d(xVar);
        dVarJ5.l(z1Var);
        dVarJ5.h(j10);
        dVarJ5.k(cVar);
        z1Var.I();
        try {
            function1.invoke(fVar);
        } finally {
            z1Var.x();
            d dVarJ52 = fVar.j5();
            dVarJ52.f(eVarA);
            dVarJ52.d(layoutDirection);
            dVarJ52.l(z1VarG);
            dVarJ52.h(jE);
            dVarJ52.k(cVarI);
        }
    }

    public static final void h(@qd.l f fVar, @qd.l Function1<? super z1, Unit> function1) {
        function1.invoke(fVar.j5().g());
    }

    public static final void i(@qd.l f fVar, float f10, float f11, float f12, float f13, @qd.l Function1<? super f, Unit> function1) {
        fVar.j5().j().i(f10, f11, f12, f13);
        try {
            function1.invoke(fVar);
        } finally {
            fVar.j5().j().i(-f10, -f11, -f12, -f13);
        }
    }

    public static final void j(@qd.l f fVar, float f10, float f11, @qd.l Function1<? super f, Unit> function1) {
        fVar.j5().j().i(f10, f11, f10, f11);
        try {
            function1.invoke(fVar);
        } finally {
            float f12 = -f10;
            float f13 = -f11;
            fVar.j5().j().i(f12, f13, f12, f13);
        }
    }

    public static final void k(@qd.l f fVar, float f10, @qd.l Function1<? super f, Unit> function1) {
        fVar.j5().j().i(f10, f10, f10, f10);
        try {
            function1.invoke(fVar);
        } finally {
            float f11 = -f10;
            fVar.j5().j().i(f11, f11, f11, f11);
        }
    }

    public static /* synthetic */ void l(f fVar, float f10, float f11, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 0.0f;
        }
        fVar.j5().j().i(f10, f11, f10, f11);
        try {
            function1.invoke(fVar);
        } finally {
            float f12 = -f10;
            float f13 = -f11;
            fVar.j5().j().i(f12, f13, f12, f13);
        }
    }

    public static final void m(@qd.l f fVar, float f10, long j10, @qd.l Function1<? super f, Unit> function1) {
        d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().h(f10, j10);
            function1.invoke(fVar);
        } finally {
            f1.a(dVarJ5, jE);
        }
    }

    public static /* synthetic */ void n(f fVar, float f10, long j10, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = fVar.d0();
        }
        d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().h(f10, j10);
            function1.invoke(fVar);
        } finally {
            f1.a(dVarJ5, jE);
        }
    }

    public static final void o(@qd.l f fVar, float f10, long j10, @qd.l Function1<? super f, Unit> function1) {
        d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().h(f10 * 57.29578f, j10);
            function1.invoke(fVar);
        } finally {
            f1.a(dVarJ5, jE);
        }
    }

    public static void p(f fVar, float f10, long j10, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = fVar.d0();
        }
        d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().h(f10 * 57.29578f, j10);
            function1.invoke(fVar);
        } finally {
            f1.a(dVarJ5, jE);
        }
    }

    public static final void q(@qd.l f fVar, float f10, float f11, long j10, @qd.l Function1<? super f, Unit> function1) {
        d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().g(f10, f11, j10);
            function1.invoke(fVar);
        } finally {
            f1.a(dVarJ5, jE);
        }
    }

    public static /* synthetic */ void r(f fVar, float f10, float f11, long j10, Function1 function1, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j10 = fVar.d0();
        }
        d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().g(f10, f11, j10);
            function1.invoke(fVar);
        } finally {
            f1.a(dVarJ5, jE);
        }
    }

    public static final void s(@qd.l f fVar, float f10, long j10, @qd.l Function1<? super f, Unit> function1) {
        d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().g(f10, f10, j10);
            function1.invoke(fVar);
        } finally {
            f1.a(dVarJ5, jE);
        }
    }

    public static /* synthetic */ void t(f fVar, float f10, long j10, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = fVar.d0();
        }
        d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().g(f10, f10, j10);
            function1.invoke(fVar);
        } finally {
            f1.a(dVarJ5, jE);
        }
    }

    public static final void u(@qd.l f fVar, float f10, float f11, @qd.l Function1<? super f, Unit> function1) {
        fVar.j5().j().c(f10, f11);
        try {
            function1.invoke(fVar);
        } finally {
            fVar.j5().j().c(-f10, -f11);
        }
    }

    public static /* synthetic */ void v(f fVar, float f10, float f11, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 0.0f;
        }
        fVar.j5().j().c(f10, f11);
        try {
            function1.invoke(fVar);
        } finally {
            fVar.j5().j().c(-f10, -f11);
        }
    }

    public static final void w(@qd.l f fVar, @qd.l Function1<? super j, Unit> function1, @qd.l Function1<? super f, Unit> function12) {
        d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            function1.invoke(dVarJ5.j());
            function12.invoke(fVar);
        } finally {
            f1.a(dVarJ5, jE);
        }
    }
}