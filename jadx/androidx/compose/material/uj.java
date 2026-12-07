package androidx.compose.material;

import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: compiled from: Snackbar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\f\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\n¨\u0006\r"}, d2 = {"Landroidx/compose/material/uj;", "", "<init>", "()V", "", "b", "F", "SnackbarOverlayAlpha", "Landroidx/compose/ui/graphics/h2;", "a", "(Landroidx/compose/runtime/h0;I)J", "backgroundColor", "primaryActionColor", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class uj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final uj f19515a = new uj();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f19516b = 0.8f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f19517c = 0;

    private uj() {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 8706, key = 1630911716, startOffset = 8523)
    @androidx.compose.runtime.q
    @JvmName(name = "getBackgroundColor")
    public final long a(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1630911716, i10, -1, "androidx.compose.material.SnackbarDefaults.<get-backgroundColor> (Snackbar.kt:201)");
        }
        sc scVar = sc.f19294a;
        long j10 = androidx.compose.ui.graphics.j2.j(androidx.compose.ui.graphics.h2.w(scVar.a(h0Var, 6).i(), 0.8f, 0.0f, 0.0f, 0.0f, 14, null), scVar.a(h0Var, 6).n());
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j10;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 9936, key = -810329402, startOffset = 9572)
    @androidx.compose.runtime.q
    @JvmName(name = "getPrimaryActionColor")
    public final long b(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        long jK;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-810329402, i10, -1, "androidx.compose.material.SnackbarDefaults.<get-primaryActionColor> (Snackbar.kt:221)");
        }
        a6 a6VarA = sc.f19294a.a(h0Var, 6);
        if (a6VarA.o()) {
            jK = androidx.compose.ui.graphics.j2.j(androidx.compose.ui.graphics.h2.w(a6VarA.n(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), a6VarA.j());
        } else {
            jK = a6VarA.k();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jK;
    }
}