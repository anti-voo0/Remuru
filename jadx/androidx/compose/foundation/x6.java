package androidx.compose.foundation;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.widget.EdgeEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: AndroidOverscroll.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u0014J'\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010\"\u001a\u00020!*\u00020 H\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"Landroidx/compose/foundation/x6;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/node/j;", "pointerInputNode", "Landroidx/compose/foundation/f;", "overscrollEffect", "Landroidx/compose/foundation/q2;", "edgeEffectWrapper", "<init>", "(Landroidx/compose/ui/node/j;Landroidx/compose/foundation/f;Landroidx/compose/foundation/q2;)V", "", "yc", "()Z", "xc", "Landroid/widget/EdgeEffect;", "left", "Landroid/graphics/Canvas;", "canvas", "sc", "(Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z", "top", "uc", "right", "tc", "bottom", "rc", "", "rotationDegrees", "edgeEffect", "vc", "(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z", "Landroidx/compose/ui/graphics/drawscope/c;", "", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "s", "Landroidx/compose/foundation/f;", "t", "Landroidx/compose/foundation/q2;", "Landroid/graphics/RenderNode;", "u", "Landroid/graphics/RenderNode;", "_renderNode", "wc", "()Landroid/graphics/RenderNode;", "renderNode", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(31)
@SourceDebugExtension({"SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/StretchOverscrollNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,1078:1\n1#2:1079\n69#3:1080\n65#3:1083\n69#3:1086\n65#3:1089\n70#4:1081\n60#4:1084\n70#4:1087\n60#4:1090\n23#5:1082\n23#5:1085\n23#5:1088\n23#5:1091\n293#6,27:1092\n120#6,7:1119\n321#6,10:1126\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/StretchOverscrollNode\n*L\n277#1:1080\n294#1:1083\n311#1:1086\n329#1:1089\n277#1:1081\n294#1:1084\n311#1:1087\n329#1:1090\n277#1:1082\n294#1:1085\n311#1:1088\n329#1:1091\n347#1:1092,27\n348#1:1119,7\n347#1:1126,10\n*E\n"})
final class x6 extends androidx.compose.ui.node.m implements androidx.compose.ui.node.t {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final f f16191s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final q2 f16192t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.m
    private RenderNode f16193u;

    public x6(@qd.l androidx.compose.ui.node.j jVar, @qd.l f fVar, @qd.l q2 q2Var) {
        this.f16191s = fVar;
        this.f16192t = q2Var;
        gc(jVar);
    }

    private final boolean rc(EdgeEffect edgeEffect, Canvas canvas) {
        return vc(180.0f, edgeEffect, canvas);
    }

    private final boolean sc(EdgeEffect edgeEffect, Canvas canvas) {
        return vc(270.0f, edgeEffect, canvas);
    }

    private final boolean tc(EdgeEffect edgeEffect, Canvas canvas) {
        return vc(90.0f, edgeEffect, canvas);
    }

    private final boolean uc(EdgeEffect edgeEffect, Canvas canvas) {
        return vc(0.0f, edgeEffect, canvas);
    }

