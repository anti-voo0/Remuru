package androidx.compose.material.internal;

import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.internal.z;
import androidx.compose.runtime.j0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ExposedDropdownMenuPopup.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final b f17665a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static Function2<h0, Integer, Unit> f17666b = new z(-1578637197, false, new a());

    /* JADX INFO: Access modifiers changed from: private */
    @k0(endOffset = 11513, key = -1578637197, startOffset = 11511)
    @androidx.compose.runtime.q
    public static final Unit c(h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (j0.G()) {
                j0.Q(-1578637197, i10, -1, "androidx.compose.material.internal.ComposableSingletons$ExposedDropdownMenuPopup_androidKt.lambda$-1578637197.<anonymous> (ExposedDropdownMenuPopup.android.kt:287)");
            }
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    @qd.l
    public final Function2<h0, Integer, Unit> b() {
        return f17666b;
    }
}