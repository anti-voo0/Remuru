package androidx.compose.ui.platform;

import androidx.compose.ui.graphics.y3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ShapeContainingUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a?\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a;\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0015\u001a\u00020\b*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a7\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a;\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/compose/ui/graphics/y3;", "outline", "", "x", "y", "Landroidx/compose/ui/graphics/d4;", "tmpTouchPointPath", "tmpOpPath", "", "b", "(Landroidx/compose/ui/graphics/y3;FFLandroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;)Z", "Lo0/j;", "rect", "e", "(Lo0/j;FF)Z", "Landroidx/compose/ui/graphics/y3$c;", "touchPointPath", "opPath", "f", "(Landroidx/compose/ui/graphics/y3$c;FFLandroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;)Z", "Lo0/l;", "a", "(Lo0/l;)Z", "Lo0/a;", "cornerRadius", "centerX", "centerY", "g", "(FFJFF)Z", "path", "d", "(Landroidx/compose/ui/graphics/d4;FFLandroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;)Z", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShapeContainingUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShapeContainingUtil.kt\nandroidx/compose/ui/platform/ShapeContainingUtilKt\n+ 2 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,160:1\n48#2:161\n53#2:164\n48#2:167\n53#2:170\n48#2:173\n53#2:176\n53#2:179\n48#2:182\n48#2:185\n48#2:188\n53#2:191\n53#2:194\n48#2:197\n53#2:200\n60#3:162\n70#3:165\n60#3:168\n70#3:171\n60#3:174\n70#3:177\n70#3:180\n60#3:183\n60#3:186\n60#3:189\n70#3:192\n70#3:195\n60#3:198\n70#3:201\n23#4:163\n23#4:166\n23#4:169\n23#4:172\n23#4:175\n23#4:178\n23#4:181\n23#4:184\n23#4:187\n23#4:190\n23#4:193\n23#4:196\n23#4:199\n23#4:202\n*S KotlinDebug\n*F\n+ 1 ShapeContainingUtil.kt\nandroidx/compose/ui/platform/ShapeContainingUtilKt\n*L\n76#1:161\n77#1:164\n79#1:167\n80#1:170\n82#1:173\n83#1:176\n85#1:179\n86#1:182\n110#1:185\n111#1:188\n112#1:191\n113#1:194\n129#1:197\n130#1:200\n76#1:162\n77#1:165\n79#1:168\n80#1:171\n82#1:174\n83#1:177\n85#1:180\n86#1:183\n110#1:186\n111#1:189\n112#1:192\n113#1:195\n129#1:198\n130#1:201\n76#1:163\n77#1:166\n79#1:169\n80#1:172\n82#1:175\n83#1:178\n85#1:181\n86#1:184\n110#1:187\n111#1:190\n112#1:193\n113#1:196\n129#1:199\n130#1:202\n*E\n"})
public final class u4 {
    private static final boolean a(o0.l lVar) {
        if (Float.intBitsToFloat((int) (lVar.u() >> 32)) + Float.intBitsToFloat((int) (lVar.t() >> 32)) > lVar.v()) {
            return false;
        }
        if (Float.intBitsToFloat((int) (lVar.o() >> 32)) + Float.intBitsToFloat((int) (lVar.n() >> 32)) > lVar.v()) {
            return false;
        }
        if (Float.intBitsToFloat((int) (lVar.n() & 4294967295L)) + Float.intBitsToFloat((int) (lVar.t() & 4294967295L)) <= lVar.p()) {
            return Float.intBitsToFloat((int) (lVar.o() & 4294967295L)) + Float.intBitsToFloat((int) (lVar.u() & 4294967295L)) <= lVar.p();
        }
        return false;
    }

