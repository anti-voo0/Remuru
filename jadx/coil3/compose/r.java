package coil3.compose;

import android.content.Context;
import android.graphics.Canvas;
import androidx.compose.ui.graphics.q0;
import androidx.compose.ui.graphics.z1;
import kotlin.Metadata;

/* JADX INFO: compiled from: ImagePainter.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\"\u001c\u0010\u000e\u001a\u00060\nj\u0002`\u000b*\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcoil3/n;", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "Landroidx/compose/ui/graphics/c3;", "filterQuality", "Landroidx/compose/ui/graphics/painter/e;", "a", "(Lcoil3/n;Landroid/content/Context;I)Landroidx/compose/ui/graphics/painter/e;", "Landroidx/compose/ui/graphics/z1;", "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/NativeCanvas;", "c", "(Landroidx/compose/ui/graphics/z1;)Landroid/graphics/Canvas;", "nativeCanvas", "coil-compose-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class r {
    @qd.l
    public static final androidx.compose.ui.graphics.painter.e a(@qd.l coil3.n nVar, @qd.l Context context, int i10) {
        return nVar instanceof coil3.a ? androidx.compose.ui.graphics.painter.b.b(new q0(((coil3.a) nVar).b()), 0L, 0L, i10, 6, null) : nVar instanceof coil3.i ? new com.google.accompanist.drawablepainter.a(coil3.x.b(nVar, context.getResources()).mutate()) : new q(nVar);
    }

    public static /* synthetic */ androidx.compose.ui.graphics.painter.e b(coil3.n nVar, Context context, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = androidx.compose.ui.graphics.drawscope.f.R.b();
        }
        return a(nVar, context, i10);
    }

    @qd.l
    public static final Canvas c(@qd.l z1 z1Var) {
        return androidx.compose.ui.graphics.h0.e(z1Var);
    }
}