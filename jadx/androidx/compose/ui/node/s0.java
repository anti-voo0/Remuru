package androidx.compose.ui.node;

import androidx.compose.material3.ob;
import androidx.compose.ui.node.l0;
import androidx.compose.ui.node.y0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LayoutTreeConsistencyChecker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\f*\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/node/s0;", "", "Landroidx/compose/ui/node/l0;", "root", "Landroidx/compose/ui/node/p;", "relayoutNodes", "", "Landroidx/compose/ui/node/y0$a;", "postponedMeasureRequests", "<init>", "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/p;Ljava/util/List;)V", "node", "", "c", "(Landroidx/compose/ui/node/l0;)Z", "b", "", "f", "(Landroidx/compose/ui/node/l0;)Ljava/lang/String;", "d", "()Ljava/lang/String;", "", "a", "()V", "Landroidx/compose/ui/node/l0;", "Landroidx/compose/ui/node/p;", "Ljava/util/List;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLayoutTreeConsistencyChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutTreeConsistencyChecker.kt\nandroidx/compose/ui/node/LayoutTreeConsistencyChecker\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,155:1\n35#2,5:156\n118#2:161\n35#2,5:162\n119#2:167\n103#2:168\n35#2,5:169\n104#2:174\n118#2:175\n35#2,5:176\n119#2:181\n35#2,5:182\n*S KotlinDebug\n*F\n+ 1 LayoutTreeConsistencyChecker.kt\nandroidx/compose/ui/node/LayoutTreeConsistencyChecker\n*L\n45#1:156,5\n59#1:161\n59#1:162,5\n59#1:167\n86#1:168\n86#1:169,5\n86#1:174\n94#1:175\n94#1:176,5\n94#1:181\n148#1:182,5\n*E\n"})
public final class s0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f34795d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final l0 f34796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final p f34797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final List<y0.a> f34798c;

    public s0(@qd.l l0 l0Var, @qd.l p pVar, @qd.l List<y0.a> list) {
        this.f34796a = l0Var;
        this.f34797b = pVar;
        this.f34798c = list;
    }

    private final boolean b(l0 l0Var) {
        y0.a aVar;
        l0 l0VarL0 = l0Var.L0();
        y0.a aVar2 = null;
        l0.e eVarP0 = l0VarL0 != null ? l0VarL0.p0() : null;
        if (l0Var.b0() || (l0Var.M0() != Integer.MAX_VALUE && l0VarL0 != null && l0VarL0.b0())) {
            if (l0Var.w0()) {
                List<y0.a> list = this.f34798c;
                int size = list.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        aVar = null;
                        break;
                    }
                    aVar = list.get(i10);
                    y0.a aVar3 = aVar;
                    if (Intrinsics.g(aVar3.a(), l0Var) && !aVar3.c()) {
                        break;
                    }
                    i10++;
                }
                if (aVar != null) {
                    return true;
                }
            }
            if (l0Var.c0()) {
                return true;
            }
            if (l0Var.w0()) {
                return this.f34797b.e(l0Var) || l0Var.p0() == l0.e.LookaheadMeasuring || (l0VarL0 != null && l0VarL0.w0()) || ((l0VarL0 != null && l0VarL0.r0()) || eVarP0 == l0.e.Measuring);
            }
            if (l0Var.o0()) {
                if (!this.f34797b.e(l0Var) && l0VarL0 != null && !l0VarL0.w0() && !l0VarL0.o0() && eVarP0 != l0.e.Measuring && eVarP0 != l0.e.LayingOut) {
                    List<y0.a> list2 = this.f34798c;
                    int size2 = list2.size();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= size2) {
                            if (l0Var.p0() == l0.e.Measuring || l0Var.p0() == l0.e.LayingOut) {
                                break;
                            }
                            return false;
                        }
                        if (Intrinsics.g(list2.get(i11).a(), l0Var)) {
                            break;
                        }
                        i11++;
                    }
                }
                return true;
            }
        }
        if (Intrinsics.g(l0Var.n1(), Boolean.TRUE)) {
            if (l0Var.r0()) {
                List<y0.a> list3 = this.f34798c;
                int size3 = list3.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size3) {
                        break;
                    }
                    y0.a aVar4 = list3.get(i12);
                    y0.a aVar5 = aVar4;
                    if (Intrinsics.g(aVar5.a(), l0Var) && aVar5.c()) {
                        aVar2 = aVar4;
                        break;
                    }
                    i12++;
                }
                if (aVar2 != null) {
                    return true;
                }
            }
            if (l0Var.r0()) {
                return this.f34797b.f(l0Var, true) || (l0VarL0 != null && l0VarL0.r0()) || eVarP0 == l0.e.LookaheadMeasuring || (l0VarL0 != null && l0VarL0.w0() && Intrinsics.g(l0Var.t0(), l0Var));
            }
            if (l0Var.q0() && !this.f34797b.f(l0Var, true) && l0VarL0 != null && !l0VarL0.r0() && !l0VarL0.q0() && eVarP0 != l0.e.LookaheadMeasuring && eVarP0 != l0.e.LookaheadLayingOut && (!l0VarL0.o0() || !Intrinsics.g(l0Var.t0(), l0Var))) {
                return false;
            }
        }
        return true;
    }

    private final boolean c(l0 l0Var) {
        if (!b(l0Var)) {
            return false;
        }
        List listW = l0Var.W();
        int size = listW.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!c((l0) listW.get(i10))) {
                return false;
            }
        }
        return true;
    }

    private final String d() {
        StringBuilder sbA = ob.a("Tree state:\n");
        e(this, sbA, this.f34796a, 0);
        return sbA.toString();
    }

    private static final void e(s0 s0Var, StringBuilder sb2, l0 l0Var, int i10) {
        String strF = s0Var.f(l0Var);
        if (strF.length() > 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append("..");
            }
            sb2.append(strF);
            sb2.append('\n');
            i10++;
        }
        List listW = l0Var.W();
        int size = listW.size();
        for (int i12 = 0; i12 < size; i12++) {
            e(s0Var, sb2, (l0) listW.get(i12), i10);
        }
    }

    private final String f(l0 l0Var) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(l0Var);
        sb2.append("[" + l0Var.p0() + ']');
        if (!l0Var.b0()) {
            sb2.append("[!isPlaced]");
        }
        sb2.append("[measuredByParent=" + l0Var.A0() + ']');
        if (!b(l0Var)) {
            sb2.append("[INCONSISTENT]");
        }
        return sb2.toString();
    }

    public final void a() {
        if (c(this.f34796a)) {
            return;
        }
        System.out.println((Object) d());
        throw new IllegalStateException("Inconsistency found!");
    }
}