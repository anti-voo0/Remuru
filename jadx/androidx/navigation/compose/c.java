package androidx.navigation.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: DialogNavigator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final c f58712a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static Function3<androidx.navigation.p0, androidx.compose.runtime.h0, Integer, Unit> f58713b = new androidx.compose.runtime.internal.z(-1092249270, false, a.f58714a);

    /* JADX INFO: compiled from: DialogNavigator.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<androidx.navigation.p0, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f58714a = new a();

        a() {
        }

        @androidx.compose.runtime.q
        public final void d(androidx.navigation.p0 p0Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1092249270, i10, -1, "androidx.navigation.compose.ComposableSingletons$DialogNavigatorKt.lambda$-1092249270.<anonymous> (DialogNavigator.kt:58)");
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(androidx.navigation.p0 p0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(p0Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    @qd.l
    public final Function3<androidx.navigation.p0, androidx.compose.runtime.h0, Integer, Unit> a() {
        return f58713b;
    }
}