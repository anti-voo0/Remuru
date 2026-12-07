package androidx.compose.ui.graphics.shadow;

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
import androidx.compose.ui.graphics.t0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.graphics.x2;
import androidx.compose.ui.graphics.y1;
import androidx.compose.ui.graphics.y3;
import androidx.compose.ui.graphics.z1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DropShadowPainter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0015\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001a\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001e\u001a\u00020\u001d*\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJQ\u0010%\u001a\u00020\u001d*\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010 \u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010$\u001a\u00020#H\u0014¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010+R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Landroidx/compose/ui/graphics/shadow/f;", "Landroidx/compose/ui/graphics/shadow/o;", "Landroidx/compose/ui/graphics/shadow/l;", "shadow", "Landroidx/compose/ui/graphics/y3;", "outline", "<init>", "(Landroidx/compose/ui/graphics/shadow/l;Landroidx/compose/ui/graphics/y3;)V", "Landroidx/compose/ui/graphics/l3;", "shadowBitmap", "Landroidx/compose/ui/graphics/x1;", "brush", "k", "(Landroidx/compose/ui/graphics/l3;Landroidx/compose/ui/graphics/x1;)Landroidx/compose/ui/graphics/x1;", "Lo0/n;", "size", "Landroidx/compose/ui/graphics/d4;", "path", "", "radius", "spread", "h", "(JLandroidx/compose/ui/graphics/d4;FF)Landroidx/compose/ui/graphics/l3;", "shadowRadius", "Lo0/a;", "cornerRadius", "i", "(JFFJ)Landroidx/compose/ui/graphics/l3;", "Landroidx/compose/ui/graphics/drawscope/f;", "", "a", "(Landroidx/compose/ui/graphics/drawscope/f;JJLandroidx/compose/ui/graphics/d4;)V", "alpha", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "Landroidx/compose/ui/graphics/n1;", "blendMode", "f", "(Landroidx/compose/ui/graphics/drawscope/f;JJLandroidx/compose/ui/graphics/d4;FLandroidx/compose/ui/graphics/i2;Landroidx/compose/ui/graphics/x1;I)V", "j", "Landroidx/compose/ui/graphics/shadow/l;", "()Landroidx/compose/ui/graphics/shadow/l;", "Landroidx/compose/ui/graphics/a4;", "Landroidx/compose/ui/graphics/a4;", "paint", "l", "Landroidx/compose/ui/graphics/l3;", "Landroidx/compose/ui/graphics/x2;", "m", "Landroidx/compose/ui/graphics/x2;", "compositeShader", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nDropShadowPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DropShadowPainter.kt\nandroidx/compose/ui/graphics/shadow/DropShadowRenderer\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 8 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n*L\n1#1,314:1\n33#2:315\n33#2:323\n53#3,3:316\n53#3,3:324\n53#3,3:331\n60#3:335\n70#3:338\n60#3:341\n70#3:344\n60#3:347\n70#3:350\n1#4:319\n120#5,3:320\n124#5,3:327\n30#6:330\n57#7:334\n61#7:337\n57#7:340\n61#7:343\n23#8:336\n23#8:339\n23#8:342\n23#8:345\n23#8:348\n23#8:351\n48#9:346\n53#9:349\n*S KotlinDebug\n*F\n+ 1 DropShadowPainter.kt\nandroidx/compose/ui/graphics/shadow/DropShadowRenderer\n*L\n165#1:315\n200#1:323\n165#1:316,3\n200#1:324,3\n208#1:331,3\n224#1:335\n225#1:338\n284#1:341\n285#1:344\n299#1:347\n300#1:350\n197#1:320,3\n197#1:327,3\n208#1:330\n224#1:334\n225#1:337\n284#1:340\n285#1:343\n224#1:336\n225#1:339\n284#1:342\n285#1:345\n299#1:348\n300#1:351\n299#1:346\n300#1:349\n*E\n"})
public final class f extends o {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f32921n = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final l f32922j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final a4 f32923k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private l3 f32924l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private x2 f32925m;

    public f(@qd.l l lVar, @qd.l y3 y3Var) {
        super(y3Var);
        this.f32922j = lVar;
        this.f32923k = new t0();
    }

