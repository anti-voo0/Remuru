package androidx.compose.material3;

import androidx.compose.foundation.layout.cc;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: compiled from: NavigationRail.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Landroidx/compose/material3/tp;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/h2;", "a", "(Landroidx/compose/runtime/h0;I)J", "ContainerColor", "Landroidx/compose/foundation/layout/qa;", "b", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;", "windowInsets", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class tp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final tp f27627a = new tp();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f27628b = 0;

    private tp() {
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getContainerColor")
    public final long a(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1949394041, i10, -1, "androidx.compose.material3.NavigationRailDefaults.<get-ContainerColor> (NavigationRail.kt:329)");
        }
        long jR = r6.r(c0.o1.f67612a.a(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jR;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getWindowInsets")
    public final androidx.compose.foundation.layout.qa b(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1546379058, i10, -1, "androidx.compose.material3.NavigationRailDefaults.<get-windowInsets> (NavigationRail.kt:335)");
        }
        androidx.compose.foundation.layout.qa qaVarA = androidx.compose.material3.internal.o3.a(androidx.compose.foundation.layout.qa.f10358a, h0Var, 6);
        cc.a aVar = androidx.compose.foundation.layout.cc.f9823b;
        aVar.getClass();
        int iL = androidx.compose.foundation.layout.cc.l();
        aVar.getClass();
        androidx.compose.foundation.layout.qa qaVarK = androidx.compose.foundation.layout.ya.k(qaVarA, androidx.compose.foundation.layout.cc.j() | iL);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return qaVarK;
    }
}