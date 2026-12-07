package androidx.compose.ui.text;

import androidx.compose.ui.graphics.h5;
import androidx.compose.ui.text.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextPainter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a}\u0010\u0018\u001a\u00020\u0017*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019\u001ag\u0010\u001b\u001a\u00020\u0017*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u001a2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u001b\u0010\u001c\u001ae\u0010)\u001a\u00020\u0017*\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\"\u001a\u00020!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b)\u0010*\u001ac\u0010-\u001a\u00020\u0017*\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020+2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\"\u001a\u00020!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b-\u0010.\u001a\u001b\u00100\u001a\u00020\u0017*\u00020/2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b0\u00101\u001a#\u00103\u001a\u000202*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b3\u00104¨\u00065"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "Landroidx/compose/ui/text/o4;", "textMeasurer", "Landroidx/compose/ui/text/f;", "text", "Lo0/g;", "topLeft", "Landroidx/compose/ui/text/v4;", "style", "Landroidx/compose/ui/text/style/z;", "overflow", "", "softWrap", "", "maxLines", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/w0;", "placeholders", "Lo0/n;", "size", "Landroidx/compose/ui/graphics/n1;", "blendMode", "", "b", "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/o4;Landroidx/compose/ui/text/f;JLandroidx/compose/ui/text/v4;IZILjava/util/List;JI)V", "", "f", "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/o4;Ljava/lang/String;JLandroidx/compose/ui/text/v4;IZIJI)V", "Landroidx/compose/ui/text/m4;", "textLayoutResult", "Landroidx/compose/ui/graphics/h2;", "color", "", "alpha", "Landroidx/compose/ui/graphics/h5;", "shadow", "Landroidx/compose/ui/text/style/n;", "textDecoration", "Landroidx/compose/ui/graphics/drawscope/i;", "drawStyle", "h", "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/m4;JJFLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V", "Landroidx/compose/ui/graphics/x1;", "brush", "d", "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/m4;Landroidx/compose/ui/graphics/x1;JFLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V", "Landroidx/compose/ui/graphics/drawscope/j;", "a", "(Landroidx/compose/ui/graphics/drawscope/j;Landroidx/compose/ui/text/m4;)V", "Landroidx/compose/ui/unit/c;", "j", "(Landroidx/compose/ui/graphics/drawscope/f;JJ)J", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPainter.kt\nandroidx/compose/ui/text/TextPainterKt\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 8 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 9 Size.kt\nandroidx/compose/ui/geometry/Size\n*L\n1#1,389:1\n249#2,8:390\n257#2,6:403\n249#2,8:409\n257#2,6:422\n249#2,8:428\n257#2:441\n259#2,4:445\n249#2,8:449\n257#2,6:462\n65#3:398\n69#3:401\n65#3:417\n69#3:420\n65#3:436\n69#3:439\n65#3:457\n69#3:460\n65#3:479\n69#3:495\n60#4:399\n70#4:402\n60#4:418\n70#4:421\n60#4:437\n70#4:440\n60#4:458\n70#4:461\n85#4:469\n90#4:471\n60#4:474\n60#4:477\n60#4:482\n70#4:490\n70#4:493\n70#4:498\n23#5:400\n23#5:419\n23#5:438\n23#5:459\n23#5:475\n23#5:478\n27#5:480\n23#5,5:483\n23#5:491\n23#5:494\n27#5:496\n23#5,5:499\n640#6:442\n646#6:443\n635#6:444\n54#7:468\n59#7:470\n141#8:472\n141#8:488\n57#9:473\n57#9:476\n57#9:481\n61#9:489\n61#9:492\n61#9:497\n*S KotlinDebug\n*F\n+ 1 TextPainter.kt\nandroidx/compose/ui/text/TextPainterKt\n*L\n168#1:390,8\n168#1:403,6\n231#1:409,8\n231#1:422,6\n271#1:428,8\n271#1:441\n271#1:445,4\n331#1:449,8\n331#1:462,6\n169#1:398\n169#1:401\n232#1:417\n232#1:420\n272#1:436\n272#1:439\n332#1:457\n332#1:460\n368#1:479\n380#1:495\n169#1:399\n169#1:402\n232#1:418\n232#1:421\n272#1:437\n272#1:440\n332#1:458\n332#1:461\n355#1:469\n356#1:471\n365#1:474\n368#1:477\n370#1:482\n377#1:490\n380#1:493\n382#1:498\n169#1:400\n232#1:419\n272#1:438\n332#1:459\n365#1:475\n368#1:478\n368#1:480\n370#1:483,5\n377#1:491\n380#1:494\n380#1:496\n382#1:499,5\n278#1:442\n291#1:443\n291#1:444\n355#1:468\n356#1:470\n365#1:472\n377#1:488\n365#1:473\n368#1:476\n370#1:481\n377#1:489\n380#1:492\n382#1:497\n*E\n"})
public final class s4 {
    private static final void a(androidx.compose.ui.graphics.drawscope.j jVar, m4 m4Var) {
        if (m4Var.i()) {
            int iH = m4Var.l().h();
            androidx.compose.ui.text.style.z.f37097b.getClass();
            if (iH == androidx.compose.ui.text.style.z.f37100e) {
                return;
            }
            androidx.compose.ui.graphics.drawscope.j.l(jVar, 0.0f, 0.0f, (int) (m4Var.C() >> 32), (int) (m4Var.C() & 4294967295L), 0, 16, null);
        }
    }

