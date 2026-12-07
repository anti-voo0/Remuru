package androidx.camera.core.internal.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.YuvImage;
import android.util.Rational;
import android.util.Size;
import androidx.annotation.g0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.c2;
import androidx.camera.core.impl.utils.l;
import androidx.camera.core.impl.utils.n;
import androidx.camera.core.j2;
import androidx.core.util.t;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class ImageUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5062a = "ImageUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f5063b = 4;

    private ImageUtil() {
    }

    @q0
    public static Rect a(@o0 Size size, @o0 Rational rational) {
        int i10;
        if (!k(rational)) {
            j2.q("ImageUtil", "Invalid view ratio.");
            return null;
        }
        int width = size.getWidth();
        int height = size.getHeight();
        float f10 = width;
        float f11 = height;
        float f12 = f10 / f11;
        int numerator = rational.getNumerator();
        int denominator = rational.getDenominator();
        int i11 = 0;
        if (rational.floatValue() > f12) {
            int iRound = Math.round((f10 / numerator) * denominator);
            i10 = (height - iRound) / 2;
            height = iRound;
        } else {
            int iRound2 = Math.round((f11 / denominator) * numerator);
            int i12 = (width - iRound2) / 2;
            width = iRound2;
            i10 = 0;
            i11 = i12;
        }
        return new Rect(i11, i10, width + i11, height + i10);
    }

    @o0
    public static Rect b(@o0 Rect rect, int i10, @o0 Size size, int i11) {
        Matrix matrix = new Matrix();
        matrix.setRotate(i11 - i10);
        float[] fArrU = u(size);
        matrix.mapPoints(fArrU);
        matrix.postTranslate(-q(fArrU[0], fArrU[2], fArrU[4], fArrU[6]), -q(fArrU[1], fArrU[3], fArrU[5], fArrU[7]));
        matrix.invert(matrix);
        RectF rectF = new RectF();
        matrix.mapRect(rectF, new RectF(rect));
        rectF.sort();
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    @o0
    public static Bitmap c(@o0 c2 c2Var) {
        int format = c2Var.getFormat();
        if (format == 1) {
            return f(c2Var);
        }
        if (format == 35) {
            return ImageProcessingUtil.f(c2Var);
        }
        if (format == 256 || format == 4101) {
            return d(c2Var);
        }
        throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + c2Var.getFormat() + ", only ImageFormat.YUV_420_888 and PixelFormat.RGBA_8888 are supported");
    }

    @o0
    private static Bitmap d(@o0 c2 c2Var) {
        byte[] bArrO = o(c2Var);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrO, 0, bArrO.length, null);
        if (bitmapDecodeByteArray != null) {
            return bitmapDecodeByteArray;
        }
        throw new UnsupportedOperationException("Decode jpeg byte array failed");
    }

    @o0
    public static Bitmap e(@o0 c2.a[] aVarArr, int i10, int i11) {
        t.b(aVarArr.length == 1, "Expect a single plane");
        t.b(aVarArr[0].b() == 4, "Expect pixelStride=4");
        t.b(aVarArr[0].a() == i10 * 4, "Expect rowStride=width*4");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        aVarArr[0].getBuffer().rewind();
        ImageProcessingUtil.l(bitmapCreateBitmap, aVarArr[0].getBuffer(), aVarArr[0].a());
        return bitmapCreateBitmap;
    }

    @o0
    private static Bitmap f(@o0 c2 c2Var) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(c2Var.getWidth(), c2Var.getHeight(), Bitmap.Config.ARGB_8888);
        c2Var.w1()[0].getBuffer().rewind();
        ImageProcessingUtil.l(bitmapCreateBitmap, c2Var.w1()[0].getBuffer(), c2Var.w1()[0].a());
        return bitmapCreateBitmap;
    }

    @o0
    public static ByteBuffer g(@o0 Bitmap bitmap) {
        t.b(bitmap.getConfig() == Bitmap.Config.ARGB_8888, "Only accept Bitmap with ARGB_8888 format for now.");
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bitmap.getAllocationByteCount());
        ImageProcessingUtil.k(bitmap, byteBufferAllocateDirect, bitmap.getRowBytes());
        byteBufferAllocateDirect.rewind();
        return byteBufferAllocateDirect;
    }

    @o0
    private static byte[] h(@o0 byte[] bArr, @o0 Rect rect, @g0(from = 1, to = 100) int i10) throws CodecFailedException {
        try {
            BitmapRegionDecoder bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false);
            Bitmap bitmapDecodeRegion = bitmapRegionDecoderNewInstance.decodeRegion(rect, new BitmapFactory.Options());
            bitmapRegionDecoderNewInstance.recycle();
            if (bitmapDecodeRegion == null) {
                throw new CodecFailedException("Decode byte array failed.", CodecFailedException.a.DECODE_FAILED);
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (!bitmapDecodeRegion.compress(Bitmap.CompressFormat.JPEG, i10, byteArrayOutputStream)) {
                throw new CodecFailedException("Encode bitmap failed.", CodecFailedException.a.ENCODE_FAILED);
            }
            bitmapDecodeRegion.recycle();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new CodecFailedException("Decode byte array failed.", CodecFailedException.a.DECODE_FAILED);
        } catch (IllegalArgumentException e10) {
            throw new CodecFailedException("Decode byte array failed with illegal argument." + e10, CodecFailedException.a.DECODE_FAILED);
        }
    }

    @o0
    public static Rational i(@g0(from = 0, to = 359) int i10, @o0 Rational rational) {
        return (i10 == 90 || i10 == 270) ? j(rational) : new Rational(rational.getNumerator(), rational.getDenominator());
    }

    private static Rational j(@q0 Rational rational) {
        return rational == null ? rational : new Rational(rational.getDenominator(), rational.getNumerator());
    }

    public static boolean k(@q0 Rational rational) {
        return (rational == null || rational.floatValue() <= 0.0f || rational.isNaN()) ? false : true;
    }

    public static boolean l(@o0 Size size, @q0 Rational rational) {
        return rational != null && rational.floatValue() > 0.0f && m(size, rational) && !rational.isNaN();
    }

    private static boolean m(@o0 Size size, @o0 Rational rational) {
        int width = size.getWidth();
        int height = size.getHeight();
        float numerator = rational.getNumerator();
        float denominator = rational.getDenominator();
        return (height == Math.round((((float) width) / numerator) * denominator) && width == Math.round((((float) height) / denominator) * numerator)) ? false : true;
    }

    public static boolean n(int i10) {
        return i10 == 256 || i10 == 4101;
    }

    @o0
    public static byte[] o(@o0 c2 c2Var) {
        if (!n(c2Var.getFormat())) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + c2Var.getFormat());
        }
        ByteBuffer buffer = c2Var.w1()[0].getBuffer();
        byte[] bArr = new byte[buffer.capacity()];
        buffer.rewind();
        buffer.get(bArr);
        return bArr;
    }

    @o0
    public static byte[] p(@o0 c2 c2Var, @o0 Rect rect, @g0(from = 1, to = 100) int i10) throws CodecFailedException {
        if (n(c2Var.getFormat())) {
            return h(o(c2Var), rect, i10);
        }
        throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + c2Var.getFormat());
    }

    public static float q(float f10, float f11, float f12, float f13) {
        return Math.min(Math.min(f10, f11), Math.min(f12, f13));
    }

    @o0
    public static Bitmap r(@o0 Bitmap bitmap, int i10) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i10);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static boolean s(int i10, int i11, int i12, int i13) {
        return (i10 == i12 && i11 == i13) ? false : true;
    }

    public static boolean t(@o0 c2 c2Var) {
        return s(c2Var.getWidth(), c2Var.getHeight(), c2Var.b4().width(), c2Var.b4().height());
    }

    @o0
    public static float[] u(@o0 Size size) {
        return new float[]{0.0f, 0.0f, size.getWidth(), 0.0f, size.getWidth(), size.getHeight(), 0.0f, size.getHeight()};
    }

    @o0
    public static byte[] v(@o0 c2 c2Var, @q0 Rect rect, @g0(from = 1, to = 100) int i10, int i11) throws CodecFailedException {
        if (c2Var.getFormat() != 35) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + c2Var.getFormat());
        }
        YuvImage yuvImage = new YuvImage(w(c2Var), 17, c2Var.getWidth(), c2Var.getHeight(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        n nVar = new n(byteArrayOutputStream, l.b(c2Var, i11));
        if (rect == null) {
            rect = new Rect(0, 0, c2Var.getWidth(), c2Var.getHeight());
        }
        if (yuvImage.compressToJpeg(rect, i10, nVar)) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new CodecFailedException("YuvImage failed to encode jpeg.", CodecFailedException.a.ENCODE_FAILED);
    }

    @o0
    public static byte[] w(@o0 c2 c2Var) {
        c2.a aVar = c2Var.w1()[0];
        c2.a aVar2 = c2Var.w1()[1];
        c2.a aVar3 = c2Var.w1()[2];
        ByteBuffer buffer = aVar.getBuffer();
        ByteBuffer buffer2 = aVar2.getBuffer();
        ByteBuffer buffer3 = aVar3.getBuffer();
        buffer.rewind();
        buffer2.rewind();
        buffer3.rewind();
        int iRemaining = buffer.remaining();
        byte[] bArr = new byte[((c2Var.getHeight() * c2Var.getWidth()) / 2) + iRemaining];
        int width = 0;
        for (int i10 = 0; i10 < c2Var.getHeight(); i10++) {
            buffer.get(bArr, width, c2Var.getWidth());
            width += c2Var.getWidth();
            buffer.position(Math.min(iRemaining, aVar.a() + (buffer.position() - c2Var.getWidth())));
        }
        int height = c2Var.getHeight() / 2;
        int width2 = c2Var.getWidth() / 2;
        int iA = aVar3.a();
        int iA2 = aVar2.a();
        int iB = aVar3.b();
        int iB2 = aVar2.b();
        byte[] bArr2 = new byte[iA];
        byte[] bArr3 = new byte[iA2];
        for (int i11 = 0; i11 < height; i11++) {
            buffer3.get(bArr2, 0, Math.min(iA, buffer3.remaining()));
            buffer2.get(bArr3, 0, Math.min(iA2, buffer2.remaining()));
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < width2; i14++) {
                int i15 = width + 1;
                bArr[width] = bArr2[i12];
                width += 2;
                bArr[i15] = bArr3[i13];
                i12 += iB;
                i13 += iB2;
            }
        }
        return bArr;
    }

    public static final class CodecFailedException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f5064a;

        public enum a {
            ENCODE_FAILED,
            DECODE_FAILED,
            UNKNOWN
        }

        CodecFailedException(@o0 String str) {
            super(str);
            this.f5064a = a.UNKNOWN;
        }

        @o0
        public a a() {
            return this.f5064a;
        }

        CodecFailedException(@o0 String str, @o0 a aVar) {
            super(str);
            this.f5064a = aVar;
        }
    }
}