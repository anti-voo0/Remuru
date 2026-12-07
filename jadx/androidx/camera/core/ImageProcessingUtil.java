package androidx.camera.core;

import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.c1;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.z0;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class ImageProcessingUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4110a = "ImageProcessingUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f4111b;

    enum a {
        UNKNOWN,
        SUCCESS,
        ERROR_CONVERSION
    }

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    private ImageProcessingUtil() {
    }

    public static /* synthetic */ void a(c2 c2Var, c2 c2Var2, c2 c2Var3) {
        if (c2Var == null || c2Var2 == null) {
            return;
        }
        c2Var2.close();
    }

    public static /* synthetic */ void b(c2 c2Var, c2 c2Var2, c2 c2Var3) {
        if (c2Var == null || c2Var2 == null) {
            return;
        }
        c2Var2.close();
    }

    public static boolean c(@androidx.annotation.o0 c2 c2Var) {
        if (!n(c2Var)) {
            j2.c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return false;
        }
        if (d(c2Var) != a.ERROR_CONVERSION) {
            return true;
        }
        j2.c("ImageProcessingUtil", "One pixel shift for YUV failure");
        return false;
    }

    @androidx.annotation.o0
    private static a d(@androidx.annotation.o0 c2 c2Var) {
        int width = c2Var.getWidth();
        int height = c2Var.getHeight();
        int iA = c2Var.w1()[0].a();
        int iA2 = c2Var.w1()[1].a();
        int iA3 = c2Var.w1()[2].a();
        int iB = c2Var.w1()[0].b();
        int iB2 = c2Var.w1()[1].b();
        return nativeShiftPixel(c2Var.w1()[0].getBuffer(), iA, c2Var.w1()[1].getBuffer(), iA2, c2Var.w1()[2].getBuffer(), iA3, iB, iB2, width, height, iB, iB2, iB2) != 0 ? a.ERROR_CONVERSION : a.SUCCESS;
    }

    @androidx.annotation.q0
    public static c2 e(@androidx.annotation.o0 androidx.camera.core.impl.w1 w1Var, @androidx.annotation.o0 byte[] bArr) {
        androidx.core.util.t.a(w1Var.a() == 256);
        bArr.getClass();
        Surface surface = w1Var.getSurface();
        surface.getClass();
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            j2.c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
            return null;
        }
        c2 c2VarE = w1Var.e();
        if (c2VarE == null) {
            j2.c("ImageProcessingUtil", "Failed to get acquire JPEG image.");
        }
        return c2VarE;
    }

    @androidx.annotation.o0
    public static Bitmap f(@androidx.annotation.o0 c2 c2Var) {
        if (c2Var.getFormat() != 35) {
            throw new IllegalArgumentException("Input image format must be YUV_420_888");
        }
        int width = c2Var.getWidth();
        int height = c2Var.getHeight();
        int iA = c2Var.w1()[0].a();
        int iA2 = c2Var.w1()[1].a();
        int iA3 = c2Var.w1()[2].a();
        int iB = c2Var.w1()[0].b();
        int iB2 = c2Var.w1()[1].b();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(c2Var.getWidth(), c2Var.getHeight(), Bitmap.Config.ARGB_8888);
        if (nativeConvertAndroid420ToBitmap(c2Var.w1()[0].getBuffer(), iA, c2Var.w1()[1].getBuffer(), iA2, c2Var.w1()[2].getBuffer(), iA3, iB, iB2, bitmapCreateBitmap, bitmapCreateBitmap.getRowBytes(), width, height) == 0) {
            return bitmapCreateBitmap;
        }
        throw new UnsupportedOperationException("YUV to RGB conversion failed");
    }

    @androidx.annotation.q0
    public static c2 g(@androidx.annotation.o0 final c2 c2Var, @androidx.annotation.o0 androidx.camera.core.impl.w1 w1Var, @androidx.annotation.q0 ByteBuffer byteBuffer, @androidx.annotation.g0(from = 0, to = 359) int i10, boolean z10) {
        if (!n(c2Var)) {
            j2.c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!m(i10)) {
            j2.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        }
        if (h(c2Var, w1Var.getSurface(), byteBuffer, i10, z10) == a.ERROR_CONVERSION) {
            j2.c("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            j2.a("ImageProcessingUtil", String.format(Locale.US, "Image processing performance profiling, duration: [%d], image count: %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(f4111b)));
            f4111b++;
        }
        final c2 c2VarE = w1Var.e();
        if (c2VarE == null) {
            j2.c("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
            return null;
        }
        e3 e3Var = new e3(c2VarE);
        e3Var.a(new z0.a() { // from class: androidx.camera.core.z1
            @Override // androidx.camera.core.z0.a
            public final void d(c2 c2Var2) {
                ImageProcessingUtil.b(c2VarE, c2Var, c2Var2);
            }
        });
        return e3Var;
    }

    @androidx.annotation.o0
    private static a h(@androidx.annotation.o0 c2 c2Var, @androidx.annotation.o0 Surface surface, @androidx.annotation.q0 ByteBuffer byteBuffer, int i10, boolean z10) {
        int width = c2Var.getWidth();
        int height = c2Var.getHeight();
        int iA = c2Var.w1()[0].a();
        int iA2 = c2Var.w1()[1].a();
        int iA3 = c2Var.w1()[2].a();
        int iB = c2Var.w1()[0].b();
        int iB2 = c2Var.w1()[1].b();
        return nativeConvertAndroid420ToABGR(c2Var.w1()[0].getBuffer(), iA, c2Var.w1()[1].getBuffer(), iA2, c2Var.w1()[2].getBuffer(), iA3, iB, iB2, surface, byteBuffer, width, height, z10 ? iB : 0, z10 ? iB2 : 0, z10 ? iB2 : 0, i10) != 0 ? a.ERROR_CONVERSION : a.SUCCESS;
    }

    public static boolean i(@androidx.annotation.o0 Image image, @androidx.annotation.g0(from = 1, to = 100) int i10, int i11, @androidx.annotation.o0 Surface surface) {
        return j(new androidx.camera.core.a(image), i10, i11, surface);
    }

    public static boolean j(@androidx.annotation.o0 c2 c2Var, @androidx.annotation.g0(from = 1, to = 100) int i10, int i11, @androidx.annotation.o0 Surface surface) {
        try {
            return q(surface, ImageUtil.v(c2Var, null, i10, i11));
        } catch (ImageUtil.CodecFailedException e10) {
            j2.d("ImageProcessingUtil", "Failed to encode YUV to JPEG", e10);
            return false;
        }
    }

    public static void k(@androidx.annotation.o0 Bitmap bitmap, @androidx.annotation.o0 ByteBuffer byteBuffer, int i10) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, bitmap.getRowBytes(), i10, bitmap.getWidth(), bitmap.getHeight(), false);
    }

    public static void l(@androidx.annotation.o0 Bitmap bitmap, @androidx.annotation.o0 ByteBuffer byteBuffer, int i10) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i10, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    private static boolean m(@androidx.annotation.g0(from = 0, to = 359) int i10) {
        return i10 == 0 || i10 == 90 || i10 == 180 || i10 == 270;
    }

    private static boolean n(@androidx.annotation.o0 c2 c2Var) {
        return c2Var.getFormat() == 35 && c2Var.w1().length == 3;
    }

    private static native int nativeConvertAndroid420ToABGR(@androidx.annotation.o0 ByteBuffer byteBuffer, int i10, @androidx.annotation.o0 ByteBuffer byteBuffer2, int i11, @androidx.annotation.o0 ByteBuffer byteBuffer3, int i12, int i13, int i14, @androidx.annotation.q0 Surface surface, @androidx.annotation.q0 ByteBuffer byteBuffer4, int i15, int i16, int i17, int i18, int i19, int i20);

    private static native int nativeConvertAndroid420ToBitmap(@androidx.annotation.o0 ByteBuffer byteBuffer, int i10, @androidx.annotation.o0 ByteBuffer byteBuffer2, int i11, @androidx.annotation.o0 ByteBuffer byteBuffer3, int i12, int i13, int i14, @androidx.annotation.o0 Bitmap bitmap, int i15, int i16, int i17);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i10, int i11, int i12, int i13, boolean z10);

    private static native int nativeRotateYUV(@androidx.annotation.o0 ByteBuffer byteBuffer, int i10, @androidx.annotation.o0 ByteBuffer byteBuffer2, int i11, @androidx.annotation.o0 ByteBuffer byteBuffer3, int i12, int i13, @androidx.annotation.o0 ByteBuffer byteBuffer4, int i14, int i15, @androidx.annotation.o0 ByteBuffer byteBuffer5, int i16, int i17, @androidx.annotation.o0 ByteBuffer byteBuffer6, int i18, int i19, @androidx.annotation.o0 ByteBuffer byteBuffer7, @androidx.annotation.o0 ByteBuffer byteBuffer8, @androidx.annotation.o0 ByteBuffer byteBuffer9, int i20, int i21, int i22);

    private static native int nativeShiftPixel(@androidx.annotation.o0 ByteBuffer byteBuffer, int i10, @androidx.annotation.o0 ByteBuffer byteBuffer2, int i11, @androidx.annotation.o0 ByteBuffer byteBuffer3, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19);

    private static native int nativeWriteJpegToSurface(@androidx.annotation.o0 byte[] bArr, @androidx.annotation.o0 Surface surface);

    @androidx.annotation.q0
    public static c2 o(@androidx.annotation.o0 c2 c2Var, @androidx.annotation.o0 androidx.camera.core.impl.w1 w1Var, @androidx.annotation.o0 ImageWriter imageWriter, @androidx.annotation.o0 ByteBuffer byteBuffer, @androidx.annotation.o0 ByteBuffer byteBuffer2, @androidx.annotation.o0 ByteBuffer byteBuffer3, @androidx.annotation.g0(from = 0, to = 359) int i10) {
        final c2 c2Var2;
        a aVarP;
        if (!n(c2Var)) {
            j2.c("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!m(i10)) {
            j2.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        a aVar = a.ERROR_CONVERSION;
        if (i10 > 0) {
            c2Var2 = c2Var;
            aVarP = p(c2Var2, imageWriter, byteBuffer, byteBuffer2, byteBuffer3, i10);
        } else {
            c2Var2 = c2Var;
            aVarP = aVar;
        }
        if (aVarP == aVar) {
            j2.c("ImageProcessingUtil", "rotate YUV failure");
            return null;
        }
        final c2 c2VarE = w1Var.e();
        if (c2VarE == null) {
            j2.c("ImageProcessingUtil", "YUV rotation acquireLatestImage failure");
            return null;
        }
        e3 e3Var = new e3(c2VarE);
        e3Var.a(new z0.a() { // from class: androidx.camera.core.a2
            @Override // androidx.camera.core.z0.a
            public final void d(c2 c2Var3) {
                ImageProcessingUtil.a(c2VarE, c2Var2, c2Var3);
            }
        });
        return e3Var;
    }

    @androidx.annotation.q0
    @androidx.annotation.x0(23)
    private static a p(@androidx.annotation.o0 c2 c2Var, @androidx.annotation.o0 ImageWriter imageWriter, @androidx.annotation.o0 ByteBuffer byteBuffer, @androidx.annotation.o0 ByteBuffer byteBuffer2, @androidx.annotation.o0 ByteBuffer byteBuffer3, int i10) {
        int width = c2Var.getWidth();
        int height = c2Var.getHeight();
        int iA = c2Var.w1()[0].a();
        int iA2 = c2Var.w1()[1].a();
        int iA3 = c2Var.w1()[2].a();
        int iB = c2Var.w1()[1].b();
        Image imageDequeueInputImage = imageWriter.dequeueInputImage();
        if (imageDequeueInputImage == null) {
            return a.ERROR_CONVERSION;
        }
        if (nativeRotateYUV(c2Var.w1()[0].getBuffer(), iA, c2Var.w1()[1].getBuffer(), iA2, c2Var.w1()[2].getBuffer(), iA3, iB, imageDequeueInputImage.getPlanes()[0].getBuffer(), imageDequeueInputImage.getPlanes()[0].getRowStride(), imageDequeueInputImage.getPlanes()[0].getPixelStride(), imageDequeueInputImage.getPlanes()[1].getBuffer(), imageDequeueInputImage.getPlanes()[1].getRowStride(), imageDequeueInputImage.getPlanes()[1].getPixelStride(), imageDequeueInputImage.getPlanes()[2].getBuffer(), imageDequeueInputImage.getPlanes()[2].getRowStride(), imageDequeueInputImage.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, width, height, i10) != 0) {
            return a.ERROR_CONVERSION;
        }
        imageWriter.queueInputImage(imageDequeueInputImage);
        return a.SUCCESS;
    }

    public static boolean q(@androidx.annotation.o0 Surface surface, @androidx.annotation.o0 byte[] bArr) {
        bArr.getClass();
        surface.getClass();
        if (nativeWriteJpegToSurface(bArr, surface) == 0) {
            return true;
        }
        j2.c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
        return false;
    }
}