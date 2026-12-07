package org.apache.commons.io.input;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: ReversedLinesFileReader.java */
/* JADX INFO: loaded from: classes7.dex */
public class q implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f116192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Charset f116193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RandomAccessFile f116194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f116195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f116196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[][] f116197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f116198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f116199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f116200i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f116201j;

    /* JADX INFO: compiled from: ReversedLinesFileReader.java */
    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f116202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f116203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private byte[] f116204c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f116205d;

        private void c() {
            int i10 = this.f116205d + 1;
            if (i10 > 0) {
                byte[] bArr = new byte[i10];
                this.f116204c = bArr;
                System.arraycopy(this.f116203b, 0, bArr, 0, i10);
            } else {
                this.f116204c = null;
            }
            this.f116205d = -1;
        }

        private int d(byte[] bArr, int i10) {
            for (byte[] bArr2 : q.this.f116197f) {
                boolean z10 = true;
                for (int length = bArr2.length - 1; length >= 0; length--) {
                    int length2 = (i10 + length) - (bArr2.length - 1);
                    z10 &= length2 >= 0 && bArr[length2] == bArr2[length];
                }
                if (z10) {
                    return bArr2.length;
                }
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x005f, code lost:
        
            r1 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
        
            if (r0 == false) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0062, code lost:
        
            r0 = r9.f116204c;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
        
            if (r0 == null) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0066, code lost:
        
            r1 = new java.lang.String(r0, r9.f116206e.f116193b);
            r9.f116204c = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0073, code lost:
        
            return r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
        
            return r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
        
            return r1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String e() throws IOException {
            boolean z10 = this.f116202a == 1;
            int i10 = this.f116205d;
            while (true) {
                if (i10 > -1) {
                    if (!z10 && i10 < q.this.f116198g) {
                        c();
                        break;
                    }
                    int iD = d(this.f116203b, i10);
                    if (iD > 0) {
                        int i11 = i10 + 1;
                        int i12 = (this.f116205d - i11) + 1;
                        if (i12 < 0) {
                            throw new IllegalStateException(android.support.v4.media.a.a("Unexpected negative line length=", i12));
                        }
                        byte[] bArr = new byte[i12];
                        System.arraycopy(this.f116203b, i11, bArr, 0, i12);
                        String str = new String(bArr, q.this.f116193b);
                        this.f116205d = i10 - iD;
                    } else {
                        i10 -= q.this.f116199h;
                        if (i10 < 0) {
                            c();
                            break;
                        }
                    }
                } else {
                    break;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public b f() throws IOException {
            if (this.f116205d > -1) {
                throw new IllegalStateException("Current currentLastCharPos unexpectedly positive... last readLine() should have returned something! currentLastCharPos=" + this.f116205d);
            }
            long j10 = this.f116202a;
            if (j10 > 1) {
                q qVar = q.this;
                return qVar.new b(j10 - 1, qVar.f116192a, this.f116204c);
            }
            if (this.f116204c == null) {
                return null;
            }
            throw new IllegalStateException("Unexpected leftover of the last block: leftOverOfThisFilePart=".concat(new String(this.f116204c, q.this.f116193b)));
        }

        private b(long j10, int i10, byte[] bArr) throws IOException {
            this.f116202a = j10;
            byte[] bArr2 = new byte[(bArr != null ? bArr.length : 0) + i10];
            this.f116203b = bArr2;
            long j11 = (j10 - 1) * ((long) q.this.f116192a);
            if (j10 > 0) {
                q.this.f116194c.seek(j11);
                if (q.this.f116194c.read(bArr2, 0, i10) != i10) {
                    throw new IllegalStateException("Count of requested bytes and actually read bytes don't match");
                }
            }
            if (bArr != null) {
                System.arraycopy(bArr, 0, bArr2, i10, bArr.length);
            }
            this.f116205d = bArr2.length - 1;
            this.f116204c = null;
        }
    }

    public q(File file) throws IOException {
        this(file, 4096, Charset.defaultCharset().toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f116194c.close();
    }

    public String g() throws IOException {
        String strE = this.f116200i.e();
        while (strE == null) {
            b bVarF = this.f116200i.f();
            this.f116200i = bVarF;
            if (bVarF == null) {
                break;
            }
            strE = bVarF.e();
        }
        if (!"".equals(strE) || this.f116201j) {
            return strE;
        }
        this.f116201j = true;
        return g();
    }

    public q(File file, int i10, Charset charset) throws IOException {
        int i11;
        Charset charsetB;
        this.f116201j = false;
        this.f116192a = i10;
        this.f116193b = charset;
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        this.f116194c = randomAccessFile;
        long length = randomAccessFile.length();
        this.f116195d = length;
        long j10 = i10;
        int i12 = (int) (length % j10);
        if (i12 <= 0) {
            this.f116196e = length / j10;
            i11 = length > 0 ? i10 : i11;
            this.f116200i = new b(this.f116196e, i11, null);
            charsetB = org.apache.commons.io.b.b(charset);
            if (charsetB.newEncoder().maxBytesPerChar() != 1.0f || charsetB == Charset.forName("UTF-8") || charsetB == Charset.forName("Shift_JIS")) {
                this.f116199h = 1;
            } else {
                if (charsetB == Charset.forName("UTF-16BE") && charsetB != Charset.forName("UTF-16LE")) {
                    if (charsetB == Charset.forName("UTF-16")) {
                        throw new UnsupportedEncodingException("For UTF-16, you need to specify the byte order (use UTF-16BE or UTF-16LE)");
                    }
                    throw new UnsupportedEncodingException("Encoding " + charset + " is not supported yet (feel free to submit a patch)");
                }
                this.f116199h = 2;
            }
            byte[][] bArr = {"\r\n".getBytes(charset), "\n".getBytes(charset), "\r".getBytes(charset)};
            this.f116197f = bArr;
            this.f116198g = bArr[0].length;
        }
        this.f116196e = (length / j10) + 1;
        i11 = i12;
        this.f116200i = new b(this.f116196e, i11, null);
        charsetB = org.apache.commons.io.b.b(charset);
        if (charsetB.newEncoder().maxBytesPerChar() != 1.0f) {
            this.f116199h = 1;
        } else {
            if (charsetB == Charset.forName("UTF-16BE")) {
            }
            this.f116199h = 2;
        }
        byte[][] bArr2 = {"\r\n".getBytes(charset), "\n".getBytes(charset), "\r".getBytes(charset)};
        this.f116197f = bArr2;
        this.f116198g = bArr2[0].length;
    }

    public q(File file, int i10, String str) throws IOException {
        this(file, i10, org.apache.commons.io.b.a(str));
    }
}