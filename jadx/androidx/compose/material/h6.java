package androidx.compose.material;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: BackdropScaffold.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class h6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final h6 f17407a = new h6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static Function3<gk, androidx.compose.runtime.h0, Integer, Unit> f17408b = new androidx.compose.runtime.internal.z(2057676608, false, new g6());

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 16010, key = 2057676608, startOffset = 15990)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit c(gk gkVar, androidx.compose.runtime.h0 h0Var, int i10) {
        if ((i10 & 6) == 0) {
            i10 |= h0Var.M(gkVar) ? 4 : 2;
        }
        if (h0Var.r((i10 & 19) != 18, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2057676608, i10, -1, "androidx.compose.material.ComposableSingletons$BackdropScaffoldKt.lambda$2057676608.<anonymous> (BackdropScaffold.kt:350)");
            }
            fk.r(gkVar, null, null, h0Var, i10 & 14, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    @qd.l
    public final Function3<gk, androidx.compose.runtime.h0, Integer, Unit> b() {
        return f17408b;
    }
}