    private final boolean vc(float f10, EdgeEffect edgeEffect, Canvas canvas) {
        if (f10 == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int iSave = canvas.save();
        canvas.rotate(f10);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    private final RenderNode wc() {
        RenderNode renderNode = this.f16193u;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNodeA = w6.a("AndroidEdgeEffectOverscrollEffect");
        this.f16193u = renderNodeA;
        return renderNodeA;
    }

    private final boolean xc() {
        q2 q2Var = this.f16192t;
        return q2Var.t() || q2Var.u() || q2Var.w() || q2Var.x();
    }

    private final boolean yc() {
        q2 q2Var = this.f16192t;
        return q2Var.A() || q2Var.B() || q2Var.q() || q2Var.r();
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        long j10;
        boolean zVc;
        float f10;
        float f11;
        this.f16191s.p(cVar.e());
        Canvas canvasE = androidx.compose.ui.graphics.h0.e(cVar.j5().g());
        this.f16191s.h().getValue();
        if (o0.n.v(cVar.e())) {
            cVar.d6();
            return;
        }
        if (!canvasE.isHardwareAccelerated()) {
            this.f16192t.f();
            cVar.d6();
            return;
        }
        float fVa = cVar.va(d2.b());
        q2 q2Var = this.f16192t;
        boolean zYc = yc();
        boolean zXc = xc();
        if (zYc && zXc) {
            wc().setPosition(0, 0, canvasE.getWidth(), canvasE.getHeight());
        } else if (zYc) {
            wc().setPosition(0, 0, (MathKt.L0(fVa) * 2) + canvasE.getWidth(), canvasE.getHeight());
        } else {
            if (!zXc) {
                cVar.d6();
                return;
            }
            wc().setPosition(0, 0, canvasE.getWidth(), (MathKt.L0(fVa) * 2) + canvasE.getHeight());
        }
        RecordingCanvas recordingCanvasBeginRecording = wc().beginRecording();
        if (q2Var.u()) {
            EdgeEffect edgeEffectK = q2Var.k();
            tc(edgeEffectK, recordingCanvasBeginRecording);
            edgeEffectK.finish();
        }
        if (q2Var.t()) {
            EdgeEffect edgeEffectJ = q2Var.j();
            zVc = vc(270.0f, edgeEffectJ, recordingCanvasBeginRecording);
            if (q2Var.v()) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (this.f16191s.e() & 4294967295L));
                o2 o2Var = o2.f12287a;
                j10 = 4294967295L;
                o2Var.e(q2Var.k(), o2Var.c(edgeEffectJ), 1 - fIntBitsToFloat);
            } else {
                j10 = 4294967295L;
            }
        } else {
            j10 = 4294967295L;
            zVc = false;
        }
        if (q2Var.B()) {
            EdgeEffect edgeEffectO = q2Var.o();
            rc(edgeEffectO, recordingCanvasBeginRecording);
            edgeEffectO.finish();
        }
        if (q2Var.A()) {
            EdgeEffect edgeEffectN = q2Var.n();
            zVc = vc(0.0f, edgeEffectN, recordingCanvasBeginRecording) || zVc;
            if (q2Var.C()) {
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.f16191s.e() >> 32));
                o2 o2Var2 = o2.f12287a;
                o2Var2.e(q2Var.o(), o2Var2.c(edgeEffectN), fIntBitsToFloat2);
            }
        }
        if (q2Var.x()) {
            EdgeEffect edgeEffectM = q2Var.m();
            sc(edgeEffectM, recordingCanvasBeginRecording);
            edgeEffectM.finish();
        }
        if (q2Var.w()) {
            EdgeEffect edgeEffectL = q2Var.l();
            zVc = vc(90.0f, edgeEffectL, recordingCanvasBeginRecording) || zVc;
            if (q2Var.y()) {
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (this.f16191s.e() & j10));
                o2 o2Var3 = o2.f12287a;
                o2Var3.e(q2Var.m(), o2Var3.c(edgeEffectL), fIntBitsToFloat3);
            }
        }
        if (q2Var.r()) {
            EdgeEffect edgeEffectI = q2Var.i();
            uc(edgeEffectI, recordingCanvasBeginRecording);
            edgeEffectI.finish();
        }
        if (q2Var.q()) {
            EdgeEffect edgeEffectH = q2Var.h();
            boolean z10 = vc(180.0f, edgeEffectH, recordingCanvasBeginRecording) || zVc;
            if (q2Var.s()) {
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (this.f16191s.e() >> 32));
                o2 o2Var4 = o2.f12287a;
                o2Var4.e(q2Var.i(), o2Var4.c(edgeEffectH), 1 - fIntBitsToFloat4);
            }
            zVc = z10;
        }
        if (zVc) {
            this.f16191s.i();
        }
        float f12 = zXc ? 0.0f : fVa;
        if (zYc) {
            fVa = 0.0f;
        }
        androidx.compose.ui.unit.x layoutDirection = cVar.getLayoutDirection();
        androidx.compose.ui.graphics.z1 z1VarB = androidx.compose.ui.graphics.h0.b(recordingCanvasBeginRecording);
        long jE = cVar.e();
        androidx.compose.ui.unit.e eVarA = cVar.j5().a();
        androidx.compose.ui.unit.x layoutDirection2 = cVar.j5().getLayoutDirection();
        androidx.compose.ui.graphics.z1 z1VarG = cVar.j5().g();
        long jE2 = cVar.j5().e();
        androidx.compose.ui.graphics.layer.c cVarI = cVar.j5().i();
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = cVar.j5();
        dVarJ5.f(cVar);
        dVarJ5.d(layoutDirection);
        dVarJ5.l(z1VarB);
        dVarJ5.h(jE);
        dVarJ5.k(null);
        androidx.compose.ui.graphics.g0 g0Var = (androidx.compose.ui.graphics.g0) z1VarB;
        g0Var.I();
        try {
            cVar.j5().j().c(f12, fVa);
            try {
                cVar.d6();
                g0Var.x();
                androidx.compose.ui.graphics.drawscope.d dVarJ52 = cVar.j5();
                dVarJ52.f(eVarA);
                dVarJ52.d(layoutDirection2);
                dVarJ52.l(z1VarG);
                dVarJ52.h(jE2);
                dVarJ52.k(cVarI);
                wc().endRecording();
                int iSave = canvasE.save();
                canvasE.translate(f10, f11);
                canvasE.drawRenderNode(wc());
                canvasE.restoreToCount(iSave);
            } finally {
                cVar.j5().j().c(-f12, -fVa);
            }
        } catch (Throwable th) {
            g0Var.x();
            androidx.compose.ui.graphics.drawscope.d dVarJ53 = cVar.j5();
            dVarJ53.f(eVarA);
            dVarJ53.d(layoutDirection2);
            dVarJ53.l(z1VarG);
            dVarJ53.h(jE2);
            dVarJ53.k(cVarI);
            throw th;
        }
    }
}