    public static final void b(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, @qd.l o4 o4Var, @qd.l f fVar2, long j10, @qd.l v4 v4Var, int i10, boolean z10, int i11, @qd.l List<f.e<w0>> list, long j11, int i12) {
        m4 m4VarD = o4.d(o4Var, fVar2, v4Var, i10, z10, i11, list, j(fVar, j11, j10), fVar.getLayoutDirection(), fVar, null, false, 1536, null);
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            androidx.compose.ui.graphics.drawscope.j jVarJ = dVarJ5.j();
            jVarJ.c(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
            a(jVarJ, m4VarD);
            g0.P(m4VarD.x(), fVar.j5().g(), 0L, null, null, null, i12, 30, null);
        } finally {
            androidx.compose.animation.f1.a(dVarJ5, jE);
        }
    }

    public static void c(androidx.compose.ui.graphics.drawscope.f fVar, o4 o4Var, f fVar2, long j10, v4 v4Var, int i10, boolean z10, int i11, List list, long j11, int i12, int i13, Object obj) {
        long j12;
        v4 v4Var2;
        int i14;
        long j13;
        if ((i13 & 4) != 0) {
            o0.g.f114490b.getClass();
            j12 = o0.g.f114491c;
        } else {
            j12 = j10;
        }
        if ((i13 & 8) != 0) {
            v4.f37127d.getClass();
            v4Var2 = v4.f37129f;
        } else {
            v4Var2 = v4Var;
        }
        if ((i13 & 16) != 0) {
            androidx.compose.ui.text.style.z.f37097b.getClass();
            i14 = androidx.compose.ui.text.style.z.f37098c;
        } else {
            i14 = i10;
        }
        boolean z11 = (i13 & 32) != 0 ? true : z10;
        int i15 = (i13 & 64) != 0 ? Integer.MAX_VALUE : i11;
        List list2 = (i13 & 128) != 0 ? EmptyList.f107855a : list;
        if ((i13 & 256) != 0) {
            o0.n.f114514b.getClass();
            j13 = o0.n.f114516d;
        } else {
            j13 = j11;
        }
        b(fVar, o4Var, fVar2, j12, v4Var2, i14, z11, i15, list2, j13, (i13 & 512) != 0 ? androidx.compose.ui.graphics.drawscope.f.R.a() : i12);
    }

