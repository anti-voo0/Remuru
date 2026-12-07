package androidx.compose.foundation;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: compiled from: OverscrollConfiguration.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\"(\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00008\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0002\u0010\u0003\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Landroidx/compose/runtime/g6;", "Landroidx/compose/foundation/c5;", "a", "Landroidx/compose/runtime/g6;", "c", "()Landroidx/compose/runtime/g6;", "d", "()V", "LocalOverscrollConfiguration", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class e5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<c5> f8170a = androidx.compose.runtime.y0.l(null, new d5(), 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final c5 b() {
        return new c5(0L, null, 3, null);
    }

    @qd.l
    public static final androidx.compose.runtime.g6<c5> c() {
        return f8170a;
    }

    @Deprecated(message = "Providing `OverscrollConfiguration` through `LocalOverscrollConfiguration` to disable / configure overscroll has been replaced with `LocalOverscrollFactory` and `rememberPlatformOverscrollFactory`. To disable overscroll, instead of `LocalOverscrollConfiguration provides null`, use `LocalOverscrollFactory provides null`. To change the glow color / padding, instead of `LocalOverscrollConfiguration provides OverscrollConfiguration(myColor, myPadding)`, use `LocalOverscrollFactory provides rememberPlatformOverscrollFactory(myColor, myPadding)`", replaceWith = @ReplaceWith(expression = "LocalOverscrollFactory", imports = {"androidx.compose.foundation.LocalOverscrollFactory"}))
    @w2
    public static /* synthetic */ void d() {
    }
}