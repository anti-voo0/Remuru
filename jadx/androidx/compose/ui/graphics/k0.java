package androidx.compose.ui.graphics;

import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LightingColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidColorFilter.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\u000b\u001a\u00060\u0001j\u0002`\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\u000f\u001a\u00060\u0001j\u0002`\n2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0013\u001a\u00060\u0001j\u0002`\n2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0016\u001a\u00020\r2\n\u0010\u0015\u001a\u00060\u0001j\u0002`\nH\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u000f\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u000f\u0010\u001b\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001a*\f\b\u0000\u0010\u001c\"\u00020\u00012\u00020\u0001¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/graphics/i2;", "Landroid/graphics/ColorFilter;", "e", "(Landroidx/compose/ui/graphics/i2;)Landroid/graphics/ColorFilter;", "f", "(Landroid/graphics/ColorFilter;)Landroidx/compose/ui/graphics/i2;", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/ui/graphics/n1;", "blendMode", "Landroidx/compose/ui/graphics/NativeColorFilter;", "d", "(JI)Landroid/graphics/ColorFilter;", "Landroidx/compose/ui/graphics/k2;", "colorMatrix", "a", "([F)Landroid/graphics/ColorFilter;", "multiply", "add", "c", "(JJ)Landroid/graphics/ColorFilter;", "filter", "b", "(Landroid/graphics/ColorFilter;)[F", "", "g", "()Z", "h", "NativeColorFilter", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class k0 {
    @qd.l
    public static final ColorFilter a(@qd.l float[] fArr) {
        return new ColorMatrixColorFilter(fArr);
    }

    @qd.l
    public static final float[] b(@qd.l ColorFilter colorFilter) {
        if (colorFilter instanceof ColorMatrixColorFilter) {
            return m2.f32750a.a((ColorMatrixColorFilter) colorFilter);
        }
        throw new IllegalArgumentException("Unable to obtain ColorMatrix from Android ColorMatrixColorFilter. This method was invoked on an unsupported Android version");
    }

    @qd.l
    public static final ColorFilter c(long j10, long j11) {
        return new LightingColorFilter(j2.t(j10), j2.t(j11));
    }

    @qd.l
    public static final ColorFilter d(long j10, int i10) {
        return Build.VERSION.SDK_INT >= 29 ? t1.f32970a.a(j10, i10) : new PorterDuffColorFilter(j2.t(j10), f0.d(i10));
    }

    @qd.l
    public static final ColorFilter e(@qd.l i2 i2Var) {
        return i2Var.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public static final i2 f(@qd.l ColorFilter colorFilter) {
        if (29 <= Build.VERSION.SDK_INT && i0.a(colorFilter)) {
            return t1.f32970a.b(j0.a(colorFilter));
        }
        if (!(colorFilter instanceof LightingColorFilter)) {
            return colorFilter instanceof ColorMatrixColorFilter ? new l2(null, colorFilter, 0 == true ? 1 : 0) : new i2(colorFilter);
        }
        LightingColorFilter lightingColorFilter = (LightingColorFilter) colorFilter;
        return new t3(j2.b(lightingColorFilter.getColorMultiply()), j2.b(lightingColorFilter.getColorAdd()), colorFilter, null);
    }

    public static final boolean g() {
        return true;
    }

    public static final boolean h() {
        return true;
    }
}