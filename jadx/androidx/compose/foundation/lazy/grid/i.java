package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.t1;
import androidx.compose.foundation.w2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyGridCacheWindowStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@w2
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u0016R\u0014\u0010+\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010*R\u0014\u0010-\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u0016R\u0014\u0010/\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0016R\u0014\u00101\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0016R\u0014\u00103\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0016R\u0014\u00105\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u0016R\u0016\u00108\u001a\u0004\u0018\u0001068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u00107R\u0014\u0010:\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\u0016R\u0015\u0010\u0005\u001a\u00020\u0004*\u00020;8F¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006>"}, d2 = {"Landroidx/compose/foundation/lazy/grid/i;", "Landroidx/compose/foundation/lazy/layout/k;", "<init>", "()V", "", "lineIndex", "Lkotlin/Function2;", "", "onItemPrefetched", "", "Landroidx/compose/foundation/lazy/layout/t1$b;", "c", "(ILkotlin/jvm/functions/Function2;)Ljava/util/List;", "indexInVisibleLines", "e", "(I)I", "", "o", "(I)Ljava/lang/Object;", "i", "k", "g", "()I", "Landroidx/compose/foundation/lazy/grid/o0;", "a", "Landroidx/compose/foundation/lazy/grid/o0;", "q", "()Landroidx/compose/foundation/lazy/grid/o0;", "u", "(Landroidx/compose/foundation/lazy/grid/o0;)V", "layoutInfo", "Landroidx/compose/foundation/lazy/grid/d1;", "b", "Landroidx/compose/foundation/lazy/grid/d1;", "s", "()Landroidx/compose/foundation/lazy/grid/d1;", "v", "(Landroidx/compose/foundation/lazy/grid/d1;)V", "prefetchScope", "d", "totalItemsCount", "", "()Z", "hasVisibleItems", "m", "mainAxisExtraSpaceStart", "n", "mainAxisExtraSpaceEnd", "h", "firstVisibleLineIndex", "l", "lastVisibleLineIndex", "f", "mainAxisViewportSize", "Landroidx/compose/ui/unit/e;", "()Landroidx/compose/ui/unit/e;", "density", "j", "visibleLineCount", "Landroidx/compose/foundation/lazy/grid/x;", "r", "(Landroidx/compose/foundation/lazy/grid/x;)I", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridCacheWindowStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridCacheWindowStrategy.kt\nandroidx/compose/foundation/lazy/grid/LazyGridCacheWindowScope\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,174:1\n231#2,2:175\n35#2,5:177\n233#2:182\n35#2,5:183\n231#2,2:188\n35#2,5:190\n233#2:195\n1#3:196\n*S KotlinDebug\n*F\n+ 1 LazyGridCacheWindowStrategy.kt\nandroidx/compose/foundation/lazy/grid/LazyGridCacheWindowScope\n*L\n132#1:175,2\n132#1:177,5\n132#1:182\n133#1:183,5\n145#1:188,2\n145#1:190,5\n145#1:195\n*E\n"})
final class i implements androidx.compose.foundation.lazy.layout.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o0 f10927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d1 f10928b;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(Function2 function2, int i10, b1 b1Var) {
        int iC = b1Var.c();
        int iT = Integer.MIN_VALUE;
        for (int i11 = 0; i11 < iC; i11++) {
            iT = ComparisonsKt.T(b1Var.a(i11), new int[0]);
        }
        if (iT != Integer.MIN_VALUE) {
            function2.invoke(Integer.valueOf(i10), Integer.valueOf(iT));
        }
        return Unit.f107790a;
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    @qd.m
    public androidx.compose.ui.unit.e a() {
        o0 o0VarQ = q();
        v0 v0Var = o0VarQ instanceof v0 ? (v0) o0VarQ : null;
        if (v0Var != null) {
            return v0Var.q();
        }
        return null;
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public boolean b() {
        return !q().i().isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    @qd.l
    public List<t1.b> c(final int i10, @qd.l final Function2<? super Integer, ? super Integer, Unit> function2) {
        return s().a(i10, new Function1() { // from class: androidx.compose.foundation.lazy.grid.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i.t(function2, i10, (b1) obj);
            }
        });
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int d() {
        return q().d();
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int e(int i10) {
        int iH = i10 + h();
        List<x> listI = q().i();
        ArrayList arrayList = new ArrayList(listI.size());
        int size = listI.size();
        for (int i11 = 0; i11 < size; i11++) {
            x xVar = listI.get(i11);
            if (r(xVar) == iH) {
                arrayList.add(xVar);
            }
        }
        int size2 = arrayList.size();
        int iMax = 0;
        for (int i12 = 0; i12 < size2; i12++) {
            iMax = Math.max(androidx.compose.foundation.gestures.snapping.e.f((x) arrayList.get(i12), q().a()), iMax);
        }
        return iMax;
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int f() {
        return p0.c(q());
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int g() {
        o0 o0VarQ = q();
        v0 v0Var = o0VarQ instanceof v0 ? (v0) o0VarQ : null;
        if (v0Var == null || d() == 0) {
            return -1;
        }
        return v0Var.t().invoke(Integer.valueOf(d() - 1)).intValue();
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int h() {
        return r((x) CollectionsKt.G2(q().i()));
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int i(int i10) {
        return h() + i10;
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int j() {
        return (l() - h()) + 1;
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int k(int i10) {
        o0 o0VarQ = q();
        v0 v0Var = o0VarQ instanceof v0 ? (v0) o0VarQ : null;
        if (v0Var == null) {
            return -1;
        }
        if (v0Var.u().invoke(Integer.valueOf(i10)).isEmpty()) {
            return -1;
        }
        return (r3.size() + ((Number) ((Pair) CollectionsKt.G2(r3)).e()).intValue()) - 1;
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int l() {
        return r((x) CollectionsKt.u3(q().i()));
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int m() {
        int iG = q().g() + androidx.compose.foundation.gestures.snapping.e.d((x) CollectionsKt.G2(q().i()), q().a());
        if (iG > 0) {
            iG = 0;
        }
        return Math.abs(iG);
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public int n() {
        x xVar = (x) CollectionsKt.u3(q().i());
        return Math.abs((q().h() + (androidx.compose.foundation.gestures.snapping.e.f(xVar, q().a()) + androidx.compose.foundation.gestures.snapping.e.d(xVar, q().a()))) - q().f());
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    @qd.l
    public Object o(int i10) {
        Object key;
        int iH = i10 + h();
        List<x> listI = q().i();
        ArrayList arrayList = new ArrayList(listI.size());
        int size = listI.size();
        for (int i11 = 0; i11 < size; i11++) {
            x xVar = listI.get(i11);
            if (r(xVar) == iH) {
                arrayList.add(xVar);
            }
        }
        x xVar2 = (x) CollectionsKt.L2(arrayList);
        return (xVar2 == null || (key = xVar2.getKey()) == null) ? androidx.compose.foundation.lazy.layout.l.f11550c : key;
    }

    @qd.l
    public final o0 q() {
        o0 o0Var = this.f10927a;
        if (o0Var != null) {
            return o0Var;
        }
        Intrinsics.S("layoutInfo");
        throw null;
    }

    public final int r(@qd.l x xVar) {
        return y.a(xVar, q().a());
    }

    @qd.l
    public final d1 s() {
        d1 d1Var = this.f10928b;
        if (d1Var != null) {
            return d1Var;
        }
        Intrinsics.S("prefetchScope");
        throw null;
    }

    public final void u(@qd.l o0 o0Var) {
        this.f10927a = o0Var;
    }

    public final void v(@qd.l d1 d1Var) {
        this.f10928b = d1Var;
    }
}