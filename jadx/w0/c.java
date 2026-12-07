package w0;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.annotation.v;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.q;
import androidx.compose.ui.graphics.l3;
import androidx.compose.ui.graphics.q0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ImageResources.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\b\u001a\u00020\u0005*\u00020\u00002\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/graphics/l3$a;", "Landroid/content/res/Resources;", "res", "", "id", "Landroidx/compose/ui/graphics/l3;", "b", "(Landroidx/compose/ui/graphics/l3$a;Landroid/content/res/Resources;I)Landroidx/compose/ui/graphics/l3;", "a", "(Landroidx/compose/ui/graphics/l3$a;ILandroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/l3;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageResources.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageResources.android.kt\nandroidx/compose/ui/res/ImageResources_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,60:1\n75#2:61\n1047#3,6:62\n1047#3,6:68\n*S KotlinDebug\n*F\n+ 1 ImageResources.android.kt\nandroidx/compose/ui/res/ImageResources_androidKt\n*L\n54#1:61\n55#1:62,6\n58#1:68,6\n*E\n"})
public final class c {
    @k0(endOffset = 2282, key = -304919470, startOffset = 1938)
    @l
    @q
    public static final l3 a(@l l3.a aVar, @v int i10, @m h0 h0Var, int i11) {
        if (j0.G()) {
            j0.Q(-304919470, i11, -1, "androidx.compose.ui.res.imageResource (ImageResources.android.kt:52)");
        }
        Resources resources = (Resources) h0Var.f0(AndroidCompositionLocals_androidKt.g());
        Object objR0 = h0Var.r0();
        h0.a aVar2 = h0.f30440a;
        if (objR0 == aVar2.a()) {
            objR0 = new TypedValue();
            h0Var.h0(objR0);
        }
        TypedValue typedValue = (TypedValue) objR0;
        resources.getValue(i10, typedValue, true);
        CharSequence charSequence = typedValue.string;
        Intrinsics.m(charSequence);
        boolean zM = h0Var.M(charSequence.toString());
        Object objR02 = h0Var.r0();
        if (zM || objR02 == aVar2.a()) {
            objR02 = b(aVar, resources, i10);
            h0Var.h0(objR02);
        }
        l3 l3Var = (l3) objR02;
        if (j0.G()) {
            j0.P();
        }
        return l3Var;
    }

    @l
    public static final l3 b(@l l3.a aVar, @l Resources resources, @v int i10) {
        Drawable drawable = resources.getDrawable(i10, null);
        Intrinsics.n(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
        return new q0(((BitmapDrawable) drawable).getBitmap());
    }
}