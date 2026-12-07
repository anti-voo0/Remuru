package androidx.compose.ui.graphics.shadow;

import android.graphics.BlurMaskFilter;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.a4;
import androidx.compose.ui.graphics.c4;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.f5;
import androidx.compose.ui.graphics.g0;
import androidx.compose.ui.graphics.g5;
import androidx.compose.ui.graphics.h0;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.graphics.l3;
import androidx.compose.ui.graphics.m3;
import androidx.compose.ui.graphics.n1;
import androidx.compose.ui.graphics.n3;
import androidx.compose.ui.graphics.q0;
import androidx.compose.ui.graphics.t0;
import androidx.compose.ui.graphics.v3;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.graphics.x2;
import androidx.compose.ui.graphics.y1;
import androidx.compose.ui.graphics.y3;
import androidx.compose.ui.graphics.z1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: InnerShadowPainter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J?\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ?\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J-\u0010#\u001a\u00020\"*\u00020!2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014¢\u0006\u0004\b#\u0010$JQ\u0010*\u001a\u00020\"*\u00020!2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010%\u001a\u00020\u00162\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010)\u001a\u00020(H\u0014¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010,R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010.R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u00068"}, d2 = {"Landroidx/compose/ui/graphics/shadow/i;", "Landroidx/compose/ui/graphics/shadow/o;", "Landroidx/compose/ui/graphics/shadow/l;", "shadow", "Landroidx/compose/ui/graphics/y3;", "outline", "<init>", "(Landroidx/compose/ui/graphics/shadow/l;Landroidx/compose/ui/graphics/y3;)V", "Landroidx/compose/ui/graphics/v3;", "k", "()[F", "Landroidx/compose/ui/graphics/f5;", "shadowMask", "Landroidx/compose/ui/graphics/x1;", "brush", "Landroidx/compose/ui/graphics/x2;", "j", "(Landroidx/compose/ui/graphics/f5;Landroidx/compose/ui/graphics/x1;)Landroidx/compose/ui/graphics/x2;", "Lo0/n;", "size", "Landroidx/compose/ui/graphics/d4;", "path", "", "radius", "spread", "offsetX", "offsetY", "h", "(JLandroidx/compose/ui/graphics/d4;FFFF)Landroidx/compose/ui/graphics/f5;", "Lo0/a;", "cornerRadius", "i", "(JFFFFJ)Landroidx/compose/ui/graphics/f5;", "Landroidx/compose/ui/graphics/drawscope/f;", "", "a", "(Landroidx/compose/ui/graphics/drawscope/f;JJLandroidx/compose/ui/graphics/d4;)V", "alpha", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "Landroidx/compose/ui/graphics/n1;", "blendMode", "f", "(Landroidx/compose/ui/graphics/drawscope/f;JJLandroidx/compose/ui/graphics/d4;FLandroidx/compose/ui/graphics/i2;Landroidx/compose/ui/graphics/x1;I)V", "Landroidx/compose/ui/graphics/shadow/l;", "Landroidx/compose/ui/graphics/a4;", "Landroidx/compose/ui/graphics/a4;", "paint", "l", "Landroidx/compose/ui/graphics/f5;", "m", "Landroidx/compose/ui/graphics/x2;", "compositeShader", "n", "[F", "matrix", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nInnerShadowPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InnerShadowPainter.kt\nandroidx/compose/ui/graphics/shadow/InnerShadowRenderer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n*L\n1#1,387:1\n1#2:388\n57#3:389\n61#3:392\n57#3:401\n61#3:404\n57#3:407\n61#3:410\n60#4:390\n70#4:393\n53#4,3:398\n60#4:402\n70#4:405\n60#4:408\n70#4:411\n60#4:414\n70#4:417\n23#5:391\n23#5:394\n23#5:403\n23#5:406\n23#5:409\n23#5:412\n23#5:415\n23#5:418\n57#6:395\n62#6:396\n30#7:397\n48#8:413\n53#8:416\n*S KotlinDebug\n*F\n+ 1 InnerShadowPainter.kt\nandroidx/compose/ui/graphics/shadow/InnerShadowRenderer\n*L\n235#1:389\n236#1:392\n348#1:401\n349#1:404\n356#1:407\n357#1:410\n235#1:390\n236#1:393\n295#1:398,3\n348#1:402\n349#1:405\n356#1:408\n357#1:411\n364#1:414\n365#1:417\n235#1:391\n236#1:394\n348#1:403\n349#1:406\n356#1:409\n357#1:412\n364#1:415\n365#1:418\n244#1:395\n245#1:396\n295#1:397\n364#1:413\n365#1:416\n*E\n"})
public final class i extends o {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f32937o = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final l f32938j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final a4 f32939k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private f5 f32940l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private x2 f32941m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private float[] f32942n;

