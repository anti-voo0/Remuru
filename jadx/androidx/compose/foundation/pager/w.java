package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.t1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PagerCacheWindowLogic.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J7\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0007\u001a\u00020\u00032\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0011J\u000f\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010+\u001a\u00020%8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\r\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u0018R\u0014\u00100\u001a\u00020.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010/R\u0014\u00102\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0018R\u0014\u00104\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u0018R\u0014\u00106\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\u0018R\u0014\u00108\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\u0018R\u0014\u0010:\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\u0018R\u0016\u0010=\u001a\u0004\u0018\u00010;8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010<R\u0014\u0010?\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010\u0018¨\u0006@"}, d2 = {"Landroidx/compose/foundation/pager/w;", "Landroidx/compose/foundation/lazy/layout/k;", "Lkotlin/Function0;", "", "itemCount", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "lineIndex", "Lkotlin/Function2;", "", "onItemPrefetched", "", "Landroidx/compose/foundation/lazy/layout/t1$b;", "c", "(ILkotlin/jvm/functions/Function2;)Ljava/util/List;", "indexInVisibleLines", "e", "(I)I", "i", "", "o", "(I)Ljava/lang/Object;", "k", "g", "()I", "a", "Lkotlin/jvm/functions/Function0;", "q", "()Lkotlin/jvm/functions/Function0;", "Landroidx/compose/foundation/pager/z0;", "b", "Landroidx/compose/foundation/pager/z0;", "r", "()Landroidx/compose/foundation/pager/z0;", "u", "(Landroidx/compose/foundation/pager/z0;)V", "layoutInfo", "Landroidx/compose/foundation/lazy/layout/t1;", "Landroidx/compose/foundation/lazy/layout/t1;", "s", "()Landroidx/compose/foundation/lazy/layout/t1;", "v", "(Landroidx/compose/foundation/lazy/layout/t1;)V", "state", "d", "totalItemsCount", "", "()Z", "hasVisibleItems", "m", "mainAxisExtraSpaceStart", "n", "mainAxisExtraSpaceEnd", "h", "firstVisibleLineIndex", "l", "lastVisibleLineIndex", "f", "mainAxisViewportSize", "Landroidx/compose/ui/unit/e;", "()Landroidx/compose/ui/unit/e;", "density", "j", "visibleLineCount", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class w implements androidx.compose.foundation.lazy.layout.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function0<Integer> f12626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z0 f12627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.foundation.lazy.layout.t1 f12628c;

    public w(@qd.l Function0<Integer> function0) {
        this.f12626a = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(Function2 function2, w wVar, t1.c cVar) {
        function2.invoke(Integer.valueOf(cVar.getIndex()), Integer.valueOf(wVar.r().U()));
        return Unit.f107790a;
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    @qd.m
    public androidx.compose.ui.unit.e a() {
        return r().o();
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public boolean b() {
        return !r().X().isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    @qd.l
    public List<t1.b> c(int i10, @qd.l final Function2<? super Integer, ? super Integer, Unit> function2) {
        return CollectionsKt.l(s().o(i10, r().k(), true, new Function1() { // from class: androidx.compose.foundation.pager.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return w.t(function2, this, (t1.c) obj);
            }
        }));
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int d() {
        return this.f12626a.invoke().intValue();
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int e(int i10) {
        return r().U();
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int f() {
        return m0.b(r());
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int g() {
        if (r().X().isEmpty()) {
            return -1;
        }
        return d() - 1;
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int h() {
        if (r().X().isEmpty()) {
            return -1;
        }
        long index = ((long) ((n) CollectionsKt.G2(r().X())).getIndex()) - ((long) r().Z());
        if (index < 0) {
            index = 0;
        }
        return (int) index;
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int i(int i10) {
        int size = r().q().size();
        int size2 = r().X().size();
        if (i10 < size) {
            return r().q().get(i10).getIndex();
        }
        if (i10 >= size && i10 < size + size2) {
            return r().X().get(i10 - size).getIndex();
        }
        if (i10 >= size + size2) {
            return r().p().get((i10 - size) - size2).getIndex();
        }
        return -1;
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int j() {
        return r().p().size() + r().X().size() + r().q().size();
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int k(int i10) {
        return i10;
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int l() {
        if (r().X().isEmpty()) {
            return -1;
        }
        long index = ((long) ((n) CollectionsKt.u3(r().X())).getIndex()) + ((long) r().Z());
        long jD = ((long) d()) - 1;
        if (index > jD) {
            index = jD;
        }
        return (int) index;
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int m() {
        if (r().X().isEmpty()) {
            return 0;
        }
        int iG = r().g() + ((n) CollectionsKt.G2(r().X())).b();
        return Math.abs(iG <= 0 ? iG : 0);
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int n() {
        if (r().X().isEmpty()) {
            return 0;
        }
        return Math.abs((r().Y() + (r().U() + ((n) CollectionsKt.u3(r().X())).b())) - r().f());
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    @qd.l
    public Object o(int i10) {
        int size = r().q().size();
        int size2 = r().X().size();
        return i10 < size ? r().q().get(i10).getKey() : (i10 < size || i10 >= size + size2) ? i10 >= size + size2 ? r().p().get((i10 - size) - size2).getKey() : androidx.compose.foundation.lazy.layout.l.f11550c : r().X().get(i10 - size).getKey();
    }

    @qd.l
    public final Function0<Integer> q() {
        return this.f12626a;
    }

    @qd.l
    public final z0 r() {
        z0 z0Var = this.f12627b;
        if (z0Var != null) {
            return z0Var;
        }
        Intrinsics.S("layoutInfo");
        throw null;
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.t1 s() {
        androidx.compose.foundation.lazy.layout.t1 t1Var = this.f12628c;
        if (t1Var != null) {
            return t1Var;
        }
        Intrinsics.S("state");
        throw null;
    }

    public final void u(@qd.l z0 z0Var) {
        this.f12627b = z0Var;
    }

    public final void v(@qd.l androidx.compose.foundation.lazy.layout.t1 t1Var) {
        this.f12628c = t1Var;
    }
}