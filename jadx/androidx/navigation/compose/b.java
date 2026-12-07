package androidx.navigation.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: ComposeNavigator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final b f58707a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static Function4<androidx.compose.animation.k, androidx.navigation.p0, androidx.compose.runtime.h0, Integer, Unit> f58708b = new androidx.compose.runtime.internal.z(127448943, false, a.f58709a);

    /* JADX INFO: compiled from: ComposeNavigator.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function4<androidx.compose.animation.k, androidx.navigation.p0, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f58709a = new a();

        a() {
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(androidx.compose.animation.k kVar, androidx.navigation.p0 p0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(kVar, p0Var, h0Var, num.intValue());
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.animation.k kVar, androidx.navigation.p0 p0Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(127448943, i10, -1, "androidx.navigation.compose.ComposableSingletons$ComposeNavigatorKt.lambda$127448943.<anonymous> (ComposeNavigator.kt:61)");
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    @qd.l
    public final Function4<androidx.compose.animation.k, androidx.navigation.p0, androidx.compose.runtime.h0, Integer, Unit> a() {
        return f58708b;
    }
}