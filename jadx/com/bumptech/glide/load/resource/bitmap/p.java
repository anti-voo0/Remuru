package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.camera.camera2.internal.i1;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.o;
import com.bumptech.glide.load.resource.bitmap.w;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: compiled from: Downsampler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.bumptech.glide.load.h<Boolean> f75742j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.bumptech.glide.load.h<Boolean> f75743k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Set<String> f75746n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final b f75747o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Set<ImageHeaderParser.ImageType> f75748p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Queue<BitmapFactory.Options> f75749q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.bitmap_recycle.e f75750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DisplayMetrics f75751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.bitmap_recycle.b f75752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<ImageHeaderParser> f75753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v f75754e = v.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String f75738f = "Downsampler";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f75744l = "image/vnd.wap.wbmp";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f75745m = "image/x-ico";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.bumptech.glide.load.h<com.bumptech.glide.load.b> f75739g = com.bumptech.glide.load.h.g("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", com.bumptech.glide.load.b.DEFAULT);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.bumptech.glide.load.h<com.bumptech.glide.load.j> f75740h = com.bumptech.glide.load.h.g("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", com.bumptech.glide.load.j.SRGB);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Deprecated
    public static final com.bumptech.glide.load.h<o> f75741i = o.f75736h;

    /* JADX INFO: compiled from: Downsampler.java */
    class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.p.b
        public void a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.p.b
        public void b(com.bumptech.glide.load.engine.bitmap_recycle.e eVar, Bitmap bitmap) {
        }
    }

    /* JADX INFO: compiled from: Downsampler.java */
    public interface b {
        void a();

        void b(com.bumptech.glide.load.engine.bitmap_recycle.e eVar, Bitmap bitmap) throws IOException;
    }

    static {
        Boolean bool = Boolean.FALSE;
        f75742j = com.bumptech.glide.load.h.g("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f75743k = com.bumptech.glide.load.h.g("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        f75746n = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f75747o = new a();
        f75748p = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        f75749q = com.bumptech.glide.util.m.f(0);
    }

    public p(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, com.bumptech.glide.load.engine.bitmap_recycle.e eVar, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        this.f75753d = list;
        com.bumptech.glide.util.k.e(displayMetrics, "Argument must not be null");
        this.f75751b = displayMetrics;
        com.bumptech.glide.util.k.e(eVar, "Argument must not be null");
        this.f75750a = eVar;
        com.bumptech.glide.util.k.e(bVar, "Argument must not be null");
        this.f75752c = bVar;
    }

    private static int a(double d10) {
        int iL = l(d10);
        int i10 = (int) ((((double) iL) * d10) + 0.5d);
        return (int) (((d10 / ((double) (i10 / iL))) * ((double) i10)) + 0.5d);
    }

    private void b(w wVar, com.bumptech.glide.load.b bVar, boolean z10, boolean z11, BitmapFactory.Options options, int i10, int i11) {
        boolean zHasAlpha;
        if (this.f75754e.e(i10, i11, options, z10, z11)) {
            return;
        }
        if (bVar == com.bumptech.glide.load.b.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = wVar.d().hasAlpha();
        } catch (IOException unused) {
            if (Log.isLoggable("Downsampler", 3)) {
                Objects.toString(bVar);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
    }

    private static void c(ImageHeaderParser.ImageType imageType, w wVar, b bVar, com.bumptech.glide.load.engine.bitmap_recycle.e eVar, o oVar, int i10, int i11, int i12, int i13, int i14, BitmapFactory.Options options) throws IOException {
        int i15;
        int i16;
        int iFloor;
        int iFloor2;
        if (i11 <= 0 || i12 <= 0) {
            if (Log.isLoggable("Downsampler", 3)) {
                Objects.toString(imageType);
                return;
            }
            return;
        }
        if (r(i10)) {
            i16 = i11;
            i15 = i12;
        } else {
            i15 = i11;
            i16 = i12;
        }
        float fB = oVar.b(i15, i16, i13, i14);
        if (fB <= 0.0f) {
            StringBuilder sb2 = new StringBuilder("Cannot scale with factor: ");
            sb2.append(fB);
            sb2.append(" from: ");
            sb2.append(oVar);
            sb2.append(", source: [");
            androidx.compose.ui.spatial.d.a(sb2, i11, "x", i12, "], target: [");
            sb2.append(i13);
            sb2.append("x");
            sb2.append(i14);
            sb2.append("]");
            throw new IllegalArgumentException(sb2.toString());
        }
        o.g gVarA = oVar.a(i15, i16, i13, i14);
        if (gVarA == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f10 = i15;
        float f11 = i16;
        int i17 = i15 / ((int) (((double) (fB * f10)) + 0.5d));
        int i18 = i16 / ((int) (((double) (fB * f11)) + 0.5d));
        o.g gVar = o.g.MEMORY;
        int iMax = Math.max(1, Integer.highestOneBit(gVarA == gVar ? Math.max(i17, i18) : Math.min(i17, i18)));
        if (gVarA == gVar && iMax < 1.0f / fB) {
            iMax <<= 1;
        }
        options.inSampleSize = iMax;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(iMax, 8);
            iFloor = (int) Math.ceil(f10 / fMin);
            iFloor2 = (int) Math.ceil(f11 / fMin);
            int i19 = iMax / 8;
            if (i19 > 0) {
                iFloor /= i19;
                iFloor2 /= i19;
            }
        } else if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
            float f12 = iMax;
            iFloor = (int) Math.floor(f10 / f12);
            iFloor2 = (int) Math.floor(f11 / f12);
        } else if (imageType == ImageHeaderParser.ImageType.WEBP || imageType == ImageHeaderParser.ImageType.WEBP_A) {
            float f13 = iMax;
            iFloor = Math.round(f10 / f13);
            iFloor2 = Math.round(f11 / f13);
        } else if (i15 % iMax == 0 && i16 % iMax == 0) {
            iFloor = i15 / iMax;
            iFloor2 = i16 / iMax;
        } else {
            int[] iArrM = m(wVar, options, bVar, eVar);
            iFloor = iArrM[0];
            iFloor2 = iArrM[1];
        }
        double dB = oVar.b(iFloor, iFloor2, i13, i14);
        options.inTargetDensity = a(dB);
        options.inDensity = l(dB);
        if (s(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = 0;
            options.inDensity = 0;
        }
        Log.isLoggable("Downsampler", 2);
    }

    private com.bumptech.glide.load.engine.u<Bitmap> e(w wVar, int i10, int i11, com.bumptech.glide.load.i iVar, b bVar) throws IOException {
        byte[] bArr = (byte[]) this.f75752c.d(65536, byte[].class);
        BitmapFactory.Options optionsK = k();
        optionsK.inTempStorage = bArr;
        com.bumptech.glide.load.b bVar2 = (com.bumptech.glide.load.b) iVar.a(f75739g);
        com.bumptech.glide.load.j jVar = (com.bumptech.glide.load.j) iVar.a(f75740h);
        o oVar = (o) iVar.a(o.f75736h);
        boolean zBooleanValue = ((Boolean) iVar.a(f75742j)).booleanValue();
        com.bumptech.glide.load.h<Boolean> hVar = f75743k;
        try {
            return g.e(h(wVar, optionsK, oVar, bVar2, jVar, iVar.a(hVar) != null && ((Boolean) iVar.a(hVar)).booleanValue(), i10, i11, zBooleanValue, bVar), this.f75750a);
        } finally {
            v(optionsK);
            this.f75752c.put(bArr);
        }
    }

    private Bitmap h(w wVar, BitmapFactory.Options options, o oVar, com.bumptech.glide.load.b bVar, com.bumptech.glide.load.j jVar, boolean z10, int i10, int i11, boolean z11, b bVar2) throws IOException {
        boolean z12;
        int i12;
        int iRound;
        String str;
        ColorSpace colorSpace;
        long jB = com.bumptech.glide.util.g.b();
        int[] iArrM = m(wVar, options, bVar2, this.f75750a);
        int i13 = iArrM[0];
        int i14 = iArrM[1];
        String str2 = options.outMimeType;
        boolean z13 = (i13 == -1 || i14 == -1) ? false : z10;
        int iB = wVar.b();
        int iJ = f0.j(iB);
        switch (iB) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                z12 = true;
                break;
            default:
                z12 = false;
                break;
        }
        int i15 = i10;
        if (i15 != Integer.MIN_VALUE) {
            i12 = i11;
        } else if (r(iJ)) {
            i12 = i11;
            i15 = i14;
        } else {
            i12 = i11;
            i15 = i13;
        }
        if (i12 == Integer.MIN_VALUE) {
            i12 = r(iJ) ? i13 : i14;
        }
        c(wVar.d(), wVar, bVar2, this.f75750a, oVar, iJ, i13, i14, i15, i12, options);
        int i16 = i15;
        int i17 = i12;
        b(wVar, bVar, z13, z12, options, i16, i17);
        int i18 = Build.VERSION.SDK_INT;
        if (i13 < 0 || i14 < 0 || !z11) {
            float f10 = s(options) ? options.inTargetDensity / options.inDensity : 1.0f;
            float f11 = options.inSampleSize;
            int iCeil = (int) Math.ceil(i13 / f11);
            int iCeil2 = (int) Math.ceil(i14 / f11);
            iRound = Math.round(iCeil * f10);
            int iRound2 = Math.round(iCeil2 * f10);
            str = "Downsampler";
            Log.isLoggable(str, 2);
            i17 = iRound2;
        } else {
            iRound = i16;
            str = "Downsampler";
        }
        if (iRound > 0 && i17 > 0) {
            y(options, this.f75750a, iRound, i17);
        }
        if (i18 >= 28) {
            options.inPreferredColorSpace = ColorSpace.get((jVar == com.bumptech.glide.load.j.DISPLAY_P3 && (colorSpace = options.outColorSpace) != null && colorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
        } else {
            options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        }
        Bitmap bitmapI = i(wVar, options, bVar2, this.f75750a);
        bVar2.b(this.f75750a, bitmapI);
        if (Log.isLoggable(str, 2)) {
            t(i13, i14, str2, options, bitmapI, i10, i11, jB);
        }
        if (bitmapI == null) {
            return null;
        }
        bitmapI.setDensity(this.f75751b.densityDpi);
        Bitmap bitmapO = f0.o(this.f75750a, bitmapI, iB);
        if (!bitmapI.equals(bitmapO)) {
            this.f75750a.e(bitmapI);
        }
        return bitmapO;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:?, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Bitmap i(w wVar, BitmapFactory.Options options, b bVar, com.bumptech.glide.load.engine.bitmap_recycle.e eVar) throws IOException {
        Bitmap bitmapI;
        if (!options.inJustDecodeBounds) {
            bVar.a();
            wVar.a();
        }
        int i10 = options.outWidth;
        int i11 = options.outHeight;
        String str = options.outMimeType;
        f0.i().lock();
        try {
            try {
                bitmapI = wVar.c(options);
            } catch (IllegalArgumentException e10) {
                IOException iOExceptionU = u(e10, i10, i11, str, options);
                Log.isLoggable("Downsampler", 3);
                Bitmap bitmap = options.inBitmap;
                if (bitmap == null) {
                    throw iOExceptionU;
                }
                try {
                    eVar.e(bitmap);
                    options.inBitmap = null;
                    bitmapI = i(wVar, options, bVar, eVar);
                } catch (IOException unused) {
                    throw iOExceptionU;
                }
            }
            return bitmapI;
        } finally {
            f0.i().unlock();
        }
    }

    @q0
    @TargetApi(19)
    private static String j(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    private static synchronized BitmapFactory.Options k() {
        BitmapFactory.Options optionsPoll;
        Queue<BitmapFactory.Options> queue = f75749q;
        synchronized (queue) {
            optionsPoll = queue.poll();
        }
        if (optionsPoll == null) {
            optionsPoll = new BitmapFactory.Options();
            w(optionsPoll);
        }
        return optionsPoll;
    }

    private static int l(double d10) {
        if (d10 > 1.0d) {
            d10 = 1.0d / d10;
        }
        return (int) Math.round(d10 * 2.147483647E9d);
    }

    private static int[] m(w wVar, BitmapFactory.Options options, b bVar, com.bumptech.glide.load.engine.bitmap_recycle.e eVar) throws IOException {
        options.inJustDecodeBounds = true;
        i(wVar, options, bVar, eVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    private static String n(BitmapFactory.Options options) {
        return j(options.inBitmap);
    }

    private static boolean r(int i10) {
        return i10 == 90 || i10 == 270;
    }

    private static boolean s(BitmapFactory.Options options) {
        int i10;
        int i11 = options.inTargetDensity;
        return i11 > 0 && (i10 = options.inDensity) > 0 && i11 != i10;
    }

    private static void t(int i10, int i11, String str, BitmapFactory.Options options, Bitmap bitmap, int i12, int i13, long j10) {
        j(bitmap);
        j(options.inBitmap);
        Thread.currentThread().getName();
        com.bumptech.glide.util.g.a(j10);
    }

    private static IOException u(IllegalArgumentException illegalArgumentException, int i10, int i11, String str, BitmapFactory.Options options) {
        StringBuilder sbA = i1.a("Exception decoding bitmap, outWidth: ", i10, ", outHeight: ", i11, ", outMimeType: ");
        sbA.append(str);
        sbA.append(", inBitmap: ");
        sbA.append(j(options.inBitmap));
        return new IOException(sbA.toString(), illegalArgumentException);
    }

    private static void v(BitmapFactory.Options options) {
        w(options);
        Queue<BitmapFactory.Options> queue = f75749q;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    private static void w(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.inPreferredColorSpace = null;
        options.outColorSpace = null;
        options.outConfig = null;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    private static int x(double d10) {
        return (int) (d10 + 0.5d);
    }

    @TargetApi(26)
    private static void y(BitmapFactory.Options options, com.bumptech.glide.load.engine.bitmap_recycle.e eVar, int i10, int i11) {
        Bitmap.Config config = options.inPreferredConfig;
        if (config == Bitmap.Config.HARDWARE) {
            return;
        }
        Bitmap.Config config2 = options.outConfig;
        if (config2 != null) {
            config = config2;
        }
        options.inBitmap = eVar.g(i10, i11, config);
    }

    private boolean z(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    @x0(21)
    public com.bumptech.glide.load.engine.u<Bitmap> d(ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, com.bumptech.glide.load.i iVar) throws IOException {
        return e(new w.b(parcelFileDescriptor, this.f75753d, this.f75752c), i10, i11, iVar, f75747o);
    }

    public com.bumptech.glide.load.engine.u<Bitmap> f(InputStream inputStream, int i10, int i11, com.bumptech.glide.load.i iVar) throws IOException {
        return g(inputStream, i10, i11, iVar, f75747o);
    }

    public com.bumptech.glide.load.engine.u<Bitmap> g(InputStream inputStream, int i10, int i11, com.bumptech.glide.load.i iVar, b bVar) throws IOException {
        return e(new w.a(inputStream, this.f75753d, this.f75752c), i10, i11, iVar, bVar);
    }

    public boolean o(ParcelFileDescriptor parcelFileDescriptor) {
        return true;
    }

    public boolean p(InputStream inputStream) {
        return true;
    }

    public boolean q(ByteBuffer byteBuffer) {
        return true;
    }
}