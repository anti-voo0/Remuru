package androidx.compose.ui.input.pointer;

import androidx.collection.i1;
import androidx.collection.n2;
import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HitPathTracker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u000f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0003J%\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010!R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0\"8\u0006¢\u0006\f\n\u0004\b\r\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010'¨\u0006)"}, d2 = {"Landroidx/compose/ui/input/pointer/q;", "", "<init>", "()V", "Landroidx/collection/i1;", "Landroidx/compose/ui/input/pointer/f0;", "changes", "Landroidx/compose/ui/layout/j0;", "parentCoordinates", "Landroidx/compose/ui/input/pointer/h;", "internalPointerEvent", "", "isInBounds", "a", "(Landroidx/collection/i1;Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/input/pointer/h;Z)Z", "f", "e", "(Landroidx/compose/ui/input/pointer/h;)Z", "", "d", "Landroidx/compose/ui/g0$d;", "pointerInputModifierNode", "i", "(Landroidx/compose/ui/g0$d;)V", "c", "", "pointerIdValue", "Landroidx/collection/n2;", "Landroidx/compose/ui/input/pointer/p;", "hitNodes", "h", "(JLandroidx/collection/n2;)V", "b", "(Landroidx/compose/ui/input/pointer/h;)V", "Landroidx/compose/runtime/collection/d;", "Landroidx/compose/runtime/collection/d;", "g", "()Landroidx/compose/runtime/collection/d;", "children", "Landroidx/collection/n2;", "removeMatchingPointerInputModifierNodeList", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nHitPathTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HitPathTracker.kt\nandroidx/compose/ui/input/pointer/NodeParent\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,708:1\n1107#2:709\n1085#2,2:710\n424#3,8:712\n424#3,8:720\n424#3,8:728\n424#3,8:736\n472#3:744\n424#3,8:745\n44#3:753\n472#3:754\n*S KotlinDebug\n*F\n+ 1 HitPathTracker.kt\nandroidx/compose/ui/input/pointer/NodeParent\n*L\n244#1:709\n244#1:710,2\n256#1:712,8\n283#1:720,8\n303#1:728,8\n312#1:736,8\n329#1:744\n353#1:745,8\n357#1:753\n358#1:754\n*E\n"})
public class q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f33943c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<p> f33944a = new androidx.compose.runtime.collection.d<>(new p[16], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final n2<q> f33945b = new n2<>(10, null);

    public boolean a(@qd.l i1<f0> i1Var, @qd.l androidx.compose.ui.layout.j0 j0Var, @qd.l h hVar, boolean z10) {
        androidx.compose.runtime.collection.d<p> dVar = this.f33944a;
        Object[] objArr = dVar.f29587a;
        int iJ = dVar.J();
        boolean z11 = false;
        for (int i10 = 0; i10 < iJ; i10++) {
            z11 = ((p) objArr[i10]).a(i1Var, j0Var, hVar, z10) || z11;
        }
        return z11;
    }

    public void b(@qd.l h hVar) {
        int iJ = this.f33944a.J();
        while (true) {
            iJ--;
            if (-1 >= iJ) {
                return;
            }
            if (((p) this.f33944a.f29587a[iJ]).m().i()) {
                this.f33944a.g0(iJ);
            }
        }
    }

    public final void c() {
        this.f33944a.clear();
    }

    public void d() {
        androidx.compose.runtime.collection.d<p> dVar = this.f33944a;
        Object[] objArr = dVar.f29587a;
        int iJ = dVar.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            ((p) objArr[i10]).d();
        }
    }

    public boolean e(@qd.l h hVar) {
        androidx.compose.runtime.collection.d<p> dVar = this.f33944a;
        Object[] objArr = dVar.f29587a;
        int iJ = dVar.J();
        boolean z10 = false;
        for (int i10 = 0; i10 < iJ; i10++) {
            z10 = ((p) objArr[i10]).e(hVar) || z10;
        }
        b(hVar);
        return z10;
    }

    public boolean f(@qd.l i1<f0> i1Var, @qd.l androidx.compose.ui.layout.j0 j0Var, @qd.l h hVar, boolean z10) {
        androidx.compose.runtime.collection.d<p> dVar = this.f33944a;
        Object[] objArr = dVar.f29587a;
        int iJ = dVar.J();
        boolean z11 = false;
        for (int i10 = 0; i10 < iJ; i10++) {
            z11 = ((p) objArr[i10]).f(i1Var, j0Var, hVar, z10) || z11;
        }
        return z11;
    }

    @qd.l
    public final androidx.compose.runtime.collection.d<p> g() {
        return this.f33944a;
    }

    public void h(long j10, @qd.l n2<p> n2Var) {
        androidx.compose.runtime.collection.d<p> dVar = this.f33944a;
        Object[] objArr = dVar.f29587a;
        int iJ = dVar.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            ((p) objArr[i10]).h(j10, n2Var);
        }
    }

    public void i(@qd.l g0.d dVar) {
        this.f33945b.l0();
        this.f33945b.a0(this);
        while (this.f33945b.I()) {
            q qVar = (q) this.f33945b.J0(r0.f6298b - 1);
            int i10 = 0;
            while (i10 < qVar.f33944a.J()) {
                p pVar = (p) qVar.f33944a.f29587a[i10];
                if (Intrinsics.g(pVar.l(), dVar)) {
                    qVar.f33944a.remove(pVar);
                    pVar.d();
                } else {
                    this.f33945b.a0(pVar);
                    i10++;
                }
            }
        }
    }
}