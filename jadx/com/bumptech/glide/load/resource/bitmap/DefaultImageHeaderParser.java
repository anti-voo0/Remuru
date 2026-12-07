package com.bumptech.glide.load.resource.bitmap;

import android.util.Log;
import androidx.annotation.o0;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public final class DefaultImageHeaderParser implements ImageHeaderParser {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f75634c = 4671814;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f75635d = -1991225785;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f75636e = 65496;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f75637f = 19789;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f75638g = 18761;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f75641j = 218;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f75642k = 217;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f75643l = 255;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f75644m = 225;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f75645n = 274;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f75647p = 1380533830;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f75648q = 1464156752;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f75649r = 1448097792;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f75650s = -256;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f75651t = 255;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f75652u = 88;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f75653v = 76;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f75654w = 16;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f75655x = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f75633b = "DfltImageHeaderParser";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f75639h = "Exif\u0000\u0000";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final byte[] f75640i = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int[] f75646o = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    private interface Reader {

        public static final class EndOfFileException extends IOException {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final long f75656a = 1;

            EndOfFileException() {
                super("Unexpectedly reached end of a file");
            }
        }

        int a() throws IOException;

        int b(byte[] bArr, int i10) throws IOException;

        short c() throws IOException;

        long skip(long j10) throws IOException;
    }

    private static final class a implements Reader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f75657a;

        a(ByteBuffer byteBuffer) {
            this.f75657a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int a() throws Reader.EndOfFileException {
            return (c() << 8) | c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int b(byte[] bArr, int i10) {
            int iMin = Math.min(i10, this.f75657a.remaining());
            if (iMin == 0) {
                return -1;
            }
            this.f75657a.get(bArr, 0, iMin);
            return iMin;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public short c() throws Reader.EndOfFileException {
            if (this.f75657a.remaining() >= 1) {
                return (short) (this.f75657a.get() & 255);
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long j10) {
            int iMin = (int) Math.min(this.f75657a.remaining(), j10);
            ByteBuffer byteBuffer = this.f75657a;
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f75658a;

        b(byte[] bArr, int i10) {
            this.f75658a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i10);
        }

        private boolean c(int i10, int i11) {
            return this.f75658a.remaining() - i10 >= i11;
        }

        short a(int i10) {
            if (c(i10, 2)) {
                return this.f75658a.getShort(i10);
            }
            return (short) -1;
        }

        int b(int i10) {
            if (c(i10, 4)) {
                return this.f75658a.getInt(i10);
            }
            return -1;
        }

        int d() {
            return this.f75658a.remaining();
        }

        void e(ByteOrder byteOrder) {
            this.f75658a.order(byteOrder);
        }
    }

    private static final class c implements Reader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InputStream f75659a;

        c(InputStream inputStream) {
            this.f75659a = inputStream;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int a() throws IOException {
            return (c() << 8) | c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int b(byte[] bArr, int i10) throws IOException {
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10 && (i12 = this.f75659a.read(bArr, i11, i10 - i11)) != -1) {
                i11 += i12;
            }
            if (i11 == 0 && i12 == -1) {
                throw new Reader.EndOfFileException();
            }
            return i11;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public short c() throws IOException {
            int i10 = this.f75659a.read();
            if (i10 != -1) {
                return (short) i10;
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long j10) throws IOException {
            if (j10 < 0) {
                return 0L;
            }
            long j11 = j10;
            while (j11 > 0) {
                long jSkip = this.f75659a.skip(j11);
                if (jSkip <= 0) {
                    if (this.f75659a.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j11 -= jSkip;
            }
            return j10 - j11;
        }
    }

    private static int e(int i10, int i11) {
        return (i11 * 12) + i10 + 2;
    }

    private int f(Reader reader, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) throws IOException {
        try {
            if (!h(reader.a())) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            int iJ = j(reader);
            if (iJ == -1) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            byte[] bArr = (byte[]) bVar.d(iJ, byte[].class);
            try {
                return l(reader, bArr, iJ);
            } finally {
                bVar.put(bArr);
            }
        } catch (Reader.EndOfFileException unused) {
            return -1;
        }
    }

    @o0
    private ImageHeaderParser.ImageType g(Reader reader) throws IOException {
        try {
            int iA = reader.a();
            if (iA == f75636e) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int iC = (iA << 8) | reader.c();
            if (iC == f75634c) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int iC2 = (iC << 8) | reader.c();
            if (iC2 == f75635d) {
                reader.skip(21L);
                try {
                    return reader.c() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (Reader.EndOfFileException unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            }
            if (iC2 != f75647p) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            reader.skip(4L);
            if (((reader.a() << 16) | reader.a()) != f75648q) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int iA2 = (reader.a() << 16) | reader.a();
            if ((iA2 & (-256)) != f75649r) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int i10 = iA2 & 255;
            if (i10 == 88) {
                reader.skip(4L);
                return (reader.c() & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
            }
            if (i10 != f75653v) {
                return ImageHeaderParser.ImageType.WEBP;
            }
            reader.skip(4L);
            return (reader.c() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
        } catch (Reader.EndOfFileException unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    private static boolean h(int i10) {
        return (i10 & f75636e) == f75636e || i10 == f75637f || i10 == f75638g;
    }

    private boolean i(byte[] bArr, int i10) {
        boolean z10 = bArr != null && i10 > f75640i.length;
        if (z10) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = f75640i;
                if (i11 >= bArr2.length) {
                    break;
                }
                if (bArr[i11] != bArr2[i11]) {
                    return false;
                }
                i11++;
            }
        }
        return z10;
    }

    private int j(Reader reader) throws IOException {
        while (reader.c() == 255) {
            short sC = reader.c();
            if (sC == f75641j) {
                return -1;
            }
            if (sC == f75642k) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            int iA = reader.a() - 2;
            if (sC == f75644m) {
                return iA;
            }
            long j10 = iA;
            if (reader.skip(j10) != j10) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
        }
        Log.isLoggable("DfltImageHeaderParser", 3);
        return -1;
    }

    private static int k(b bVar) {
        ByteOrder byteOrder;
        short sA = bVar.a(6);
        if (sA == f75638g) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else if (sA != f75637f) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        bVar.e(byteOrder);
        int iB = bVar.b(10) + 6;
        short sA2 = bVar.a(iB);
        for (int i10 = 0; i10 < sA2; i10++) {
            int iE = e(iB, i10);
            if (bVar.a(iE) == f75645n) {
                short sA3 = bVar.a(iE + 2);
                if (sA3 < 1 || sA3 > 12) {
                    Log.isLoggable("DfltImageHeaderParser", 3);
                } else {
                    int iB2 = bVar.b(iE + 4);
                    if (iB2 < 0) {
                        Log.isLoggable("DfltImageHeaderParser", 3);
                    } else {
                        Log.isLoggable("DfltImageHeaderParser", 3);
                        int i11 = iB2 + f75646o[sA3];
                        if (i11 > 4) {
                            Log.isLoggable("DfltImageHeaderParser", 3);
                        } else {
                            int i12 = iE + 8;
                            if (i12 < 0 || i12 > bVar.d()) {
                                Log.isLoggable("DfltImageHeaderParser", 3);
                            } else {
                                if (i11 >= 0 && i11 + i12 <= bVar.d()) {
                                    return bVar.a(i12);
                                }
                                Log.isLoggable("DfltImageHeaderParser", 3);
                            }
                        }
                    }
                }
            }
        }
        return -1;
    }

    private int l(Reader reader, byte[] bArr, int i10) throws IOException {
        if (reader.b(bArr, i10) != i10) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            return -1;
        }
        if (i(bArr, i10)) {
            return k(new b(bArr, i10));
        }
        Log.isLoggable("DfltImageHeaderParser", 3);
        return -1;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int a(@o0 ByteBuffer byteBuffer, @o0 com.bumptech.glide.load.engine.bitmap_recycle.b bVar) throws IOException {
        com.bumptech.glide.util.k.e(byteBuffer, "Argument must not be null");
        a aVar = new a(byteBuffer);
        com.bumptech.glide.util.k.e(bVar, "Argument must not be null");
        return f(aVar, bVar);
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @o0
    public ImageHeaderParser.ImageType b(@o0 InputStream inputStream) throws IOException {
        com.bumptech.glide.util.k.e(inputStream, "Argument must not be null");
        return g(new c(inputStream));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int c(@o0 InputStream inputStream, @o0 com.bumptech.glide.load.engine.bitmap_recycle.b bVar) throws IOException {
        com.bumptech.glide.util.k.e(inputStream, "Argument must not be null");
        c cVar = new c(inputStream);
        com.bumptech.glide.util.k.e(bVar, "Argument must not be null");
        return f(cVar, bVar);
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @o0
    public ImageHeaderParser.ImageType d(@o0 ByteBuffer byteBuffer) throws IOException {
        com.bumptech.glide.util.k.e(byteBuffer, "Argument must not be null");
        return g(new a(byteBuffer));
    }
}