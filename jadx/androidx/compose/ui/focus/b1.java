package androidx.compose.ui.focus;

import androidx.compose.ui.g0;
import androidx.compose.ui.node.k1;
import androidx.compose.ui.node.t1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FocusTransactions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a%\u0010\b\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\u0003\u001a'\u0010\u000b\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000b\u0010\t\u001a+\u0010\u0010\u001a\u00020\u0001*\u00020\u00002\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0012\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0015\u001a\u00020\u0014*\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0017\u001a\u00020\u0014*\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0017\u0010\u0016\u001a\u001b\u0010\u0018\u001a\u00020\u0014*\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0016\u001a\u001b\u0010\u0019\u001a\u00020\u0014*\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/focus/z0;", "", "l", "(Landroidx/compose/ui/focus/z0;)Z", "a", "f", "forced", "refreshFocusEvents", "d", "(Landroidx/compose/ui/focus/z0;ZZ)Z", "g", "b", "Landroidx/compose/ui/focus/h;", "focusDirection", "Lo0/j;", "previouslyFocusedRect", "m", "(Landroidx/compose/ui/focus/z0;Landroidx/compose/ui/focus/h;Lo0/j;)Z", "o", "(Landroidx/compose/ui/focus/z0;)Landroidx/compose/ui/focus/z0;", "Landroidx/compose/ui/focus/d;", "k", "(Landroidx/compose/ui/focus/z0;I)Landroidx/compose/ui/focus/d;", "h", "i", "j", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFocusTransactions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusTransactions.kt\nandroidx/compose/ui/focus/FocusTransactionsKt\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 7 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 8 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 FocusTargetNode.kt\nandroidx/compose/ui/focus/FocusTargetNode\n*L\n1#1,370:1\n1107#2:371\n1085#2,2:372\n1107#2:420\n1085#2,2:421\n1107#2:450\n1085#2,2:451\n1107#2:453\n1085#2,2:454\n1107#2:502\n1085#2,2:503\n1107#2:598\n1085#2,2:599\n1107#2:681\n1085#2,2:682\n119#3:374\n119#3:456\n119#3:552\n119#3:629\n269#4,6:375\n101#4:381\n102#4,8:386\n586#4,12:394\n602#4,2:407\n604#4,8:412\n612#4,9:423\n621#4,8:435\n111#4,7:443\n269#4,6:457\n101#4:463\n102#4,8:468\n586#4,12:476\n602#4,2:489\n604#4,8:494\n612#4,9:505\n621#4,8:517\n111#4,7:525\n269#4,6:553\n101#4:559\n102#4,8:564\n586#4,12:572\n602#4,2:585\n604#4,8:590\n612#4,9:601\n621#4,8:613\n111#4,7:621\n315#4:630\n269#4,6:631\n101#4:637\n102#4,8:642\n586#4,6:650\n316#4:656\n594#4:657\n589#4,9:658\n602#4,2:668\n604#4,8:673\n612#4,9:684\n621#4,8:696\n111#4,7:704\n318#4:711\n57#5,4:382\n57#5,4:464\n57#5,4:560\n57#5,4:638\n247#6:406\n247#6:488\n247#6:584\n247#6:667\n240#7,3:409\n243#7,3:432\n240#7,3:491\n243#7,3:514\n240#7,3:587\n243#7,3:610\n240#7,3:670\n243#7,3:693\n448#8,8:532\n448#8,8:540\n563#8:548\n516#8:549\n44#8:550\n472#8:551\n1#9:628\n310#10,4:712\n283#10,8:716\n315#10:724\n291#10,4:725\n316#10,3:729\n334#10,4:732\n283#10,8:736\n339#10:744\n291#10,4:745\n340#10,3:749\n*S KotlinDebug\n*F\n+ 1 FocusTransactions.kt\nandroidx/compose/ui/focus/FocusTransactionsKt\n*L\n81#1:371\n81#1:372,2\n82#1:420\n82#1:421,2\n90#1:450\n90#1:451,2\n91#1:453\n91#1:454,2\n92#1:502\n92#1:503,2\n163#1:598\n163#1:599,2\n326#1:681\n326#1:682,2\n82#1:374\n92#1:456\n163#1:552\n326#1:629\n82#1:375,6\n82#1:381\n82#1:386,8\n82#1:394,12\n82#1:407,2\n82#1:412,8\n82#1:423,9\n82#1:435,8\n82#1:443,7\n92#1:457,6\n92#1:463\n92#1:468,8\n92#1:476,12\n92#1:489,2\n92#1:494,8\n92#1:505,9\n92#1:517,8\n92#1:525,7\n163#1:553,6\n163#1:559\n163#1:564,8\n163#1:572,12\n163#1:585,2\n163#1:590,8\n163#1:601,9\n163#1:613,8\n163#1:621,7\n326#1:630\n326#1:631,6\n326#1:637\n326#1:642,8\n326#1:650,6\n326#1:656\n326#1:657\n326#1:658,9\n326#1:668,2\n326#1:673,8\n326#1:684,9\n326#1:696,8\n326#1:704,7\n326#1:711\n82#1:382,4\n92#1:464,4\n163#1:560,4\n326#1:638,4\n82#1:406\n92#1:488\n163#1:584\n326#1:667\n82#1:409,3\n82#1:432,3\n92#1:491,3\n92#1:514,3\n163#1:587,3\n163#1:610,3\n326#1:670,3\n326#1:693,3\n120#1:532,8\n131#1:540,8\n162#1:548\n162#1:549\n162#1:550\n162#1:551\n354#1:712,4\n354#1:716,8\n354#1:724\n354#1:725,4\n354#1:729,3\n364#1:732,4\n364#1:736,8\n364#1:744\n364#1:745,4\n364#1:749,3\n*E\n"})
public final class b1 {

