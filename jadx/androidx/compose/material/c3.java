package androidx.compose.material;

import androidx.compose.foundation.layout.cc;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BottomNavigation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\f\u001a\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/compose/material/c3;", "", "<init>", "()V", "Landroidx/compose/ui/unit/i;", "b", "F", "a", "()F", "Elevation", "Landroidx/compose/foundation/layout/qa;", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;", "windowInsets", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nBottomNavigation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomNavigation.kt\nandroidx/compose/material/BottomNavigationDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,445:1\n113#2:446\n*S KotlinDebug\n*F\n+ 1 BottomNavigation.kt\nandroidx/compose/material/BottomNavigationDefaults\n*L\n251#1:446\n*E\n"})
public final class c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final c3 f16462a = new c3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f16463b = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f16464c = 0;

    private c3() {
    }

    public final float a() {
        return f16463b;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 11262, key = 1427252235, startOffset = 11088)
    @qd.l
    @JvmName(name = "getWindowInsets")
    @androidx.compose.runtime.q
    public final androidx.compose.foundation.layout.qa b(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1427252235, i10, -1, "androidx.compose.material.BottomNavigationDefaults.<get-windowInsets> (BottomNavigation.kt:256)");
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
}