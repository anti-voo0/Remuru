package androidx.compose.ui.semantics;

import android.os.Trace;
import androidx.collection.a2;
import androidx.collection.q0;
import androidx.collection.r0;
import androidx.compose.ui.node.m1;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SemanticsOwner.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a)\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\b\u0010\t\u001a3\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b*\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u000f\u001a\u00020\u0001*\u00020\u0005H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a5\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0012H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0005*\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001b\"\u001e\u0010 \u001a\u00020\u0001*\u00020\u00058@X\u0080\u0004¢\u0006\f\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010\u0010\"\u0018\u0010\"\u001a\u00020\u0001*\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0010\"\u0018\u0010$\u001a\u00020\u0001*\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0010¨\u0006%"}, d2 = {"Landroidx/compose/ui/semantics/d0;", "", "mergingEnabled", "skipDeactivatedNodes", "", "Landroidx/compose/ui/semantics/z;", "b", "(Landroidx/compose/ui/semantics/d0;ZZ)Ljava/util/List;", "a", "(Landroidx/compose/ui/semantics/d0;Z)Ljava/util/List;", "useUnmergedTree", "", "", "d", "(Landroidx/compose/ui/semantics/d0;ZZ)Ljava/util/Map;", "o", "(Landroidx/compose/ui/semantics/z;)Z", "customRootNodeId", "Lkotlin/Function1;", "shouldIgnoreNode", "Landroidx/collection/q0;", "Landroidx/compose/ui/semantics/b0;", "g", "(Landroidx/compose/ui/semantics/d0;ILkotlin/jvm/functions/Function1;)Landroidx/collection/q0;", "l", "(Landroidx/compose/ui/semantics/z;)Landroidx/compose/ui/semantics/z;", "Lo0/j;", "Lo0/j;", "DefaultFakeNodeBounds", "m", "n", "(Landroidx/compose/ui/semantics/z;)V", "isHidden", "p", "isPartiallyOffscreenInScrollParent", "q", "isScrollNode", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsOwner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsOwner.kt\nandroidx/compose/ui/semantics/SemanticsOwnerKt\n+ 2 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,370:1\n27#2,5:371\n1#3:376\n35#4,5:377\n*S KotlinDebug\n*F\n+ 1 SemanticsOwner.kt\nandroidx/compose/ui/semantics/SemanticsOwnerKt\n*L\n166#1:371,5\n121#1:377,5\n*E\n"})
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final o0.j f35906a = new o0.j(0.0f, 0.0f, 10.0f, 10.0f);

    @qd.l
    public static final List<z> b(@qd.l d0 d0Var, boolean z10, boolean z11) {
        return CollectionsKt.a6(((LinkedHashMap) d(d0Var, !z10, z11)).values());
    }

    public static /* synthetic */ List c(d0 d0Var, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        return b(d0Var, z10, z11);
    }

    @qd.l
    public static final Map<Integer, z> d(@qd.l d0 d0Var, boolean z10, boolean z11) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        z zVarE = z10 ? d0Var.e() : d0Var.d();
        if (z11 && zVarE.u().c0()) {
            return linkedHashMap;
        }
        f(linkedHashMap, z11, zVarE);
        return linkedHashMap;
    }

    public static /* synthetic */ Map e(d0 d0Var, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        return d(d0Var, z10, z11);
    }

    private static final void f(Map<Integer, z> map, boolean z10, z zVar) {
        map.put(Integer.valueOf(zVar.s()), zVar);
        List listQ = z.q(zVar, false, false, !z10, 3, null);
        int size = listQ.size();
        for (int i10 = 0; i10 < size; i10++) {
            f(map, z10, (z) listQ.get(i10));
        }
    }

    @qd.l
    public static final q0<b0> g(@qd.l d0 d0Var, int i10, @qd.l Function1<? super z, Boolean> function1) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            z zVarE = d0Var.e();
            if (zVarE.u().b0() && zVarE.u().z()) {
                o0.j jVarM = zVarE.m();
                a2 a2Var = new a2(48);
                q qVar = new q();
                qVar.c(androidx.compose.ui.unit.u.e(jVarM));
                j(zVarE, a2Var, function1, i10, zVarE, new q(), qVar);
                return a2Var;
            }
            return r0.c();
        } finally {
            Trace.endSection();
        }
    }

    private static final void h(a2<b0> a2Var, Function1<? super z, Boolean> function1, z zVar, int i10, z zVar2, l0 l0Var, l0 l0Var2) {
        if (!zVar2.u().b0() || !zVar2.u().z() || l0Var2.isEmpty()) {
            if (zVar2.H()) {
                i(a2Var, zVar, i10, zVar2);
                return;
            }
            return;
        }
        o0.j jVarE = zVar2.E();
        if (jVarE.L()) {
            jVarE = zVar2.F();
        }
        androidx.compose.ui.unit.t tVarE = androidx.compose.ui.unit.u.e(jVarE);
        l0 l0Var3 = l0Var;
        l0Var.c(tVarE);
        if (l0Var.a(l0Var2)) {
            a2Var.j0(k(zVar, i10, zVar2), new b0(zVar2, l0Var.getBounds()));
            List<z> listB = zVar2.B();
            int size = listB.size() - 1;
            while (-1 < size) {
                if (!function1.invoke(listB.get(size)).booleanValue()) {
                    h(a2Var, function1, zVar, i10, listB.get(size), l0Var3, l0Var2);
                }
                size--;
                l0Var3 = l0Var;
            }
            if (o(zVar2)) {
                l0Var2.b(tVarE);
            }
        }
    }

    private static final void i(a2<b0> a2Var, z zVar, int i10, z zVar2) {
        androidx.compose.ui.layout.q0 q0VarT;
        z zVarX = zVar2.x();
        a2Var.j0(k(zVar, i10, zVar2), new b0(zVar2, androidx.compose.ui.unit.u.e((zVarX == null || (q0VarT = zVarX.t()) == null || !((androidx.compose.ui.node.l0) q0VarT).b0()) ? f35906a : zVarX.m())));
    }

    private static final void j(z zVar, a2<b0> a2Var, Function1<? super z, Boolean> function1, int i10, z zVar2, l0 l0Var, l0 l0Var2) {
        int i11 = i10;
        boolean z10 = (zVar2.u().b0() && zVar2.u().z()) ? false : true;
        if (!l0Var2.isEmpty() || zVar2.s() == zVar.s()) {
            if (!z10 || zVar2.H()) {
                androidx.compose.ui.unit.t tVarE = androidx.compose.ui.unit.u.e(zVar2.E());
                l0 l0Var3 = l0Var;
                l0Var3.c(tVarE);
                int iK = k(zVar, i10, zVar2);
                if (!l0Var.a(l0Var2)) {
                    if (zVar2.H()) {
                        i(a2Var, zVar, i10, zVar2);
                        return;
                    } else {
                        if (iK == i11) {
                            a2Var.j0(iK, new b0(zVar2, l0Var.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                a2Var.j0(iK, new b0(zVar2, l0Var3.getBounds()));
                List<z> listB = zVar2.B();
                if (androidx.compose.ui.l.f34033j && zVar2.G().t() && p(zVar2)) {
                    q qVar = new q();
                    qVar.c(androidx.compose.ui.unit.u.e(zVar2.F()));
                    int size = listB.size() - 1;
                    while (-1 < size) {
                        if (!function1.invoke(listB.get(size)).booleanValue()) {
                            h(a2Var, function1, zVar, i11, listB.get(size), new q(), qVar);
                        }
                        size--;
                        i11 = i10;
                    }
                } else {
                    int size2 = listB.size() - 1;
                    while (-1 < size2) {
                        if (!function1.invoke(listB.get(size2)).booleanValue()) {
                            j(zVar, a2Var, function1, i10, listB.get(size2), l0Var3, l0Var2);
                        }
                        size2--;
                        l0Var3 = l0Var;
                    }
                }
                if (o(zVar2)) {
                    l0Var2.b(tVarE);
                }
            }
        }
    }

    private static final int k(z zVar, int i10, z zVar2) {
        return zVar2.s() == zVar.s() ? i10 : zVar2.s();
    }

    private static final z l(z zVar) {
        for (z zVarX = zVar.x(); zVarX != null; zVarX = zVarX.x()) {
            if (q(zVarX)) {
                return zVarX;
            }
        }
        return null;
    }

    public static final boolean m(@qd.l z zVar) {
        if (zVar.K()) {
            return true;
        }
        s sVarG = zVar.G();
        f0 f0Var = f0.f35911a;
        return sVarG.e(f0Var.l()) || zVar.G().e(f0Var.r());
    }

    public static /* synthetic */ void n(z zVar) {
    }

    public static final boolean o(@qd.l z zVar) {
        if (m(zVar)) {
            return false;
        }
        return zVar.G().t() || zVar.G().i();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final boolean p(z zVar) {
        androidx.compose.ui.layout.j0 j0VarX;
        m1 m1VarF;
        z zVarL = l(zVar);
        if (zVarL != null) {
            m1 m1VarF2 = zVar.f();
            androidx.compose.ui.layout.j0 j0VarX2 = null;
            if (m1VarF2 == null) {
                j0VarX = null;
                m1VarF = zVarL.f();
                if (m1VarF != null) {
                    if (!m1VarF.z()) {
                        m1VarF = null;
                    }
                    if (m1VarF != null) {
                        j0VarX2 = m1VarF.X();
                    }
                }
                if (j0VarX != null && j0VarX2 != null) {
                    o0.j jVarC0 = j0VarX2.c0(j0VarX, false);
                    o0.g.f114490b.getClass();
                    return !jVarC0.equals(jVarC0.K(o0.k.c(o0.g.f114491c, androidx.compose.ui.unit.w.h(j0VarX2.b()))));
                }
            } else {
                if (!m1VarF2.z()) {
                    m1VarF2 = null;
                }
                if (m1VarF2 != null) {
                    j0VarX = m1VarF2.X();
                }
                m1VarF = zVarL.f();
                if (m1VarF != null) {
                }
                if (j0VarX != null) {
                    o0.j jVarC02 = j0VarX2.c0(j0VarX, false);
                    o0.g.f114490b.getClass();
                    return !jVarC02.equals(jVarC02.K(o0.k.c(o0.g.f114491c, androidx.compose.ui.unit.w.h(j0VarX2.b()))));
                }
            }
        }
        return false;
    }

    private static final boolean q(z zVar) {
        s sVarG = zVar.G();
        f0 f0Var = f0.f35911a;
        return sVarG.e(f0Var.U()) || zVar.G().e(f0Var.m());
    }
}