    /* JADX INFO: compiled from: FocusTransactions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32026a;

        static {
            int[] iArr = new int[w0.values().length];
            try {
                iArr[w0.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w0.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[w0.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[w0.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f32026a = iArr;
        }
    }

    /* JADX INFO: compiled from: FocusTransactions.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z0 f32027b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(z0 z0Var) {
            super(0);
            this.f32027b = z0Var;
        }

        public final void d() {
            this.f32027b.qc();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    public static final boolean a(@qd.l z0 z0Var) {
        int i10 = a.f32026a[z0Var.K6().ordinal()];
        if (i10 == 1) {
            androidx.compose.ui.node.k.A(z0Var).Y().j(true);
            z0Var.mc(w0.Active, w0.Captured);
            return true;
        }
        if (i10 == 2) {
            return true;
        }
        if (i10 == 3 || i10 == 4) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final boolean b(z0 z0Var, boolean z10, boolean z11) {
        z0 z0VarF = c1.f(z0Var);
        if (z0VarF != null) {
            return d(z0VarF, z10, z11);
        }
        return true;
    }

    static /* synthetic */ boolean c(z0 z0Var, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        return b(z0Var, z10, z11);
    }

    public static final boolean d(@qd.l z0 z0Var, boolean z10, boolean z11) {
        int i10 = a.f32026a[z0Var.K6().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                if (z10 && !androidx.compose.ui.l.f34030g) {
                    androidx.compose.ui.node.k.A(z0Var).Y().v(null);
                    if (z11) {
                        z0Var.mc(w0.Captured, w0.Inactive);
                    }
                }
                return z10;
            }
            if (i10 == 3) {
                z0 z0VarF = c1.f(z0Var);
                if (!(z0VarF != null ? d(z0VarF, z10, z11) : true)) {
                    return false;
                }
                if (z11) {
                    z0Var.mc(w0.ActiveParent, w0.Inactive);
                    return true;
                }
            } else if (i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
        } else if (!androidx.compose.ui.l.f34030g) {
            androidx.compose.ui.node.k.A(z0Var).Y().v(null);
            if (z11) {
                z0Var.mc(w0.Active, w0.Inactive);
            }
        }
        return true;
    }

    public static /* synthetic */ boolean e(z0 z0Var, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return d(z0Var, z10, z11);
    }

