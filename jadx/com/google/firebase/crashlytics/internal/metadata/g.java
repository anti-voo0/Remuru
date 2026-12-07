package com.google.firebase.crashlytics.internal.metadata;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: QueueFile.java */
/* JADX INFO: loaded from: classes5.dex */
class g implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Logger f88697g = Logger.getLogger(g.class.getName());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f88698h = 4096;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f88699i = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RandomAccessFile f88700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f88701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f88702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f88703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f88704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f88705f;

    /* JADX INFO: compiled from: QueueFile.java */
    class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f88706a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ StringBuilder f88707b;

        a(StringBuilder sb2) {
            this.f88707b = sb2;
        }

        @Override // com.google.firebase.crashlytics.internal.metadata.g.d
        public void a(InputStream inputStream, int i10) throws IOException {
            if (this.f88706a) {
                this.f88706a = false;
            } else {
                this.f88707b.append(", ");
            }
            this.f88707b.append(i10);
        }
    }

    /* JADX INFO: compiled from: QueueFile.java */
    static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final int f88709c = 4;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final b f88710d = new b(0, 0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f88711a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f88712b;

        b(int i10, int i11) {
            this.f88711a = i10;
            this.f88712b = i11;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getClass().getSimpleName());
            sb2.append("[position = ");
            sb2.append(this.f88711a);
            sb2.append(", length = ");
            return android.support.v4.media.b.a(sb2, this.f88712b, "]");
        }
    }

    /* JADX INFO: compiled from: QueueFile.java */
    private final class c extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f88713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f88714b;

        /* synthetic */ c(g gVar, b bVar, a aVar) {
            this(bVar);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            g.b(bArr, "buffer");
            if ((i10 | i11) < 0 || i11 > bArr.length - i10) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i12 = this.f88714b;
            if (i12 <= 0) {
                return -1;
            }
            if (i11 > i12) {
                i11 = i12;
            }
            g.this.D(this.f88713a, bArr, i10, i11);
            this.f88713a = g.this.P(this.f88713a + i11);
            this.f88714b -= i11;
            return i11;
        }

        private c(b bVar) {
            this.f88713a = g.this.P(bVar.f88711a + 4);
            this.f88714b = bVar.f88712b;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.f88714b == 0) {
                return -1;
            }
            g.this.f88700a.seek(this.f88713a);
            int i10 = g.this.f88700a.read();
            this.f88713a = g.this.P(this.f88713a + 1);
            this.f88714b--;
            return i10;
        }
    }

    /* JADX INFO: compiled from: QueueFile.java */
    public interface d {
        void a(InputStream inputStream, int i10) throws IOException;
    }

    public g(File file) throws IOException {
        this.f88705f = new byte[16];
        if (!file.exists()) {
            o(file);
        }
        this.f88700a = t(file);
        y();
    }

    private int A() {
        return this.f88701b - N();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(int i10, byte[] bArr, int i11, int i12) throws IOException {
        int iP = P(i10);
        int i13 = iP + i12;
        int i14 = this.f88701b;
        if (i13 <= i14) {
            this.f88700a.seek(iP);
            this.f88700a.readFully(bArr, i11, i12);
            return;
        }
        int i15 = i14 - iP;
        this.f88700a.seek(iP);
        this.f88700a.readFully(bArr, i11, i15);
        this.f88700a.seek(16L);
        this.f88700a.readFully(bArr, i11 + i15, i12 - i15);
    }

    private void H(int i10, byte[] bArr, int i11, int i12) throws IOException {
        int iP = P(i10);
        int i13 = iP + i12;
        int i14 = this.f88701b;
        if (i13 <= i14) {
            this.f88700a.seek(iP);
            this.f88700a.write(bArr, i11, i12);
            return;
        }
        int i15 = i14 - iP;
        this.f88700a.seek(iP);
        this.f88700a.write(bArr, i11, i15);
        this.f88700a.seek(16L);
        this.f88700a.write(bArr, i11 + i15, i12 - i15);
    }

    private void K(int i10) throws IOException {
        this.f88700a.setLength(i10);
        this.f88700a.getChannel().force(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int P(int i10) {
        int i11 = this.f88701b;
        return i10 < i11 ? i10 : (i10 + 16) - i11;
    }

    private void Q(int i10, int i11, int i12, int i13) throws IOException {
        T(this.f88705f, i10, i11, i12, i13);
        this.f88700a.seek(0L);
        this.f88700a.write(this.f88705f);
    }

    private static void R(byte[] bArr, int i10, int i11) {
        bArr[i10] = (byte) (i11 >> 24);
        bArr[i10 + 1] = (byte) (i11 >> 16);
        bArr[i10 + 2] = (byte) (i11 >> 8);
        bArr[i10 + 3] = (byte) i11;
    }

    private static void T(byte[] bArr, int... iArr) {
        int i10 = 0;
        for (int i11 : iArr) {
            R(bArr, i10, i11);
            i10 += 4;
        }
    }

    static /* synthetic */ Object b(Object obj, String str) {
        r(obj, str);
        return obj;
    }

    private void h(int i10) throws IOException {
        int i11 = i10 + 4;
        int iA = A();
        if (iA >= i11) {
            return;
        }
        int i12 = this.f88701b;
        do {
            iA += i12;
            i12 <<= 1;
        } while (iA < i11);
        K(i12);
        b bVar = this.f88704e;
        int iP = P(bVar.f88711a + 4 + bVar.f88712b);
        if (iP < this.f88703d.f88711a) {
            FileChannel channel = this.f88700a.getChannel();
            channel.position(this.f88701b);
            long j10 = iP - 4;
            if (channel.transferTo(16L, j10, channel) != j10) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i13 = this.f88704e.f88711a;
        int i14 = this.f88703d.f88711a;
        if (i13 < i14) {
            int i15 = (this.f88701b + i13) - 16;
            Q(i12, this.f88702c, i14, i15);
            this.f88704e = new b(i15, this.f88704e.f88712b);
        } else {
            Q(i12, this.f88702c, i14, i13);
        }
        this.f88701b = i12;
    }

    private static void o(File file) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile randomAccessFileT = t(file2);
        try {
            randomAccessFileT.setLength(PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM);
            randomAccessFileT.seek(0L);
            byte[] bArr = new byte[16];
            T(bArr, 4096, 0, 0, 0);
            randomAccessFileT.write(bArr);
            randomAccessFileT.close();
            if (!file2.renameTo(file)) {
                throw new IOException("Rename failed!");
            }
        } catch (Throwable th) {
            randomAccessFileT.close();
            throw th;
        }
    }

    private static <T> T r(T t10, String str) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(str);
    }

    private static RandomAccessFile t(File file) throws FileNotFoundException {
        return new RandomAccessFile(file, "rwd");
    }

    private b x(int i10) throws IOException {
        if (i10 == 0) {
            return b.f88710d;
        }
        this.f88700a.seek(i10);
        return new b(i10, this.f88700a.readInt());
    }

    private void y() throws IOException {
        this.f88700a.seek(0L);
        this.f88700a.readFully(this.f88705f);
        int iZ = z(this.f88705f, 0);
        this.f88701b = iZ;
        if (iZ > this.f88700a.length()) {
            throw new IOException("File is truncated. Expected length: " + this.f88701b + ", Actual length: " + this.f88700a.length());
        }
        this.f88702c = z(this.f88705f, 4);
        int iZ2 = z(this.f88705f, 8);
        int iZ3 = z(this.f88705f, 12);
        this.f88703d = x(iZ2);
        this.f88704e = x(iZ3);
    }

    private static int z(byte[] bArr, int i10) {
        return ((bArr[i10] & 255) << 24) + ((bArr[i10 + 1] & 255) << 16) + ((bArr[i10 + 2] & 255) << 8) + (bArr[i10 + 3] & 255);
    }

    public synchronized void C() throws IOException {
        try {
            if (p()) {
                throw new NoSuchElementException();
            }
            if (this.f88702c == 1) {
                g();
            } else {
                b bVar = this.f88703d;
                int iP = P(bVar.f88711a + 4 + bVar.f88712b);
                D(iP, this.f88705f, 0, 4);
                int iZ = z(this.f88705f, 0);
                Q(this.f88701b, this.f88702c - 1, iP, this.f88704e.f88711a);
                this.f88702c--;
                this.f88703d = new b(iP, iZ);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized int L() {
        return this.f88702c;
    }

    public int N() {
        if (this.f88702c == 0) {
            return 16;
        }
        b bVar = this.f88704e;
        int i10 = bVar.f88711a;
        int i11 = this.f88703d.f88711a;
        return i10 >= i11 ? (i10 - i11) + 4 + bVar.f88712b + 16 : (((i10 + 4) + bVar.f88712b) + this.f88701b) - i11;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f88700a.close();
    }

    public void e(byte[] bArr) throws IOException {
        f(bArr, 0, bArr.length);
    }

    public synchronized void f(byte[] bArr, int i10, int i11) throws IOException {
        int iP;
        r(bArr, "buffer");
        if ((i10 | i11) < 0 || i11 > bArr.length - i10) {
            throw new IndexOutOfBoundsException();
        }
        h(i11);
        boolean zP = p();
        if (zP) {
            iP = 16;
        } else {
            b bVar = this.f88704e;
            iP = P(bVar.f88711a + 4 + bVar.f88712b);
        }
        b bVar2 = new b(iP, i11);
        R(this.f88705f, 0, i11);
        H(iP, this.f88705f, 0, 4);
        H(iP + 4, bArr, i10, i11);
        Q(this.f88701b, this.f88702c + 1, zP ? iP : this.f88703d.f88711a, iP);
        this.f88704e = bVar2;
        this.f88702c++;
        if (zP) {
            this.f88703d = bVar2;
        }
    }

    public synchronized void g() throws IOException {
        try {
            Q(4096, 0, 0, 0);
            this.f88702c = 0;
            b bVar = b.f88710d;
            this.f88703d = bVar;
            this.f88704e = bVar;
            if (this.f88701b > 4096) {
                K(4096);
            }
            this.f88701b = 4096;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void i(d dVar) throws IOException {
        int iP = this.f88703d.f88711a;
        for (int i10 = 0; i10 < this.f88702c; i10++) {
            b bVarX = x(iP);
            dVar.a(new c(this, bVarX, null), bVarX.f88712b);
            iP = P(bVarX.f88711a + 4 + bVarX.f88712b);
        }
    }

    public boolean k(int i10, int i11) {
        return (N() + 4) + i10 <= i11;
    }

    public synchronized boolean p() {
        return this.f88702c == 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("[fileLength=");
        sb2.append(this.f88701b);
        sb2.append(", size=");
        sb2.append(this.f88702c);
        sb2.append(", first=");
        sb2.append(this.f88703d);
        sb2.append(", last=");
        sb2.append(this.f88704e);
        sb2.append(", element lengths=[");
        try {
            i(new a(sb2));
        } catch (IOException e10) {
            f88697g.log(Level.WARNING, "read error", (Throwable) e10);
        }
        sb2.append("]]");
        return sb2.toString();
    }

    public synchronized void u(d dVar) throws IOException {
        if (this.f88702c > 0) {
            dVar.a(new c(this, this.f88703d, null), this.f88703d.f88712b);
        }
    }

    public synchronized byte[] v() throws IOException {
        if (p()) {
            return null;
        }
        b bVar = this.f88703d;
        int i10 = bVar.f88712b;
        byte[] bArr = new byte[i10];
        D(bVar.f88711a + 4, bArr, 0, i10);
        return bArr;
    }

    g(RandomAccessFile randomAccessFile) throws IOException {
        this.f88705f = new byte[16];
        this.f88700a = randomAccessFile;
        y();
    }
}