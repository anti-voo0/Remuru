package androidx.compose.ui.graphics.shadow;

import android.graphics.BlurMaskFilter;
import androidx.compose.ui.graphics.a4;
import androidx.compose.ui.graphics.u0;
import kotlin.Metadata;

/* JADX INFO: compiled from: Blur.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\t\u001a\u00020\b*\u00020\u00062\u000e\u0010\u0007\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003H\u0000¢\u0006\u0004\b\t\u0010\n*\f\b\u0000\u0010\u000b\"\u00020\u00022\u00020\u0002¨\u0006\f"}, d2 = {"", "radius", "Landroid/graphics/BlurMaskFilter;", "Landroidx/compose/ui/graphics/shadow/BlurFilter;", "a", "(F)Landroid/graphics/BlurMaskFilter;", "Landroidx/compose/ui/graphics/a4;", "blur", "", "b", "(Landroidx/compose/ui/graphics/a4;Landroid/graphics/BlurMaskFilter;)V", "BlurFilter", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class d {
    @qd.l
    public static final BlurMaskFilter a(float f10) {
        return new BlurMaskFilter(f10, BlurMaskFilter.Blur.NORMAL);
    }

    public static final void b(@qd.l a4 a4Var, @qd.m BlurMaskFilter blurMaskFilter) {
        u0.h(a4Var).setMaskFilter(blurMaskFilter);
    }
}