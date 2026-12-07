package androidx.lifecycle;

import androidx.lifecycle.d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LifecycleRegistry.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a)\u0010\u0006\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/lifecycle/o0;", "owner", "Landroidx/lifecycle/d0$b;", "current", "next", "", "a", "(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$b;Landroidx/lifecycle/d0$b;)V", "lifecycle-runtime_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class r0 {
    public static final void a(@qd.m o0 o0Var, @qd.l d0.b current, @qd.l d0.b next) {
        Intrinsics.p(current, "current");
        Intrinsics.p(next, "next");
        if (current == d0.b.INITIALIZED && next == d0.b.DESTROYED) {
            throw new IllegalStateException(("State must be at least '" + d0.b.CREATED + "' to be moved to '" + next + "' in component " + o0Var).toString());
        }
        d0.b bVar = d0.b.DESTROYED;
        if (current != bVar || current == next) {
            return;
        }
        throw new IllegalStateException(("State is '" + bVar + "' and cannot be moved to `" + next + "` in component " + o0Var).toString());
    }
}