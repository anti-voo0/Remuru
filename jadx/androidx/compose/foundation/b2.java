package androidx.compose.foundation;

import android.view.KeyEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Clickable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0011\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u0015J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u0018J\u001f\u0010 \u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b(\u0010%J\u0017\u0010*\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010+J'\u0010.\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020,2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\"2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000eH\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u000eH\u0016¢\u0006\u0004\b5\u00104JS\u00106\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00062\u0006\u00100\u001a\u000208H\u0004¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u00062\u0006\u00100\u001a\u000208H\u0004¢\u0006\u0004\b;\u0010:R\u0018\u0010>\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006B"}, d2 = {"Landroidx/compose/foundation/b2;", "Landroidx/compose/foundation/d;", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/foundation/e4;", "indicationNodeFactory", "", "useLocalIndication", "enabled", "", "onClickLabel", "Landroidx/compose/ui/semantics/n;", "role", "Lkotlin/Function0;", "", "onClick", "<init>", "(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/input/pointer/f0;", "down", "kd", "(Landroidx/compose/ui/input/pointer/f0;)V", "Ls0/f;", "ld", "(Ls0/f;)V", "up", "od", "pd", "Landroidx/compose/ui/input/pointer/s;", "pointerEvent", "Landroidx/compose/ui/unit/v;", "bounds", "nd", "(Landroidx/compose/ui/input/pointer/s;J)V", "Ls0/c;", "indirectPointerEvent", "md", "(Ls0/c;)V", "id", "(Landroidx/compose/ui/input/pointer/s;)V", "jd", "indirectPointer", "hd", "(Z)V", "Landroidx/compose/ui/input/pointer/u;", "pass", "f7", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V", "event", "v8", "(Ls0/c;Landroidx/compose/ui/input/pointer/u;)V", "s4", "()V", "Ba", "qd", "(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/input/key/c;", "Zc", "(Landroid/view/KeyEvent;)Z", "ad", "Q1", "Landroidx/compose/ui/input/pointer/f0;", "downEvent", "p2", "Ls0/f;", "indirectDownEvent", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableNode\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2354:1\n88#2:2355\n35#2,5:2356\n89#2:2361\n103#2:2362\n35#2,5:2363\n104#2:2368\n88#2:2369\n35#2,5:2370\n89#2:2375\n103#2:2376\n35#2,5:2377\n104#2:2382\n103#2:2383\n35#2,5:2384\n104#2:2389\n103#2:2390\n35#2,5:2391\n104#2:2396\n103#2:2397\n35#2,5:2398\n104#2:2403\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableNode\n*L\n893#1:2355\n893#1:2356,5\n893#1:2361\n911#1:2362\n911#1:2363,5\n911#1:2368\n915#1:2369\n915#1:2370,5\n915#1:2375\n975#1:2376\n975#1:2377,5\n975#1:2382\n984#1:2383\n984#1:2384,5\n984#1:2389\n998#1:2390\n998#1:2391,5\n998#1:2396\n1008#1:2397\n1008#1:2398,5\n1008#1:2403\n*E\n"})
public class b2 extends d {

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    public static final int f7833w2 = 8;

    @qd.m
    private androidx.compose.ui.input.pointer.f0 Q1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @qd.m
    private s0.f f7834p2;

    private b2(androidx.compose.foundation.interaction.j jVar, e4 e4Var, boolean z10, boolean z11, String str, androidx.compose.ui.semantics.n nVar, Function0<Unit> function0) {
        super(jVar, e4Var, z10, z11, str, nVar, function0, null);
    }

    private final void hd(boolean z10) {
        if (z10) {
            this.f7834p2 = null;
        } else {
            this.Q1 = null;
        }
        Qc(z10);
    }

    private final void id(androidx.compose.ui.input.pointer.s sVar) {
        if (this.Q1 != null) {
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            int size = listE.size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.compose.ui.input.pointer.f0 f0Var = listE.get(i10);
                if (f0Var.J() && !f0Var.equals(this.Q1)) {
                    hd(false);
                    return;
                }
            }
        }
    }

    private final void jd(s0.c cVar) {
        if (this.f7834p2 != null) {
            List<s0.f> listC = cVar.c();
            int size = listC.size();
            for (int i10 = 0; i10 < size; i10++) {
                s0.f fVar = listC.get(i10);
                if (fVar.j() && !fVar.equals(this.f7834p2)) {
                    hd(true);
                    return;
                }
            }
        }
    }

    private final void kd(androidx.compose.ui.input.pointer.f0 f0Var) {
        f0Var.a();
        this.Q1 = f0Var;
        if (Mc()) {
            if (k2.f9698j) {
                Tc(f0Var);
            } else {
                Vc(f0Var.x(), false);
            }
        }
    }

    private final void ld(s0.f fVar) {
        fVar.a();
        this.f7834p2 = fVar;
        if (Mc()) {
            if (k2.f9698j) {
                Uc(fVar);
            } else {
                Vc(fVar.c(), true);
            }
        }
    }

    private final void md(s0.c cVar) {
        float fG = ((androidx.compose.ui.platform.l5) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.G())).g();
        List<s0.f> listC = cVar.c();
        int size = listC.size();
        for (int i10 = 0; i10 < size; i10++) {
            s0.f fVar = listC.get(i10);
            long jC = fVar.c();
            s0.f fVar2 = this.f7834p2;
            Intrinsics.m(fVar2);
            boolean z10 = Math.abs(o0.g.m(o0.g.v(jC, fVar2.c()))) > fG;
            if (fVar.j() || z10) {
                hd(true);
                return;
            }
        }
    }

    private final void nd(androidx.compose.ui.input.pointer.s sVar, long j10) {
        long jNc = Nc(j10);
        List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
        int size = listE.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.compose.ui.input.pointer.f0 f0Var = listE.get(i10);
            if (f0Var.J() || androidx.compose.ui.input.pointer.t.j(f0Var, j10, jNc)) {
                hd(false);
                return;
            }
        }
    }

    private final void od(androidx.compose.ui.input.pointer.f0 f0Var) {
        f0Var.a();
        if (Mc()) {
            androidx.compose.ui.input.pointer.f0 f0Var2 = this.Q1;
            Intrinsics.m(f0Var2);
            Sc(f0Var2.x(), false);
            Oc().invoke();
        }
        this.Q1 = null;
    }

    private final void pd(s0.f fVar) {
        fVar.a();
        if (Mc()) {
            s0.f fVar2 = this.f7834p2;
            Intrinsics.m(fVar2);
            Sc(fVar2.c(), true);
            Oc().invoke();
        }
        this.f7834p2 = null;
    }

    @Override // s0.g
    public void Ba() {
        hd(true);
    }

    @Override // androidx.compose.foundation.d
    protected final boolean Zc(@qd.l KeyEvent keyEvent) {
        return false;
    }

    @Override // androidx.compose.foundation.d
    protected final boolean ad(@qd.l KeyEvent keyEvent) {
        Oc().invoke();
        return true;
    }

    @Override // androidx.compose.foundation.d, androidx.compose.ui.node.f2
    public void f7(@qd.l androidx.compose.ui.input.pointer.s sVar, @qd.l androidx.compose.ui.input.pointer.u uVar, long j10) {
        super.f7(sVar, uVar, j10);
        if (uVar != androidx.compose.ui.input.pointer.u.Main) {
            if (uVar == androidx.compose.ui.input.pointer.u.Final) {
                id(sVar);
            }
        } else {
            if (this.Q1 == null) {
                if (androidx.compose.foundation.gestures.j5.q(sVar, true, false, 2, null)) {
                    kd(sVar.e().get(0));
                    return;
                }
                return;
            }
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            int size = listE.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (!androidx.compose.ui.input.pointer.t.d(listE.get(i10))) {
                    nd(sVar, j10);
                    return;
                }
            }
            od(sVar.e().get(0));
        }
    }

    public final void qd(@qd.m androidx.compose.foundation.interaction.j jVar, @qd.m e4 e4Var, boolean z10, boolean z11, @qd.m String str, @qd.m androidx.compose.ui.semantics.n nVar, @qd.l Function0<Unit> function0) {
        gd(jVar, e4Var, z10, z11, str, nVar, function0);
    }

    @Override // androidx.compose.foundation.d, androidx.compose.ui.node.f2
    public void s4() {
        super.s4();
        hd(false);
    }

    @Override // androidx.compose.foundation.d, s0.g
    public void v8(@qd.l s0.c cVar, @qd.l androidx.compose.ui.input.pointer.u uVar) {
        super.v8(cVar, uVar);
        if (uVar != androidx.compose.ui.input.pointer.u.Main) {
            if (uVar == androidx.compose.ui.input.pointer.u.Final) {
                jd(cVar);
                return;
            }
            return;
        }
        if (this.f7834p2 == null) {
            List<s0.f> listC = cVar.c();
            int size = listC.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (androidx.compose.foundation.gestures.b3.h(listC.get(i10))) {
                    ld(cVar.c().get(0));
                    return;
                }
            }
            return;
        }
        List<s0.f> listC2 = cVar.c();
        int size2 = listC2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            if (!a2.g(listC2.get(i11))) {
                md(cVar);
                return;
            }
        }
        pd(cVar.c().get(0));
    }

    public b2(androidx.compose.foundation.interaction.j jVar, e4 e4Var, boolean z10, boolean z11, String str, androidx.compose.ui.semantics.n nVar, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        super(jVar, e4Var, z10, z11, str, nVar, function0, null);
    }
}