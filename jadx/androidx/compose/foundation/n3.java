package androidx.compose.foundation;

import android.graphics.Canvas;
import android.widget.EdgeEffect;
import androidx.compose.foundation.layout.g8;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: AndroidOverscroll.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0013\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J#\u0010\u0018\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0014J#\u0010\u001a\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u0014J/\u0010 \u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010!J\u0013\u0010$\u001a\u00020#*\u00020\"H\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006,"}, d2 = {"Landroidx/compose/foundation/n3;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/node/j;", "pointerInputNode", "Landroidx/compose/foundation/f;", "overscrollEffect", "Landroidx/compose/foundation/q2;", "edgeEffectWrapper", "Landroidx/compose/foundation/layout/g8;", "glowDrawPadding", "<init>", "(Landroidx/compose/ui/node/j;Landroidx/compose/foundation/f;Landroidx/compose/foundation/q2;Landroidx/compose/foundation/layout/g8;)V", "Landroidx/compose/ui/graphics/drawscope/f;", "Landroid/widget/EdgeEffect;", "left", "Landroid/graphics/Canvas;", "canvas", "", "sc", "(Landroidx/compose/ui/graphics/drawscope/f;Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z", "top", "uc", "right", "tc", "bottom", "rc", "", "rotationDegrees", "Lo0/g;", "offset", "edgeEffect", "vc", "(FJLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z", "Landroidx/compose/ui/graphics/drawscope/c;", "", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "s", "Landroidx/compose/foundation/f;", "t", "Landroidx/compose/foundation/q2;", "u", "Landroidx/compose/foundation/layout/g8;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/GlowOverscrollNode\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n*L\n1#1,1078:1\n61#2:1079\n57#2:1090\n57#2:1097\n61#2:1100\n70#3:1080\n53#3,3:1083\n53#3,3:1087\n60#3:1091\n53#3,3:1094\n60#3:1098\n70#3:1101\n53#3,3:1103\n60#3:1107\n70#3:1110\n23#4:1081\n23#4:1092\n23#4:1099\n23#4:1108\n30#5:1082\n30#5:1086\n30#5:1093\n30#5:1102\n65#6:1106\n69#6:1109\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/GlowOverscrollNode\n*L\n460#1:1079\n483#1:1090\n499#1:1097\n499#1:1100\n460#1:1080\n460#1:1083,3\n470#1:1087,3\n483#1:1091\n485#1:1094,3\n499#1:1098\n499#1:1101\n499#1:1103,3\n516#1:1107\n516#1:1110\n460#1:1081\n483#1:1092\n499#1:1099\n516#1:1108\n460#1:1082\n470#1:1086\n485#1:1093\n499#1:1102\n516#1:1106\n516#1:1109\n*E\n"})
final class n3 extends androidx.compose.ui.node.m implements androidx.compose.ui.node.t {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final f f12250s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final q2 f12251t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final g8 f12252u;

    public n3(@qd.l androidx.compose.ui.node.j jVar, @qd.l f fVar, @qd.l q2 q2Var, @qd.l g8 g8Var) {
        this.f12250s = fVar;
        this.f12251t = q2Var;
        this.f12252u = g8Var;
        gc(jVar);
    }

    private final boolean rc(androidx.compose.ui.graphics.drawscope.f fVar, EdgeEffect edgeEffect, Canvas canvas) {
        float fVa = fVar.va(this.f12252u.a());
        float f10 = -Float.intBitsToFloat((int) (fVar.e() >> 32));
        float f11 = (-Float.intBitsToFloat((int) (fVar.e() & 4294967295L))) + fVa;
        return vc(180.0f, (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), edgeEffect, canvas);
    }

    private final boolean sc(androidx.compose.ui.graphics.drawscope.f fVar, EdgeEffect edgeEffect, Canvas canvas) {
        float f10 = -Float.intBitsToFloat((int) (fVar.e() & 4294967295L));
        float fVa = fVar.va(this.f12252u.b(fVar.getLayoutDirection()));
        return vc(270.0f, (((long) Float.floatToRawIntBits(f10)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fVa))), edgeEffect, canvas);
    }

    private final boolean tc(androidx.compose.ui.graphics.drawscope.f fVar, EdgeEffect edgeEffect, Canvas canvas) {
        return vc(90.0f, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fVar.va(this.f12252u.c(fVar.getLayoutDirection())) + (-MathKt.L0(Float.intBitsToFloat((int) (fVar.e() >> 32)))))) & 4294967295L), edgeEffect, canvas);
    }

    private final boolean uc(androidx.compose.ui.graphics.drawscope.f fVar, EdgeEffect edgeEffect, Canvas canvas) {
        float fVa = fVar.va(this.f12252u.d());
        return vc(0.0f, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fVa)) & 4294967295L), edgeEffect, canvas);
    }

    private final boolean vc(float f10, long j10, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(f10);
        canvas.translate(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        this.f12250s.p(cVar.e());
        if (o0.n.v(cVar.e())) {
            cVar.d6();
            return;
        }
        cVar.d6();
        this.f12250s.h().getValue();
        Canvas canvasE = androidx.compose.ui.graphics.h0.e(cVar.j5().g());
        q2 q2Var = this.f12251t;
        boolean zSc = q2Var.t() ? sc(cVar, q2Var.j(), canvasE) : false;
        if (q2Var.A()) {
            zSc = uc(cVar, q2Var.n(), canvasE) || zSc;
        }
        if (q2Var.w()) {
            zSc = tc(cVar, q2Var.l(), canvasE) || zSc;
        }
        if (q2Var.q()) {
            zSc = rc(cVar, q2Var.h(), canvasE) || zSc;
        }
        if (zSc) {
            this.f12250s.i();
        }
    }
}