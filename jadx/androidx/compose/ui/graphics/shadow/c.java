package androidx.compose.ui.graphics.shadow;

import android.graphics.BlurMaskFilter;
import androidx.compose.ui.graphics.a4;
import androidx.compose.ui.graphics.c4;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.n1;
import kotlin.Metadata;

/* JADX INFO: compiled from: Blur.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\n\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/graphics/a4;", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/ui/graphics/n1;", "blendMode", "Landroid/graphics/BlurMaskFilter;", "Landroidx/compose/ui/graphics/shadow/BlurFilter;", "blurFilter", "Landroidx/compose/ui/graphics/c4;", "style", "a", "(Landroidx/compose/ui/graphics/a4;JILandroid/graphics/BlurMaskFilter;I)Landroidx/compose/ui/graphics/a4;", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c {
    @qd.l
    public static final a4 a(@qd.l a4 a4Var, long j10, int i10, @qd.m BlurMaskFilter blurMaskFilter, int i11) {
        a4Var.R(j10);
        a4Var.f(i10);
        a4Var.q(i11);
        d.b(a4Var, blurMaskFilter);
        return a4Var;
    }

    public static a4 b(a4 a4Var, long j10, int i10, BlurMaskFilter blurMaskFilter, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            h2.f32494b.getClass();
            j10 = h2.a();
        }
        long j11 = j10;
        if ((i12 & 2) != 0) {
            n1.f32781b.getClass();
            i10 = n1.B();
        }
        int i13 = i10;
        if ((i12 & 4) != 0) {
            blurMaskFilter = null;
        }
        BlurMaskFilter blurMaskFilter2 = blurMaskFilter;
        if ((i12 & 8) != 0) {
            c4.f32229b.getClass();
            i11 = c4.a();
        }
        a(a4Var, j11, i13, blurMaskFilter2, i11);
        return a4Var;
    }
}