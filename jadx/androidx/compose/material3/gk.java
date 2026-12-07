package androidx.compose.material3;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ModalBottomSheet.android.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/compose/material3/gk;", "", "<init>", "()V", "Landroidx/compose/ui/window/x;", "securePolicy", "", "isFocusable", "shouldDismissOnBackPress", "Landroidx/compose/material3/nl;", "b", "(Landroidx/compose/ui/window/x;ZZ)Landroidx/compose/material3/nl;", "Landroidx/compose/material3/nl;", "a", "()Landroidx/compose/material3/nl;", "properties", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@af
public final class gk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final gk f22241a = new gk();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final nl f22242b = new nl();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f22243c = 0;

    private gk() {
    }

    public static /* synthetic */ nl c(gk gkVar, androidx.compose.ui.window.x xVar, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            xVar = androidx.compose.ui.window.x.Inherit;
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        return gkVar.b(xVar, z10, z11);
    }

    @qd.l
    public final nl a() {
        return f22242b;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "'isFocusable' param is no longer used. Use value without this parameter.", replaceWith = @ReplaceWith(expression = "properties", imports = {}))
    @qd.l
    public final nl b(@qd.l androidx.compose.ui.window.x xVar, boolean z10, boolean z11) {
        return new nl(xVar, z11, false, 4, (DefaultConstructorMarker) null);
    }
}