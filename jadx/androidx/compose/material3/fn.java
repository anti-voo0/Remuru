package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavigationDrawer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J_\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/compose/material3/fn;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/h2;", "selectedContainerColor", "unselectedContainerColor", "selectedIconColor", "unselectedIconColor", "selectedTextColor", "unselectedTextColor", "selectedBadgeColor", "unselectedBadgeColor", "Landroidx/compose/material3/en;", "a", "(JJJJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/en;", "Landroidx/compose/foundation/layout/g8;", "b", "Landroidx/compose/foundation/layout/g8;", "()Landroidx/compose/foundation/layout/g8;", "ItemPadding", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nNavigationDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationDrawer.kt\nandroidx/compose/material3/NavigationDrawerItemDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1315:1\n113#2:1316\n*S KotlinDebug\n*F\n+ 1 NavigationDrawer.kt\nandroidx/compose/material3/NavigationDrawerItemDefaults\n*L\n1188#1:1316\n*E\n"})
public final class fn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final fn f22017a = new fn();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f22018b = androidx.compose.foundation.layout.d8.h(12, 0.0f, 2, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f22019c = 0;

    private fn() {
    }

    @qd.l
    @androidx.compose.runtime.q
    public final en a(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j18;
        long j19;
        long jR = (i11 & 1) != 0 ? r6.r(c0.m1.f67479a.f(), h0Var, 6) : j10;
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j18 = androidx.compose.ui.graphics.h2.f32506n;
        } else {
            j18 = j11;
        }
        long jR2 = (i11 & 4) != 0 ? r6.r(c0.m1.f67479a.e(), h0Var, 6) : j12;
        long jR3 = (i11 & 8) != 0 ? r6.r(c0.m1.f67479a.y(), h0Var, 6) : j13;
        long jR4 = (i11 & 16) != 0 ? r6.r(c0.m1.f67479a.j(), h0Var, 6) : j14;
        long jR5 = (i11 & 32) != 0 ? r6.r(c0.m1.f67479a.z(), h0Var, 6) : j15;
        long j20 = (i11 & 64) != 0 ? jR4 : j16;
        long j21 = (i11 & 128) != 0 ? jR5 : j17;
        if (androidx.compose.runtime.j0.G()) {
            j19 = jR5;
            androidx.compose.runtime.j0.Q(-1574983348, i10, -1, "androidx.compose.material3.NavigationDrawerItemDefaults.colors (NavigationDrawer.kt:1172)");
        } else {
            j19 = jR5;
        }
        tb tbVar = new tb(jR2, jR3, jR4, j19, jR, j18, j20, j21, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return tbVar;
    }

    @qd.l
    public final androidx.compose.foundation.layout.g8 b() {
        return f22018b;
    }
}