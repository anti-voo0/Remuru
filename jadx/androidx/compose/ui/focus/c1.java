package androidx.compose.ui.focus;

import androidx.compose.ui.focus.h;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.k1;
import androidx.compose.ui.node.m1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FocusTraversal.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aC\u0010\r\u001a\u0004\u0018\u00010\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u000f\u001a\u00020\b*\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0012\"\u0018\u0010\u0016\u001a\u00020\u000b*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u0000*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0012¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/focus/z0;", "Landroidx/compose/ui/focus/h;", "focusDirection", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/focus/k0;", "a", "(Landroidx/compose/ui/focus/z0;ILandroidx/compose/ui/unit/x;)Landroidx/compose/ui/focus/k0;", "Lo0/j;", "previouslyFocusedRect", "Lkotlin/Function1;", "", "onFound", "e", "(Landroidx/compose/ui/focus/z0;ILandroidx/compose/ui/unit/x;Lo0/j;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;", "d", "(Landroidx/compose/ui/focus/z0;)Lo0/j;", "b", "(Landroidx/compose/ui/focus/z0;)Landroidx/compose/ui/focus/z0;", "c", "g", "(Landroidx/compose/ui/focus/z0;)Z", "isEligibleForFocusSearch", "f", "activeChild", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFocusTraversal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusTraversal.kt\nandroidx/compose/ui/focus/FocusTraversalKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 8 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 9 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n1#1,187:1\n1#2:188\n119#3:189\n119#3:272\n321#4,5:190\n159#4:195\n160#4:200\n161#4,3:204\n164#4:208\n165#4,9:210\n573#4:219\n586#4,12:220\n602#4,2:233\n604#4,17:238\n621#4,8:258\n174#4,6:266\n269#4,6:273\n101#4:279\n102#4,8:284\n586#4,12:292\n602#4,2:305\n604#4,8:310\n612#4,9:321\n621#4,8:333\n111#4,7:341\n57#5,4:196\n57#5,4:280\n1107#6:201\n1085#6,2:202\n1107#6:318\n1085#6,2:319\n519#7:207\n44#7:209\n247#8:232\n247#8:304\n240#9,3:235\n243#9,3:255\n240#9,3:307\n243#9,3:330\n*S KotlinDebug\n*F\n+ 1 FocusTraversal.kt\nandroidx/compose/ui/focus/FocusTraversalKt\n*L\n165#1:189\n184#1:272\n165#1:190,5\n165#1:195\n165#1:200\n165#1:204,3\n165#1:208\n165#1:210,9\n165#1:219\n165#1:220,12\n165#1:233,2\n165#1:238,17\n165#1:258,8\n165#1:266,6\n184#1:273,6\n184#1:279\n184#1:284,8\n184#1:292,12\n184#1:305,2\n184#1:310,8\n184#1:321,9\n184#1:333,8\n184#1:341,7\n165#1:196,4\n184#1:280,4\n165#1:201\n165#1:202,2\n184#1:318\n184#1:319,2\n165#1:207\n165#1:209\n165#1:232\n184#1:304\n165#1:235,3\n165#1:255,3\n184#1:307,3\n184#1:330,3\n*E\n"})
public final class c1 {

