package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.z2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyListCacheWindowStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J5\u0010\u000f\u001a\u00020\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0082\b¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\u00020\f*\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0015\u001a\u00020\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u001a\u001a\u00020\f*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/compose/foundation/lazy/q;", "Landroidx/compose/foundation/lazy/layout/i;", "Landroidx/compose/foundation/lazy/w0;", "Landroidx/compose/foundation/lazy/layout/b0;", "cacheWindow", "<init>", "(Landroidx/compose/foundation/lazy/layout/b0;)V", "Landroidx/compose/foundation/lazy/v0;", "Landroidx/compose/foundation/lazy/i0;", "layoutInfo", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/layout/k;", "", "Lkotlin/ExtensionFunctionType;", "block", "J", "(Landroidx/compose/foundation/lazy/v0;Landroidx/compose/foundation/lazy/i0;Lkotlin/jvm/functions/Function1;)V", "", "delta", "e", "(Landroidx/compose/foundation/lazy/v0;FLandroidx/compose/foundation/lazy/i0;)V", "g", "(Landroidx/compose/foundation/lazy/v0;Landroidx/compose/foundation/lazy/i0;)V", "Landroidx/compose/foundation/lazy/layout/z2;", "", "firstVisibleItemIndex", "a", "(Landroidx/compose/foundation/lazy/layout/z2;I)V", "Landroidx/compose/foundation/lazy/p;", "q", "Landroidx/compose/foundation/lazy/p;", "cacheWindowScope", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyListCacheWindowStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListCacheWindowStrategy.kt\nandroidx/compose/foundation/lazy/LazyListCacheWindowStrategy\n*L\n1#1,151:1\n65#1,4:152\n65#1,4:156\n*S KotlinDebug\n*F\n+ 1 LazyListCacheWindowStrategy.kt\nandroidx/compose/foundation/lazy/LazyListCacheWindowStrategy\n*L\n41#1:152,4\n45#1:156,4\n*E\n"})
public final class q extends androidx.compose.foundation.lazy.layout.i implements w0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f11814r = 8;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final p f11815q;

    public q(@qd.l androidx.compose.foundation.lazy.layout.b0 b0Var) {
        super(b0Var, false, 2, null);
        this.f11815q = new p();
    }

    private final void J(v0 v0Var, i0 i0Var, Function1<? super androidx.compose.foundation.lazy.layout.k, Unit> function1) {
        p pVar = this.f11815q;
        pVar.f11790a = i0Var;
        pVar.f11791b = v0Var;
        function1.invoke(pVar);
    }

    @Override // androidx.compose.foundation.lazy.w0
    public void a(@qd.l z2 z2Var, int i10) {
        int iE = z2Var.e() == -1 ? 2 : z2Var.e();
        for (int i11 = 0; i11 < iE; i11++) {
            z2Var.d(i10 + i11);
        }
    }

    @Override // androidx.compose.foundation.lazy.w0
    public void e(@qd.l v0 v0Var, float f10, @qd.l i0 i0Var) {
        p pVar = this.f11815q;
        pVar.f11790a = i0Var;
        pVar.f11791b = v0Var;
        A(pVar, f10);
    }

    @Override // androidx.compose.foundation.lazy.w0
    public void g(@qd.l v0 v0Var, @qd.l i0 i0Var) {
        p pVar = this.f11815q;
        pVar.f11790a = i0Var;
        pVar.f11791b = v0Var;
        B(pVar);
    }
}