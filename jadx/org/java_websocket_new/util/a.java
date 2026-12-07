package org.java_websocket_new.util;

import androidx.collection.n3;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: Base64.java */
/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f116671a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f116672b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f116673c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f116674d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f116675e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f116676f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f116677g = 16;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f116678h = 32;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f116679i = 76;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final byte f116681k = 10;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final byte f116684n = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final /* synthetic */ boolean f116691u = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f116682l = "US-ASCII";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte[] f116685o = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final byte f116683m = -5;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte f116680j = 61;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final byte[] f116686p = {-9, -9, -9, -9, -9, -9, -9, -9, -9, f116683m, f116683m, -9, -9, f116683m, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, f116683m, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, f116680j, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, com.google.common.base.c.f81822m, com.google.common.base.c.f81823n, 13, com.google.common.base.c.f81825p, com.google.common.base.c.f81826q, com.google.common.base.c.f81827r, 17, com.google.common.base.c.f81830u, 19, com.google.common.base.c.f81833x, com.google.common.base.c.f81834y, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.B, com.google.common.base.c.C, -9, -9, -9, -9, -9, -9, 26, 27, com.google.common.base.c.F, com.google.common.base.c.G, com.google.common.base.c.H, com.google.common.base.c.I, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final byte[] f116687q = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final byte[] f116688r = {-9, -9, -9, -9, -9, -9, -9, -9, -9, f116683m, f116683m, -9, -9, f116683m, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, f116683m, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, 52, 53, 54, 55, 56, 57, 58, 59, 60, f116680j, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, com.google.common.base.c.f81822m, com.google.common.base.c.f81823n, 13, com.google.common.base.c.f81825p, com.google.common.base.c.f81826q, com.google.common.base.c.f81827r, 17, com.google.common.base.c.f81830u, 19, com.google.common.base.c.f81833x, com.google.common.base.c.f81834y, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.B, com.google.common.base.c.C, -9, -9, -9, -9, 63, -9, 26, 27, com.google.common.base.c.F, com.google.common.base.c.G, com.google.common.base.c.H, com.google.common.base.c.I, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final byte[] f116689s = {45, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 95, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final byte[] f116690t = {-9, -9, -9, -9, -9, -9, -9, -9, -9, f116683m, f116683m, -9, -9, f116683m, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, f116683m, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 0, -9, -9, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, -9, -9, -9, -1, -9, -9, -9, com.google.common.base.c.f81822m, com.google.common.base.c.f81823n, 13, com.google.common.base.c.f81825p, com.google.common.base.c.f81826q, com.google.common.base.c.f81827r, 17, com.google.common.base.c.f81830u, 19, com.google.common.base.c.f81833x, com.google.common.base.c.f81834y, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.B, com.google.common.base.c.C, 26, 27, com.google.common.base.c.F, com.google.common.base.c.G, com.google.common.base.c.H, com.google.common.base.c.I, 32, 33, 34, 35, 36, -9, -9, -9, -9, 37, -9, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, f116680j, 62, 63, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* JADX INFO: renamed from: org.java_websocket_new.util.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Base64.java */
    class C1279a extends ObjectInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ ClassLoader f116692a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1279a(InputStream inputStream, ClassLoader classLoader) throws IOException {
            super(inputStream);
            this.f116692a = classLoader;
        }

        @Override // java.io.ObjectInputStream
        public Class<?> resolveClass(ObjectStreamClass objectStreamClass) throws ClassNotFoundException, IOException {
            Class<?> cls = Class.forName(objectStreamClass.getName(), false, this.f116692a);
            return cls == null ? super.resolveClass(objectStreamClass) : cls;
        }
    }

    /* JADX INFO: compiled from: Base64.java */
    public static class b extends FilterInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f116693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f116694b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private byte[] f116695c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f116696d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f116697e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f116698f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f116699g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f116700h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private byte[] f116701i;

        public b(InputStream inputStream) {
            this(inputStream, 0);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int i10;
            if (this.f116694b < 0) {
                if (this.f116693a) {
                    byte[] bArr = new byte[3];
                    int i11 = 0;
                    for (int i12 = 0; i12 < 3; i12++) {
                        int i13 = ((FilterInputStream) this).in.read();
                        if (i13 < 0) {
                            break;
                        }
                        bArr[i12] = (byte) i13;
                        i11++;
                    }
                    if (i11 <= 0) {
                        return -1;
                    }
                    a.q(bArr, 0, i11, this.f116695c, 0, this.f116700h);
                    this.f116694b = 0;
                    this.f116697e = 4;
                } else {
                    byte[] bArr2 = new byte[4];
                    int i14 = 0;
                    while (i14 < 4) {
                        do {
                            i10 = ((FilterInputStream) this).in.read();
                            if (i10 < 0) {
                                break;
                            }
                        } while (this.f116701i[i10 & 127] <= -5);
                        if (i10 < 0) {
                            break;
                        }
                        bArr2[i14] = (byte) i10;
                        i14++;
                    }
                    if (i14 != 4) {
                        if (i14 == 0) {
                            return -1;
                        }
                        throw new IOException("Improperly padded Base64 input.");
                    }
                    this.f116697e = a.i(bArr2, 0, this.f116695c, 0, this.f116700h);
                    this.f116694b = 0;
                }
            }
            int i15 = this.f116694b;
            if (i15 < 0) {
                throw new IOException("Error in Base64 code reading stream.");
            }
            if (i15 >= this.f116697e) {
                return -1;
            }
            if (this.f116693a && this.f116699g && this.f116698f >= a.f116679i) {
                this.f116698f = 0;
                return 10;
            }
            this.f116698f++;
            byte[] bArr3 = this.f116695c;
            int i16 = i15 + 1;
            this.f116694b = i16;
            byte b10 = bArr3[i15];
            if (i16 >= this.f116696d) {
                this.f116694b = -1;
            }
            return b10 & 255;
        }

        public b(InputStream inputStream, int i10) {
            super(inputStream);
            this.f116700h = i10;
            this.f116699g = (i10 & 8) > 0;
            boolean z10 = (i10 & 1) > 0;
            this.f116693a = z10;
            int i11 = z10 ? 4 : 3;
            this.f116696d = i11;
            this.f116695c = new byte[i11];
            this.f116694b = -1;
            this.f116698f = 0;
            this.f116701i = a.E(i10);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = 0;
            while (true) {
                if (i12 >= i11) {
                    break;
                }
                int i13 = read();
                if (i13 >= 0) {
                    bArr[i10 + i12] = (byte) i13;
                    i12++;
                } else if (i12 == 0) {
                    return -1;
                }
            }
            return i12;
        }
    }

    /* JADX INFO: compiled from: Base64.java */
    public static class c extends FilterOutputStream implements AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f116702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f116703b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private byte[] f116704c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f116705d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f116706e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f116707f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte[] f116708g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f116709h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f116710i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private byte[] f116711j;

        public c(OutputStream outputStream) {
            this(outputStream, 1);
        }

        public void a() throws IOException {
            int i10 = this.f116703b;
            if (i10 > 0) {
                if (!this.f116702a) {
                    throw new IOException("Base64 input not properly padded.");
                }
                OutputStream outputStream = ((FilterOutputStream) this).out;
                byte[] bArr = this.f116708g;
                a.d(bArr, this.f116704c, i10, this.f116710i);
                outputStream.write(bArr);
                this.f116703b = 0;
            }
        }

        public void b() {
            this.f116709h = false;
        }

        public void c() throws IOException {
            a();
            this.f116709h = true;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            a();
            super.close();
            this.f116704c = null;
            ((FilterOutputStream) this).out = null;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i10) throws IOException {
            if (this.f116709h) {
                ((FilterOutputStream) this).out.write(i10);
                return;
            }
            if (!this.f116702a) {
                byte b10 = this.f116711j[i10 & 127];
                if (b10 <= -5) {
                    if (b10 != -5) {
                        throw new IOException("Invalid character in Base64 data.");
                    }
                    return;
                }
                byte[] bArr = this.f116704c;
                int i11 = this.f116703b;
                int i12 = i11 + 1;
                this.f116703b = i12;
                bArr[i11] = (byte) i10;
                if (i12 >= this.f116705d) {
                    ((FilterOutputStream) this).out.write(this.f116708g, 0, a.i(bArr, 0, this.f116708g, 0, this.f116710i));
                    this.f116703b = 0;
                    return;
                }
                return;
            }
            byte[] bArr2 = this.f116704c;
            int i13 = this.f116703b;
            int i14 = i13 + 1;
            this.f116703b = i14;
            bArr2[i13] = (byte) i10;
            int i15 = this.f116705d;
            if (i14 >= i15) {
                OutputStream outputStream = ((FilterOutputStream) this).out;
                byte[] bArr3 = this.f116708g;
                a.d(bArr3, bArr2, i15, this.f116710i);
                outputStream.write(bArr3);
                int i16 = this.f116706e + 4;
                this.f116706e = i16;
                if (this.f116707f && i16 >= a.f116679i) {
                    ((FilterOutputStream) this).out.write(10);
                    this.f116706e = 0;
                }
                this.f116703b = 0;
            }
        }

        public c(OutputStream outputStream, int i10) {
            super(outputStream);
            this.f116707f = (i10 & 8) != 0;
            boolean z10 = (i10 & 1) != 0;
            this.f116702a = z10;
            int i11 = z10 ? 3 : 4;
            this.f116705d = i11;
            this.f116704c = new byte[i11];
            this.f116703b = 0;
            this.f116706e = 0;
            this.f116709h = false;
            this.f116708g = new byte[4];
            this.f116710i = i10;
            this.f116711j = a.E(i10);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            if (this.f116709h) {
                ((FilterOutputStream) this).out.write(bArr, i10, i11);
                return;
            }
            for (int i12 = 0; i12 < i11; i12++) {
                write(bArr[i10 + i12]);
            }
        }
    }

    private a() {
    }

    public static String A(Serializable serializable) throws IOException {
        return B(serializable, 0);
    }

    public static String B(Serializable serializable, int i10) throws Throwable {
        OutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        c cVar;
        ObjectOutputStream objectOutputStream;
        if (serializable == null) {
            throw new NullPointerException("Cannot serialize a null object.");
        }
        ObjectOutputStream objectOutputStream2 = null;
        objectOutputStream2 = null;
        objectOutputStream2 = null;
        objectOutputStream2 = null;
        objectOutputStream2 = null;
        objectOutputStream2 = null;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                cVar = new c(byteArrayOutputStream, i10 | 1);
                try {
                    if ((i10 & 2) != 0) {
                        gZIPOutputStream = new GZIPOutputStream(cVar);
                        try {
                            objectOutputStream2 = new ObjectOutputStream(gZIPOutputStream);
                            gZIPOutputStream = gZIPOutputStream;
                        } catch (IOException e10) {
                            e = e10;
                            objectOutputStream = objectOutputStream2;
                            byteArrayOutputStream2 = byteArrayOutputStream;
                            gZIPOutputStream = gZIPOutputStream;
                            try {
                                throw e;
                            } catch (Throwable th) {
                                th = th;
                                ObjectOutputStream objectOutputStream3 = objectOutputStream;
                                byteArrayOutputStream = byteArrayOutputStream2;
                                objectOutputStream2 = objectOutputStream3;
                                try {
                                    objectOutputStream2.close();
                                } catch (Exception unused) {
                                }
                                try {
                                    gZIPOutputStream.close();
                                } catch (Exception unused2) {
                                }
                                try {
                                    cVar.close();
                                } catch (Exception unused3) {
                                }
                                try {
                                    byteArrayOutputStream.close();
                                    throw th;
                                } catch (Exception unused4) {
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            objectOutputStream2.close();
                            gZIPOutputStream.close();
                            cVar.close();
                            byteArrayOutputStream.close();
                            throw th;
                        }
                    } else {
                        objectOutputStream2 = new ObjectOutputStream(cVar);
                        gZIPOutputStream = null;
                    }
                    objectOutputStream2.writeObject(serializable);
                    try {
                        objectOutputStream2.close();
                    } catch (Exception unused5) {
                    }
                    try {
                        gZIPOutputStream.close();
                    } catch (Exception unused6) {
                    }
                    try {
                        cVar.close();
                    } catch (Exception unused7) {
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception unused8) {
                    }
                    try {
                        return new String(byteArrayOutputStream.toByteArray(), "US-ASCII");
                    } catch (UnsupportedEncodingException unused9) {
                        return new String(byteArrayOutputStream.toByteArray());
                    }
                } catch (IOException e11) {
                    e = e11;
                    ObjectOutputStream objectOutputStream4 = objectOutputStream2;
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    objectOutputStream = objectOutputStream4;
                    gZIPOutputStream = objectOutputStream4;
                } catch (Throwable th3) {
                    th = th3;
                    gZIPOutputStream = objectOutputStream2;
                }
            } catch (IOException e12) {
                e = e12;
                gZIPOutputStream = null;
                cVar = null;
                byteArrayOutputStream2 = byteArrayOutputStream;
                objectOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                gZIPOutputStream = null;
                cVar = null;
            }
        } catch (IOException e13) {
            e = e13;
            gZIPOutputStream = null;
            objectOutputStream = null;
            cVar = null;
        } catch (Throwable th5) {
            th = th5;
            gZIPOutputStream = null;
            byteArrayOutputStream = null;
            cVar = null;
        }
    }

    public static void C(byte[] bArr, String str) throws Throwable {
        c cVar;
        if (bArr == null) {
            throw new NullPointerException("Data to encode was null.");
        }
        c cVar2 = null;
        try {
            try {
                cVar = new c(new FileOutputStream(str), 1);
            } catch (Throwable th) {
                th = th;
            }
            try {
                cVar.write(bArr);
                try {
                    cVar.close();
                } catch (Exception unused) {
                }
            } catch (IOException e10) {
                cVar2 = cVar;
                throw e10;
            } catch (Throwable th2) {
                th = th2;
                cVar2 = cVar;
                try {
                    cVar2.close();
                } catch (Exception unused2) {
                }
                throw th;
            }
        } catch (IOException e11) {
        }
    }

    private static final byte[] D(int i10) {
        return (i10 & 16) == 16 ? f116687q : (i10 & 32) == 32 ? f116689s : f116685o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] E(int i10) {
        return (i10 & 16) == 16 ? f116688r : (i10 & 32) == 32 ? f116690t : f116686p;
    }

    static byte[] d(byte[] bArr, byte[] bArr2, int i10, int i11) {
        q(bArr2, 0, i10, bArr, 0, i11);
        return bArr;
    }

    public static byte[] e(String str) throws IOException {
        return f(str, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.io.ByteArrayInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.ByteArrayInputStream] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.ByteArrayInputStream] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:55:0x0053
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static byte[] f(java.lang.String r5, int r6) throws java.lang.Throwable {
        /*
            if (r5 == 0) goto L8c
            java.lang.String r0 = "US-ASCII"
            byte[] r5 = r5.getBytes(r0)     // Catch: java.io.UnsupportedEncodingException -> L9
            goto Ld
        L9:
            byte[] r5 = r5.getBytes()
        Ld:
            int r0 = r5.length
            r1 = 0
            byte[] r5 = h(r5, r1, r0, r6)
            r0 = 4
            r6 = r6 & r0
            r2 = 1
            if (r6 == 0) goto L1a
            r6 = r2
            goto L1b
        L1a:
            r6 = r1
        L1b:
            int r3 = r5.length
            if (r3 < r0) goto L8b
            if (r6 != 0) goto L8b
            r6 = r5[r1]
            r6 = r6 & 255(0xff, float:3.57E-43)
            r0 = r5[r2]
            int r0 = r0 << 8
            r2 = 65280(0xff00, float:9.1477E-41)
            r0 = r0 & r2
            r6 = r6 | r0
            r0 = 35615(0x8b1f, float:4.9907E-41)
            if (r0 != r6) goto L8b
            r6 = 2048(0x800, float:2.87E-42)
            byte[] r6 = new byte[r6]
            r0 = 0
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L76
            r2.<init>()     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L76
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6e
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6e
            java.util.zip.GZIPInputStream r4 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> L64 java.io.IOException -> L67
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L64 java.io.IOException -> L67
        L46:
            int r0 = r4.read(r6)     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5d
            if (r0 >= 0) goto L60
            byte[] r5 = r2.toByteArray()     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5d
            r2.close()     // Catch: java.lang.Exception -> L53
        L53:
            r4.close()     // Catch: java.lang.Exception -> L56
        L56:
            r3.close()     // Catch: java.lang.Exception -> L8b
            goto L8b
        L5a:
            r5 = move-exception
        L5b:
            r0 = r2
            goto L81
        L5d:
            r6 = move-exception
        L5e:
            r0 = r2
            goto L79
        L60:
            r2.write(r6, r1, r0)     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5d
            goto L46
        L64:
            r5 = move-exception
            r4 = r0
            goto L5b
        L67:
            r6 = move-exception
            r4 = r0
            goto L5e
        L6a:
            r5 = move-exception
            r3 = r0
            r4 = r3
            goto L5b
        L6e:
            r6 = move-exception
            r3 = r0
            r4 = r3
            goto L5e
        L72:
            r5 = move-exception
            r3 = r0
            r4 = r3
            goto L81
        L76:
            r6 = move-exception
            r3 = r0
            r4 = r3
        L79:
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L80
            r0.close()     // Catch: java.lang.Exception -> L53
            goto L53
        L80:
            r5 = move-exception
        L81:
            r0.close()     // Catch: java.lang.Exception -> L84
        L84:
            r4.close()     // Catch: java.lang.Exception -> L87
        L87:
            r3.close()     // Catch: java.lang.Exception -> L8a
        L8a:
            throw r5
        L8b:
            return r5
        L8c:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r6 = "Input string was null."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket_new.util.a.f(java.lang.String, int):byte[]");
    }

    public static byte[] g(byte[] bArr) throws IOException {
        return h(bArr, 0, bArr.length, 0);
    }

    public static byte[] h(byte[] bArr, int i10, int i11, int i12) throws IOException {
        int i13;
        if (bArr == null) {
            throw new NullPointerException("Cannot decode null source array.");
        }
        if (i10 < 0 || (i13 = i10 + i11) > bArr.length) {
            throw new IllegalArgumentException(String.format("Source array with length %d cannot have offset of %d and process %d bytes.", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
        }
        if (i11 == 0) {
            return new byte[0];
        }
        if (i11 < 4) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Base64-encoded string must have at least four characters, but length specified was ", i11));
        }
        byte[] bArrE = E(i12);
        byte[] bArr2 = new byte[(i11 * 3) / 4];
        byte[] bArr3 = new byte[4];
        int i14 = 0;
        int i15 = 0;
        while (i10 < i13) {
            byte b10 = bArr[i10];
            byte b11 = bArrE[b10 & 255];
            if (b11 < -5) {
                throw new IOException(String.format("Bad Base64 input character decimal %d in array position %d", Integer.valueOf(bArr[i10] & 255), Integer.valueOf(i10)));
            }
            if (b11 >= -1) {
                int i16 = i14 + 1;
                bArr3[i14] = b10;
                if (i16 > 3) {
                    i15 += i(bArr3, 0, bArr2, i15, i12);
                    if (bArr[i10] == 61) {
                        break;
                    }
                    i14 = 0;
                } else {
                    i14 = i16;
                }
            }
            i10++;
        }
        byte[] bArr4 = new byte[i15];
        System.arraycopy(bArr2, 0, bArr4, 0, i15);
        return bArr4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int i(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) {
        int i13;
        int i14;
        if (bArr == null) {
            throw new NullPointerException("Source array was null.");
        }
        if (bArr2 == null) {
            throw new NullPointerException("Destination array was null.");
        }
        if (i10 < 0 || (i13 = i10 + 3) >= bArr.length) {
            throw new IllegalArgumentException(String.format("Source array with length %d cannot have offset of %d and still process four bytes.", Integer.valueOf(bArr.length), Integer.valueOf(i10)));
        }
        if (i11 < 0 || (i14 = i11 + 2) >= bArr2.length) {
            throw new IllegalArgumentException(String.format("Destination array with length %d cannot have offset of %d and still store three bytes.", Integer.valueOf(bArr2.length), Integer.valueOf(i11)));
        }
        byte[] bArrE = E(i12);
        byte b10 = bArr[i10 + 2];
        if (b10 == 61) {
            bArr2[i11] = (byte) ((((bArrE[bArr[i10 + 1]] & 255) << 12) | ((bArrE[bArr[i10]] & 255) << 18)) >>> 16);
            return 1;
        }
        byte b11 = bArr[i13];
        if (b11 == 61) {
            int i15 = ((bArrE[bArr[i10 + 1]] & 255) << 12) | ((bArrE[bArr[i10]] & 255) << 18) | ((bArrE[b10] & 255) << 6);
            bArr2[i11] = (byte) (i15 >>> 16);
            bArr2[i11 + 1] = (byte) (i15 >>> 8);
            return 2;
        }
        int i16 = ((bArrE[bArr[i10 + 1]] & 255) << 12) | ((bArrE[bArr[i10]] & 255) << 18) | ((bArrE[b10] & 255) << 6) | (bArrE[b11] & 255);
        bArr2[i11] = (byte) (i16 >> 16);
        bArr2[i11 + 1] = (byte) (i16 >> 8);
        bArr2[i14] = (byte) i16;
        return 3;
    }

    public static void j(String str, String str2) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        byte[] bArrK = k(str);
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str2));
            } catch (Throwable th) {
                th = th;
            }
            try {
                bufferedOutputStream.write(bArrK);
                try {
                    bufferedOutputStream.close();
                } catch (Exception unused) {
                }
            } catch (IOException e10) {
                bufferedOutputStream2 = bufferedOutputStream;
                throw e10;
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream2 = bufferedOutputStream;
                try {
                    bufferedOutputStream2.close();
                } catch (Exception unused2) {
                }
                throw th;
            }
        } catch (IOException e11) {
        }
    }

    public static byte[] k(String str) throws Throwable {
        b bVar = null;
        try {
            try {
                File file = new File(str);
                if (file.length() > n3.f6103c) {
                    throw new IOException("File is too big for this convenience method (" + file.length() + " bytes).");
                }
                byte[] bArr = new byte[(int) file.length()];
                b bVar2 = new b(new BufferedInputStream(new FileInputStream(file)), 0);
                int i10 = 0;
                while (true) {
                    try {
                        int i11 = bVar2.read(bArr, i10, 4096);
                        if (i11 < 0) {
                            break;
                        }
                        i10 += i11;
                    } catch (IOException e10) {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        bVar = bVar2;
                        try {
                            bVar.close();
                        } catch (Exception unused) {
                        }
                        throw th;
                    }
                }
                byte[] bArr2 = new byte[i10];
                System.arraycopy(bArr, 0, bArr2, 0, i10);
                try {
                    bVar2.close();
                } catch (Exception unused2) {
                }
                return bArr2;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e11) {
            throw e11;
        }
    }

    public static void l(String str, String str2) throws Throwable {
        c cVar;
        c cVar2 = null;
        try {
            try {
                cVar = new c(new FileOutputStream(str2), 0);
            } catch (IOException e10) {
                throw e10;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            cVar.write(str.getBytes("US-ASCII"));
            try {
                cVar.close();
            } catch (Exception unused) {
            }
        } catch (IOException e11) {
        } catch (Throwable th2) {
            th = th2;
            cVar2 = cVar;
            try {
                cVar2.close();
            } catch (Exception unused2) {
            }
            throw th;
        }
    }

    public static Object m(String str) throws IOException, ClassNotFoundException {
        return n(str, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public static Object n(String str, int i10, ClassLoader classLoader) throws Throwable {
        ?? r32;
        ByteArrayInputStream byteArrayInputStream;
        byte[] bArrF = f(str, i10);
        ByteArrayInputStream byteArrayInputStream2 = null;
        objectInputStream = null;
        objectInputStream = null;
        ObjectInputStream objectInputStream = null;
        byteArrayInputStream2 = null;
        try {
            try {
                byteArrayInputStream = new ByteArrayInputStream(bArrF);
            } catch (Throwable th) {
                th = th;
                r32 = classLoader;
            }
        } catch (IOException e10) {
            throw e10;
        } catch (ClassNotFoundException e11) {
            throw e11;
        } catch (Throwable th2) {
            th = th2;
            r32 = 0;
        }
        try {
            objectInputStream = classLoader == null ? new ObjectInputStream(byteArrayInputStream) : new C1279a(byteArrayInputStream, classLoader);
            Object object = objectInputStream.readObject();
            try {
                byteArrayInputStream.close();
            } catch (Exception unused) {
            }
            try {
                objectInputStream.close();
            } catch (Exception unused2) {
            }
            return object;
        } catch (IOException e12) {
            throw e12;
        } catch (ClassNotFoundException e13) {
            throw e13;
        } catch (Throwable th3) {
            th = th3;
            r32 = objectInputStream;
            byteArrayInputStream2 = byteArrayInputStream;
            try {
                byteArrayInputStream2.close();
            } catch (Exception unused3) {
            }
            try {
                r32.close();
                throw th;
            } catch (Exception unused4) {
                throw th;
            }
        }
    }

    public static void o(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        byte[] bArr = new byte[3];
        byte[] bArr2 = new byte[4];
        while (byteBuffer.hasRemaining()) {
            int iMin = Math.min(3, byteBuffer.remaining());
            byteBuffer.get(bArr, 0, iMin);
            r(bArr2, bArr, iMin, 0);
            byteBuffer2.put(bArr2);
        }
    }

    public static void p(ByteBuffer byteBuffer, CharBuffer charBuffer) {
        byte[] bArr = new byte[3];
        byte[] bArr2 = new byte[4];
        while (byteBuffer.hasRemaining()) {
            int iMin = Math.min(3, byteBuffer.remaining());
            byteBuffer.get(bArr, 0, iMin);
            r(bArr2, bArr, iMin, 0);
            for (int i10 = 0; i10 < 4; i10++) {
                charBuffer.put((char) (bArr2[i10] & 255));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] q(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13) {
        byte[] bArrD = D(i13);
        int i14 = (i11 > 0 ? (bArr[i10] << com.google.common.base.c.B) >>> 8 : 0) | (i11 > 1 ? (bArr[i10 + 1] << com.google.common.base.c.B) >>> 16 : 0) | (i11 > 2 ? (bArr[i10 + 2] << com.google.common.base.c.B) >>> 24 : 0);
        if (i11 == 1) {
            bArr2[i12] = bArrD[i14 >>> 18];
            bArr2[i12 + 1] = bArrD[(i14 >>> 12) & 63];
            bArr2[i12 + 2] = f116680j;
            bArr2[i12 + 3] = f116680j;
            return bArr2;
        }
        if (i11 == 2) {
            bArr2[i12] = bArrD[i14 >>> 18];
            bArr2[i12 + 1] = bArrD[(i14 >>> 12) & 63];
            bArr2[i12 + 2] = bArrD[(i14 >>> 6) & 63];
            bArr2[i12 + 3] = f116680j;
            return bArr2;
        }
        if (i11 != 3) {
            return bArr2;
        }
        bArr2[i12] = bArrD[i14 >>> 18];
        bArr2[i12 + 1] = bArrD[(i14 >>> 12) & 63];
        bArr2[i12 + 2] = bArrD[(i14 >>> 6) & 63];
        bArr2[i12 + 3] = bArrD[i14 & 63];
        return bArr2;
    }

    private static byte[] r(byte[] bArr, byte[] bArr2, int i10, int i11) {
        q(bArr2, 0, i10, bArr, 0, i11);
        return bArr;
    }

    public static String s(byte[] bArr) {
        try {
            return v(bArr, 0, bArr.length, 0);
        } catch (IOException unused) {
            return null;
        }
    }

    public static String t(byte[] bArr, int i10) throws IOException {
        return v(bArr, 0, bArr.length, i10);
    }

    public static String u(byte[] bArr, int i10, int i11) {
        try {
            return v(bArr, i10, i11, 0);
        } catch (IOException unused) {
            return null;
        }
    }

    public static String v(byte[] bArr, int i10, int i11, int i12) throws Throwable {
        byte[] bArrX = x(bArr, i10, i11, i12);
        try {
            return new String(bArrX, "US-ASCII");
        } catch (UnsupportedEncodingException unused) {
            return new String(bArrX);
        }
    }

    public static byte[] w(byte[] bArr) {
        try {
            return x(bArr, 0, bArr.length, 0);
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static byte[] x(byte[] bArr, int i10, int i11, int i12) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        c cVar;
        GZIPOutputStream gZIPOutputStream;
        byte[] bArr2 = bArr;
        if (bArr2 == null) {
            throw new NullPointerException("Cannot serialize a null array.");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Cannot have negative offset: ", i10));
        }
        if (i11 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Cannot have length offset: ", i11));
        }
        if (i10 + i11 > bArr2.length) {
            throw new IllegalArgumentException(String.format("Cannot have offset of %d and length of %d with array of length %d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(bArr2.length)));
        }
        if ((i12 & 2) == 0) {
            Object[] objArr = (i12 & 8) != 0;
            int i13 = ((i11 / 3) * 4) + (i11 % 3 > 0 ? 4 : 0);
            if (objArr != false) {
                i13 += i13 / f116679i;
            }
            int i14 = i13;
            byte[] bArr3 = new byte[i14];
            int i15 = i11 - 2;
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            while (i17 < i15) {
                bArr2 = bArr;
                q(bArr2, i17 + i10, 3, bArr3, i16, i12);
                i18 += 4;
                if (objArr != false && i18 >= f116679i) {
                    bArr3[i16 + 4] = 10;
                    i16++;
                    i18 = 0;
                }
                i17 += 3;
                i16 += 4;
            }
            if (i17 < i11) {
                q(bArr2, i17 + i10, i11 - i17, bArr3, i16, i12);
                i16 += 4;
            }
            if (i16 > i14 - 1) {
                return bArr3;
            }
            byte[] bArr4 = new byte[i16];
            System.arraycopy(bArr3, 0, bArr4, 0, i16);
            return bArr4;
        }
        GZIPOutputStream gZIPOutputStream2 = null;
        gZIPOutputStream2 = null;
        gZIPOutputStream2 = null;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                cVar = new c(byteArrayOutputStream, i12 | 1);
                try {
                    gZIPOutputStream = new GZIPOutputStream(cVar);
                } catch (IOException e10) {
                    e = e10;
                    gZIPOutputStream = null;
                } catch (Throwable th) {
                    th = th;
                    try {
                        gZIPOutputStream2.close();
                    } catch (Exception unused) {
                    }
                    try {
                        cVar.close();
                    } catch (Exception unused2) {
                    }
                    try {
                        byteArrayOutputStream.close();
                        throw th;
                    } catch (Exception unused3) {
                        throw th;
                    }
                }
            } catch (IOException e11) {
                e = e11;
                cVar = null;
                gZIPOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                cVar = null;
            }
        } catch (IOException e12) {
            e = e12;
            cVar = null;
            gZIPOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
            cVar = null;
        }
        try {
            gZIPOutputStream.write(bArr2, i10, i11);
            gZIPOutputStream.close();
            try {
                gZIPOutputStream.close();
            } catch (Exception unused4) {
            }
            try {
                cVar.close();
            } catch (Exception unused5) {
            }
            try {
                byteArrayOutputStream.close();
            } catch (Exception unused6) {
            }
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e13) {
            e = e13;
            byteArrayOutputStream2 = byteArrayOutputStream;
            try {
                throw e;
            } catch (Throwable th4) {
                th = th4;
                byteArrayOutputStream = byteArrayOutputStream2;
                gZIPOutputStream2 = gZIPOutputStream;
                gZIPOutputStream2.close();
                cVar.close();
                byteArrayOutputStream.close();
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            gZIPOutputStream2 = gZIPOutputStream;
            gZIPOutputStream2.close();
            cVar.close();
            byteArrayOutputStream.close();
            throw th;
        }
    }

    public static void y(String str, String str2) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        String strZ = z(str);
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str2));
            } catch (Throwable th) {
                th = th;
            }
            try {
                bufferedOutputStream.write(strZ.getBytes("US-ASCII"));
                try {
                    bufferedOutputStream.close();
                } catch (Exception unused) {
                }
            } catch (IOException e10) {
                bufferedOutputStream2 = bufferedOutputStream;
                throw e10;
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream2 = bufferedOutputStream;
                try {
                    bufferedOutputStream2.close();
                } catch (Exception unused2) {
                }
                throw th;
            }
        } catch (IOException e11) {
        }
    }

    public static String z(String str) throws Throwable {
        b bVar = null;
        try {
            try {
                File file = new File(str);
                byte[] bArr = new byte[Math.max((int) ((file.length() * 1.4d) + 1.0d), 40)];
                b bVar2 = new b(new BufferedInputStream(new FileInputStream(file)), 1);
                int i10 = 0;
                while (true) {
                    try {
                        int i11 = bVar2.read(bArr, i10, 4096);
                        if (i11 < 0) {
                            break;
                        }
                        i10 += i11;
                    } catch (IOException e10) {
                        bVar = bVar2;
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        bVar = bVar2;
                        try {
                            bVar.close();
                        } catch (Exception unused) {
                        }
                        throw th;
                    }
                }
                String str2 = new String(bArr, 0, i10, "US-ASCII");
                try {
                    bVar2.close();
                } catch (Exception unused2) {
                }
                return str2;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e11) {
            throw e11;
        }
    }
}