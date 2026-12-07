package coil3;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Image.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\n\u001a\u00020\u0000*\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a)\u0010\u000e\u001a\u00020\u0000*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0011\u001a\u00020\u0006*\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0013\u001a\u00020\u0006*\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0017\u001a\u00020\u0010*\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018*\n\u0010\u0019\"\u00020\u00002\u00020\u0000*\n\u0010\u001b\"\u00020\u001a2\u00020\u001a¨\u0006\u001c"}, d2 = {"Landroid/graphics/Bitmap;", "", "shareable", "Lcoil3/a;", "d", "(Landroid/graphics/Bitmap;Z)Lcoil3/a;", "Lcoil3/n;", "", "width", "height", "j", "(Lcoil3/n;II)Landroid/graphics/Bitmap;", "Landroid/graphics/Bitmap$Config;", "config", "k", "(Lcoil3/n;IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;", "Landroid/graphics/drawable/Drawable;", "e", "(Landroid/graphics/drawable/Drawable;)Lcoil3/n;", "f", "(Landroid/graphics/drawable/Drawable;Z)Lcoil3/n;", "Landroid/content/res/Resources;", "resources", "b", "(Lcoil3/n;Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;", "Bitmap", "Landroid/graphics/Canvas;", "Canvas", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImage.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Image.android.kt\ncoil3/Image_androidKt\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,163:1\n95#2:164\n43#2,3:165\n*S KotlinDebug\n*F\n+ 1 Image.android.kt\ncoil3/Image_androidKt\n*L\n53#1:164\n53#1:165,3\n*E\n"})
public final class x {
    public static /* synthetic */ void a() {
    }

    @qd.l
    public static final Drawable b(@qd.l n nVar, @qd.l Resources resources) {
        return nVar instanceof i ? ((i) nVar).b() : nVar instanceof a ? new BitmapDrawable(resources, ((a) nVar).b()) : new o(nVar);
    }

    @JvmOverloads
    @qd.l
    public static final a c(@qd.l Bitmap bitmap) {
        return g(bitmap, false, 1, null);
    }

    @JvmOverloads
    @qd.l
    public static final a d(@qd.l Bitmap bitmap, boolean z10) {
        return new a(bitmap, z10);
    }

    @qd.l
    public static final n e(@qd.l Drawable drawable) {
        return drawable instanceof BitmapDrawable ? g(((BitmapDrawable) drawable).getBitmap(), false, 1, null) : new i(drawable, false);
    }

    @qd.l
    public static final n f(@qd.l Drawable drawable, boolean z10) {
        return drawable instanceof BitmapDrawable ? new a(((BitmapDrawable) drawable).getBitmap(), z10) : new i(drawable, z10);
    }

    public static a g(Bitmap bitmap, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return new a(bitmap, z10);
    }

    @JvmOverloads
    @qd.l
    public static final Bitmap h(@qd.l n nVar) {
        return l(nVar, 0, 0, 3, null);
    }

    @JvmOverloads
    @qd.l
    public static final Bitmap i(@qd.l n nVar, int i10) {
        return l(nVar, i10, 0, 2, null);
    }

    @JvmOverloads
    @qd.l
    public static final Bitmap j(@qd.l n nVar, int i10, int i11) {
        Bitmap.Config config = nVar instanceof a ? ((a) nVar).b().getConfig() : null;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        return k(nVar, i10, i11, config);
    }

    @qd.l
    public static final Bitmap k(@qd.l n nVar, int i10, int i11, @qd.l Bitmap.Config config) {
        if (nVar instanceof a) {
            a aVar = (a) nVar;
            if (aVar.b().getWidth() == i10 && aVar.b().getHeight() == i11 && aVar.b().getConfig() == config) {
                return aVar.b();
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, config);
        nVar.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public static /* synthetic */ Bitmap l(n nVar, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = nVar.getWidth();
        }
        if ((i12 & 2) != 0) {
            i11 = nVar.getHeight();
        }
        return j(nVar, i10, i11);
    }
}