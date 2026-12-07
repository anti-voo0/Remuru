package androidx.compose.material3;

import androidx.compose.foundation.layout.cc;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: compiled from: NavigationBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0011\u0010\f\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/compose/material3/mm;", "", "<init>", "()V", "Landroidx/compose/ui/unit/i;", "b", "F", "()F", "Elevation", "Landroidx/compose/ui/graphics/h2;", "a", "(Landroidx/compose/runtime/h0;I)J", "containerColor", "Landroidx/compose/foundation/layout/qa;", "c", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;", "windowInsets", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class mm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final mm f24981a = new mm();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f24982b = c0.e0.f67017a.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f24983c = 0;

    private mm() {
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getContainerColor")
    public final long a(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1528098623, i10, -1, "androidx.compose.material3.NavigationBarDefaults.<get-containerColor> (NavigationBar.kt:326)");
        }
        long jR = r6.r(c0.k1.f67383a.a(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jR;
    }

    public final float b() {
        return f24982b;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getWindowInsets")
    public final androidx.compose.foundation.layout.qa c(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1938678202, i10, -1, "androidx.compose.material3.NavigationBarDefaults.<get-windowInsets> (NavigationBar.kt:332)");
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