    public static final boolean f(@qd.l z0 z0Var) {
        int i10 = a.f32026a[z0Var.K6().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3 || i10 == 4) {
                    return false;
                }
                throw new NoWhenBranchMatchedException();
            }
            androidx.compose.ui.node.k.A(z0Var).Y().j(false);
            z0Var.mc(w0.Captured, w0.Active);
        }
        return true;
    }

    private static final boolean g(z0 z0Var) {
        t1.a(z0Var, new b(z0Var));
        int i10 = a.f32026a[z0Var.K6().ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3 && i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            androidx.compose.ui.node.k.A(z0Var).Y().v(z0Var);
        }
        return true;
    }

    @qd.l
    public static final d h(@qd.l z0 z0Var, int i10) {
        int i11 = a.f32026a[z0Var.K6().ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                return d.Cancelled;
            }
            if (i11 == 3) {
                d dVarH = h(o(z0Var), i10);
                if (dVarH == d.None) {
                    dVarH = null;
                }
                return dVarH == null ? j(z0Var, i10) : dVarH;
            }
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return d.None;
    }

    private static final d i(z0 z0Var, int i10) {
        if (!z0Var.f32160t) {
            z0Var.f32160t = true;
            try {
                c0 c0VarQc = z0Var.qc();
                c cVar = new c(i10, null);
                y yVarY = androidx.compose.ui.node.k.A(z0Var).Y();
                z0 z0VarM = yVarY.m();
                ((e0) c0VarQc).a0().invoke(cVar);
                z0 z0VarM2 = yVarY.m();
                if (cVar.d()) {
                    k0.f32096b.getClass();
                    k0 k0Var = k0.f32099e;
                    if (k0Var == k0.f32099e) {
                        return d.Cancelled;
                    }
                    if (k0Var == k0.f32100f) {
                        return d.Redirected;
                    }
                    return k0.j(k0Var, 0, 1, null) ? d.Redirected : d.RedirectCancelled;
                }
                if (z0VarM != z0VarM2 && z0VarM2 != null) {
                    k0.f32096b.getClass();
                    k0 k0Var2 = k0.f32100f;
                    if (k0Var2 == k0.f32099e) {
                        return d.Cancelled;
                    }
                    if (k0Var2 == k0.f32100f) {
                        return d.Redirected;
                    }
                    return k0.j(k0Var2, 0, 1, null) ? d.Redirected : d.RedirectCancelled;
                }
            } finally {
                z0Var.f32160t = false;
            }
        }
        return d.None;
    }

    private static final d j(z0 z0Var, int i10) {
        if (!z0Var.f32159s) {
            z0Var.f32159s = true;
            try {
                c0 c0VarQc = z0Var.qc();
                c cVar = new c(i10, null);
                y yVarY = androidx.compose.ui.node.k.A(z0Var).Y();
                z0 z0VarM = yVarY.m();
                ((e0) c0VarQc).b0().invoke(cVar);
                z0 z0VarM2 = yVarY.m();
                if (cVar.d()) {
                    k0.f32096b.getClass();
                    k0 k0Var = k0.f32099e;
                    if (k0Var == k0.f32099e) {
                        return d.Cancelled;
                    }
                    if (k0Var == k0.f32100f) {
                        return d.Redirected;
                    }
                    return k0.j(k0Var, 0, 1, null) ? d.Redirected : d.RedirectCancelled;
                }
                if (z0VarM != z0VarM2 && z0VarM2 != null) {
                    k0.f32096b.getClass();
                    k0 k0Var2 = k0.f32100f;
                    if (k0Var2 == k0.f32099e) {
                        return d.Cancelled;
                    }
                    if (k0Var2 == k0.f32100f) {
                        return d.Redirected;
                    }
                    return k0.j(k0Var2, 0, 1, null) ? d.Redirected : d.RedirectCancelled;
                }
            } finally {
                z0Var.f32159s = false;
            }
        }
        return d.None;
    }

    @qd.l
    public static final d k(@qd.l z0 z0Var, int i10) {
        g0.d dVarS;
        k1 k1VarD0;
        int i11 = a.f32026a[z0Var.K6().ordinal()];
        if (i11 == 1 || i11 == 2) {
            return d.None;
        }
        if (i11 == 3) {
            return h(o(z0Var), i10);
        }
        if (i11 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        if (!z0Var.z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarHb = z0Var.z().Hb();
        androidx.compose.ui.node.l0 l0VarZ = androidx.compose.ui.node.k.z(z0Var);
        loop0: while (true) {
            if (l0VarZ == null) {
                dVarS = null;
                break;
            }
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & 1024) != 0) {
                while (dVarHb != null) {
                    if ((dVarHb.Eb() & 1024) != 0) {
                        dVarS = dVarHb;
                        androidx.compose.runtime.collection.d dVar = null;
                        while (dVarS != null) {
                            if (dVarS instanceof z0) {
                                break loop0;
                            }
                            if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                int i12 = 0;
                                for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                    if ((dVarJc.Eb() & 1024) != 0) {
                                        i12++;
                                        if (i12 == 1) {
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
                                if (i12 == 1) {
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
        z0 z0Var2 = (z0) dVarS;
        if (z0Var2 == null) {
            return d.None;
        }
        int i13 = a.f32026a[z0Var2.K6().ordinal()];
        if (i13 == 1) {
            return i(z0Var2, i10);
        }
        if (i13 == 2) {
            return d.Cancelled;
        }
        if (i13 == 3) {
            return k(z0Var2, i10);
        }
        if (i13 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        d dVarK = k(z0Var2, i10);
        d dVar2 = dVarK != d.None ? dVarK : null;
        return dVar2 == null ? i(z0Var2, i10) : dVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x0245 A[ADDED_TO_REGION, LOOP:9: B:149:0x0245->B:156:0x0259, LOOP_START, PHI: r1
      0x0245: PHI (r1v31 int) = (r1v5 int), (r1v32 int) binds: [B:148:0x0243, B:156:0x0259] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0268  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean l(@qd.l z0 z0Var) {
        androidx.compose.runtime.collection.d dVar;
        int iJ;
        Object[] objArr;
        k1 k1VarD0;
        k1 k1VarD02;
        boolean z10;
        y yVar;
        y yVar2;
        k1 k1VarD03;
        y yVarY = androidx.compose.ui.node.k.A(z0Var).Y();
        z0 z0VarM = yVarY.m();
        w0 w0VarK6 = z0Var.K6();
        if (z0VarM == z0Var) {
            z0Var.mc(w0VarK6, w0VarK6);
            return true;
        }
        androidx.compose.runtime.collection.d dVar2 = null;
        if (!androidx.compose.ui.l.f34026c ? z0VarM != null || n(z0Var, null, null, 3, null) : !(z0VarM == null || z0VarM.xc()) || z0Var.xc() || n(z0Var, null, null, 3, null)) {
            return false;
        }
        if (z0VarM != null) {
            dVar = new androidx.compose.runtime.collection.d(new z0[16], 0);
            if (!z0VarM.z().Lb()) {
                u0.a.i("visitAncestors called on an unattached node");
            }
            g0.d dVarHb = z0VarM.z().Hb();
            androidx.compose.ui.node.l0 l0VarZ = androidx.compose.ui.node.k.z(z0VarM);
            while (l0VarZ != null) {
                if ((androidx.compose.ui.focus.a.a(l0VarZ) & 1024) != 0) {
                    while (dVarHb != null) {
                        if ((dVarHb.Eb() & 1024) != 0) {
                            androidx.compose.runtime.collection.d dVar3 = dVar2;
                            g0.d dVarS = dVarHb;
                            while (dVarS != null) {
                                if (dVarS instanceof z0) {
                                    dVar.add((z0) dVarS);
                                } else if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                    int i10 = 0;
                                    for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                        if ((dVarJc.Eb() & 1024) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                Unit unit = Unit.f107790a;
                                                dVarS = dVarJc;
                                            } else {
                                                if (dVar3 == null) {
                                                    dVar3 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                }
                                                if (dVarS != null) {
                                                    dVar3.add(dVarS);
                                                    dVarS = null;
                                                }
                                                dVar3.add(dVarJc);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                dVarS = androidx.compose.ui.node.k.s(dVar3);
                            }
                        }
                        dVarHb = dVarHb.Hb();
                        dVar2 = null;
                    }
                }
                l0VarZ = l0VarZ.L0();
                dVarHb = (l0VarZ == null || (k1VarD03 = l0VarZ.D0()) == null) ? null : k1VarD03.q();
                dVar2 = null;
            }
        } else {
            dVar = null;
        }
        androidx.compose.runtime.collection.d dVar4 = new androidx.compose.runtime.collection.d(new z0[16], 0);
        androidx.compose.runtime.collection.d dVar5 = new androidx.compose.runtime.collection.d(new z0[16], 0);
        if (!z0Var.z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarHb2 = z0Var.z().Hb();
        androidx.compose.ui.node.l0 l0VarZ2 = androidx.compose.ui.node.k.z(z0Var);
        boolean z11 = true;
        while (l0VarZ2 != null) {
            if ((androidx.compose.ui.focus.a.a(l0VarZ2) & 1024) != 0) {
                while (dVarHb2 != null) {
                    if ((dVarHb2.Eb() & 1024) != 0) {
                        g0.d dVarS2 = dVarHb2;
                        androidx.compose.runtime.collection.d dVar6 = null;
                        while (dVarS2 != null) {
                            if (dVarS2 instanceof z0) {
                                z0 z0Var2 = (z0) dVarS2;
                                if (Intrinsics.g(dVar != null ? Boolean.valueOf(dVar.remove(z0Var2)) : null, Boolean.TRUE)) {
                                    dVar4.add(z0Var2);
                                } else {
                                    dVar5.add(z0Var2);
                                }
                                if (z0Var2 == z0VarM) {
                                    z11 = false;
                                }
                                z10 = false;
                            } else {
                                z10 = true;
                            }
                            if (z10 && (dVarS2.Eb() & 1024) != 0 && (dVarS2 instanceof androidx.compose.ui.node.m)) {
                                g0.d dVarJc2 = ((androidx.compose.ui.node.m) dVarS2).jc();
                                int i11 = 0;
                                while (dVarJc2 != null) {
                                    if ((dVarJc2.Eb() & 1024) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            Unit unit2 = Unit.f107790a;
                                            yVar2 = yVarY;
                                            dVarS2 = dVarJc2;
                                        } else {
                                            if (dVar6 == null) {
                                                yVar2 = yVarY;
                                                dVar6 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                            } else {
                                                yVar2 = yVarY;
                                            }
                                            if (dVarS2 != null) {
                                                dVar6.add(dVarS2);
                                                dVarS2 = null;
                                            }
                                            dVar6.add(dVarJc2);
                                        }
                                    } else {
                                        yVar2 = yVarY;
                                    }
                                    dVarJc2 = dVarJc2.zb();
                                    yVarY = yVar2;
                                }
                                yVar = yVarY;
                                if (i11 == 1) {
                                    yVarY = yVar;
                                }
                            } else {
                                yVar = yVarY;
                            }
                            dVarS2 = androidx.compose.ui.node.k.s(dVar6);
                            yVarY = yVar;
                        }
                    }
                    dVarHb2 = dVarHb2.Hb();
                    yVarY = yVarY;
                }
            }
            y yVar3 = yVarY;
            l0VarZ2 = l0VarZ2.L0();
            dVarHb2 = (l0VarZ2 == null || (k1VarD02 = l0VarZ2.D0()) == null) ? null : k1VarD02.q();
            yVarY = yVar3;
        }
        y yVar4 = yVarY;
        if (!z11 || z0VarM == null || e(z0VarM, false, true, 1, null)) {
            g(z0Var);
            if (androidx.compose.ui.l.f34030g && z11 && z0VarM != null) {
                z0VarM.mc(w0.Active, w0.Inactive);
                Unit unit3 = Unit.f107790a;
            }
            if (dVar != null) {
                int iJ2 = dVar.J() - 1;
                Object[] objArr2 = dVar.f29587a;
                if (iJ2 < objArr2.length) {
                    while (iJ2 >= 0) {
                        z0 z0Var3 = (z0) objArr2[iJ2];
                        if (yVar4.m() != z0Var) {
                            break;
                        }
                        z0Var3.mc(w0.ActiveParent, w0.Inactive);
                        iJ2--;
                    }
                }
                Unit unit4 = Unit.f107790a;
                iJ = dVar5.J() - 1;
                objArr = dVar5.f29587a;
                if (iJ >= objArr.length) {
                    while (iJ >= 0) {
                        z0 z0Var4 = (z0) objArr[iJ];
                        if (yVar4.m() != z0Var) {
                            break;
                        }
                        z0Var4.mc(z0Var4 == z0VarM ? w0.Active : w0.Inactive, w0.ActiveParent);
                        iJ--;
                    }
                    if (yVar4.m() == z0Var) {
                        z0Var.mc(w0VarK6, w0.Active);
                        if (yVar4.m() == z0Var) {
                            if (androidx.compose.ui.l.f34028e) {
                                z0 z0Var5 = (z0) (dVar4.J() == 0 ? null : dVar4.f29587a[dVar4.J() - 1]);
                                if (!z0Var.z().Lb()) {
                                    u0.a.i("visitAncestors called on an unattached node");
                                }
                                g0.d dVarHb3 = z0Var.z().Hb();
                                androidx.compose.ui.node.l0 l0VarZ3 = androidx.compose.ui.node.k.z(z0Var);
                                loop10: while (l0VarZ3 != null) {
                                    if ((androidx.compose.ui.focus.a.a(l0VarZ3) & 1024) != 0) {
                                        while (dVarHb3 != null) {
                                            if ((dVarHb3.Eb() & 1024) != 0) {
                                                g0.d dVarS3 = dVarHb3;
                                                androidx.compose.runtime.collection.d dVar7 = null;
                                                while (dVarS3 != null) {
                                                    if (dVarS3 instanceof z0) {
                                                        z0 z0Var6 = (z0) dVarS3;
                                                        t0.f(z0Var6);
                                                        if (z0Var6 == z0Var5) {
                                                            break loop10;
                                                        }
                                                    } else if ((dVarS3.Eb() & 1024) != 0 && (dVarS3 instanceof androidx.compose.ui.node.m)) {
                                                        int i12 = 0;
                                                        for (g0.d dVarJc3 = ((androidx.compose.ui.node.m) dVarS3).jc(); dVarJc3 != null; dVarJc3 = dVarJc3.zb()) {
                                                            if ((dVarJc3.Eb() & 1024) != 0) {
                                                                i12++;
                                                                if (i12 == 1) {
                                                                    Unit unit5 = Unit.f107790a;
                                                                    dVarS3 = dVarJc3;
                                                                } else {
                                                                    if (dVar7 == null) {
                                                                        dVar7 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                                    }
                                                                    if (dVarS3 != null) {
                                                                        dVar7.add(dVarS3);
                                                                        dVarS3 = null;
                                                                    }
                                                                    dVar7.add(dVarJc3);
                                                                }
                                                            }
                                                        }
                                                        if (i12 != 1) {
                                                            dVarS3 = androidx.compose.ui.node.k.s(dVar7);
                                                        }
                                                    }
                                                    dVarS3 = androidx.compose.ui.node.k.s(dVar7);
                                                }
                                            }
                                            dVarHb3 = dVarHb3.Hb();
                                        }
                                    }
                                    l0VarZ3 = l0VarZ3.L0();
                                    dVarHb3 = (l0VarZ3 == null || (k1VarD0 = l0VarZ3.D0()) == null) ? null : k1VarD0.q();
                                }
                                Unit unit6 = Unit.f107790a;
                            }
                            if (!androidx.compose.ui.l.f34025b || androidx.compose.ui.node.k.z(z0Var).m() != null) {
                                return true;
                            }
                            h.f32076b.getClass();
                            m(z0Var, h.i(h.f32077c), null);
                            return true;
                        }
                    }
                } else if (yVar4.m() == z0Var) {
                }
            } else {
                iJ = dVar5.J() - 1;
                objArr = dVar5.f29587a;
                if (iJ >= objArr.length) {
                }
            }
        }
        return false;
    }

    private static final boolean m(z0 z0Var, h hVar, o0.j jVar) {
        return androidx.compose.ui.node.k.A(z0Var).Y().d(hVar, jVar);
    }

    static /* synthetic */ boolean n(z0 z0Var, h hVar, o0.j jVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hVar = null;
        }
        if ((i10 & 2) != 0) {
            jVar = null;
        }
        return m(z0Var, hVar, jVar);
    }

    private static final z0 o(z0 z0Var) {
        z0 z0VarF = c1.f(z0Var);
        if (z0VarF != null) {
            return z0VarF;
        }
        throw new IllegalArgumentException("ActiveParent with no focused child");
    }
}