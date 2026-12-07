package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.t1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LazyListCacheWindowStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u0016R\u0014\u0010+\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010*R\u0014\u0010-\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u0016R\u0014\u0010/\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0016R\u0014\u00101\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0016R\u0014\u00103\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0016R\u0014\u00105\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u0016R\u0016\u00108\u001a\u0004\u0018\u0001068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u00107R\u0014\u0010:\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\u0016¨\u0006;"}, d2 = {"Landroidx/compose/foundation/lazy/p;", "Landroidx/compose/foundation/lazy/layout/k;", "<init>", "()V", "", "lineIndex", "Lkotlin/Function2;", "", "onItemPrefetched", "", "Landroidx/compose/foundation/lazy/layout/t1$b;", "c", "(ILkotlin/jvm/functions/Function2;)Ljava/util/List;", "indexInVisibleLines", "e", "(I)I", "i", "k", "", "o", "(I)Ljava/lang/Object;", "g", "()I", "Landroidx/compose/foundation/lazy/i0;", "a", "Landroidx/compose/foundation/lazy/i0;", "q", "()Landroidx/compose/foundation/lazy/i0;", "t", "(Landroidx/compose/foundation/lazy/i0;)V", "layoutInfo", "Landroidx/compose/foundation/lazy/v0;", "b", "Landroidx/compose/foundation/lazy/v0;", "r", "()Landroidx/compose/foundation/lazy/v0;", "u", "(Landroidx/compose/foundation/lazy/v0;)V", "prefetchScope", "d", "totalItemsCount", "", "()Z", "hasVisibleItems", "m", "mainAxisExtraSpaceStart", "n", "mainAxisExtraSpaceEnd", "h", "firstVisibleLineIndex", "l", "lastVisibleLineIndex", "f", "mainAxisViewportSize", "Landroidx/compose/ui/unit/e;", "()Landroidx/compose/ui/unit/e;", "density", "j", "visibleLineCount", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class p implements androidx.compose.foundation.lazy.layout.k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f11789c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i0 f11790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v0 f11791b;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(Function2 function2, t0 t0Var) {
        function2.invoke(Integer.valueOf(t0Var.getIndex()), Integer.valueOf(t0Var.a()));
        return Unit.f107790a;
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    @qd.m
    public androidx.compose.ui.unit.e a() {
        i0 i0VarQ = q();
        p0 p0Var = i0VarQ instanceof p0 ? (p0) i0VarQ : null;
        if (p0Var != null) {
            return p0Var.z();
        }
        return null;
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public boolean b() {
        return !q().i().isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    @qd.l
    public List<t1.b> c(int i10, @qd.l final Function2<? super Integer, ? super Integer, Unit> function2) {
        return CollectionsKt.l(r().a(i10, new Function1() { // from class: androidx.compose.foundation.lazy.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return p.s(function2, (t0) obj);
            }
        }));
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int d() {
        return q().d();
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int e(int i10) {
        return ((x) q().i().get(i10)).m();
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int f() {
        return androidx.compose.foundation.gestures.snapping.f.d(q());
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int g() {
        if (d() == 0) {
            return -1;
        }
        return d() - 1;
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int h() {
        return ((x) CollectionsKt.G2(q().i())).getIndex();
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int i(int i10) {
        return ((x) q().i().get(i10)).getIndex();
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int j() {
        return q().i().size();
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int k(int i10) {
        return i10;
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int l() {
        return ((x) CollectionsKt.u3(q().i())).getIndex();
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int m() {
        int iG = q().g() + ((x) CollectionsKt.G2(q().i())).b();
        if (iG > 0) {
            iG = 0;
        }
        return Math.abs(iG);
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int n() {
        x xVar = (x) CollectionsKt.u3(q().i());
        return Math.abs((q().h() + (xVar.m() + xVar.b())) - q().f());
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    @qd.l
    public Object o(int i10) {
        return ((x) q().i().get(i10)).getKey();
    }

    @qd.l
    public final i0 q() {
        i0 i0Var = this.f11790a;
        if (i0Var != null) {
            return i0Var;
        }
        Intrinsics.S("layoutInfo");
        throw null;
    }

    @qd.l
    public final v0 r() {
        v0 v0Var = this.f11791b;
        if (v0Var != null) {
            return v0Var;
        }
        Intrinsics.S("prefetchScope");
        throw null;
    }

    public final void t(@qd.l i0 i0Var) {
        this.f11790a = i0Var;
    }

    public final void u(@qd.l v0 v0Var) {
        this.f11791b = v0Var;
    }
}