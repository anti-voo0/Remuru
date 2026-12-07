package androidx.compose.material3;

import androidx.compose.foundation.layout.cc;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: compiled from: ShortNavigationBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\r\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0011\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/material3/wx;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/h2;", "b", "(Landroidx/compose/runtime/h0;I)J", "containerColor", "c", "contentColor", "Landroidx/compose/material3/vx;", "a", "()I", "arrangement", "Landroidx/compose/foundation/layout/qa;", "d", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;", "windowInsets", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class wx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final wx f28685a = new wx();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f28686b = 0;

    private wx() {
    }

    public final int a() {
        vx.f28297b.getClass();
        return vx.f28298c;
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getContainerColor")
    public final long b(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-159508825, i10, -1, "androidx.compose.material3.ShortNavigationBarDefaults.<get-containerColor> (ShortNavigationBar.kt:262)");
        }
        long jR = r6.r(c0.k1.f67383a.a(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jR;
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getContentColor")
    public final long c(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(133067559, i10, -1, "androidx.compose.material3.ShortNavigationBarDefaults.<get-contentColor> (ShortNavigationBar.kt:266)");
        }
        long jG = r6.g(b(h0Var, i10 & 14), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jG;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getWindowInsets")
    public final androidx.compose.foundation.layout.qa d(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-424843026, i10, -1, "androidx.compose.material3.ShortNavigationBarDefaults.<get-windowInsets> (ShortNavigationBar.kt:276)");
        }
        androidx.compose.foundation.layout.qa qaVarA = androidx.compose.material3.internal.o3.a(androidx.compose.foundation.layout.qa.f10358a, h0Var, 6);
        cc.a aVar = androidx.compose.foundation.layout.cc.f9823b;
        aVar.getClass();
        int iG = androidx.compose.foundation.layout.cc.g();
        aVar.getClass();
        androidx.compose.foundation.layout.qa qaVarK = androidx.compose.foundation.layout.ya.k(qaVarA, androidx.compose.foundation.layout.cc.e() | iG);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return qaVarK;
    }
}