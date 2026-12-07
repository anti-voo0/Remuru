package org.apache.tools.zip;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.util.Calendar;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import java.util.zip.ZipException;

/* JADX INFO: compiled from: ZipFile.java */
/* JADX INFO: loaded from: classes7.dex */
public class h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f116375f = 42;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f116376g = 22;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f116377h = 16;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f116378i = 26;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Hashtable f116379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Hashtable f116380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Hashtable f116381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f116382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RandomAccessFile f116383e;

    public h(File file) throws IOException {
        this(file, (String) null);
    }

    protected static Date c(i iVar) {
        long jB = iVar.b();
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, ((int) ((jB >> 25) & 127)) + 1980);
        calendar.set(2, ((int) ((jB >> 21) & 15)) - 1);
        calendar.set(5, ((int) (jB >> 16)) & 31);
        calendar.set(11, ((int) (jB >> 11)) & 31);
        calendar.set(12, ((int) (jB >> 5)) & 63);
        calendar.set(13, ((int) (jB << 1)) & 62);
        return calendar.getTime();
    }

    private void i() throws IOException {
        j();
        byte[] bArr = new byte[42];
        byte[] bArr2 = new byte[4];
        this.f116383e.readFully(bArr2);
        for (i iVar = new i(bArr2, 0); iVar.equals(j.f116395x); iVar = new i(bArr2, 0)) {
            this.f116383e.readFully(bArr);
            f fVar = new f();
            fVar.s((new k(bArr, 0).b() >> 8) & 15);
            fVar.setMethod(new k(bArr, 6).b());
            fVar.setTime(c(new i(bArr, 8)).getTime());
            fVar.setCrc(new i(bArr, 12).b());
            fVar.setCompressedSize(new i(bArr, 16).b());
            fVar.setSize(new i(bArr, 20).b());
            int iB = new k(bArr, 24).b();
            int iB2 = new k(bArr, 26).b();
            int iB3 = new k(bArr, 28).b();
            fVar.q(new k(bArr, 32).b());
            fVar.n(new i(bArr, 34).b());
            this.f116379a.put(fVar, new Long(new i(bArr, 38).b()));
            byte[] bArr3 = new byte[iB];
            this.f116383e.readFully(bArr3);
            fVar.r(h(bArr3));
            this.f116380b.put(fVar.getName(), fVar);
            this.f116383e.skipBytes(iB2);
            byte[] bArr4 = new byte[iB3];
            this.f116383e.readFully(bArr4);
            fVar.setComment(h(bArr4));
            this.f116383e.readFully(bArr2);
        }
    }

    private void j() throws IOException {
        long length = this.f116383e.length() - 22;
        this.f116383e.seek(length);
        byte[] bArrA = j.f116396y.a();
        int i10 = this.f116383e.read();
        while (i10 != -1) {
            if (i10 == bArrA[0] && this.f116383e.read() == bArrA[1] && this.f116383e.read() == bArrA[2] && this.f116383e.read() == bArrA[3]) {
                this.f116383e.seek(length + 16);
                byte[] bArr = new byte[4];
                this.f116383e.readFully(bArr);
                this.f116383e.seek(new i(bArr, 0).b());
                return;
            }
            length--;
            this.f116383e.seek(length);
            i10 = this.f116383e.read();
        }
        throw new ZipException("archive is not a ZIP archive");
    }

    private void k() throws IOException {
        Enumeration enumerationE = e();
        while (enumerationE.hasMoreElements()) {
            f fVar = (f) enumerationE.nextElement();
            long jLongValue = ((Long) this.f116379a.get(fVar)).longValue();
            this.f116383e.seek(f116378i + jLongValue);
            byte[] bArr = new byte[2];
            this.f116383e.readFully(bArr);
            int iB = new k(bArr, 0).b();
            this.f116383e.readFully(bArr);
            int iB2 = new k(bArr, 0).b();
            this.f116383e.skipBytes(iB);
            byte[] bArr2 = new byte[iB2];
            this.f116383e.readFully(bArr2);
            fVar.setExtra(bArr2);
            this.f116381c.put(fVar, new Long(jLongValue + 30 + ((long) iB) + ((long) iB2)));
        }
    }

    public void b() throws IOException {
        this.f116383e.close();
    }

    public String d() {
        return this.f116382d;
    }

    public Enumeration e() {
        return this.f116379a.keys();
    }

    public f f(String str) {
        return (f) this.f116380b.get(str);
    }

    public InputStream g(f fVar) throws IOException {
        Long l10 = (Long) this.f116381c.get(fVar);
        if (l10 == null) {
            return null;
        }
        a aVar = new a(l10.longValue(), fVar.getCompressedSize());
        int method = fVar.getMethod();
        if (method == 0) {
            return aVar;
        }
        if (method == 8) {
            aVar.a();
            return new InflaterInputStream(aVar, new Inflater(true));
        }
        throw new ZipException("Found unsupported compression method " + fVar.getMethod());
    }

    protected String h(byte[] bArr) throws ZipException {
        String str = this.f116382d;
        if (str == null) {
            return new String(bArr);
        }
        try {
            return new String(bArr, str);
        } catch (UnsupportedEncodingException e10) {
            throw new ZipException(e10.getMessage());
        }
    }

    public h(String str) throws IOException {
        this(new File(str), (String) null);
    }

    public h(String str, String str2) throws IOException {
        this(new File(str), str2);
    }

    public h(File file, String str) throws IOException {
        this.f116379a = new Hashtable();
        this.f116380b = new Hashtable();
        this.f116381c = new Hashtable();
        this.f116382d = str;
        this.f116383e = new RandomAccessFile(file, "r");
        try {
            i();
            k();
        } catch (IOException e10) {
            try {
                this.f116383e.close();
            } catch (IOException unused) {
            }
            throw e10;
        }
    }

    /* JADX INFO: compiled from: ZipFile.java */
    private class a extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f116384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f116385b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f116386c = false;

        a(long j10, long j11) {
            this.f116384a = j11;
            this.f116385b = j10;
        }

        void a() {
            this.f116386c = true;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            int i10;
            long j10 = this.f116384a;
            this.f116384a = j10 - 1;
            if (j10 <= 0) {
                if (!this.f116386c) {
                    return -1;
                }
                this.f116386c = false;
                return 0;
            }
            synchronized (h.this.f116383e) {
                RandomAccessFile randomAccessFile = h.this.f116383e;
                long j11 = this.f116385b;
                this.f116385b = 1 + j11;
                randomAccessFile.seek(j11);
                i10 = h.this.f116383e.read();
            }
            return i10;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            int i12;
            long j10 = this.f116384a;
            if (j10 <= 0) {
                if (!this.f116386c) {
                    return -1;
                }
                this.f116386c = false;
                bArr[i10] = 0;
                return 1;
            }
            if (i11 <= 0) {
                return 0;
            }
            if (i11 > j10) {
                i11 = (int) j10;
            }
            synchronized (h.this.f116383e) {
                h.this.f116383e.seek(this.f116385b);
                i12 = h.this.f116383e.read(bArr, i10, i11);
            }
            if (i12 > 0) {
                long j11 = i12;
                this.f116385b += j11;
                this.f116384a -= j11;
            }
            return i12;
        }
    }
}