    public i(@qd.l l lVar, @qd.l y3 y3Var) {
        super(y3Var);
        this.f32938j = lVar;
        this.f32939k = new t0();
    }

    private final f5 h(long j10, d4 d4Var, float f10, float f11, float f12, float f13) {
        l3 l3VarB;
        int iCeil = (int) Math.ceil(Float.intBitsToFloat((int) (j10 >> 32)));
        int iCeil2 = (int) Math.ceil(Float.intBitsToFloat((int) (j10 & 4294967295L)));
        if (f11 > 0.0f) {
            o0.j bounds = d4Var.getBounds();
            float fX = bounds.x() - bounds.t();
            float fJ = bounds.j() - bounds.B();
            m3.f32751b.getClass();
            l3VarB = n3.b((int) Math.ceil(fX), (int) Math.ceil(fJ), m3.a(), false, null, 24, null);
            z1 z1VarA = h0.a(l3VarB);
            g0 g0Var = (g0) z1VarA;
            g0Var.K(d4Var, this.f32939k);
            z1.C(z1VarA, 0.0f, 0.0f, fX, fJ, 0, 16, null);
            a4 a4Var = this.f32939k;
            c4.f32229b.getClass();
            int iB = c4.b();
            n1.f32781b.getClass();
            c.b(a4Var, 0L, n1.a(), null, iB, 5, null);
            a4Var.setStrokeWidth(2.0f * f11);
            Unit unit = Unit.f107790a;
            g0Var.K(d4Var, a4Var);
        } else {
            l3VarB = null;
        }
        int iCeil3 = ((int) Math.ceil(f10)) * 2;
        m3.f32751b.getClass();
        l3 l3VarB2 = n3.b(iCeil + iCeil3, iCeil2 + iCeil3, m3.a(), false, null, 24, null);
        z1 z1VarA2 = h0.a(l3VarB2);
        if (l3VarB != null) {
            q0 q0Var = (q0) l3VarB2;
            float width = q0Var.getWidth();
            float height = q0Var.getHeight();
            a4 a4Var2 = this.f32939k;
            c.b(a4Var2, 0L, 0, null, 0, 15, null);
            g0 g0Var2 = (g0) z1VarA2;
            g0Var2.t(0.0f, 0.0f, width, height, a4Var2);
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f13)) & 4294967295L) | (((long) Float.floatToRawIntBits(f12)) << 32);
            a4 a4Var3 = this.f32939k;
            BlurMaskFilter blurMaskFilterA = f10 > 0.0f ? d.a(f10) : null;
            n1.f32781b.getClass();
            c.b(a4Var3, 0L, n1.C(), blurMaskFilterA, 0, 9, null);
            g0Var2.w(l3VarB, jFloatToRawIntBits, a4Var3);
            return y1.a(g5.c(l3VarB2, 0, 0, 6, null));
        }
        g0 g0Var3 = (g0) z1VarA2;
        g0Var3.I();
        g0Var3.c(f12, f13);
        a4 a4Var4 = this.f32939k;
        c.b(a4Var4, 0L, 0, f10 > 0.0f ? d.a(f10) : null, 0, 11, null);
        g0Var3.K(d4Var, a4Var4);
        g0Var3.x();
        q0 q0Var2 = (q0) l3VarB2;
        float width2 = q0Var2.getWidth();
        float height2 = q0Var2.getHeight();
        a4 a4Var5 = this.f32939k;
        n1.f32781b.getClass();
        c.b(a4Var5, 0L, n1.C(), null, 0, 13, null);
        g0Var3.t(0.0f, 0.0f, width2, height2, a4Var5);
        return y1.a(g5.c(l3VarB2, 0, 0, 6, null));
    }

    private final f5 i(long j10, float f10, float f11, float f12, float f13, long j11) {
        m3.f32751b.getClass();
        l3 l3VarB = n3.b((int) Math.ceil(Float.intBitsToFloat(r2)), (int) Math.ceil(Float.intBitsToFloat(r3)), m3.a(), false, null, 24, null);
        z1 z1VarA = h0.a(l3VarB);
        float f14 = f12 + f11;
        float f15 = f13 + f11;
        float fMax = Math.max(f14, (Float.intBitsToFloat((int) (j10 >> 32)) + f12) - f11);
        float fMax2 = Math.max(f15, (Float.intBitsToFloat((int) (j10 & 4294967295L)) + f13) - f11);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j11 & 4294967295L));
        a4 a4Var = this.f32939k;
        c.b(a4Var, 0L, 0, f10 > 0.0f ? d.a(f10) : null, 0, 11, null);
        g0 g0Var = (g0) z1VarA;
        g0Var.P(f14, f15, fMax, fMax2, fIntBitsToFloat, fIntBitsToFloat2, a4Var);
        q0 q0Var = (q0) l3VarB;
        float width = q0Var.getWidth();
        float height = q0Var.getHeight();
        a4 a4Var2 = this.f32939k;
        n1.f32781b.getClass();
        c.b(a4Var2, 0L, n1.C(), null, 0, 13, null);
        g0Var.t(0.0f, 0.0f, width, height, a4Var2);
        return y1.a(g5.c(l3VarB, 0, 0, 6, null));
    }

    private final x2 j(f5 f5Var, x1 x1Var) {
        x2 x2Var = this.f32941m;
        if (x2Var != null && Intrinsics.g(x2Var.j(), x1Var)) {
            return x2Var;
        }
        f5 f5VarF = y1.f(f5Var);
        f5 f5VarF2 = y1.f(x1Var);
        n1.f32781b.getClass();
        x2 x2Var2 = new x2(f5VarF, f5VarF2, n1.z(), null);
        this.f32941m = x2Var2;
        return x2Var2;
    }

    private final float[] k() {
        float[] fArr = this.f32942n;
        if (fArr != null) {
            return fArr;
        }
        float[] fArrC = v3.c(null, 1, null);
        this.f32942n = fArrC;
        return fArrC;
    }

    @Override // androidx.compose.ui.graphics.shadow.o
    protected void a(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, long j10, long j11, @qd.m d4 d4Var) {
        float fVa = fVar.va(this.f32938j.g());
        float fVa2 = fVar.va(this.f32938j.h());
        float fVa3 = fVar.va(androidx.compose.ui.unit.k.j(this.f32938j.f()));
        float fVa4 = fVar.va(androidx.compose.ui.unit.k.l(this.f32938j.f()));
        this.f32940l = d4Var != null ? h(j10, d4Var, fVa, fVa2, fVa3, fVa4) : i(j10, fVa, fVa2, fVa3, fVa4, j11);
    }

    @Override // androidx.compose.ui.graphics.shadow.o
    protected void f(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, long j10, long j11, @qd.m d4 d4Var, float f10, @qd.m i2 i2Var, @qd.m x1 x1Var, int i10) {
        f5 f5VarJ = this.f32940l;
        if (f5VarJ != null) {
            if (this.f32938j.d() instanceof f5) {
                f5VarJ = j(f5VarJ, this.f32938j.d());
            }
            f5 f5Var = f5VarJ;
            if (d4Var != null) {
                androidx.compose.ui.graphics.drawscope.f.Q4(fVar, d4Var, f5Var, f10, null, i2Var, i10, 8, null);
                return;
            }
            o0.a.f114473b.getClass();
            if (o0.a.j(j11, o0.a.f114474c)) {
                androidx.compose.ui.graphics.drawscope.f.d4(fVar, f5Var, 0L, 0L, f10, null, i2Var, i10, 22, null);
            } else {
                androidx.compose.ui.graphics.drawscope.f.lb(fVar, f5Var, 0L, 0L, j11, f10, null, i2Var, this.f32938j.c(), 38, null);
            }
        }
    }
}