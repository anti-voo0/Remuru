package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.y3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Outline.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001aK\u0010\u0011\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001aK\u0010\u0015\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0003\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001a\u001a\u0013\u0010\u001e\u001a\u00020\u0018*\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010 \u001a\u00020\u001b*\u00020\u001dH\u0002¢\u0006\u0004\b \u0010\u001f\u001a¦\u0001\u0010+\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012,\u0010&\u001a(\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00030!¢\u0006\u0002\b%2,\u0010(\u001a(\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u00030!¢\u0006\u0002\b%2,\u0010*\u001a(\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u00030!¢\u0006\u0002\b%H\u0082\b¢\u0006\u0004\b+\u0010,\u001a!\u00100\u001a\u00020\u0003*\u00020-2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101\u001a\u0013\u00103\u001a\u000202*\u00020\u001dH\u0002¢\u0006\u0004\b3\u00104¨\u00065"}, d2 = {"Landroidx/compose/ui/graphics/d4;", "Landroidx/compose/ui/graphics/y3;", "outline", "", "a", "(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/y3;)V", "Landroidx/compose/ui/graphics/drawscope/f;", "Landroidx/compose/ui/graphics/h2;", "color", "", "alpha", "Landroidx/compose/ui/graphics/drawscope/i;", "style", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "Landroidx/compose/ui/graphics/n1;", "blendMode", "e", "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/y3;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "Landroidx/compose/ui/graphics/x1;", "brush", "c", "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/y3;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "Lo0/j;", "Lo0/g;", "k", "(Lo0/j;)J", "Lo0/n;", "i", "Lo0/l;", "l", "(Lo0/l;)J", "j", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "rect", "Lkotlin/ExtensionFunctionType;", "drawRectBlock", "rrect", "drawRoundedRectBlock", "path", "drawPathBlock", "g", "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/y3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/graphics/z1;", "Landroidx/compose/ui/graphics/a4;", "paint", "b", "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/y3;Landroidx/compose/ui/graphics/a4;)V", "", "h", "(Lo0/l;)Z", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOutline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Outline.kt\nandroidx/compose/ui/graphics/OutlineKt\n+ 2 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 7 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 8 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,291:1\n226#1,12:292\n240#1,2:311\n226#1,12:313\n240#1,2:332\n48#2:304\n48#2:325\n48#2:356\n53#2:359\n48#2:362\n48#2:365\n48#2:368\n53#2:371\n53#2:374\n53#2:377\n60#3:305\n53#3,3:308\n60#3:326\n53#3,3:329\n53#3,3:335\n53#3,3:345\n53#3,3:349\n53#3,3:353\n60#3:357\n70#3:360\n60#3:363\n60#3:366\n60#3:369\n70#3:372\n70#3:375\n70#3:378\n23#4:306\n23#4:327\n23#4:358\n23#4:361\n23#4:364\n23#4:367\n23#4:370\n23#4:373\n23#4:376\n23#4:379\n33#5:307\n33#5:328\n30#6:334\n30#6:348\n57#7,6:338\n33#8:344\n33#8:352\n*S KotlinDebug\n*F\n+ 1 Outline.kt\nandroidx/compose/ui/graphics/OutlineKt\n*L\n143#1:292,12\n143#1:311,2\n183#1:313,12\n183#1:332,2\n149#1:304\n189#1:325\n266#1:356\n267#1:359\n282#1:362\n283#1:365\n284#1:368\n286#1:371\n287#1:374\n288#1:377\n149#1:305\n154#1:308,3\n189#1:326\n194#1:329,3\n205#1:335,3\n208#1:345,3\n211#1:349,3\n214#1:353,3\n266#1:357\n267#1:360\n282#1:363\n283#1:366\n284#1:369\n286#1:372\n287#1:375\n288#1:378\n149#1:306\n189#1:327\n266#1:358\n267#1:361\n282#1:364\n283#1:367\n284#1:370\n286#1:373\n287#1:376\n288#1:379\n154#1:307\n194#1:328\n205#1:334\n211#1:348\n208#1:338,6\n208#1:344\n214#1:352\n*E\n"})
public final class z3 {
    public static final void a(@qd.l d4 d4Var, @qd.l y3 y3Var) {
        if (y3Var instanceof y3.b) {
            d4.s(d4Var, ((y3.b) y3Var).b(), null, 2, null);
        } else if (y3Var instanceof y3.c) {
            d4.A(d4Var, ((y3.c) y3Var).b(), null, 2, null);
        } else {
            if (!(y3Var instanceof y3.a)) {
                throw new NoWhenBranchMatchedException();
            }
            d4.z(d4Var, ((y3.a) y3Var).b(), 0L, 2, null);
        }
    }

    public static final void b(@qd.l z1 z1Var, @qd.l y3 y3Var, @qd.l a4 a4Var) {
        if (y3Var instanceof y3.b) {
            z1Var.B(((y3.b) y3Var).b(), a4Var);
            return;
        }
        if (!(y3Var instanceof y3.c)) {
            if (!(y3Var instanceof y3.a)) {
                throw new NoWhenBranchMatchedException();
            }
            z1Var.K(((y3.a) y3Var).b(), a4Var);
        } else {
            y3.c cVar = (y3.c) y3Var;
            d4 d4VarC = cVar.c();
            if (d4VarC != null) {
                z1Var.K(d4VarC, a4Var);
            } else {
                z1Var.P(cVar.b().q(), cVar.b().s(), cVar.b().r(), cVar.b().m(), Float.intBitsToFloat((int) (cVar.b().n() >> 32)), Float.intBitsToFloat((int) (cVar.b().n() & 4294967295L)), a4Var);
            }
        }
    }

    public static final void c(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, @qd.l y3 y3Var, @qd.l x1 x1Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.l androidx.compose.ui.graphics.drawscope.i iVar, @qd.m i2 i2Var, int i10) {
        if (y3Var instanceof y3.b) {
            o0.j jVarB = ((y3.b) y3Var).b();
            fVar.J3(x1Var, k(jVarB), i(jVarB), f10, iVar, i2Var, i10);
            return;
        }
        if (!(y3Var instanceof y3.c)) {
            if (!(y3Var instanceof y3.a)) {
                throw new NoWhenBranchMatchedException();
            }
            fVar.h2(((y3.a) y3Var).b(), x1Var, f10, iVar, i2Var, i10);
            return;
        }
        y3.c cVar = (y3.c) y3Var;
        d4 d4VarC = cVar.c();
        if (d4VarC != null) {
            fVar.h2(d4VarC, x1Var, f10, iVar, i2Var, i10);
            return;
        }
        o0.l lVarB = cVar.b();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (lVarB.n() >> 32));
        fVar.fa(x1Var, l(lVarB), j(lVarB), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), f10, iVar, i2Var, i10);
    }

    public static /* synthetic */ void d(androidx.compose.ui.graphics.drawscope.f fVar, y3 y3Var, x1 x1Var, float f10, androidx.compose.ui.graphics.drawscope.i iVar, i2 i2Var, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i11 & 8) != 0) {
            iVar = androidx.compose.ui.graphics.drawscope.m.f32414b;
        }
        androidx.compose.ui.graphics.drawscope.i iVar2 = iVar;
        if ((i11 & 16) != 0) {
            i2Var = null;
        }
        i2 i2Var2 = i2Var;
        if ((i11 & 32) != 0) {
            i10 = androidx.compose.ui.graphics.drawscope.f.R.a();
        }
        c(fVar, y3Var, x1Var, f11, iVar2, i2Var2, i10);
    }

    public static final void e(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, @qd.l y3 y3Var, long j10, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.l androidx.compose.ui.graphics.drawscope.i iVar, @qd.m i2 i2Var, int i10) {
        if (y3Var instanceof y3.b) {
            o0.j jVarB = ((y3.b) y3Var).b();
            fVar.r9(j10, k(jVarB), i(jVarB), f10, iVar, i2Var, i10);
            return;
        }
        if (!(y3Var instanceof y3.c)) {
            if (!(y3Var instanceof y3.a)) {
                throw new NoWhenBranchMatchedException();
            }
            fVar.T3(((y3.a) y3Var).b(), j10, f10, iVar, i2Var, i10);
            return;
        }
        y3.c cVar = (y3.c) y3Var;
        d4 d4VarC = cVar.c();
        if (d4VarC != null) {
            fVar.T3(d4VarC, j10, f10, iVar, i2Var, i10);
            return;
        }
        o0.l lVarB = cVar.b();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (lVarB.n() >> 32));
        fVar.p8(j10, l(lVarB), j(lVarB), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), iVar, f10, i2Var, i10);
    }

    public static /* synthetic */ void f(androidx.compose.ui.graphics.drawscope.f fVar, y3 y3Var, long j10, float f10, androidx.compose.ui.graphics.drawscope.i iVar, i2 i2Var, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i11 & 8) != 0) {
            iVar = androidx.compose.ui.graphics.drawscope.m.f32414b;
        }
        androidx.compose.ui.graphics.drawscope.i iVar2 = iVar;
        if ((i11 & 16) != 0) {
            i2Var = null;
        }
        e(fVar, y3Var, j10, f11, iVar2, i2Var, (i11 & 32) != 0 ? androidx.compose.ui.graphics.drawscope.f.R.a() : i10);
    }

    private static final void g(androidx.compose.ui.graphics.drawscope.f fVar, y3 y3Var, Function2<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.j, Unit> function2, Function2<? super androidx.compose.ui.graphics.drawscope.f, ? super o0.l, Unit> function22, Function2<? super androidx.compose.ui.graphics.drawscope.f, ? super d4, Unit> function23) {
        if (y3Var instanceof y3.b) {
            function2.invoke(fVar, ((y3.b) y3Var).b());
            return;
        }
        if (!(y3Var instanceof y3.c)) {
            if (!(y3Var instanceof y3.a)) {
                throw new NoWhenBranchMatchedException();
            }
            function23.invoke(fVar, ((y3.a) y3Var).b());
        } else {
            y3.c cVar = (y3.c) y3Var;
            d4 d4VarC = cVar.c();
            if (d4VarC != null) {
                function23.invoke(fVar, d4VarC);
            } else {
                function22.invoke(fVar, cVar.b());
            }
        }
    }

    private static final boolean h(o0.l lVar) {
        return ((Float.intBitsToFloat((int) (lVar.n() >> 32)) > Float.intBitsToFloat((int) (lVar.o() >> 32)) ? 1 : (Float.intBitsToFloat((int) (lVar.n() >> 32)) == Float.intBitsToFloat((int) (lVar.o() >> 32)) ? 0 : -1)) == 0 && (Float.intBitsToFloat((int) (lVar.o() >> 32)) > Float.intBitsToFloat((int) (lVar.u() >> 32)) ? 1 : (Float.intBitsToFloat((int) (lVar.o() >> 32)) == Float.intBitsToFloat((int) (lVar.u() >> 32)) ? 0 : -1)) == 0 && (Float.intBitsToFloat((int) (lVar.u() >> 32)) > Float.intBitsToFloat((int) (lVar.t() >> 32)) ? 1 : (Float.intBitsToFloat((int) (lVar.u() >> 32)) == Float.intBitsToFloat((int) (lVar.t() >> 32)) ? 0 : -1)) == 0) && ((Float.intBitsToFloat((int) (lVar.n() & 4294967295L)) > Float.intBitsToFloat((int) (lVar.o() & 4294967295L)) ? 1 : (Float.intBitsToFloat((int) (lVar.n() & 4294967295L)) == Float.intBitsToFloat((int) (lVar.o() & 4294967295L)) ? 0 : -1)) == 0 && (Float.intBitsToFloat((int) (lVar.o() & 4294967295L)) > Float.intBitsToFloat((int) (lVar.u() & 4294967295L)) ? 1 : (Float.intBitsToFloat((int) (lVar.o() & 4294967295L)) == Float.intBitsToFloat((int) (lVar.u() & 4294967295L)) ? 0 : -1)) == 0 && (Float.intBitsToFloat((int) (lVar.u() & 4294967295L)) > Float.intBitsToFloat((int) (lVar.t() & 4294967295L)) ? 1 : (Float.intBitsToFloat((int) (lVar.u() & 4294967295L)) == Float.intBitsToFloat((int) (lVar.t() & 4294967295L)) ? 0 : -1)) == 0);
    }

    private static final long i(o0.j jVar) {
        float fX = jVar.x() - jVar.t();
        return (((long) Float.floatToRawIntBits(jVar.j() - jVar.B())) & 4294967295L) | (Float.floatToRawIntBits(fX) << 32);
    }

    private static final long j(o0.l lVar) {
        float fV = lVar.v();
        float fP = lVar.p();
        return (((long) Float.floatToRawIntBits(fV)) << 32) | (((long) Float.floatToRawIntBits(fP)) & 4294967295L);
    }

    private static final long k(o0.j jVar) {
        float fT = jVar.t();
        float fB = jVar.B();
        return (((long) Float.floatToRawIntBits(fT)) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L);
    }

    private static final long l(o0.l lVar) {
        float fQ = lVar.q();
        float fS = lVar.s();
        return (((long) Float.floatToRawIntBits(fQ)) << 32) | (((long) Float.floatToRawIntBits(fS)) & 4294967295L);
    }
}