package androidx.compose.ui.graphics.layer;

import androidx.compose.ui.graphics.y3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GraphicsLayer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\f\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0004\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "Landroidx/compose/ui/graphics/layer/c;", "graphicsLayer", "", "a", "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/layer/c;)V", "Landroidx/compose/ui/graphics/y3;", "outline", "b", "(Landroidx/compose/ui/graphics/layer/c;Landroidx/compose/ui/graphics/y3;)V", "", "F", "DefaultCameraDistance", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGraphicsLayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayer.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerKt\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 7 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 8 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,415:1\n233#2:416\n30#3:417\n30#3:431\n53#4,3:418\n53#4,3:428\n53#4,3:432\n53#4,3:436\n60#4:440\n57#5,6:421\n33#6:427\n33#6:435\n48#7:439\n23#8:441\n*S KotlinDebug\n*F\n+ 1 GraphicsLayer.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerKt\n*L\n51#1:416\n393#1:417\n407#1:431\n393#1:418,3\n394#1:428,3\n407#1:432,3\n408#1:436,3\n409#1:440\n394#1:421,6\n394#1:427\n408#1:435\n409#1:439\n409#1:441\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f32634a = 8.0f;

    public static final void a(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, @qd.l c cVar) {
        cVar.h(fVar.j5().g(), fVar.j5().i());
    }

    public static final void b(@qd.l c cVar, @qd.l y3 y3Var) {
        if (y3Var instanceof y3.b) {
            y3.b bVar = (y3.b) y3Var;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(bVar.b().t())) << 32) | (((long) Float.floatToRawIntBits(bVar.b().B())) & 4294967295L);
            o0.j jVarB = bVar.b();
            float fX = jVarB.x() - jVarB.t();
            o0.j jVarB2 = bVar.b();
            cVar.f0(jFloatToRawIntBits, (((long) Float.floatToRawIntBits(jVarB2.j() - jVarB2.B())) & 4294967295L) | (Float.floatToRawIntBits(fX) << 32));
            return;
        }
        if (y3Var instanceof y3.a) {
            cVar.c0(((y3.a) y3Var).b());
            return;
        }
        if (!(y3Var instanceof y3.c)) {
            throw new NoWhenBranchMatchedException();
        }
        y3.c cVar2 = (y3.c) y3Var;
        if (cVar2.c() != null) {
            cVar.c0(cVar2.c());
            return;
        }
        o0.l lVarB = cVar2.b();
        cVar.l0((((long) Float.floatToRawIntBits(lVarB.q())) << 32) | (((long) Float.floatToRawIntBits(lVarB.s())) & 4294967295L), (((long) Float.floatToRawIntBits(lVarB.v())) << 32) | (((long) Float.floatToRawIntBits(lVarB.p())) & 4294967295L), Float.intBitsToFloat((int) (lVarB.n() >> 32)));
    }
}