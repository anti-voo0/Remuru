package androidx.compose.ui.node;

import androidx.collection.y2;
import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NodeKind.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\u001a \u0010\u0003\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0080\f¢\u0006\u0004\b\u0003\u0010\u0004\u001a \u0010\u0007\u001a\u00020\u0006*\u00020\u00002\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0080\n¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0014\u0010\u0013\u001a\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0015\u0010\u0013\u001a'\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a'\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u0019\u001a\u0013\u0010\u001d\u001a\u00020\u0006*\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u001f\u0010\u0010\"\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\"\"\u001a\u0010'\u001a\u00020\u00008\u0002X\u0082T¢\u0006\f\n\u0004\b\u0018\u0010$\u0012\u0004\b%\u0010&\"\u001a\u0010)\u001a\u00020\u00008\u0002X\u0082T¢\u0006\f\n\u0004\b\u001b\u0010$\u0012\u0004\b(\u0010&\"\u001a\u0010+\u001a\u00020\u00008\u0002X\u0082T¢\u0006\f\n\u0004\b\u0012\u0010$\u0012\u0004\b*\u0010&\"\u001c\u0010.\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"", "Landroidx/compose/ui/node/o1;", "other", "n", "(II)I", "value", "", "i", "(II)Z", "Landroidx/compose/ui/g0$c;", "element", "f", "(Landroidx/compose/ui/g0$c;)I", "Landroidx/compose/ui/g0$d;", "node", "g", "(Landroidx/compose/ui/g0$d;)I", "", "d", "(Landroidx/compose/ui/g0$d;)V", "a", "e", "remainingSet", "phase", "b", "(Landroidx/compose/ui/g0$d;II)V", "selfKindSet", "c", "Landroidx/compose/ui/focus/g0;", "o", "(Landroidx/compose/ui/focus/g0;)Z", "h", "Landroidx/collection/m2;", "", "Landroidx/collection/m2;", "classToKindSetMap", "I", "m", "()V", "Updated", "k", "Inserted", "l", "Removed", "j", "(I)Z", "includeSelfInTraversal", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNodeKind.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeKind.kt\nandroidx/compose/ui/node/NodeKindKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 ObjectIntMap.kt\nandroidx/collection/MutableObjectIntMap\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n1#1,441:1\n61#1:446\n61#1:448\n61#1:450\n61#1:452\n61#1:454\n61#1:456\n61#1:458\n61#1:460\n61#1:462\n61#1:464\n61#1:466\n61#1:468\n61#1:476\n61#1:478\n61#1:480\n61#1:482\n61#1:484\n61#1:486\n61#1:488\n61#1:490\n61#1:492\n61#1:494\n61#1:496\n61#1:498\n61#1:500\n61#1:502\n61#1:504\n61#1:506\n61#1:508\n61#1:510\n61#1:512\n61#1:514\n61#1:516\n61#1:518\n61#1:520\n61#1:522\n64#1:544\n64#1:547\n64#1:549\n64#1:551\n64#1:553\n64#1:555\n64#1:557\n64#1:559\n64#1:561\n64#1:563\n107#2:442\n163#2:443\n79#2:444\n83#2:445\n87#2:447\n91#2:449\n95#2:451\n99#2:453\n127#2:455\n123#2:457\n111#2:459\n103#2:461\n163#2:463\n107#2:465\n151#2:467\n79#2:474\n83#2:475\n87#2:477\n91#2:479\n95#2:481\n99#2:483\n103#2:485\n163#2:487\n107#2:489\n163#2:491\n107#2:493\n111#2:495\n115#2:497\n119#2:499\n123#2:501\n127#2:503\n131#2:505\n135#2:507\n139#2:509\n143#2:511\n147#2:513\n151#2:515\n155#2:517\n159#2:519\n167#2:521\n83#2:543\n83#2:545\n107#2:546\n163#2:548\n111#2:550\n87#2:552\n91#2:554\n103#2:556\n123#2:558\n127#2:560\n159#2:562\n688#3,5:469\n693#3,2:523\n57#4,4:525\n57#4,4:529\n57#4,4:533\n240#5,6:537\n240#5,6:564\n*S KotlinDebug\n*F\n+ 1 NodeKind.kt\nandroidx/compose/ui/node/NodeKindKt\n*L\n174#1:446\n177#1:448\n180#1:450\n183#1:452\n186#1:454\n190#1:456\n194#1:458\n197#1:460\n200#1:462\n203#1:464\n206#1:466\n209#1:468\n224#1:476\n227#1:478\n230#1:480\n233#1:482\n236#1:484\n239#1:486\n244#1:488\n246#1:490\n247#1:492\n249#1:494\n252#1:496\n255#1:498\n258#1:500\n261#1:502\n264#1:504\n267#1:506\n270#1:508\n273#1:510\n276#1:512\n279#1:514\n282#1:516\n285#1:518\n288#1:520\n291#1:522\n338#1:544\n345#1:547\n352#1:549\n359#1:551\n371#1:553\n374#1:555\n377#1:557\n381#1:559\n387#1:561\n392#1:563\n71#1:442\n71#1:443\n172#1:444\n174#1:445\n177#1:447\n180#1:449\n183#1:451\n186#1:453\n190#1:455\n194#1:457\n197#1:459\n200#1:461\n203#1:463\n206#1:465\n209#1:467\n222#1:474\n224#1:475\n227#1:477\n230#1:479\n233#1:481\n236#1:483\n239#1:485\n244#1:487\n246#1:489\n247#1:491\n249#1:493\n252#1:495\n255#1:497\n258#1:499\n261#1:501\n264#1:503\n267#1:505\n270#1:507\n273#1:509\n276#1:511\n279#1:513\n282#1:515\n285#1:517\n288#1:519\n291#1:521\n338#1:543\n341#1:545\n345#1:546\n352#1:548\n359#1:550\n371#1:552\n374#1:554\n377#1:556\n381#1:558\n387#1:560\n392#1:562\n221#1:469,5\n221#1:523,2\n303#1:525,4\n308#1:529,4\n313#1:533,4\n325#1:537,6\n433#1:564,6\n*E\n"})
public final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.collection.m2<Object> f34749a = y2.d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f34750b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f34751c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f34752d = 2;

    public static final void a(@qd.l g0.d dVar) {
        if (!dVar.Lb()) {
            u0.a.i("autoInvalidateInsertedNode called on unattached node");
        }
        b(dVar, -1, 1);
    }

    public static final void b(@qd.l g0.d dVar, int i10, int i11) throws Throwable {
        if (!(dVar instanceof m)) {
            c(dVar, i10 & dVar.Eb(), i11);
            return;
        }
        m mVar = (m) dVar;
        c(dVar, mVar.kc() & i10, i11);
        int i12 = (~mVar.kc()) & i10;
        for (g0.d dVarJc = mVar.jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
            b(dVarJc, i12, i11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void c(g0.d dVar, int i10, int i11) throws Throwable {
        if (i11 != 0 || dVar.Ib()) {
            if ((i10 & 2) != 0 && (dVar instanceof g0)) {
                j0.b((g0) dVar);
                if (i11 == 2) {
                    k.u(dVar, 2).X7();
                }
            }
            if ((i10 & 128) != 0 && i11 != 2) {
                k.z(dVar).f1();
            }
            if ((4194304 & i10) != 0 && i11 != 2) {
                l0.X1(k.z(dVar), false, 1, null);
            }
            if ((i10 & 256) != 0 && (dVar instanceof v)) {
                if (i11 == 1) {
                    l0 l0VarZ = k.z(dVar);
                    l0VarZ.h2(l0VarZ.f0() + 1);
                } else if (i11 == 2) {
                    k.z(dVar).h2(r0.f0() - 1);
                }
                if (i11 != 2) {
                    k.z(dVar).g1();
                }
            }
            if ((i10 & 4) != 0 && (dVar instanceof t)) {
                u.b((t) dVar);
            }
            if ((i10 & 8) != 0 && (dVar instanceof k2)) {
                k.z(dVar).u2(true);
            }
            if ((i10 & 64) != 0 && (dVar instanceof c2)) {
                d2.a((c2) dVar);
            }
            if ((i10 & 2048) != 0 && (dVar instanceof androidx.compose.ui.focus.g0)) {
                androidx.compose.ui.focus.g0 g0Var = (androidx.compose.ui.focus.g0) dVar;
                if (o(g0Var)) {
                    androidx.compose.ui.focus.h0.a(g0Var);
                }
            }
            if ((i10 & 4096) != 0 && (dVar instanceof androidx.compose.ui.focus.m)) {
                androidx.compose.ui.focus.n.b((androidx.compose.ui.focus.m) dVar);
            }
            if ((i10 & 2097152) != 0 && (dVar instanceof s0.g) && i11 == 2) {
                ((s0.g) dVar).Ba();
            }
        }
    }

    public static final void d(@qd.l g0.d dVar) {
        if (!dVar.Lb()) {
            u0.a.i("autoInvalidateRemovedNode called on unattached node");
        }
        b(dVar, -1, 2);
    }

    public static final void e(@qd.l g0.d dVar) {
        if (!dVar.Lb()) {
            u0.a.i("autoInvalidateUpdatedNode called on unattached node");
        }
        b(dVar, -1, 0);
    }

    public static final int f(@qd.l g0.c cVar) {
        int i10 = cVar instanceof androidx.compose.ui.layout.t0 ? 3 : 1;
        if (cVar instanceof androidx.compose.ui.draw.p) {
            i10 |= 4;
        }
        if (cVar instanceof androidx.compose.ui.semantics.x) {
            i10 |= 8;
        }
        if (cVar instanceof androidx.compose.ui.input.pointer.m0) {
            i10 |= 16;
        }
        if ((cVar instanceof androidx.compose.ui.modifier.d) || (cVar instanceof androidx.compose.ui.modifier.l)) {
            i10 |= 32;
        }
        if (cVar instanceof androidx.compose.ui.focus.k) {
            i10 |= 4096;
        }
        if (cVar instanceof androidx.compose.ui.focus.v) {
            i10 |= 2048;
        }
        if (cVar instanceof androidx.compose.ui.layout.w1) {
            i10 |= 256;
        }
        if (cVar instanceof androidx.compose.ui.layout.p2) {
            i10 |= 64;
        }
        if (cVar instanceof androidx.compose.ui.layout.d2) {
            i10 |= 4194304;
        }
        if (cVar instanceof androidx.compose.ui.layout.g2) {
            i10 |= 128;
        }
        return cVar instanceof androidx.compose.ui.relocation.a ? 524288 | i10 : i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int g(@qd.l g0.d dVar) {
        int i10;
        if (dVar.Eb() != 0) {
            return dVar.Eb();
        }
        androidx.collection.m2<Object> m2Var = f34749a;
        Class<?> cls = dVar.getClass();
        int i11 = m2Var.i(cls);
        if (i11 >= 0) {
            return m2Var.f6283c[i11];
        }
        int i12 = dVar instanceof g0 ? 3 : 1;
        if (dVar instanceof t) {
            i12 |= 4;
        }
        if (dVar instanceof k2) {
            i12 |= 8;
        }
        if (dVar instanceof f2) {
            i12 |= 16;
        }
        if (dVar instanceof androidx.compose.ui.modifier.j) {
            i12 |= 32;
        }
        if (dVar instanceof c2) {
            i12 |= 64;
        }
        if (dVar instanceof androidx.compose.ui.layout.f2) {
            i10 = 4194304;
        } else {
            if (!(dVar instanceof f0)) {
                if (dVar instanceof e1) {
                    i12 |= 128;
                }
                if (dVar instanceof v) {
                    i12 |= 256;
                }
                if (dVar instanceof androidx.compose.ui.layout.f) {
                    i12 |= 512;
                }
                if (dVar instanceof androidx.compose.ui.focus.z0) {
                    i12 |= 1024;
                }
                if (dVar instanceof androidx.compose.ui.focus.g0) {
                    i12 |= 2048;
                }
                if (dVar instanceof androidx.compose.ui.focus.m) {
                    i12 |= 4096;
                }
                if (dVar instanceof androidx.compose.ui.input.key.h) {
                    i12 |= 8192;
                }
                if (dVar instanceof androidx.compose.ui.input.rotary.c) {
                    i12 |= 16384;
                }
                if (dVar instanceof h) {
                    i12 |= 32768;
                }
                if (dVar instanceof androidx.compose.ui.input.key.l) {
                    i12 |= 131072;
                }
                if (dVar instanceof r2) {
                    i12 |= 262144;
                }
                if (dVar instanceof androidx.compose.ui.relocation.a) {
                    i12 |= 524288;
                }
                if (dVar instanceof u2) {
                    i12 |= 1048576;
                }
                if (dVar instanceof s0.g) {
                    i12 |= 2097152;
                }
                if (dVar instanceof androidx.compose.ui.layout.l) {
                    i12 |= 8388608;
                }
                m2Var.l0(cls, i12);
                return i12;
            }
            i10 = 4194432;
        }
        i12 |= i10;
        if (dVar instanceof v) {
        }
        if (dVar instanceof androidx.compose.ui.layout.f) {
        }
        if (dVar instanceof androidx.compose.ui.focus.z0) {
        }
        if (dVar instanceof androidx.compose.ui.focus.g0) {
        }
        if (dVar instanceof androidx.compose.ui.focus.m) {
        }
        if (dVar instanceof androidx.compose.ui.input.key.h) {
        }
        if (dVar instanceof androidx.compose.ui.input.rotary.c) {
        }
        if (dVar instanceof h) {
        }
        if (dVar instanceof androidx.compose.ui.input.key.l) {
        }
        if (dVar instanceof r2) {
        }
        if (dVar instanceof androidx.compose.ui.relocation.a) {
        }
        if (dVar instanceof u2) {
        }
        if (dVar instanceof s0.g) {
        }
        if (dVar instanceof androidx.compose.ui.layout.l) {
        }
        m2Var.l0(cls, i12);
        return i12;
    }

    public static final int h(@qd.l g0.d dVar) {
        if (!(dVar instanceof m)) {
            return g(dVar);
        }
        m mVar = (m) dVar;
        int iKc = mVar.kc();
        for (g0.d dVarJc = mVar.jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
            iKc |= h(dVarJc);
        }
        return iKc;
    }

    public static final boolean i(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    public static final boolean j(int i10) {
        return ((i10 & 128) != 0) | ((i10 & 4194304) != 0);
    }

    private static /* synthetic */ void k() {
    }

    private static /* synthetic */ void l() {
    }

    private static /* synthetic */ void m() {
    }

    public static final int n(int i10, int i11) {
        return i10 | i11;
    }

    private static final boolean o(androidx.compose.ui.focus.g0 g0Var) {
        e eVar = e.f34562b;
        eVar.b();
        g0Var.u9(eVar);
        return eVar.a();
    }
}