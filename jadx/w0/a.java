package w0;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.n;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.j6;
import androidx.compose.runtime.q;
import androidx.compose.ui.graphics.j2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.m;

/* JADX INFO: compiled from: ColorResources.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "id", "Landroidx/compose/ui/graphics/h2;", "a", "(ILandroidx/compose/runtime/h0;I)J", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nColorResources.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorResources.android.kt\nandroidx/compose/ui/res/ColorResources_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,39:1\n75#2:40\n75#2:41\n*S KotlinDebug\n*F\n+ 1 ColorResources.android.kt\nandroidx/compose/ui/res/ColorResources_androidKt\n*L\n36#1:40\n37#1:41\n*E\n"})
public final class a {
    @k0(endOffset = 1300, key = -1777644873, startOffset = 1128)
    @j6
    @q
    public static final long a(@n int i10, @m h0 h0Var, int i11) {
        if (j0.G()) {
            j0.Q(-1777644873, i11, -1, "androidx.compose.ui.res.colorResource (ColorResources.android.kt:34)");
        }
        long jB = j2.b(androidx.core.content.res.i.e((Resources) h0Var.f0(AndroidCompositionLocals_androidKt.g()), i10, ((Context) h0Var.f0(AndroidCompositionLocals_androidKt.c())).getTheme()));
        if (j0.G()) {
            j0.P();
        }
        return jB;
    }
}