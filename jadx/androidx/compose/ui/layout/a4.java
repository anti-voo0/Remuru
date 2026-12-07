package androidx.compose.ui.layout;

import android.graphics.Rect;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.layout.x3;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WindowInsetsRulers.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a3\u0010\u0017\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001c\u001a\u00020\u00198\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\"\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001e\"\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010!¨\u0006#"}, d2 = {"Landroidx/compose/ui/layout/f3;", "Landroidx/compose/ui/layout/w3;", "rulerProvider", "", "e", "(Landroidx/compose/ui/layout/f3;Landroidx/compose/ui/layout/w3;)V", "Landroidx/compose/ui/layout/t2$a;", "placementScope", "", "Landroidx/compose/ui/layout/x2;", "b", "(Landroidx/compose/ui/layout/t2$a;)Ljava/util/List;", "Landroidx/compose/ui/layout/x3;", "windowInsetsRulers", "Landroidx/compose/ui/layout/v3;", "c", "(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/x3;)Landroidx/compose/ui/layout/v3;", "rulers", "Landroidx/compose/ui/layout/r3;", "insets", "", "width", "height", "d", "(Landroidx/compose/ui/layout/f3;Landroidx/compose/ui/layout/x2;JII)V", "", "a", "Ljava/lang/String;", "RulerKey", "Landroidx/collection/q0;", "Landroidx/collection/q0;", "WindowInsetsTypeMap", "", "[Landroidx/compose/ui/layout/x3;", "AnimatableInsetsRulers", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsetsRulers.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsRulers.android.kt\nandroidx/compose/ui/layout/WindowInsetsRulers_androidKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 ObjectList.kt\nandroidx/collection/ObjectList\n+ 6 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 7 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n+ 8 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 9 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 10 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 11 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 12 ValueInsets.android.kt\nandroidx/compose/ui/layout/ValueInsets\n*L\n1#1,477:1\n61#2:478\n54#2:479\n63#2:481\n59#2:482\n85#3:480\n90#3:483\n13472#4,2:484\n301#5,6:486\n147#6:492\n147#6:557\n125#7:493\n114#7,5:494\n119#7,8:549\n125#7:558\n114#7,5:559\n119#7,8:614\n573#8:499\n586#8,12:500\n602#8,2:513\n604#8,8:518\n612#8,9:529\n621#8,8:541\n573#8:564\n586#8,12:565\n602#8,2:578\n604#8,8:583\n612#8,9:594\n621#8,8:606\n247#9:512\n247#9:577\n240#10,3:515\n243#10,3:538\n240#10,3:580\n243#10,3:603\n1107#11:526\n1085#11,2:527\n1107#11:591\n1085#11,2:592\n28#12:622\n31#12:623\n34#12:624\n37#12:625\n*S KotlinDebug\n*F\n+ 1 WindowInsetsRulers.android.kt\nandroidx/compose/ui/layout/WindowInsetsRulers_androidKt\n*L\n87#1:478\n87#1:479\n87#1:481\n87#1:482\n87#1:480\n87#1:483\n88#1:484,2\n100#1:486,6\n114#1:492\n130#1:557\n114#1:493\n114#1:494,5\n114#1:549,8\n130#1:558\n130#1:559,5\n130#1:614,8\n114#1:499\n114#1:500,12\n114#1:513,2\n114#1:518,8\n114#1:529,9\n114#1:541,8\n130#1:564\n130#1:565,12\n130#1:578,2\n130#1:583,8\n130#1:594,9\n130#1:606,8\n114#1:512\n130#1:577\n114#1:515,3\n114#1:538,3\n130#1:580,3\n130#1:603,3\n114#1:526\n114#1:527,2\n130#1:591\n130#1:592,2\n161#1:622\n162#1:623\n163#1:624\n164#1:625\n*E\n"})
public final class a4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final String f34043a = "androidx.compose.ui.layout.WindowInsetsRulers";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.collection.q0<x3> f34044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final x3[] f34045c;

    static {
        androidx.collection.a2 a2Var = new androidx.collection.a2(8);
        x3.a aVar = x3.f34403a;
        a2Var.j0(1, aVar.i());
        a2Var.j0(2, aVar.e());
        a2Var.j0(4, aVar.a());
        a2Var.j0(8, aVar.c());
        a2Var.j0(16, aVar.k());
        a2Var.j0(32, aVar.d());
        a2Var.j0(64, aVar.l());
        a2Var.j0(128, aVar.b());
        f34044b = a2Var;
        f34045c = new x3[]{aVar.i(), aVar.e(), aVar.a(), aVar.l(), aVar.k(), aVar.d(), aVar.c(), aVar.m(), aVar.b()};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    @qd.l
    public static final List<x2> b(@qd.l t2.a aVar) {
        j0 j0VarX = aVar.X();
        j0 j0VarF = j0VarX != null ? k0.f(j0VarX) : null;
        for (androidx.compose.ui.node.m1 m1VarV6 = j0VarF instanceof androidx.compose.ui.node.m1 ? (androidx.compose.ui.node.m1) j0VarF : null; m1VarV6 != null; m1VarV6 = m1VarV6.v6()) {
            boolean zJ = androidx.compose.ui.node.p1.j(262144);
            g0.d dVarQ6 = m1VarV6.q6();
            if (zJ || (dVarQ6 = dVarQ6.Hb()) != null) {
                for (g0.d dVarK6 = m1VarV6.K6(zJ); dVarK6 != null && (dVarK6.yb() & 262144) != 0; dVarK6 = dVarK6.zb()) {
                    if ((dVarK6.Eb() & 262144) != 0) {
                        ?? dVar = 0;
                        ?? S = dVarK6;
                        while (S != 0) {
                            if (S instanceof androidx.compose.ui.node.r2) {
                                androidx.compose.ui.node.r2 r2Var = (androidx.compose.ui.node.r2) S;
                                if (r2Var.v6() == "androidx.compose.ui.layout.WindowInsetsRulers") {
                                    return ((w3) r2Var).C3();
                                }
                            } else if ((S.Eb() & 262144) != 0 && (S instanceof androidx.compose.ui.node.m)) {
                                g0.d dVarJc = ((androidx.compose.ui.node.m) S).jc();
                                int i10 = 0;
                                S = S;
                                dVar = dVar;
                                while (dVarJc != null) {
                                    if ((dVarJc.Eb() & 262144) != 0) {
                                        i10++;
                                        dVar = dVar;
                                        if (i10 == 1) {
                                            S = dVarJc;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                            }
                                            if (S != 0) {
                                                dVar.add(S);
                                                S = 0;
                                            }
                                            dVar.add(dVarJc);
                                        }
                                    }
                                    dVarJc = dVarJc.zb();
                                    S = S;
                                    dVar = dVar;
                                }
                                if (i10 == 1) {
                                }
                            }
                            S = androidx.compose.ui.node.k.s(dVar);
                        }
                    }
                    if (dVarK6 != dVarQ6) {
                    }
                }
            }
        }
        return EmptyList.f107855a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    @qd.l
    public static final v3 c(@qd.l t2.a aVar, @qd.l x3 x3Var) {
        j0 j0VarX = aVar.X();
        j0 j0VarF = j0VarX != null ? k0.f(j0VarX) : null;
        for (androidx.compose.ui.node.m1 m1VarV6 = j0VarF instanceof androidx.compose.ui.node.m1 ? (androidx.compose.ui.node.m1) j0VarF : null; m1VarV6 != null; m1VarV6 = m1VarV6.v6()) {
            boolean zJ = androidx.compose.ui.node.p1.j(262144);
            g0.d dVarQ6 = m1VarV6.q6();
            if (zJ || (dVarQ6 = dVarQ6.Hb()) != null) {
                for (g0.d dVarK6 = m1VarV6.K6(zJ); dVarK6 != null && (dVarK6.yb() & 262144) != 0; dVarK6 = dVarK6.zb()) {
                    if ((dVarK6.Eb() & 262144) != 0) {
                        ?? dVar = 0;
                        ?? S = dVarK6;
                        while (S != 0) {
                            if (S instanceof androidx.compose.ui.node.r2) {
                                androidx.compose.ui.node.r2 r2Var = (androidx.compose.ui.node.r2) S;
                                if (r2Var.v6() == "androidx.compose.ui.layout.WindowInsetsRulers") {
                                    b4 b4Var = (b4) ((w3) r2Var).S9().p(x3Var);
                                    return b4Var != null ? b4Var : q1.f34265a;
                                }
                            } else if ((S.Eb() & 262144) != 0 && (S instanceof androidx.compose.ui.node.m)) {
                                g0.d dVarJc = ((androidx.compose.ui.node.m) S).jc();
                                int i10 = 0;
                                S = S;
                                dVar = dVar;
                                while (dVarJc != null) {
                                    if ((dVarJc.Eb() & 262144) != 0) {
                                        i10++;
                                        dVar = dVar;
                                        if (i10 == 1) {
                                            S = dVarJc;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                            }
                                            if (S != 0) {
                                                dVar.add(S);
                                                S = 0;
                                            }
                                            dVar.add(dVarJc);
                                        }
                                    }
                                    dVarJc = dVarJc.zb();
                                    S = S;
                                    dVar = dVar;
                                }
                                if (i10 == 1) {
                                }
                            }
                            S = androidx.compose.ui.node.k.s(dVar);
                        }
                    }
                    if (dVarK6 != dVarQ6) {
                    }
                }
            }
        }
        return q1.f34265a;
    }

    private static final void d(f3 f3Var, x2 x2Var, long j10, int i10, int i11) {
        if (r3.d(j10, s3.c())) {
            return;
        }
        float f10 = (int) ((j10 >>> 48) & okhttp3.internal.ws.g.f115525t);
        float f11 = (int) ((j10 >>> 32) & okhttp3.internal.ws.g.f115525t);
        float f12 = i10 - ((int) ((j10 >>> 16) & okhttp3.internal.ws.g.f115525t));
        float f13 = i11 - ((int) (j10 & okhttp3.internal.ws.g.f115525t));
        f3Var.Q2(x2Var.H(), f10);
        f3Var.Q2(x2Var.e(), f11);
        f3Var.Q2(x2Var.G(), f12);
        f3Var.Q2(x2Var.b(), f13);
    }

    public static final void e(@qd.l f3 f3Var, @qd.l w3 w3Var) {
        long jB = f3Var.X().b();
        androidx.collection.h3<Object, b4> h3VarJ = w3Var.w8().j();
        int i10 = (int) (jB >> 32);
        int i11 = (int) (jB & 4294967295L);
        x3[] x3VarArr = f34045c;
        int length = x3VarArr.length;
        int i12 = 0;
        while (i12 < length) {
            x3 x3Var = x3VarArr[i12];
            Object objP = h3VarJ.p(x3Var);
            Intrinsics.m(objP);
            b4 b4Var = (b4) objP;
            f3 f3Var2 = f3Var;
            d(f3Var2, x3Var.a(), b4Var.e(), i10, i11);
            if (b4Var.b()) {
                d(f3Var2, b4Var.getSource(), b4Var.g(), i10, i11);
                d(f3Var2, b4Var.c(), b4Var.h(), i10, i11);
            }
            d(f3Var2, x3Var.b(), b4Var.f(), i10, i11);
            i12++;
            f3Var = f3Var2;
        }
        f3 f3Var3 = f3Var;
        androidx.collection.n2<e5<Rect>> n2VarI9 = w3Var.i9();
        if (n2VarI9.I()) {
            List<x2> listC3 = w3Var.C3();
            Object[] objArr = n2VarI9.f6297a;
            int i13 = n2VarI9.f6298b;
            for (int i14 = 0; i14 < i13; i14++) {
                e5 e5Var = (e5) objArr[i14];
                x2 x2Var = (x2) ((SnapshotStateList) listC3).get(i14);
                Rect rect = (Rect) e5Var.getValue();
                f3Var3.Q2(x2Var.H(), rect.left);
                f3Var3.Q2(x2Var.e(), rect.top);
                f3Var3.Q2(x2Var.G(), rect.right);
                f3Var3.Q2(x2Var.b(), rect.bottom);
            }
        }
    }
}