    /* JADX INFO: compiled from: FocusTraversal.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f32039b;

        static {
            int[] iArr = new int[androidx.compose.ui.unit.x.values().length];
            try {
                iArr[androidx.compose.ui.unit.x.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.ui.unit.x.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f32038a = iArr;
            int[] iArr2 = new int[w0.values().length];
            try {
                iArr2[w0.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[w0.ActiveParent.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[w0.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[w0.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f32039b = iArr2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r4v2 */
    @qd.l
    public static final k0 a(@qd.l z0 z0Var, int i10, @qd.l androidx.compose.ui.unit.x xVar) {
        k0 k0VarE;
        k0 k0VarB;
        c0 c0VarQc = z0Var.qc();
        h.f32076b.getClass();
        if (i10 == h.f32077c) {
            return ((e0) c0VarQc).F();
        }
        if (i10 == h.f32078d) {
            return ((e0) c0VarQc).Q();
        }
        if (i10 == h.f32081g) {
            return ((e0) c0VarQc).I();
        }
        if (i10 == h.f32082h) {
            return ((e0) c0VarQc).L();
        }
        if (i10 == h.f32079e) {
            int i11 = a.f32038a[xVar.ordinal()];
            if (i11 == 1) {
                k0VarB = ((e0) c0VarQc).B();
            } else {
                if (i11 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                k0VarB = ((e0) c0VarQc).E();
            }
            k0.f32096b.getClass();
            k0 k0Var = k0VarB != k0.f32098d ? k0VarB : null;
            return k0Var == null ? ((e0) c0VarQc).H() : k0Var;
        }
        if (i10 == h.f32080f) {
            int i12 = a.f32038a[xVar.ordinal()];
            if (i12 == 1) {
                k0VarE = ((e0) c0VarQc).E();
            } else {
                if (i12 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                k0VarE = ((e0) c0VarQc).B();
            }
            k0.f32096b.getClass();
            k0Var = k0VarE != k0.f32098d ? k0VarE : 0;
            return k0Var == 0 ? ((e0) c0VarQc).G() : k0Var;
        }
        if (i10 != h.f32083i && i10 != h.f32084j) {
            throw new IllegalStateException("invalid FocusDirection");
        }
        c cVar = new c(i10, k0Var);
        y yVarY = androidx.compose.ui.node.k.A(z0Var).Y();
        z0 z0VarM = yVarY.m();
        if (i10 == h.f32083i) {
            ((e0) c0VarQc).a0().invoke(cVar);
        } else {
            ((e0) c0VarQc).b0().invoke(cVar);
        }
        if (cVar.d()) {
            k0.f32096b.getClass();
            return k0.f32099e;
        }
        if (z0VarM != yVarY.m()) {
            k0.f32096b.getClass();
            return k0.f32100f;
        }
        k0.f32096b.getClass();
        return k0.f32098d;
    }

    @qd.m
    public static final z0 b(@qd.l z0 z0Var) {
        z0 z0VarM = androidx.compose.ui.node.k.A(z0Var).Y().m();
        if (z0VarM == null || !z0VarM.Lb()) {
            return null;
        }
        return z0VarM;
    }

    private static final z0 c(z0 z0Var) {
        k1 k1VarD0;
        if (!z0Var.z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarHb = z0Var.z().Hb();
        androidx.compose.ui.node.l0 l0VarZ = androidx.compose.ui.node.k.z(z0Var);
        while (l0VarZ != null) {
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & 1024) != 0) {
                while (dVarHb != null) {
                    if ((dVarHb.Eb() & 1024) != 0) {
                        g0.d dVarS = dVarHb;
                        androidx.compose.runtime.collection.d dVar = null;
                        while (dVarS != null) {
                            if (dVarS instanceof z0) {
                                z0 z0Var2 = (z0) dVarS;
                                if (((e0) z0Var2.qc()).Z()) {
                                    return z0Var2;
                                }
                            } else if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                int i10 = 0;
                                for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                    if ((dVarJc.Eb() & 1024) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            dVarS = dVarJc;
                                        } else {
                                            if (dVar == null) {
                                                dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                            }
                                            if (dVarS != null) {
                                                dVar.add(dVarS);
                                                dVarS = null;
                                            }
                                            dVar.add(dVarJc);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            dVarS = androidx.compose.ui.node.k.s(dVar);
                        }
                    }
                    dVarHb = dVarHb.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarHb = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
        return null;
    }

    @qd.l
    public static final o0.j d(@qd.l z0 z0Var) {
        if (!z0Var.Lb()) {
            o0.j.f114495e.getClass();
            return o0.j.f114497g;
        }
        m1 m1VarAb = z0Var.Ab();
        if (m1VarAb != null) {
            androidx.compose.ui.layout.j0 j0VarF = androidx.compose.ui.layout.k0.f(m1VarAb);
            if (!j0VarF.z()) {
                j0VarF = null;
            }
            if (j0VarF != null) {
                return z0Var.rc(j0VarF);
            }
        }
        o0.j.f114495e.getClass();
        return o0.j.f114497g;
    }

    @qd.m
    public static final Boolean e(@qd.l z0 z0Var, int i10, @qd.l androidx.compose.ui.unit.x xVar, @qd.m o0.j jVar, @qd.l Function1<? super z0, Boolean> function1) {
        int i11;
        h.a aVar = h.f32076b;
        aVar.getClass();
        if (i10 != h.f32077c) {
            aVar.getClass();
            if (i10 != h.f32078d) {
                aVar.getClass();
                if (i10 != h.f32079e) {
                    aVar.getClass();
                    if (i10 != h.f32080f) {
                        aVar.getClass();
                        if (i10 != h.f32081g) {
                            aVar.getClass();
                            if (i10 != h.f32082h) {
                                aVar.getClass();
                                if (i10 != h.f32083i) {
                                    aVar.getClass();
                                    if (i10 == h.f32084j) {
                                        z0 z0VarB = b(z0Var);
                                        z0 z0VarC = z0VarB != null ? c(z0VarB) : null;
                                        return Boolean.valueOf((z0VarC == null || z0VarC.equals(z0Var)) ? false : function1.invoke(z0VarC).booleanValue());
                                    }
                                    throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) h.n(i10))).toString());
                                }
                                int i12 = a.f32038a[xVar.ordinal()];
                                if (i12 == 1) {
                                    aVar.getClass();
                                    i11 = h.f32080f;
                                } else {
                                    if (i12 != 2) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    aVar.getClass();
                                    i11 = h.f32079e;
                                }
                                z0 z0VarB2 = b(z0Var);
                                if (z0VarB2 != null) {
                                    return j1.t(z0VarB2, i11, jVar, function1);
                                }
                                return null;
                            }
                        }
                    }
                }
                return j1.t(z0Var, i10, jVar, function1);
            }
        }
        return Boolean.valueOf(g1.j(z0Var, i10, function1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x003b, code lost:
    
        continue;
     */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final z0 f(@qd.l z0 z0Var) {
        if (z0Var.z().Lb()) {
            if (!z0Var.z().Lb()) {
                u0.a.i("visitChildren called on an unattached node");
            }
            androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
            g0.d dVarZb = z0Var.z().zb();
            if (dVarZb == null) {
                androidx.compose.ui.node.k.c(dVar, z0Var.z(), false);
            } else {
                dVar.add(dVarZb);
            }
            while (dVar.J() != 0) {
                g0.d dVarS = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar, 1);
                if ((dVarS.yb() & 1024) == 0) {
                    androidx.compose.ui.node.k.c(dVar, dVarS, false);
                } else {
                    while (true) {
                        if (dVarS == null) {
                            break;
                        }
                        if ((dVarS.Eb() & 1024) != 0) {
                            androidx.compose.runtime.collection.d dVar2 = null;
                            while (dVarS != null) {
                                if (dVarS instanceof z0) {
                                    z0 z0Var2 = (z0) dVarS;
                                    if (z0Var2.z().Lb()) {
                                        int i10 = a.f32039b[z0Var2.K6().ordinal()];
                                        if (i10 == 1 || i10 == 2 || i10 == 3) {
                                            return z0Var2;
                                        }
                                        if (i10 != 4) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                } else if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                    int i11 = 0;
                                    for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                        if ((dVarJc.Eb() & 1024) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                dVarS = dVarJc;
                                            } else {
                                                if (dVar2 == null) {
                                                    dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                }
                                                if (dVarS != null) {
                                                    dVar2.add(dVarS);
                                                    dVarS = null;
                                                }
                                                dVar2.add(dVarJc);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                dVarS = androidx.compose.ui.node.k.s(dVar2);
                            }
                        } else {
                            dVarS = dVarS.zb();
                        }
                    }
                }
            }
        }
        return null;
    }

    public static final boolean g(@qd.l z0 z0Var) {
        androidx.compose.ui.node.l0 l0VarC5;
        m1 m1VarAb;
        androidx.compose.ui.node.l0 l0VarC52;
        m1 m1VarAb2 = z0Var.Ab();
        return (m1VarAb2 == null || (l0VarC5 = m1VarAb2.C5()) == null || !l0VarC5.b0() || (m1VarAb = z0Var.Ab()) == null || (l0VarC52 = m1VarAb.C5()) == null || !l0VarC52.z()) ? false : true;
    }
}