    public static final void d(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, @qd.l m4 m4Var, @qd.l androidx.compose.ui.graphics.x1 x1Var, long j10, float f10, @qd.m h5 h5Var, @qd.m androidx.compose.ui.text.style.n nVar, @qd.m androidx.compose.ui.graphics.drawscope.i iVar, int i10) {
        h5 h5VarN = h5Var == null ? m4Var.l().m().N() : h5Var;
        androidx.compose.ui.text.style.n nVarS = nVar == null ? m4Var.l().m().S() : nVar;
        androidx.compose.ui.graphics.drawscope.i iVarU = iVar == null ? m4Var.l().m().u() : iVar;
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            androidx.compose.ui.graphics.drawscope.j jVarJ = dVarJ5.j();
            jVarJ.c(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (4294967295L & j10)));
            a(jVarJ, m4Var);
            g0 g0VarX = m4Var.x();
            androidx.compose.ui.graphics.z1 z1VarG = fVar.j5().g();
            float fP = !Float.isNaN(f10) ? f10 : m4Var.l().m().p();
            g0VarX.getClass();
            androidx.compose.ui.text.platform.e.a(g0VarX, z1VarG, x1Var, fP, h5VarN, nVarS, iVarU, i10);
        } finally {
            androidx.compose.animation.f1.a(dVarJ5, jE);
        }
    }

    public static void e(androidx.compose.ui.graphics.drawscope.f fVar, m4 m4Var, androidx.compose.ui.graphics.x1 x1Var, long j10, float f10, h5 h5Var, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.graphics.drawscope.i iVar, int i10, int i11, Object obj) {
        long j11;
        if ((i11 & 4) != 0) {
            o0.g.f114490b.getClass();
            j11 = o0.g.f114491c;
        } else {
            j11 = j10;
        }
        d(fVar, m4Var, x1Var, j11, (i11 & 8) != 0 ? Float.NaN : f10, (i11 & 16) != 0 ? null : h5Var, (i11 & 32) != 0 ? null : nVar, (i11 & 64) != 0 ? null : iVar, (i11 & 128) != 0 ? androidx.compose.ui.graphics.drawscope.f.R.a() : i10);
    }

    public static final void f(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, @qd.l o4 o4Var, @qd.l String str, long j10, @qd.l v4 v4Var, int i10, boolean z10, int i11, long j11, int i12) {
        m4 m4VarD = o4.d(o4Var, new f(str, null, 2, null), v4Var, i10, z10, i11, null, j(fVar, j11, j10), fVar.getLayoutDirection(), fVar, null, false, 1568, null);
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            androidx.compose.ui.graphics.drawscope.j jVarJ = dVarJ5.j();
            jVarJ.c(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
            a(jVarJ, m4VarD);
            g0.P(m4VarD.x(), fVar.j5().g(), 0L, null, null, null, i12, 30, null);
        } finally {
            androidx.compose.animation.f1.a(dVarJ5, jE);
        }
    }

    public static void g(androidx.compose.ui.graphics.drawscope.f fVar, o4 o4Var, String str, long j10, v4 v4Var, int i10, boolean z10, int i11, long j11, int i12, int i13, Object obj) {
        long j12;
        v4 v4Var2;
        int i14;
        long j13;
        if ((i13 & 4) != 0) {
            o0.g.f114490b.getClass();
            j12 = o0.g.f114491c;
        } else {
            j12 = j10;
        }
        if ((i13 & 8) != 0) {
            v4.f37127d.getClass();
            v4Var2 = v4.f37129f;
        } else {
            v4Var2 = v4Var;
        }
        if ((i13 & 16) != 0) {
            androidx.compose.ui.text.style.z.f37097b.getClass();
            i14 = androidx.compose.ui.text.style.z.f37098c;
        } else {
            i14 = i10;
        }
        boolean z11 = (i13 & 32) != 0 ? true : z10;
        int i15 = (i13 & 64) != 0 ? Integer.MAX_VALUE : i11;
        if ((i13 & 128) != 0) {
            o0.n.f114514b.getClass();
            j13 = o0.n.f114516d;
        } else {
            j13 = j11;
        }
        f(fVar, o4Var, str, j12, v4Var2, i14, z11, i15, j13, (i13 & 256) != 0 ? androidx.compose.ui.graphics.drawscope.f.R.a() : i12);
    }

    public static final void h(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, @qd.l m4 m4Var, long j10, long j11, float f10, @qd.m h5 h5Var, @qd.m androidx.compose.ui.text.style.n nVar, @qd.m androidx.compose.ui.graphics.drawscope.i iVar, int i10) {
        h5 h5VarN = h5Var == null ? m4Var.l().m().N() : h5Var;
        androidx.compose.ui.text.style.n nVarS = nVar == null ? m4Var.l().m().S() : nVar;
        androidx.compose.ui.graphics.drawscope.i iVarU = iVar == null ? m4Var.l().m().u() : iVar;
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            androidx.compose.ui.graphics.drawscope.j jVarJ = dVarJ5.j();
            jVarJ.c(Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (4294967295L & j11)));
            a(jVarJ, m4Var);
            androidx.compose.ui.graphics.x1 x1VarS = m4Var.l().m().s();
            if (x1VarS == null || j10 != 16) {
                g0 g0VarX = m4Var.x();
                androidx.compose.ui.graphics.z1 z1VarG = fVar.j5().g();
                if (j10 == 16) {
                    j10 = m4Var.l().m().t();
                }
                g0VarX.O(z1VarG, androidx.compose.ui.text.style.q.c(j10, f10), h5VarN, nVarS, iVarU, i10);
            } else {
                g0 g0VarX2 = m4Var.x();
                androidx.compose.ui.graphics.z1 z1VarG2 = fVar.j5().g();
                float fP = !Float.isNaN(f10) ? f10 : m4Var.l().m().p();
                g0VarX2.getClass();
                androidx.compose.ui.text.platform.e.a(g0VarX2, z1VarG2, x1VarS, fP, h5VarN, nVarS, iVarU, i10);
            }
            androidx.compose.animation.f1.a(dVarJ5, jE);
        } catch (Throwable th) {
            androidx.compose.animation.f1.a(dVarJ5, jE);
            throw th;
        }
    }

    public static void i(androidx.compose.ui.graphics.drawscope.f fVar, m4 m4Var, long j10, long j11, float f10, h5 h5Var, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.graphics.drawscope.i iVar, int i10, int i11, Object obj) {
        long j12;
        long j13;
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j12 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j12 = j10;
        }
        if ((i11 & 4) != 0) {
            o0.g.f114490b.getClass();
            j13 = o0.g.f114491c;
        } else {
            j13 = j11;
        }
        h(fVar, m4Var, j12, j13, (i11 & 8) != 0 ? Float.NaN : f10, (i11 & 16) != 0 ? null : h5Var, (i11 & 32) != 0 ? null : nVar, (i11 & 64) == 0 ? iVar : null, (i11 & 128) != 0 ? androidx.compose.ui.graphics.drawscope.f.R.a() : i10);
    }

    private static final long j(androidx.compose.ui.graphics.drawscope.f fVar, long j10, long j11) {
        int i10;
        int iRound;
        int iRound2;
        int iRound3 = 0;
        if (j10 == o0.d.f114479d || Float.isNaN(Float.intBitsToFloat((int) (j10 >> 32)))) {
            int iRound4 = Math.round((float) Math.ceil(Float.intBitsToFloat((int) (fVar.e() >> 32)) - Float.intBitsToFloat((int) (j11 >> 32))));
            if (iRound4 < 0) {
                iRound4 = 0;
            }
            i10 = iRound4;
            iRound = 0;
        } else {
            iRound = Math.round((float) Math.ceil(Float.intBitsToFloat((int) (j10 >> 32))));
            i10 = iRound;
        }
        if (j10 == o0.d.f114479d || Float.isNaN(Float.intBitsToFloat((int) (j10 & 4294967295L)))) {
            iRound2 = Math.round((float) Math.ceil(Float.intBitsToFloat((int) (fVar.e() & 4294967295L)) - Float.intBitsToFloat((int) (j11 & 4294967295L))));
            if (iRound2 < 0) {
            }
            return androidx.compose.ui.unit.d.a(iRound, i10, iRound3, iRound2);
        }
        iRound3 = Math.round((float) Math.ceil(Float.intBitsToFloat((int) (j10 & 4294967295L))));
        iRound2 = iRound3;
        return androidx.compose.ui.unit.d.a(iRound, i10, iRound3, iRound2);
    }
}