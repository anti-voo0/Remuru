package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: CoreTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final z2 f16077a = new z2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static Function3<Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>, androidx.compose.runtime.h0, Integer, Unit> f16078b = new androidx.compose.runtime.internal.z(559628295, false, new y2());

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 11711, key = 559628295, startOffset = 11673)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    public static final Unit c(Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if ((i10 & 6) == 0) {
            i10 |= h0Var.t0(function2) ? 4 : 2;
        }
        if (h0Var.r((i10 & 19) != 18, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(559628295, i10, -1, "androidx.compose.foundation.text.ComposableSingletons$CoreTextFieldKt.lambda$559628295.<anonymous> (CoreTextField.kt:206)");
            }
            if (androidx.compose.foundation.s0.a(i10 & 14, function2, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    @qd.l
    public final Function3<Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>, androidx.compose.runtime.h0, Integer, Unit> b() {
        return f16078b;
    }
}