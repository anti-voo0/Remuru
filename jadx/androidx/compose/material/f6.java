package androidx.compose.material;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class f6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final f6 f17058a = new f6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> f17059b = new androidx.compose.runtime.internal.z(269254275, false, new d6());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> f17060c = new androidx.compose.runtime.internal.z(1260131259, false, new e6());

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 7537, key = 1260131259, startOffset = 7535)
    @androidx.compose.runtime.q
    public static final Unit e(androidx.compose.foundation.layout.f9 f9Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 17) != 16, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1260131259, i10, -1, "androidx.compose.material.ComposableSingletons$AppBarKt.lambda$1260131259.<anonymous> (AppBar.kt:164)");
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 4293, key = 269254275, startOffset = 4291)
    @androidx.compose.runtime.q
    public static final Unit f(androidx.compose.foundation.layout.f9 f9Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 17) != 16, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(269254275, i10, -1, "androidx.compose.material.ComposableSingletons$AppBarKt.lambda$269254275.<anonymous> (AppBar.kt:88)");
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    @qd.l
    public final Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> c() {
        return f17060c;
    }

    @qd.l
    public final Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> d() {
        return f17059b;
    }
}