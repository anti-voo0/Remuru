package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.lazy.layout.t1;
import androidx.compose.foundation.lazy.layout.z2;
import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyGridPrefetchStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\r\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0016\u001a\u00020\n*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u00020\n*\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u00020\n*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001eR\u0016\u0010 \u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010&R\u0016\u0010(\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\u0016\u0010*\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010)¨\u0006+"}, d2 = {"Landroidx/compose/foundation/lazy/grid/a;", "Landroidx/compose/foundation/lazy/grid/e1;", "", "initialNestedPrefetchItemCount", "<init>", "(I)V", "Landroidx/compose/foundation/lazy/grid/o0;", "currentPrefetchingLineIndex", "", "scrollingForward", "", "h", "(Landroidx/compose/foundation/lazy/grid/o0;IZ)V", "g", "(Landroidx/compose/foundation/lazy/grid/o0;Z)I", "e", "i", "()V", "Landroidx/compose/foundation/lazy/grid/d1;", "", "delta", "layoutInfo", "d", "(Landroidx/compose/foundation/lazy/grid/d1;FLandroidx/compose/foundation/lazy/grid/o0;)V", "f", "(Landroidx/compose/foundation/lazy/grid/d1;Landroidx/compose/foundation/lazy/grid/o0;)V", "Landroidx/compose/foundation/lazy/layout/z2;", "firstVisibleItemIndex", "a", "(Landroidx/compose/foundation/lazy/layout/z2;I)V", "I", "b", "lineToPrefetch", "Landroidx/compose/runtime/collection/d;", "Landroidx/compose/foundation/lazy/layout/t1$b;", "c", "Landroidx/compose/runtime/collection/d;", "currentLinePrefetchHandles", "Z", "wasScrollingForward", "previousPassItemCount", "F", "previousPassDelta", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridPrefetchStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridPrefetchStrategy.kt\nandroidx/compose/foundation/lazy/grid/DefaultLazyGridPrefetchStrategy\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,341:1\n1107#2:342\n1085#2,2:343\n424#3,8:345\n136#3:353\n424#3,8:354\n424#3,8:362\n136#3:370\n424#3,8:371\n*S KotlinDebug\n*F\n+ 1 LazyGridPrefetchStrategy.kt\nandroidx/compose/foundation/lazy/grid/DefaultLazyGridPrefetchStrategy\n*L\n164#1:342\n164#1:343,2\n192#1:345,8\n197#1:353\n208#1:354,8\n217#1:362,8\n246#1:370\n303#1:371,8\n*E\n"})
final class a implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<t1.b> f10867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f10868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f10870f;

    public a() {
        this(0, 1, null);
    }

    private final int e(o0 o0Var, boolean z10) {
        return z10 ? ((x) CollectionsKt.u3(o0Var.i())).getIndex() + 1 : ((x) CollectionsKt.G2(o0Var.i())).getIndex() - 1;
    }

    private final int g(o0 o0Var, boolean z10) {
        if (z10) {
            x xVar = (x) CollectionsKt.u3(o0Var.i());
            return (o0Var.a() == u3.Vertical ? xVar.l() : xVar.i()) + 1;
        }
        x xVar2 = (x) CollectionsKt.G2(o0Var.i());
        return (o0Var.a() == u3.Vertical ? xVar2.l() : xVar2.i()) - 1;
    }

    private final void h(o0 o0Var, int i10, boolean z10) {
        if (i10 == -1 || o0Var.i().isEmpty() || i10 == g(o0Var, z10)) {
            return;
        }
        i();
    }

    private final void i() {
        this.f10866b = -1;
        androidx.compose.runtime.collection.d<t1.b> dVar = this.f10867c;
        t1.b[] bVarArr = dVar.f29587a;
        int iJ = dVar.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            bVarArr[i10].cancel();
        }
        this.f10867c.clear();
    }

    @Override // androidx.compose.foundation.lazy.grid.e1
    public void a(@qd.l z2 z2Var, int i10) {
        int iE = z2Var.e() == -1 ? this.f10865a : z2Var.e();
        for (int i11 = 0; i11 < iE; i11++) {
            z2Var.d(i10 + i11);
        }
    }

    @Override // androidx.compose.foundation.lazy.grid.e1
    public void d(@qd.l d1 d1Var, float f10, @qd.l o0 o0Var) {
        if (!o0Var.i().isEmpty()) {
            int i10 = 0;
            boolean z10 = f10 < 0.0f;
            int iG = g(o0Var, z10);
            int iE = e(o0Var, z10);
            if (iE >= 0 && iE < o0Var.d()) {
                if (iG != this.f10866b && iG >= 0) {
                    if (this.f10868d != z10) {
                        androidx.compose.runtime.collection.d<t1.b> dVar = this.f10867c;
                        t1.b[] bVarArr = dVar.f29587a;
                        int iJ = dVar.J();
                        for (int i11 = 0; i11 < iJ; i11++) {
                            bVarArr[i11].cancel();
                        }
                    }
                    this.f10868d = z10;
                    this.f10866b = iG;
                    this.f10867c.clear();
                    androidx.compose.runtime.collection.d<t1.b> dVar2 = this.f10867c;
                    dVar2.c(dVar2.J(), d1Var.b(iG));
                }
                if (z10) {
                    x xVar = (x) CollectionsKt.u3(o0Var.i());
                    if (((androidx.compose.foundation.gestures.snapping.e.d(xVar, o0Var.a()) + androidx.compose.foundation.gestures.snapping.e.f(xVar, o0Var.a())) + o0Var.h()) - o0Var.f() < (-f10)) {
                        androidx.compose.runtime.collection.d<t1.b> dVar3 = this.f10867c;
                        t1.b[] bVarArr2 = dVar3.f29587a;
                        int iJ2 = dVar3.J();
                        while (i10 < iJ2) {
                            bVarArr2[i10].c();
                            i10++;
                        }
                    }
                } else if (o0Var.e() - androidx.compose.foundation.gestures.snapping.e.d((x) CollectionsKt.G2(o0Var.i()), o0Var.a()) < f10) {
                    androidx.compose.runtime.collection.d<t1.b> dVar4 = this.f10867c;
                    t1.b[] bVarArr3 = dVar4.f29587a;
                    int iJ3 = dVar4.J();
                    while (i10 < iJ3) {
                        bVarArr3[i10].c();
                        i10++;
                    }
                }
            }
        }
        this.f10870f = f10;
    }

    @Override // androidx.compose.foundation.lazy.grid.e1
    public void f(@qd.l d1 d1Var, @qd.l o0 o0Var) {
        h(o0Var, this.f10866b, this.f10868d);
        int iD = o0Var.d();
        int i10 = this.f10869e;
        if (i10 != -1 && this.f10870f != 0.0f && i10 != iD && !o0Var.i().isEmpty()) {
            int iG = g(o0Var, this.f10870f < 0.0f);
            int iE = e(o0Var, this.f10870f < 0.0f);
            if (iE >= 0 && iE < o0Var.d() && iG != this.f10866b && iG >= 0) {
                this.f10866b = iG;
                this.f10867c.clear();
                androidx.compose.runtime.collection.d<t1.b> dVar = this.f10867c;
                dVar.c(dVar.J(), d1Var.b(iG));
            }
        }
        this.f10869e = iD;
    }

    public a(int i10) {
        this.f10865a = i10;
        this.f10866b = -1;
        this.f10867c = new androidx.compose.runtime.collection.d<>(new t1.b[16], 0);
        this.f10869e = -1;
    }

    public /* synthetic */ a(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 2 : i10);
    }
}