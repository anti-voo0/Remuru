package com.nostra13.universalimageloader.core.decode;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import com.nostra13.universalimageloader.core.assist.e;
import com.nostra13.universalimageloader.core.download.b;
import com.nostra13.universalimageloader.utils.d;
import java.io.IOException;
import java.io.InputStream;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: BaseImageDecoder.java */
/* JADX INFO: loaded from: classes5.dex */
public class a implements com.nostra13.universalimageloader.core.decode.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final String f93201b = "Subsample original image (%1$s) to %2$s (scale = %3$d) [%4$s]";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final String f93202c = "Scale subsampled image (%1$s) to %2$s (scale = %3$.5f) [%4$s]";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final String f93203d = "Rotate image on %1$d° [%2$s]";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final String f93204e = "Flip image horizontally [%s]";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final String f93205f = "No stream for image [%s]";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected static final String f93206g = "Image can't be decoded [%s]";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final boolean f93207a;

    /* JADX INFO: compiled from: BaseImageDecoder.java */
    protected static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f93210a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C0995a f93211b;

        protected b(e eVar, C0995a c0995a) {
            this.f93210a = eVar;
            this.f93211b = c0995a;
        }
    }

    public a(boolean z10) {
        this.f93207a = z10;
    }

    private boolean b(String str, String str2) {
        return "image/jpeg".equalsIgnoreCase(str2) && b.a.c(str) == b.a.FILE;
    }

    @Override // com.nostra13.universalimageloader.core.decode.b
    public Bitmap a(c cVar) throws IOException {
        InputStream inputStreamF = f(cVar);
        if (inputStreamF == null) {
            d.c("No stream for image [%s]", cVar.g());
            return null;
        }
        try {
            b bVarE = e(inputStreamF, cVar);
            inputStreamF = h(inputStreamF, cVar);
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamF, null, g(bVarE.f93210a, cVar));
            if (bitmapDecodeStream == null) {
                d.c("Image can't be decoded [%s]", cVar.g());
                return bitmapDecodeStream;
            }
            C0995a c0995a = bVarE.f93211b;
            return c(bitmapDecodeStream, cVar, c0995a.f93208a, c0995a.f93209b);
        } finally {
            com.nostra13.universalimageloader.utils.c.a(inputStreamF);
        }
    }

    protected Bitmap c(Bitmap bitmap, c cVar, int i10, boolean z10) {
        Matrix matrix = new Matrix();
        com.nostra13.universalimageloader.core.assist.d dVarH = cVar.h();
        if (dVarH == com.nostra13.universalimageloader.core.assist.d.EXACTLY || dVarH == com.nostra13.universalimageloader.core.assist.d.EXACTLY_STRETCHED) {
            e eVar = new e(bitmap.getWidth(), bitmap.getHeight(), i10);
            float fB = com.nostra13.universalimageloader.utils.b.b(eVar, cVar.k(), cVar.l(), dVarH == com.nostra13.universalimageloader.core.assist.d.EXACTLY_STRETCHED);
            if (Float.compare(fB, 1.0f) != 0) {
                matrix.setScale(fB, fB);
                if (this.f93207a) {
                    d.a("Scale subsampled image (%1$s) to %2$s (scale = %3$.5f) [%4$s]", eVar, eVar.c(fB), Float.valueOf(fB), cVar.g());
                }
            }
        }
        if (z10) {
            matrix.postScale(-1.0f, 1.0f);
            if (this.f93207a) {
                d.a("Flip image horizontally [%s]", cVar.g());
            }
        }
        if (i10 != 0) {
            matrix.postRotate(i10);
            if (this.f93207a) {
                d.a("Rotate image on %1$d° [%2$s]", Integer.valueOf(i10), cVar.g());
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        if (bitmapCreateBitmap != bitmap) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    protected C0995a d(String str) {
        boolean z10;
        int i10;
        int i11 = 0;
        try {
            z10 = 1;
        } catch (IOException unused) {
            d.i("Can't read EXIF tags from file [%s]", str);
        }
        switch (new ExifInterface(b.a.FILE.b(str)).getAttributeInt("Orientation", 1)) {
            case 1:
            default:
                z10 = 0;
                break;
            case 2:
                break;
            case 3:
                i10 = w.f117711o3;
                z10 = i11;
                i11 = i10;
                break;
            case 4:
                i11 = 1;
                i10 = w.f117711o3;
                z10 = i11;
                i11 = i10;
                break;
            case 5:
                i11 = 1;
                i10 = 270;
                z10 = i11;
                i11 = i10;
                break;
            case 6:
                i10 = 90;
                z10 = i11;
                i11 = i10;
                break;
            case 7:
                i11 = 1;
                i10 = 90;
                z10 = i11;
                i11 = i10;
                break;
            case 8:
                i10 = 270;
                z10 = i11;
                i11 = i10;
                break;
        }
        return new C0995a(i11, z10);
    }

    protected b e(InputStream inputStream, c cVar) throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(inputStream, null, options);
        String strI = cVar.i();
        C0995a c0995aD = (cVar.m() && b(strI, options.outMimeType)) ? d(strI) : new C0995a();
        return new b(new e(options.outWidth, options.outHeight, c0995aD.f93208a), c0995aD);
    }

    protected InputStream f(c cVar) throws IOException {
        return cVar.e().a(cVar.i(), cVar.f());
    }

    protected BitmapFactory.Options g(e eVar, c cVar) {
        int iA;
        com.nostra13.universalimageloader.core.assist.d dVarH = cVar.h();
        if (dVarH == com.nostra13.universalimageloader.core.assist.d.NONE) {
            iA = 1;
        } else if (dVarH == com.nostra13.universalimageloader.core.assist.d.NONE_SAFE) {
            iA = com.nostra13.universalimageloader.utils.b.c(eVar);
        } else {
            iA = com.nostra13.universalimageloader.utils.b.a(eVar, cVar.k(), cVar.l(), dVarH == com.nostra13.universalimageloader.core.assist.d.IN_SAMPLE_POWER_OF_2);
        }
        if (iA > 1 && this.f93207a) {
            d.a("Subsample original image (%1$s) to %2$s (scale = %3$d) [%4$s]", eVar, eVar.d(iA), Integer.valueOf(iA), cVar.g());
        }
        BitmapFactory.Options optionsD = cVar.d();
        optionsD.inSampleSize = iA;
        return optionsD;
    }

    protected InputStream h(InputStream inputStream, c cVar) throws IOException {
        if (inputStream.markSupported()) {
            try {
                inputStream.reset();
                return inputStream;
            } catch (IOException unused) {
            }
        }
        com.nostra13.universalimageloader.utils.c.a(inputStream);
        return f(cVar);
    }

    /* JADX INFO: renamed from: com.nostra13.universalimageloader.core.decode.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseImageDecoder.java */
    protected static class C0995a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f93208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f93209b;

        protected C0995a() {
            this.f93208a = 0;
            this.f93209b = false;
        }

        protected C0995a(int i10, boolean z10) {
            this.f93208a = i10;
            this.f93209b = z10;
        }
    }
}