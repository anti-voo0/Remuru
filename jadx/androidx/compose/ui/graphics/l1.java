package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.DisplayMetrics;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: AndroidImageBitmap.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u000b*\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/graphics/l1;", "", "<init>", "()V", "", "width", "height", "Landroidx/compose/ui/graphics/m3;", "bitmapConfig", "", "hasAlpha", "Landroidx/compose/ui/graphics/colorspace/c;", "colorSpace", "Landroid/graphics/Bitmap;", "b", "(IIIZLandroidx/compose/ui/graphics/colorspace/c;)Landroid/graphics/Bitmap;", "a", "(Landroid/graphics/Bitmap;)Landroidx/compose/ui/graphics/colorspace/c;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(26)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final l1 f32566a = new l1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f32567b = 0;

    private l1() {
    }

    @JvmStatic
    @qd.l
    public static final androidx.compose.ui.graphics.colorspace.c a(@qd.l Bitmap bitmap) {
        androidx.compose.ui.graphics.colorspace.c cVarH;
        ColorSpace colorSpace = bitmap.getColorSpace();
        return (colorSpace == null || (cVarH = t2.h(colorSpace)) == null) ? androidx.compose.ui.graphics.colorspace.k.f32281a.K() : cVarH;
    }

    @JvmStatic
    @qd.l
    public static final Bitmap b(int i10, int i11, int i12, boolean z10, @qd.l androidx.compose.ui.graphics.colorspace.c cVar) {
        return Bitmap.createBitmap((DisplayMetrics) null, i10, i11, r0.e(i12), z10, t2.e(cVar));
    }
}