package androidx.compose.ui.input.pointer;

import androidx.collection.h2;
import androidx.collection.n2;
import androidx.compose.ui.g0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HitPathTracker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0017\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010#R\u0016\u0010&\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010'\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010#R\u0016\u0010(\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010#R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u00100\u001a\u00020,8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/R \u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00102¨\u00064"}, d2 = {"Landroidx/compose/ui/input/pointer/f;", "", "Landroidx/compose/ui/layout/j0;", "rootCoordinates", "<init>", "(Landroidx/compose/ui/layout/j0;)V", "Landroidx/compose/ui/g0$d;", "pointerInputNode", "", "j", "(Landroidx/compose/ui/g0$d;)V", "", "pointerId", "Landroidx/collection/n2;", "Landroidx/compose/ui/input/pointer/p;", "hitNodes", "i", "(JLandroidx/collection/n2;)V", "Landroidx/compose/ui/input/pointer/e0;", "", "pointerInputNodes", "", "prunePointerIdsAndChangesNotInNodesList", "b", "(JLjava/util/List;Z)V", "Landroidx/compose/ui/input/pointer/h;", "internalPointerEvent", "isInBounds", "e", "(Landroidx/compose/ui/input/pointer/h;Z)Z", "d", "()V", "h", "a", "Landroidx/compose/ui/layout/j0;", "Z", "dispatchingEvent", "c", "dispatchCancelAfterDispatchedEvent", "clearNodeCacheAfterDispatchedEvent", "removeSpecificNodesAfterDispatchedEvent", "f", "Landroidx/collection/n2;", "nodesToRemove", "Landroidx/compose/ui/input/pointer/q;", "g", "Landroidx/compose/ui/input/pointer/q;", "()Landroidx/compose/ui/input/pointer/q;", "root", "Landroidx/collection/h2;", "Landroidx/collection/h2;", "hitPointerIdsAndNodesForPruningNonMatches", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nHitPathTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HitPathTracker.kt\nandroidx/compose/ui/input/pointer/HitPathTracker\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 3 PointerIdArray.kt\nandroidx/compose/ui/input/pointer/util/PointerIdArray\n+ 4 LongObjectMap.kt\nandroidx/collection/MutableLongObjectMap\n+ 5 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 LongObjectMap.kt\nandroidx/collection/LongObjectMap\n+ 8 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,708:1\n348#2,7:709\n128#3:716\n128#3:721\n679#4:717\n679#4:722\n1516#5:718\n1516#5:723\n1#6:719\n1#6:720\n1#6:724\n382#7,4:725\n354#7,6:729\n364#7,3:736\n367#7,9:740\n386#7:749\n1399#8:735\n1270#8:739\n*S KotlinDebug\n*F\n+ 1 HitPathTracker.kt\nandroidx/compose/ui/input/pointer/HitPathTracker\n*L\n89#1:709,7\n93#1:716\n112#1:721\n97#1:717\n116#1:722\n100#1:718\n117#1:723\n97#1:719\n116#1:724\n129#1:725,4\n129#1:729,6\n129#1:736,3\n129#1:740,9\n129#1:749\n129#1:735\n129#1:739\n*E\n"})
public final class f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f33834i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.layout.j0 f33835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f33836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f33838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f33839e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final n2<g0.d> f33840f = new n2<>(0, 1, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final q f33841g = new q();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final h2<n2<p>> f33842h = new h2<>(10);

    /* JADX INFO: compiled from: HitPathTracker.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g0.d f33844c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(g0.d dVar) {
            super(0);
            this.f33844c = dVar;
        }

        public final void d() {
            f.this.j(this.f33844c);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    public f(@qd.l androidx.compose.ui.layout.j0 j0Var) {
        this.f33835a = j0Var;
    }

    public static /* synthetic */ void c(f fVar, long j10, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        fVar.b(j10, list, z10);
    }

    public static /* synthetic */ boolean f(f fVar, h hVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return fVar.e(hVar, z10);
    }

    private final void i(long j10, n2<p> n2Var) {
        this.f33841g.h(j10, n2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(g0.d dVar) {
        if (!this.f33836b) {
            this.f33841g.i(dVar);
        } else {
            this.f33839e = true;
            this.f33840f.a0(dVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(long j10, @qd.l List<? extends g0.d> list, boolean z10) {
        Object obj;
        q qVar = this.f33841g;
        int size = list.size();
        boolean z11 = true;
        for (int i10 = 0; i10 < size; i10++) {
            g0.d dVar = list.get(i10);
            if (dVar.Lb()) {
                dVar.Yb(new a(dVar));
                if (z11) {
                    androidx.compose.runtime.collection.d<p> dVarG = qVar.g();
                    Object[] objArr = dVarG.f29587a;
                    int iJ = dVarG.J();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= iJ) {
                            obj = null;
                            break;
                        }
                        obj = objArr[i11];
                        if (Intrinsics.g(((p) obj).l(), dVar)) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                    p pVar = (p) obj;
                    if (pVar != null) {
                        pVar.o();
                        pVar.m().a(j10);
                        if (z10) {
                            h2<n2<p>> h2Var = this.f33842h;
                            Object objN = h2Var.n(j10);
                            if (objN == null) {
                                objN = new n2(0, 1, null);
                                h2Var.j0(j10, objN);
                            }
                            ((n2) objN).a0(pVar);
                        }
                        qVar = pVar;
                    } else {
                        z11 = false;
                    }
                }
                p pVar2 = new p(dVar);
                pVar2.m().a(j10);
                if (z10) {
                    h2<n2<p>> h2Var2 = this.f33842h;
                    Object objN2 = h2Var2.n(j10);
                    if (objN2 == null) {
                        objN2 = new n2(0, 1, null);
                        h2Var2.j0(j10, objN2);
                    }
                    ((n2) objN2).a0(pVar2);
                }
                qVar.g().add(pVar2);
                qVar = pVar2;
            }
        }
        if (z10) {
            h2<n2<p>> h2Var3 = this.f33842h;
            long[] jArr = h2Var3.f5958b;
            Object[] objArr2 = h2Var3.f5959c;
            long[] jArr2 = h2Var3.f5957a;
            int length = jArr2.length - 2;
            if (length >= 0) {
                int i12 = 0;
                while (true) {
                    long j11 = jArr2[i12];
                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i13 = 8 - ((~(i12 - length)) >>> 31);
                        for (int i14 = 0; i14 < i13; i14++) {
                            if ((255 & j11) < 128) {
                                int i15 = (i12 << 3) + i14;
                                i(jArr[i15], (n2) objArr2[i15]);
                            }
                            j11 >>= 8;
                        }
                        if (i13 != 8) {
                            break;
                        } else if (i12 == length) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                }
            }
        }
        this.f33842h.P();
    }

    public final void d() {
        if (this.f33838d) {
            this.f33838d = true;
        } else {
            this.f33841g.c();
        }
    }

    public final boolean e(@qd.l h hVar, boolean z10) {
        if (!this.f33841g.a(hVar.b(), this.f33835a, hVar, z10)) {
            return false;
        }
        boolean z11 = true;
        this.f33836b = true;
        boolean zF = this.f33841g.f(hVar.b(), this.f33835a, hVar, z10);
        if (!this.f33841g.e(hVar) && !zF) {
            z11 = false;
        }
        this.f33836b = false;
        if (this.f33839e) {
            this.f33839e = false;
            int i10 = this.f33840f.f6298b;
            for (int i11 = 0; i11 < i10; i11++) {
                j((g0.d) this.f33840f.y(i11));
            }
            this.f33840f.l0();
        }
        if (this.f33837c) {
            this.f33837c = false;
            h();
        }
        if (this.f33838d) {
            this.f33838d = false;
            d();
        }
        return z11;
    }

    @qd.l
    public final q g() {
        return this.f33841g;
    }

    public final void h() {
        if (this.f33836b) {
            this.f33837c = true;
        } else {
            this.f33841g.d();
            d();
        }
    }
}