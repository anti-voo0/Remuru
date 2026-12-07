package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Composition.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final v f31476a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static Function2<h0, Integer, Unit> f31477b = new androidx.compose.runtime.internal.z(954879418, false, new t());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static Function2<h0, Integer, Unit> f31478c = new androidx.compose.runtime.internal.z(1918065384, false, new u());

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 38067, key = 1918065384, startOffset = 38065)
    @q
    public static final Unit e(h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (j0.G()) {
                j0.Q(1918065384, i10, -1, "androidx.compose.runtime.ComposableSingletons$CompositionKt.lambda$1918065384.<anonymous> (Composition.kt:917)");
            }
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 29015, key = 954879418, startOffset = 29013)
    @q
    public static final Unit f(h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (j0.G()) {
                j0.Q(954879418, i10, -1, "androidx.compose.runtime.ComposableSingletons$CompositionKt.lambda$954879418.<anonymous> (Composition.kt:680)");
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
    public final Function2<h0, Integer, Unit> c() {
        return f31478c;
    }

    @qd.l
    public final Function2<h0, Integer, Unit> d() {
        return f31477b;
    }
}