package androidx.compose.foundation.lazy.layout;

import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: PrefetchScheduler.kt */
/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Customization of PrefetchScheduler is no longer supported. LazyLayout will attach an appropriate scheduler internally. If you needed to customize it please file a Feature Request.")
@androidx.compose.foundation.w2
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0001\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/layout/f3;", "", "Landroidx/compose/foundation/lazy/layout/g3;", "", "d", "(Landroidx/compose/foundation/lazy/layout/g3;)Z", "Landroidx/compose/foundation/lazy/layout/d3$a;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface f3 {
    boolean d(@qd.l g3 g3Var);
}