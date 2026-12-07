package androidx.compose.ui.graphics.painter;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.a4;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.graphics.t0;
import androidx.compose.ui.graphics.z1;
import androidx.compose.ui.unit.x;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.g;
import o0.j;
import o0.k;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Painter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\t*\u00020\u0014H$¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00172\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010!\u001a\u00020\t*\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b!\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010#R\u0016\u0010&\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010%R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010'R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010(R\u0016\u0010\u001c\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010)R%\u0010-\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0*¢\u0006\u0002\b+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010,R\u0014\u00100\u001a\u00020\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Landroidx/compose/ui/graphics/painter/e;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/a4;", "k", "()Landroidx/compose/ui/graphics/a4;", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "", "e", "(Landroidx/compose/ui/graphics/i2;)V", "", "alpha", "d", "(F)V", "Landroidx/compose/ui/unit/x;", "rtl", "f", "(Landroidx/compose/ui/unit/x;)V", "Landroidx/compose/ui/graphics/drawscope/f;", "l", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "", "a", "(F)Z", "b", "(Landroidx/compose/ui/graphics/i2;)Z", "layoutDirection", "c", "(Landroidx/compose/ui/unit/x;)Z", "Lo0/n;", "size", "g", "(Landroidx/compose/ui/graphics/drawscope/f;JFLandroidx/compose/ui/graphics/i2;)V", "Landroidx/compose/ui/graphics/a4;", "layerPaint", "Z", "useLayer", "Landroidx/compose/ui/graphics/i2;", "F", "Landroidx/compose/ui/unit/x;", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function1;", "drawLambda", "i", "()J", "intrinsicSize", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Painter.kt\nandroidx/compose/ui/graphics/painter/Painter\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 7 Canvas.kt\nandroidx/compose/ui/graphics/CanvasKt\n*L\n1#1,198:1\n57#2:199\n61#2:202\n57#2:208\n61#2:211\n57#2:213\n61#2:216\n60#3:200\n70#3:203\n60#3:209\n70#3:212\n60#3:214\n70#3:217\n53#3,3:219\n23#4:201\n23#4:204\n23#4:210\n23#4:215\n68#5,3:205\n233#5:222\n72#5,3:230\n33#6:218\n95#7,7:223\n*S KotlinDebug\n*F\n+ 1 Painter.kt\nandroidx/compose/ui/graphics/painter/Painter\n*L\n181#1:199\n182#1:202\n184#1:208\n184#1:211\n186#1:213\n186#1:216\n181#1:200\n182#1:203\n184#1:209\n184#1:212\n186#1:214\n186#1:217\n186#1:219,3\n181#1:201\n182#1:204\n184#1:210\n186#1:215\n178#1:205,3\n188#1:222\n178#1:230,3\n186#1:218\n189#1:223,7\n*E\n"})
public abstract class e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f32850g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m
    private a4 f32851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f32852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private i2 f32853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f32854d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private x f32855e = x.Ltr;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private final Function1<f, Unit> f32856f = new a();

    /* JADX INFO: compiled from: Painter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "", "d", "(Landroidx/compose/ui/graphics/drawscope/f;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<f, Unit> {
        a() {
            super(1);
        }

        public final void d(f fVar) {
            e.this.l(fVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(f fVar) {
            d(fVar);
            return Unit.f107790a;
        }
    }

    private final void d(float f10) {
        if (this.f32854d == f10) {
            return;
        }
        if (!a(f10)) {
            if (f10 == 1.0f) {
                a4 a4Var = this.f32851a;
                if (a4Var != null) {
                    a4Var.setAlpha(f10);
                }
                this.f32852b = false;
            } else {
                k().setAlpha(f10);
                this.f32852b = true;
            }
        }
        this.f32854d = f10;
    }

    private final void e(i2 i2Var) {
        if (Intrinsics.g(this.f32853c, i2Var)) {
            return;
        }
        if (!b(i2Var)) {
            if (i2Var == null) {
                a4 a4Var = this.f32851a;
                if (a4Var != null) {
                    a4Var.k(null);
                }
                this.f32852b = false;
            } else {
                k().k(i2Var);
                this.f32852b = true;
            }
        }
        this.f32853c = i2Var;
    }

    private final void f(x xVar) {
        if (this.f32855e != xVar) {
            c(xVar);
            this.f32855e = xVar;
        }
    }

    public static /* synthetic */ void h(e eVar, f fVar, long j10, float f10, i2 i2Var, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: draw-x_KDEd0");
        }
        if ((i10 & 2) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i10 & 4) != 0) {
            i2Var = null;
        }
        eVar.g(fVar, j10, f11, i2Var);
    }

    private final a4 k() {
        a4 a4Var = this.f32851a;
        if (a4Var != null) {
            return a4Var;
        }
        t0 t0Var = new t0();
        this.f32851a = t0Var;
        return t0Var;
    }

    protected boolean a(float f10) {
        return false;
    }

    protected boolean b(@m i2 i2Var) {
        return false;
    }

    protected boolean c(@l x xVar) {
        return false;
    }

    public final void g(@l f fVar, long j10, float f10, @m i2 i2Var) {
        d(f10);
        e(i2Var);
        f(fVar.getLayoutDirection());
        int i10 = (int) (j10 >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.e() >> 32)) - Float.intBitsToFloat(i10);
        int i11 = (int) (j10 & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (fVar.e() & 4294967295L)) - Float.intBitsToFloat(i11);
        fVar.j5().j().i(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2);
        if (f10 > 0.0f) {
            try {
                if (Float.intBitsToFloat(i10) > 0.0f && Float.intBitsToFloat(i11) > 0.0f) {
                    if (this.f32852b) {
                        g.f114490b.getClass();
                        long j11 = g.f114491c;
                        float fIntBitsToFloat3 = Float.intBitsToFloat(i10);
                        j jVarC = k.c(j11, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i11))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat3) << 32));
                        z1 z1VarG = fVar.j5().g();
                        try {
                            z1VarG.L(jVarC, k());
                            l(fVar);
                            z1VarG.x();
                        } catch (Throwable th) {
                            z1VarG.x();
                            throw th;
                        }
                    } else {
                        l(fVar);
                    }
                }
            } catch (Throwable th2) {
                fVar.j5().j().i(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
                throw th2;
            }
        }
        fVar.j5().j().i(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
    }

    public abstract long i();

    protected abstract void l(@l f fVar);
}