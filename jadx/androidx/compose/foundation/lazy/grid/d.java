package androidx.compose.foundation.lazy.grid;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyGridDsl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B&\u0012\u001d\u0010\u0007\u001a\u0019\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rR+\u0010\u0007\u001a\u0019\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0002\b\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/lazy/grid/d;", "Landroidx/compose/foundation/lazy/grid/m1;", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/e;", "Landroidx/compose/ui/unit/c;", "Landroidx/compose/foundation/lazy/grid/l1;", "Lkotlin/ExtensionFunctionType;", "calculation", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "density", "constraints", "a", "(Landroidx/compose/ui/unit/e;J)Landroidx/compose/foundation/lazy/grid/l1;", "Lkotlin/jvm/functions/Function2;", "b", "J", "cachedConstraints", "", "c", "F", "cachedDensity", "d", "Landroidx/compose/foundation/lazy/grid/l1;", "cachedSizes", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/GridSlotCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,653:1\n1#2:654\n*E\n"})
final class d implements m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function2<androidx.compose.ui.unit.e, androidx.compose.ui.unit.c, l1> f10905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f10906b = androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f10907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private l1 f10908d;

    /* JADX WARN: Multi-variable type inference failed */
    public d(@qd.l Function2<? super androidx.compose.ui.unit.e, ? super androidx.compose.ui.unit.c, l1> function2) {
        this.f10905a = function2;
    }

    @Override // androidx.compose.foundation.lazy.grid.m1
    @qd.l
    public l1 a(@qd.l androidx.compose.ui.unit.e eVar, long j10) {
        if (this.f10908d != null && androidx.compose.ui.unit.c.g(this.f10906b, j10) && this.f10907c == eVar.a()) {
            l1 l1Var = this.f10908d;
            Intrinsics.m(l1Var);
            return l1Var;
        }
        this.f10906b = j10;
        this.f10907c = eVar.a();
        l1 l1VarInvoke = this.f10905a.invoke(eVar, androidx.compose.ui.unit.c.a(j10));
        this.f10908d = l1VarInvoke;
        return l1VarInvoke;
    }
}