    public static final boolean b(@qd.l androidx.compose.ui.graphics.y3 y3Var, float f10, float f11, @qd.m androidx.compose.ui.graphics.d4 d4Var, @qd.m androidx.compose.ui.graphics.d4 d4Var2) {
        if (y3Var instanceof y3.b) {
            return e(((y3.b) y3Var).b(), f10, f11);
        }
        if (y3Var instanceof y3.c) {
            return f((y3.c) y3Var, f10, f11, d4Var, d4Var2);
        }
        if (y3Var instanceof y3.a) {
            return d(((y3.a) y3Var).b(), f10, f11, d4Var, d4Var2);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ boolean c(androidx.compose.ui.graphics.y3 y3Var, float f10, float f11, androidx.compose.ui.graphics.d4 d4Var, androidx.compose.ui.graphics.d4 d4Var2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            d4Var = null;
        }
        if ((i10 & 16) != 0) {
            d4Var2 = null;
        }
        return b(y3Var, f10, f11, d4Var, d4Var2);
    }

    private static final boolean d(androidx.compose.ui.graphics.d4 d4Var, float f10, float f11, androidx.compose.ui.graphics.d4 d4Var2, androidx.compose.ui.graphics.d4 d4Var3) {
        o0.j jVar = new o0.j(f10 - 0.005f, f11 - 0.005f, f10 + 0.005f, f11 + 0.005f);
        if (d4Var2 == null) {
            d4Var2 = androidx.compose.ui.graphics.c1.a();
        }
        androidx.compose.ui.graphics.d4.s(d4Var2, jVar, null, 2, null);
        if (d4Var3 == null) {
            d4Var3 = androidx.compose.ui.graphics.c1.a();
        }
        androidx.compose.ui.graphics.m4.f32758b.getClass();
        d4Var3.V(d4Var, d4Var2, androidx.compose.ui.graphics.m4.b());
        boolean zIsEmpty = d4Var3.isEmpty();
        d4Var3.reset();
        d4Var2.reset();
        return !zIsEmpty;
    }

    private static final boolean e(o0.j jVar, float f10, float f11) {
        return jVar.t() <= f10 && f10 < jVar.x() && jVar.B() <= f11 && f11 < jVar.j();
    }

    private static final boolean f(y3.c cVar, float f10, float f11, androidx.compose.ui.graphics.d4 d4Var, androidx.compose.ui.graphics.d4 d4Var2) {
        o0.l lVarB = cVar.b();
        if (f10 < lVarB.q() || f10 >= lVarB.r() || f11 < lVarB.s() || f11 >= lVarB.m()) {
            return false;
        }
        if (!a(lVarB)) {
            androidx.compose.ui.graphics.d4 d4VarA = d4Var2 == null ? androidx.compose.ui.graphics.c1.a() : d4Var2;
            androidx.compose.ui.graphics.d4.A(d4VarA, lVarB, null, 2, null);
            return d(d4VarA, f10, f11, d4Var, d4Var2);
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (lVarB.t() >> 32)) + lVarB.q();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lVarB.t() & 4294967295L)) + lVarB.s();
        float fR = lVarB.r() - Float.intBitsToFloat((int) (lVarB.u() >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (lVarB.u() & 4294967295L)) + lVarB.s();
        float fR2 = lVarB.r() - Float.intBitsToFloat((int) (lVarB.o() >> 32));
        float fM = lVarB.m() - Float.intBitsToFloat((int) (lVarB.o() & 4294967295L));
        float fM2 = lVarB.m() - Float.intBitsToFloat((int) (4294967295L & lVarB.n()));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (lVarB.n() >> 32)) + lVarB.q();
        if (f10 < fIntBitsToFloat && f11 < fIntBitsToFloat2) {
            return g(f10, f11, lVarB.t(), fIntBitsToFloat, fIntBitsToFloat2);
        }
        if (f10 < fIntBitsToFloat4 && f11 > fM2) {
            return g(f10, f11, lVarB.n(), fIntBitsToFloat4, fM2);
        }
        if (f10 > fR && f11 < fIntBitsToFloat3) {
            return g(f10, f11, lVarB.u(), fR, fIntBitsToFloat3);
        }
        if (f10 <= fR2 || f11 <= fM) {
            return true;
        }
        return g(f10, f11, lVarB.o(), fR2, fM);
    }

    private static final boolean g(float f10, float f11, long j10, float f12, float f13) {
        float f14 = f10 - f12;
        float f15 = f11 - f13;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return ((f15 * f15) / (fIntBitsToFloat2 * fIntBitsToFloat2)) + ((f14 * f14) / (fIntBitsToFloat * fIntBitsToFloat)) <= 1.0f;
    }
}