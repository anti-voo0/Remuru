package androidx.compose.foundation.lazy.layout;

import kotlin.Metadata;

/* JADX INFO: compiled from: PrefetchScheduler.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.foundation.w2
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\ba\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/layout/j3;", "Landroidx/compose/foundation/lazy/layout/h3;", "Landroidx/compose/foundation/lazy/layout/f3;", "prefetchRequest", "", "a", "(Landroidx/compose/foundation/lazy/layout/f3;)V", "c", "b", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface j3 extends h3 {
    @Override // androidx.compose.foundation.lazy.layout.h3
    default void a(@qd.l f3 f3Var) {
        b(f3Var);
    }

    void b(@qd.l f3 f3Var);

    void c(@qd.l f3 f3Var);
}