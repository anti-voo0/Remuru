package androidx.compose.material;

import androidx.compose.foundation.layout.cc;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u0010\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\n\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\u00118G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0015\u001a\u00020\u00118G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0013¨\u0006\u0016"}, d2 = {"Landroidx/compose/material/l0;", "", "<init>", "()V", "Landroidx/compose/ui/unit/i;", "b", "F", "d", "()F", "TopAppBarElevation", "c", "a", "BottomAppBarElevation", "Landroidx/compose/foundation/layout/g8;", "Landroidx/compose/foundation/layout/g8;", "()Landroidx/compose/foundation/layout/g8;", "ContentPadding", "Landroidx/compose/foundation/layout/qa;", "e", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;", "topAppBarWindowInsets", "bottomAppBarWindowInsets", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material/AppBarDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,736:1\n113#2:737\n113#2:738\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material/AppBarDefaults\n*L\n431#1:737\n434#1:738\n*E\n"})
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final l0 f18005a = new l0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f18006b = 4;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f18007c = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f18008d = androidx.compose.foundation.layout.d8.j(y0.f19886b, 0.0f, y0.f19886b, 0.0f, 10, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f18009e = 0;

    private l0() {
    }

    public final float a() {
        return f18007c;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 20194, key = 1469837023, startOffset = 20003)
    @qd.l
    @JvmName(name = "getBottomAppBarWindowInsets")
    @androidx.compose.runtime.q
    public final androidx.compose.foundation.layout.qa b(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1469837023, i10, -1, "androidx.compose.material.AppBarDefaults.<get-bottomAppBarWindowInsets> (AppBar.kt:450)");
        }
        androidx.compose.foundation.layout.qa qaVarA = sm.a(androidx.compose.foundation.layout.qa.f10358a, h0Var, 6);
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

    @qd.l
    public final androidx.compose.foundation.layout.g8 c() {
        return f18008d;
    }

    public final float d() {
        return f18006b;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 19869, key = -427176825, startOffset = 19698)
    @qd.l
    @JvmName(name = "getTopAppBarWindowInsets")
    @androidx.compose.runtime.q
    public final androidx.compose.foundation.layout.qa e(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-427176825, i10, -1, "androidx.compose.material.AppBarDefaults.<get-topAppBarWindowInsets> (AppBar.kt:443)");
        }
        androidx.compose.foundation.layout.qa qaVarA = sm.a(androidx.compose.foundation.layout.qa.f10358a, h0Var, 6);
        cc.a aVar = androidx.compose.foundation.layout.cc.f9823b;
        aVar.getClass();
        int iG = androidx.compose.foundation.layout.cc.g();
        aVar.getClass();
        androidx.compose.foundation.layout.qa qaVarK = androidx.compose.foundation.layout.ya.k(qaVarA, androidx.compose.foundation.layout.cc.k() | iG);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return qaVarK;
    }
}