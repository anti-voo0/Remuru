package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.ui.graphics.m3;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidImageBitmap.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a7\u0010\u0011\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0011\u0010\u0013\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u000bH\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0018\u001a\u00020\u000b*\u00020\u0015H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroid/graphics/Bitmap;", "Landroidx/compose/ui/graphics/l3;", "c", "(Landroid/graphics/Bitmap;)Landroidx/compose/ui/graphics/l3;", "", "bytes", "d", "([B)Landroidx/compose/ui/graphics/l3;", "", "width", "height", "Landroidx/compose/ui/graphics/m3;", "config", "", "hasAlpha", "Landroidx/compose/ui/graphics/colorspace/c;", "colorSpace", "a", "(IIIZLandroidx/compose/ui/graphics/colorspace/c;)Landroidx/compose/ui/graphics/l3;", "b", "(Landroidx/compose/ui/graphics/l3;)Landroid/graphics/Bitmap;", "Landroid/graphics/Bitmap$Config;", "e", "(I)Landroid/graphics/Bitmap$Config;", "f", "(Landroid/graphics/Bitmap$Config;)I", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class r0 {
    @qd.l
    public static final l3 a(int i10, int i11, int i12, boolean z10, @qd.l androidx.compose.ui.graphics.colorspace.c cVar) {
        e(i12);
        return new q0(l1.b(i10, i11, i12, z10, cVar));
    }

    @qd.l
    public static final Bitmap b(@qd.l l3 l3Var) {
        if (l3Var instanceof q0) {
            return ((q0) l3Var).g();
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    @qd.l
    public static final l3 c(@qd.l Bitmap bitmap) {
        return new q0(bitmap);
    }

    @qd.l
    public static final l3 d(@qd.l byte[] bArr) {
        return new q0(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
    }

    @qd.l
    public static final Bitmap.Config e(int i10) {
        m3.a aVar = m3.f32751b;
        aVar.getClass();
        if (i10 == m3.f32752c) {
            return Bitmap.Config.ARGB_8888;
        }
        aVar.getClass();
        if (i10 == m3.f32753d) {
            return Bitmap.Config.ALPHA_8;
        }
        aVar.getClass();
        if (i10 == m3.f32754e) {
            return Bitmap.Config.RGB_565;
        }
        aVar.getClass();
        if (i10 == m3.f32755f) {
            return Bitmap.Config.RGBA_F16;
        }
        aVar.getClass();
        return i10 == m3.f32756g ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    public static final int f(@qd.l Bitmap.Config config) {
        if (config == Bitmap.Config.ALPHA_8) {
            m3.f32751b.getClass();
            return m3.f32753d;
        }
        if (config == Bitmap.Config.RGB_565) {
            m3.f32751b.getClass();
            return m3.f32754e;
        }
        if (config == Bitmap.Config.ARGB_4444) {
            m3.f32751b.getClass();
            return m3.f32752c;
        }
        if (config == Bitmap.Config.RGBA_F16) {
            m3.f32751b.getClass();
            return m3.f32755f;
        }
        if (config == Bitmap.Config.HARDWARE) {
            m3.f32751b.getClass();
            return m3.f32756g;
        }
        m3.f32751b.getClass();
        return m3.f32752c;
    }
}