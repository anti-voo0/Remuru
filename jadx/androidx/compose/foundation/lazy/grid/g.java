package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.z2;
import androidx.compose.foundation.w2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyGridCacheWindowStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@w2
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J5\u0010\u000f\u001a\u00020\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0082\b¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\u00020\f*\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0015\u001a\u00020\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u001a\u001a\u00020\f*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/compose/foundation/lazy/grid/g;", "Landroidx/compose/foundation/lazy/layout/i;", "Landroidx/compose/foundation/lazy/grid/e1;", "Landroidx/compose/foundation/lazy/layout/b0;", "cacheWindow", "<init>", "(Landroidx/compose/foundation/lazy/layout/b0;)V", "Landroidx/compose/foundation/lazy/grid/d1;", "Landroidx/compose/foundation/lazy/grid/o0;", "layoutInfo", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/layout/k;", "", "Lkotlin/ExtensionFunctionType;", "block", "J", "(Landroidx/compose/foundation/lazy/grid/d1;Landroidx/compose/foundation/lazy/grid/o0;Lkotlin/jvm/functions/Function1;)V", "", "delta", "d", "(Landroidx/compose/foundation/lazy/grid/d1;FLandroidx/compose/foundation/lazy/grid/o0;)V", "f", "(Landroidx/compose/foundation/lazy/grid/d1;Landroidx/compose/foundation/lazy/grid/o0;)V", "Landroidx/compose/foundation/lazy/layout/z2;", "", "firstVisibleItemIndex", "a", "(Landroidx/compose/foundation/lazy/layout/z2;I)V", "Landroidx/compose/foundation/lazy/grid/i;", "q", "Landroidx/compose/foundation/lazy/grid/i;", "cacheWindowScope", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyGridCacheWindowStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridCacheWindowStrategy.kt\nandroidx/compose/foundation/lazy/grid/LazyGridCacheWindowPrefetchStrategy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,174:1\n56#1,4:175\n56#1,4:179\n1#2:183\n*S KotlinDebug\n*F\n+ 1 LazyGridCacheWindowStrategy.kt\nandroidx/compose/foundation/lazy/grid/LazyGridCacheWindowPrefetchStrategy\n*L\n40#1:175,4\n44#1:179,4\n*E\n"})
public final class g extends androidx.compose.foundation.lazy.layout.i implements e1 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f10919r = 8;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final i f10920q;

    public g(@qd.l androidx.compose.foundation.lazy.layout.b0 b0Var) {
        super(b0Var, false, 2, null);
        this.f10920q = new i();
    }

    private final void J(d1 d1Var, o0 o0Var, Function1<? super androidx.compose.foundation.lazy.layout.k, Unit> function1) {
        i iVar = this.f10920q;
        iVar.f10927a = o0Var;
        iVar.f10928b = d1Var;
        function1.invoke(iVar);
    }

    @Override // androidx.compose.foundation.lazy.grid.e1
    public void a(@qd.l z2 z2Var, int i10) {
        int iE = z2Var.e();
        for (int i11 = 0; i11 < iE; i11++) {
            z2Var.d(i10 + i11);
        }
    }

    @Override // androidx.compose.foundation.lazy.grid.e1
    public void d(@qd.l d1 d1Var, float f10, @qd.l o0 o0Var) {
        i iVar = this.f10920q;
        iVar.f10927a = o0Var;
        iVar.f10928b = d1Var;
        A(iVar, f10);
    }

    @Override // androidx.compose.foundation.lazy.grid.e1
    public void f(@qd.l d1 d1Var, @qd.l o0 o0Var) {
        i iVar = this.f10920q;
        iVar.f10927a = o0Var;
        iVar.f10928b = d1Var;
        B(iVar);
    }
}