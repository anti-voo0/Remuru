package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.g0;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyLayoutPrefetchState.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.foundation.w2
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/lazy/layout/p3;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/r2;", "Landroidx/compose/foundation/lazy/layout/t1;", "prefetchState", "<init>", "(Landroidx/compose/foundation/lazy/layout/t1;)V", "p", "Landroidx/compose/foundation/lazy/layout/t1;", "gc", "()Landroidx/compose/foundation/lazy/layout/t1;", "ic", "", "q", "Ljava/lang/String;", "hc", "()Ljava/lang/String;", "traverseKey", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class p3 extends g0.d implements androidx.compose.ui.node.r2 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private t1 f11609p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final String f11610q = "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode";

    public p3(@qd.l t1 t1Var) {
        this.f11609p = t1Var;
    }

    @qd.l
    public final t1 gc() {
        return this.f11609p;
    }

    @qd.l
    public String hc() {
        return this.f11610q;
    }

    public final void ic(@qd.l t1 t1Var) {
        this.f11609p = t1Var;
    }

    @Override // androidx.compose.ui.node.r2
    public Object v6() {
        return this.f11610q;
    }
}