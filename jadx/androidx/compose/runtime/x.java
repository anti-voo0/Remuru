package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Recomposer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final x f31612a = new x();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static Function2<h0, Integer, Unit> f31613b = new androidx.compose.runtime.internal.z(-1091980426, false, new w());

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 20986, key = -1091980426, startOffset = 20984)
    @q
    public static final Unit c(h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (j0.G()) {
                j0.Q(-1091980426, i10, -1, "androidx.compose.runtime.ComposableSingletons$RecomposerKt.lambda$-1091980426.<anonymous> (Recomposer.kt:469)");
            }
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    @qd.l
    public final Function2<h0, Integer, Unit> b() {
        return f31613b;
    }
}