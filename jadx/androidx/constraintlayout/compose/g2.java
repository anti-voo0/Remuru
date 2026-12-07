package androidx.constraintlayout.compose;

import android.graphics.Matrix;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.e4;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MotionMeasurer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J8\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J,\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018Jb\u0010\"\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0016H\u0002ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J;\u0010,\u001a\u00020\u000f2\n\u0010&\u001a\u00060$j\u0002`%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010 \u001a\u00020)2\u0006\u0010+\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010-J;\u00105\u001a\u00020\u000f*\u00020.2\u0006\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u00020\u001f2\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u00020\u00162\u0006\u00104\u001a\u00020\u0016H\u0002¢\u0006\u0004\b5\u00106JF\u0010<\u001a\u00020\u000f*\u00020.2\u0006\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u00020\u001f2\u0006\u00102\u001a\u0002012\u0006\u00107\u001a\u0002012\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:H\u0002ø\u0001\u0000¢\u0006\u0004\b<\u0010=J.\u0010?\u001a\u00020\u000f*\u00020.2\u0006\u0010>\u001a\u0002012\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:H\u0002ø\u0001\u0000¢\u0006\u0004\b?\u0010@J|\u0010F\u001a\u00020E2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020B0A2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010D\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014ø\u0001\u0000¢\u0006\u0004\bF\u0010GJ\u0019\u0010H\u001a\u00020\u000f2\n\u0010&\u001a\u00060$j\u0002`%¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u000fH\u0016¢\u0006\u0004\bJ\u0010KJ/\u0010N\u001a\u00020\u000f*\u00020.2\b\b\u0002\u0010L\u001a\u00020\u00162\b\b\u0002\u0010M\u001a\u00020\u00162\b\b\u0002\u00104\u001a\u00020\u0016¢\u0006\u0004\bN\u0010OJ+\u0010S\u001a\u00020:2\u0006\u0010Q\u001a\u00020P2\u0006\u0010R\u001a\u00020P2\u0006\u0010 \u001a\u00020\u001fø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bS\u0010TJ%\u0010U\u001a\u00020\u001f2\u0006\u0010Q\u001a\u00020P2\u0006\u0010R\u001a\u00020P2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\bU\u0010VJ\r\u0010W\u001a\u00020\u000f¢\u0006\u0004\bW\u0010KJ5\u0010Z\u001a\u00020\u000f2\u0006\u0010X\u001a\u00020\b2\u0006\u0010Y\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\bZ\u0010[R\u0014\u0010^\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010`\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010HR\u0017\u0010\u001e\u001a\u00020a8\u0006¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u001e\u0010h\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bf\u0010g\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006i"}, d2 = {"Landroidx/constraintlayout/compose/g2;", "Landroidx/constraintlayout/compose/s1;", "Landroidx/compose/ui/unit/e;", "density", "<init>", "(Landroidx/compose/ui/unit/e;)V", "", "optimizationLevel", "Landroidx/constraintlayout/compose/a0;", "constraintSet", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "", "K", "(ILandroidx/constraintlayout/compose/a0;Ljava/util/List;J)V", "Landroidx/constraintlayout/compose/o;", "source", "Landroidx/constraintlayout/compose/s2;", "invalidateOnConstraintsCallback", "", "L", "(JLandroidx/constraintlayout/compose/o;Landroidx/constraintlayout/compose/s2;)Z", "Landroidx/compose/ui/unit/x;", "layoutDirection", "constraintSetStart", "constraintSetEnd", "Landroidx/constraintlayout/compose/f3;", "transition", "", "progress", "remeasure", "N", "(JLandroidx/compose/ui/unit/x;Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/f3;Ljava/util/List;IFZ)V", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "json", "", "location", "", "types", "count", "E", "(Ljava/lang/StringBuilder;[F[I[II)V", "Landroidx/compose/ui/graphics/drawscope/f;", "parentWidth", "parentHeight", "Landroidx/constraintlayout/core/state/v;", "startFrame", "drawPath", "drawKeyPositions", "D", "(Landroidx/compose/ui/graphics/drawscope/f;FFLandroidx/constraintlayout/core/state/v;ZZ)V", "endFrame", "Landroidx/compose/ui/graphics/e4;", "pathEffect", "Landroidx/compose/ui/graphics/h2;", "color", "C", "(Landroidx/compose/ui/graphics/drawscope/f;FFLandroidx/constraintlayout/core/state/v;Landroidx/constraintlayout/core/state/v;Landroidx/compose/ui/graphics/e4;J)V", "frame", "B", "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/constraintlayout/core/state/v;Landroidx/compose/ui/graphics/e4;J)V", "", "Landroidx/compose/ui/layout/t2;", "placeableMap", "compositionSource", "Landroidx/compose/ui/unit/v;", "M", "(JLandroidx/compose/ui/unit/x;Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/f3;Ljava/util/List;Ljava/util/Map;IFLandroidx/constraintlayout/compose/o;Landroidx/constraintlayout/compose/s2;)J", "F", "(Ljava/lang/StringBuilder;)V", "f", "()V", "drawBounds", "drawPaths", "z", "(Landroidx/compose/ui/graphics/drawscope/f;ZZZ)V", "", "id", "name", "G", "(Ljava/lang/String;Ljava/lang/String;F)J", "H", "(Ljava/lang/String;Ljava/lang/String;F)F", "y", "start", "end", "J", "(Landroidx/constraintlayout/compose/a0;Landroidx/constraintlayout/compose/a0;Landroidx/compose/ui/unit/x;Landroidx/constraintlayout/compose/f3;F)V", "l", "Z", "DEBUG", "m", "lastProgressInInterpolation", "Landroidx/constraintlayout/core/state/t;", "n", "Landroidx/constraintlayout/core/state/t;", "I", "()Landroidx/constraintlayout/core/state/t;", "o", "Landroidx/compose/ui/unit/c;", "oldConstraints", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@s0
@SourceDebugExtension({"SMAP\nMotionMeasurer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionMeasurer.kt\nandroidx/constraintlayout/compose/MotionMeasurer\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,581:1\n33#2,6:582\n33#2,6:588\n33#2,6:594\n33#2,6:600\n33#2,4:606\n38#2:617\n128#3,7:610\n1#4:618\n169#5:619\n*S KotlinDebug\n*F\n+ 1 MotionMeasurer.kt\nandroidx/constraintlayout/compose/MotionMeasurer\n*L\n63#1:582,6\n69#1:588,6\n224#1:594,6\n289#1:600,6\n330#1:606,4\n330#1:617\n337#1:610,7\n48#1:619\n*E\n"})
public final class g2 extends s1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f38017p = 8;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f38018l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f38019m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final androidx.constraintlayout.core.state.t f38020n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.c f38021o;

    public g2(@qd.l final androidx.compose.ui.unit.e eVar) {
        super(eVar);
        this.f38020n = new androidx.constraintlayout.core.state.t(new androidx.constraintlayout.core.state.d() { // from class: androidx.constraintlayout.compose.f2
            @Override // androidx.constraintlayout.core.state.d
            public final float a(float f10) {
                return eVar.va(f10);
            }
        });
    }

    public static /* synthetic */ void A(g2 g2Var, androidx.compose.ui.graphics.drawscope.f fVar, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        if ((i10 & 4) != 0) {
            z12 = true;
        }
        g2Var.z(fVar, z10, z11, z12);
    }

    private final void B(androidx.compose.ui.graphics.drawscope.f fVar, androidx.constraintlayout.core.state.v vVar, e4 e4Var, long j10) {
        if (vVar.q()) {
            androidx.compose.ui.graphics.drawscope.f.e5(fVar, j10, o0.h.a(vVar.f39777b, vVar.f39778c), o0.o.a(vVar.H(), vVar.n()), 0.0f, new androidx.compose.ui.graphics.drawscope.n(3.0f, 0.0f, 0, 0, e4Var, 14, null), null, 0, 104, null);
            return;
        }
        Matrix matrix = new Matrix();
        if (!Float.isNaN(vVar.f39785j)) {
            matrix.preRotate(vVar.f39785j, vVar.e(), vVar.f());
        }
        matrix.preScale(Float.isNaN(vVar.f39789n) ? 1.0f : vVar.f39789n, Float.isNaN(vVar.f39790o) ? 1.0f : vVar.f39790o, vVar.e(), vVar.f());
        float f10 = vVar.f39777b;
        float f11 = vVar.f39778c;
        float f12 = vVar.f39779d;
        float f13 = vVar.f39780e;
        float[] fArr = {f10, f11, f12, f11, f12, f13, f10, f13};
        matrix.mapPoints(fArr);
        androidx.compose.ui.graphics.drawscope.f.Y2(fVar, j10, o0.h.a(fArr[0], fArr[1]), o0.h.a(fArr[2], fArr[3]), 3.0f, 0, e4Var, 0.0f, null, 0, 464, null);
        androidx.compose.ui.graphics.drawscope.f.Y2(fVar, j10, o0.h.a(fArr[2], fArr[3]), o0.h.a(fArr[4], fArr[5]), 3.0f, 0, e4Var, 0.0f, null, 0, 464, null);
        androidx.compose.ui.graphics.drawscope.f.Y2(fVar, j10, o0.h.a(fArr[4], fArr[5]), o0.h.a(fArr[6], fArr[7]), 3.0f, 0, e4Var, 0.0f, null, 0, 464, null);
        androidx.compose.ui.graphics.drawscope.f.Y2(fVar, j10, o0.h.a(fArr[6], fArr[7]), o0.h.a(fArr[0], fArr[1]), 3.0f, 0, e4Var, 0.0f, null, 0, 464, null);
    }

    private final void C(androidx.compose.ui.graphics.drawscope.f fVar, float f10, float f11, androidx.constraintlayout.core.state.v vVar, androidx.constraintlayout.core.state.v vVar2, e4 e4Var, long j10) {
        B(fVar, vVar, e4Var, j10);
        B(fVar, vVar2, e4Var, j10);
        int iO = this.f38020n.O(vVar);
        new h2(23.0f).b(androidx.compose.ui.graphics.h0.e(fVar.j5().g()), this.f38020n.N(vVar.f39776a.f40023o), 1000, 1, (int) f10, (int) f11);
        if (iO == 0) {
            return;
        }
        float[] fArr = new float[iO];
        float[] fArr2 = new float[iO];
        float[] fArr3 = new float[iO];
        this.f38020n.A(vVar, fArr, fArr2, fArr3);
        int i10 = 1;
        int i11 = iO - 1;
        if (i11 < 0) {
            return;
        }
        int i12 = 0;
        while (true) {
            float f12 = fArr3[i12] / 100.0f;
            float f13 = i10 - f12;
            float fH = (vVar2.H() * f12) + (vVar.H() * f13);
            float f14 = (fH / 2.0f) + (fArr[i12] * f10);
            float fN = (((f12 * vVar2.n()) + (f13 * vVar.n())) / 2.0f) + (fArr2[i12] * f11);
            d4 d4VarA = androidx.compose.ui.graphics.c1.a();
            androidx.compose.ui.graphics.v0 v0Var = (androidx.compose.ui.graphics.v0) d4VarA;
            v0Var.E(f14 - 20.0f, fN);
            v0Var.I(f14, fN + 20.0f);
            v0Var.I(f14 + 20.0f, fN);
            v0Var.I(f14, fN - 20.0f);
            v0Var.close();
            int i13 = i12;
            androidx.compose.ui.graphics.drawscope.f.m2(fVar, d4VarA, j10, 1.0f, new androidx.compose.ui.graphics.drawscope.n(3.0f, 0.0f, 0, 0, null, 30, null), null, 0, 48, null);
            if (i13 == i11) {
                return;
            }
            i12 = i13 + 1;
            i10 = 1;
        }
    }

    private final void D(androidx.compose.ui.graphics.drawscope.f fVar, float f10, float f11, androidx.constraintlayout.core.state.v vVar, boolean z10, boolean z11) {
        new h2(23.0f).a(androidx.compose.ui.graphics.h0.e(fVar.j5().g()), this.f38020n.N(vVar.f39776a.f40023o), 1000, (int) f10, (int) f11, z10, z11);
    }

    private final void E(StringBuilder sb2, float[] fArr, int[] iArr, int[] iArr2, int i10) {
        if (i10 == 0) {
            return;
        }
        sb2.append("keyTypes : [");
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append(" " + iArr[i11] + StringUtil.COMMA);
        }
        sb2.append("],\n");
        sb2.append("keyPos : [");
        int i12 = i10 * 2;
        for (int i13 = 0; i13 < i12; i13++) {
            sb2.append(" " + fArr[i13] + StringUtil.COMMA);
        }
        sb2.append("],\n ");
        sb2.append("keyFrames : [");
        for (int i14 = 0; i14 < i10; i14++) {
            sb2.append(" " + iArr2[i14] + StringUtil.COMMA);
        }
        sb2.append("],\n ");
    }

    private final void K(int i10, a0 a0Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
        String string;
        Object objA;
        o().D();
        a0Var.a(o(), list);
        u.w(o(), list);
        o().a(n());
        ArrayList<androidx.constraintlayout.core.widgets.e> arrayListM2 = n().m2();
        int size = arrayListM2.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayListM2.get(i11).g1(true);
        }
        e(j10);
        n().b3();
        if (this.f38018l) {
            n().k1("ConstraintLayout");
            ArrayList<androidx.constraintlayout.core.widgets.e> arrayListM22 = n().m2();
            int size2 = arrayListM22.size();
            for (int i12 = 0; i12 < size2; i12++) {
                androidx.constraintlayout.core.widgets.e eVar = arrayListM22.get(i12);
                Object objW = eVar.w();
                androidx.compose.ui.layout.e1 e1Var = objW instanceof androidx.compose.ui.layout.e1 ? (androidx.compose.ui.layout.e1) objW : null;
                if (e1Var == null || (objA = androidx.compose.ui.layout.n0.a(e1Var)) == null || (string = objA.toString()) == null) {
                    string = "NOTAG";
                }
                eVar.k1(string);
            }
        }
        n().W2(i10);
        n().R2(0, 0, 0, 0, 0, 0, 0, 0, 0);
    }

    private final boolean L(long j10, o oVar, s2 s2Var) {
        if (this.f38020n.Y() || i().isEmpty()) {
            return true;
        }
        androidx.compose.ui.unit.c cVar = this.f38021o;
        if (cVar != null && s2Var != null) {
            Intrinsics.m(cVar);
            if (s2Var.a(cVar.x(), j10)) {
                return true;
            }
        } else if ((androidx.compose.ui.unit.c.l(j10) && !o().E(androidx.compose.ui.unit.c.o(j10))) || (androidx.compose.ui.unit.c.n(j10) && !o().F(androidx.compose.ui.unit.c.p(j10)))) {
            return true;
        }
        return oVar == o.Content;
    }

    private final void N(long j10, androidx.compose.ui.unit.x xVar, a0 a0Var, a0 a0Var2, f3 f3Var, List<? extends androidx.compose.ui.layout.e1> list, int i10, float f10, boolean z10) {
        androidx.constraintlayout.core.state.v vVarG;
        androidx.constraintlayout.core.state.e eVarS;
        androidx.constraintlayout.core.state.e eVarS2;
        this.f38019m = f10;
        int i11 = 0;
        if (z10) {
            this.f38020n.w();
            t();
            x2 x2VarO = o();
            if (androidx.compose.ui.unit.c.n(j10)) {
                eVarS = androidx.constraintlayout.core.state.e.k(androidx.compose.ui.unit.c.p(j10));
            } else {
                eVarS = androidx.constraintlayout.core.state.e.s();
                eVarS.z(androidx.compose.ui.unit.c.r(j10));
            }
            x2VarO.L(eVarS);
            x2 x2VarO2 = o();
            if (androidx.compose.ui.unit.c.l(j10)) {
                eVarS2 = androidx.constraintlayout.core.state.e.k(androidx.compose.ui.unit.c.o(j10));
            } else {
                eVarS2 = androidx.constraintlayout.core.state.e.s();
                eVarS2.z(androidx.compose.ui.unit.c.q(j10));
            }
            x2VarO2.H(eVarS2);
            o().Y(j10);
            o().J(xVar == androidx.compose.ui.unit.x.Rtl);
            K(i10, a0Var, list, j10);
            this.f38020n.e0(n(), 0);
            K(i10, a0Var2, list, j10);
            this.f38020n.e0(n(), 1);
            if (f3Var != null) {
                f3Var.e(this.f38020n);
            }
        } else {
            u.w(o(), list);
        }
        this.f38020n.X(n().m0(), n().D(), f10);
        n().d2(this.f38020n.J());
        n().z1(this.f38020n.I());
        ArrayList<androidx.constraintlayout.core.widgets.e> arrayListM2 = n().m2();
        int size = arrayListM2.size();
        while (true) {
            if (i11 >= size) {
                break;
            }
            androidx.constraintlayout.core.widgets.e eVar = arrayListM2.get(i11);
            Object objW = eVar.w();
            androidx.compose.ui.layout.e1 e1Var = objW instanceof androidx.compose.ui.layout.e1 ? (androidx.compose.ui.layout.e1) objW : null;
            if (e1Var != null && (vVarG = this.f38020n.G(eVar)) != null) {
                m().put(e1Var, e1Var.Z0(androidx.compose.ui.unit.c.f37204b.c(vVarG.H(), vVarG.n())));
                i().put(t1.a(e1Var), vVarG);
            }
            i11++;
        }
        o1 o1VarL = l();
        if ((o1VarL != null ? o1VarL.t() : null) == n1.BOUNDS) {
            f();
        }
    }

    private static final float O(androidx.compose.ui.unit.e eVar, float f10) {
        return eVar.va(f10);
    }

    public static float x(androidx.compose.ui.unit.e eVar, float f10) {
        return eVar.va(f10);
    }

    public final void F(@qd.l StringBuilder sb2) {
        sb2.append("  root: {");
        sb2.append("interpolated: { left:  0,");
        sb2.append("  top:  0,");
        sb2.append("  right:   " + n().m0() + " ,");
        sb2.append("  bottom:  " + n().D() + " ,");
        sb2.append(" } }");
    }

    public final long G(@qd.l String str, @qd.l String str2, float f10) {
        if (!this.f38020n.x(str)) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            return androidx.compose.ui.graphics.h2.k();
        }
        this.f38020n.X(n().m0(), n().D(), f10);
        androidx.constraintlayout.core.state.v vVarH = this.f38020n.H(str);
        if (vVarH.g(str2)) {
            return androidx.compose.ui.graphics.j2.b(vVarH.j(str2));
        }
        androidx.compose.ui.graphics.h2.f32494b.getClass();
        return androidx.compose.ui.graphics.h2.k();
    }

    public final float H(@qd.l String str, @qd.l String str2, float f10) {
        if (!this.f38020n.x(str)) {
            return Float.NaN;
        }
        this.f38020n.X(n().m0(), n().D(), f10);
        return this.f38020n.H(str).k(str2);
    }

    @qd.l
    public final androidx.constraintlayout.core.state.t I() {
        return this.f38020n;
    }

    public final void J(@qd.l a0 a0Var, @qd.l a0 a0Var2, @qd.l androidx.compose.ui.unit.x xVar, @qd.l f3 f3Var, float f10) {
        y();
        o().J(xVar == androidx.compose.ui.unit.x.Rtl);
        x2 x2VarO = o();
        EmptyList emptyList = EmptyList.f107855a;
        a0Var.a(x2VarO, emptyList);
        a0Var.s(this.f38020n, 0);
        o().a(n());
        this.f38020n.e0(n(), 0);
        a0Var.a(o(), emptyList);
        a0Var2.s(this.f38020n, 1);
        o().a(n());
        this.f38020n.e0(n(), 1);
        this.f38020n.X(0, 0, f10);
        f3Var.d(this.f38020n);
    }

    public final long M(long j10, @qd.l androidx.compose.ui.unit.x xVar, @qd.l a0 a0Var, @qd.l a0 a0Var2, @qd.l f3 f3Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list, @qd.l Map<androidx.compose.ui.layout.e1, androidx.compose.ui.layout.t2> map, int i10, float f10, @qd.l o oVar, @qd.m s2 s2Var) {
        long j11;
        g2 g2Var;
        o1 o1VarL;
        o1 o1VarL2;
        w(map);
        boolean zL = L(j10, oVar, s2Var);
        if (this.f38019m != f10 || ((((o1VarL = l()) == null || o1VarL.z() != Integer.MIN_VALUE) && ((o1VarL2 = l()) == null || o1VarL2.q() != Integer.MIN_VALUE)) || zL)) {
            j11 = j10;
            g2Var = this;
            g2Var.N(j11, xVar, a0Var, a0Var2, f3Var, list, i10, f10, zL);
        } else {
            j11 = j10;
            g2Var = this;
        }
        g2Var.f38021o = androidx.compose.ui.unit.c.a(j11);
        return androidx.compose.ui.unit.w.a(n().m0(), n().D());
    }

    @Override // androidx.constraintlayout.compose.s1
    public void f() {
        g2 g2Var = this;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{ ");
        g2Var.F(sb2);
        int[] iArr = new int[50];
        int[] iArr2 = new int[50];
        float[] fArr = new float[100];
        ArrayList<androidx.constraintlayout.core.widgets.e> arrayListM2 = g2Var.n().m2();
        int size = arrayListM2.size();
        int i10 = 0;
        while (i10 < size) {
            androidx.constraintlayout.core.widgets.e eVar = arrayListM2.get(i10);
            androidx.constraintlayout.core.state.v vVarR = g2Var.f38020n.R(eVar.f40023o);
            androidx.constraintlayout.core.state.v vVarF = g2Var.f38020n.F(eVar.f40023o);
            androidx.constraintlayout.core.state.v vVarH = g2Var.f38020n.H(eVar.f40023o);
            float[] fArrP = g2Var.f38020n.P(eVar.f40023o);
            int iM = g2Var.f38020n.M(eVar.f40023o, fArr, iArr, iArr2);
            sb2.append(" " + eVar.f40023o + ": {");
            sb2.append(" interpolated : ");
            vVarH.v(sb2, true);
            sb2.append(", start : ");
            vVarR.u(sb2);
            sb2.append(", end : ");
            vVarF.u(sb2);
            g2Var.E(sb2, fArr, iArr, iArr2, iM);
            sb2.append(" path : [");
            for (float f10 : fArrP) {
                sb2.append(" " + f10 + " ,");
            }
            sb2.append(" ] ");
            sb2.append("}, ");
            i10++;
            g2Var = this;
        }
        sb2.append(" }");
        o1 o1VarL = l();
        if (o1VarL != null) {
            o1VarL.e(sb2.toString());
        }
    }

    public final void y() {
        this.f38020n.w();
        i().clear();
    }

    public final void z(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, boolean z10, boolean z11, boolean z12) {
        androidx.constraintlayout.core.state.v vVar;
        e4 e4Var;
        e4.f32445a.getClass();
        e4 e4VarC = androidx.compose.ui.graphics.x0.c(new float[]{10.0f, 10.0f}, 0.0f);
        ArrayList<androidx.constraintlayout.core.widgets.e> arrayListM2 = n().m2();
        int size = arrayListM2.size();
        int i10 = 0;
        while (i10 < size) {
            androidx.constraintlayout.core.widgets.e eVar = arrayListM2.get(i10);
            androidx.constraintlayout.core.state.v vVarQ = this.f38020n.Q(eVar);
            androidx.constraintlayout.core.state.v vVarE = this.f38020n.E(eVar);
            if (z10) {
                androidx.compose.ui.graphics.h2.f32494b.getClass();
                B(fVar, vVarQ, e4VarC, androidx.compose.ui.graphics.h2.b());
                B(fVar, vVarE, e4VarC, androidx.compose.ui.graphics.h2.b());
                fVar.j5().j().c(2.0f, 2.0f);
                try {
                    B(fVar, vVarQ, e4VarC, androidx.compose.ui.graphics.h2.l());
                    vVar = vVarQ;
                    B(fVar, vVarE, e4VarC, androidx.compose.ui.graphics.h2.l());
                    e4Var = e4VarC;
                } finally {
                    fVar.j5().j().c(-2.0f, -2.0f);
                }
            } else {
                vVar = vVarQ;
                e4Var = e4VarC;
            }
            D(fVar, o0.n.t(fVar.e()), o0.n.m(fVar.e()), vVar, z11, z12);
            i10++;
            e4VarC = e4Var;
        }
    }
}