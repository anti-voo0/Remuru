package androidx.compose.material;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: TabRow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class z6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final z6 f20073a = new z6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static Function2<androidx.compose.runtime.h0, Integer, Unit> f20074b = new androidx.compose.runtime.internal.z(-1216856915, false, new x6());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static Function2<androidx.compose.runtime.h0, Integer, Unit> f20075c = new androidx.compose.runtime.internal.z(-222041980, false, new y6());

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 7146, key = -1216856915, startOffset = 7118)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit e(androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1216856915, i10, -1, "androidx.compose.material.ComposableSingletons$TabRowKt.lambda$-1216856915.<anonymous> (TabRow.kt:143)");
            }
            kn.f17952a.e(null, 0.0f, 0L, h0Var, 3072, 7);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 11834, key = -222041980, startOffset = 11806)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit f(androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-222041980, i10, -1, "androidx.compose.material.ComposableSingletons$TabRowKt.lambda$-222041980.<anonymous> (TabRow.kt:234)");
            }
            kn.f17952a.e(null, 0.0f, 0L, h0Var, 3072, 7);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    @qd.l
    public final Function2<androidx.compose.runtime.h0, Integer, Unit> c() {
        return f20074b;
    }

    @qd.l
    public final Function2<androidx.compose.runtime.h0, Integer, Unit> d() {
        return f20075c;
    }
}