    private final l3 h(long j10, d4 d4Var, float f10, float f11) {
        float f12 = 2;
        float f13 = (f12 * f11) + (f10 * f12);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) + f13;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) + f13;
        m3.f32751b.getClass();
        l3 l3VarB = n3.b((int) Math.ceil(fIntBitsToFloat), (int) Math.ceil(fIntBitsToFloat2), m3.a(), false, null, 24, null);
        z1 z1VarA = h0.a(l3VarB);
        if (f11 <= 0.0f) {
            c.b(this.f32923k, 0L, 0, f10 > 0.0f ? d.a(f10) : null, 0, 11, null);
            g0 g0Var = (g0) z1VarA;
            g0Var.c(f10, f10);
            g0Var.K(d4Var, this.f32923k);
            return l3VarB;
        }
        float f14 = f10 + f11;
        g0 g0Var2 = (g0) z1VarA;
        g0Var2.c(f14, f14);
        a4 a4Var = this.f32923k;
        c.b(a4Var, 0L, 0, f10 > 0.0f ? d.a(f10) : null, 0, 11, null);
        g0Var2.K(d4Var, a4Var);
        a4 a4Var2 = this.f32923k;
        c4.f32229b.getClass();
        c.b(a4Var2, 0L, 0, f10 > 0.0f ? d.a(f10) : null, c4.b(), 3, null);
        a4Var2.setStrokeWidth(2.0f * f11);
        Unit unit = Unit.f107790a;
        g0Var2.K(d4Var, a4Var2);
        return l3VarB;
    }

    private final l3 i(long j10, float f10, float f11, long j11) {
        float f12 = 2;
        float f13 = (f12 * f11) + (f10 * f12);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) + f13;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) + f13;
        m3.f32751b.getClass();
        l3 l3VarB = n3.b((int) Math.ceil(fIntBitsToFloat), (int) Math.ceil(fIntBitsToFloat2), m3.a(), false, null, 24, null);
        z1 z1VarA = h0.a(l3VarB);
        float f14 = fIntBitsToFloat - f10;
        float f15 = fIntBitsToFloat2 - f10;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j11 >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j11 & 4294967295L));
        a4 a4Var = this.f32923k;
        c.b(a4Var, 0L, 0, f10 > 0.0f ? d.a(f10) : null, 0, 11, null);
        ((g0) z1VarA).P(f10, f10, f14, f15, fIntBitsToFloat3, fIntBitsToFloat4, a4Var);
        return l3VarB;
    }

    private final x1 k(l3 l3Var, x1 x1Var) {
        x2 x2Var = this.f32925m;
        if (x2Var != null && Intrinsics.g(x2Var.j(), x1Var)) {
            return x2Var;
        }
        x1.a aVar = x1.f33459c;
        f5 f5VarA = y1.a(g5.c(l3Var, 0, 0, 6, null));
        if (x1Var instanceof f5) {
            x1Var = y1.a(((f5) x1Var).d((((long) Float.floatToRawIntBits(l3Var.getWidth())) << 32) | (((long) Float.floatToRawIntBits(l3Var.getHeight())) & 4294967295L)));
        }
        n1.f32781b.getClass();
        x2 x2Var2 = (x2) aVar.a(f5VarA, x1Var, n1.z());
        this.f32925m = x2Var2;
        return x2Var2;
    }

    @Override // androidx.compose.ui.graphics.shadow.o
    protected void a(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, long j10, long j11, @qd.m d4 d4Var) {
        f fVar2;
        l3 l3VarI;
        float fVa = fVar.va(this.f32922j.g());
        float fVa2 = fVar.va(this.f32922j.h());
        if (d4Var != null) {
            fVar2 = this;
            l3VarI = fVar2.h(j10, d4Var, fVa, fVa2);
        } else {
            fVar2 = this;
            l3VarI = fVar2.i(j10, fVa, fVa2, j11);
        }
        fVar2.f32924l = l3VarI;
    }

    @Override // androidx.compose.ui.graphics.shadow.o
    protected void f(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, long j10, long j11, @qd.m d4 d4Var, float f10, @qd.m i2 i2Var, @qd.m x1 x1Var, int i10) {
        l3 l3Var = this.f32924l;
        if (l3Var != null) {
            float f11 = -(fVar.va(this.f32922j.h()) + fVar.va(this.f32922j.g()));
            if (x1Var == null || i2Var != null) {
                androidx.compose.ui.graphics.drawscope.f.B3(fVar, l3Var, (4294967295L & ((long) Float.floatToRawIntBits(f11))) | (Float.floatToRawIntBits(f11) << 32), f10, null, i2Var, i10, 8, null);
                return;
            }
            x1 x1VarK = k(l3Var, x1Var);
            fVar.j5().j().c(f11, f11);
            try {
                androidx.compose.ui.graphics.drawscope.f.d4(fVar, x1VarK, 0L, (((long) Float.floatToRawIntBits(l3Var.getWidth())) << 32) | (((long) Float.floatToRawIntBits(l3Var.getHeight())) & 4294967295L), f10, null, null, i10, 50, null);
            } finally {
                float f12 = -f11;
                fVar.j5().j().c(f12, f12);
            }
        }
    }

    @qd.l
    public final l j() {
        return this.f32922j;
    }
}