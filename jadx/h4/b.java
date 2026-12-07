package h4;

import androidx.window.layout.w;
import g4.c;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: WindowSizeClassFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "Lg4/b;", "Landroidx/window/layout/w;", "windowMetrics", "a", "(Ljava/util/Set;Landroidx/window/layout/w;)Lg4/b;", "window_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "WindowSizeClassFactory")
public final class b {
    @l
    public static final g4.b a(@l Set<g4.b> set, @l w windowMetrics) {
        Intrinsics.p(set, "<this>");
        Intrinsics.p(windowMetrics, "windowMetrics");
        return c.a(set, windowMetrics.d(), windowMetrics.c());
    }
}