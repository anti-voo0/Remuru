package org.apache.tools.zip;

import com.amap.api.services.core.AMapException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.util.Date;
import java.util.Hashtable;
import java.util.Vector;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import java.util.zip.ZipException;

/* JADX INFO: compiled from: ZipOutputStream.java */
/* JADX INFO: loaded from: classes7.dex */
public class j extends FilterOutputStream implements AutoCloseable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f116391t = 8;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f116392u = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f116398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f116399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f116400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f116401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f116402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Vector f116403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CRC32 f116404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f116405h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f116406i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f116407j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private i f116408k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private i f116409l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Hashtable f116410m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f116411n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected Deflater f116412o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected byte[] f116413p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private RandomAccessFile f116414q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final byte[] f116389r = {0, 0};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final byte[] f116390s = {0, 0, 0, 0};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected static final i f116393v = new i(67324752);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected static final i f116394w = new i(134695760);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected static final i f116395x = new i(33639248);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected static final i f116396y = new i(101010256);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final i f116397z = new i(8448);

    public j(OutputStream outputStream) {
        super(outputStream);
        this.f116399b = "";
        this.f116400c = -1;
        this.f116401d = false;
        this.f116402e = 8;
        this.f116403f = new Vector();
        this.f116404g = new CRC32();
        this.f116405h = 0L;
        this.f116406i = 0L;
        this.f116407j = 0L;
        this.f116408k = new i(0L);
        this.f116409l = new i(0L);
        this.f116410m = new Hashtable();
        this.f116411n = null;
        this.f116412o = new Deflater(-1, true);
        this.f116413p = new byte[512];
        this.f116414q = null;
    }

    protected static long a(int i10) {
        return i10 < 0 ? ((long) i10) + 4294967296L : i10;
    }

    protected static i r(Date date) {
        int year = date.getYear();
        int i10 = year + AMapException.f71899s3;
        int month = date.getMonth() + 1;
        if (i10 < 1980) {
            return f116397z;
        }
        long seconds = (date.getSeconds() >> 1) | ((year - 80) << 25) | (month << 21) | (date.getDate() << 16) | (date.getHours() << 11) | (date.getMinutes() << 5);
        return new i(new byte[]{(byte) (255 & seconds), (byte) ((65280 & seconds) >> 8), (byte) ((16711680 & seconds) >> 16), (byte) ((seconds & 4278190080L) >> 24)}, 0);
    }

    public void b() throws IOException {
        if (this.f116398a == null) {
            return;
        }
        long value = this.f116404g.getValue();
        this.f116404g.reset();
        if (this.f116398a.getMethod() == 8) {
            this.f116412o.finish();
            while (!this.f116412o.finished()) {
                c();
            }
            this.f116398a.setSize(a(this.f116412o.getTotalIn()));
            this.f116398a.m(a(this.f116412o.getTotalOut()));
            this.f116398a.setCrc(value);
            this.f116412o.reset();
            this.f116405h = this.f116398a.getCompressedSize() + this.f116405h;
        } else if (this.f116414q != null) {
            long j10 = this.f116405h - this.f116406i;
            this.f116398a.setSize(j10);
            this.f116398a.m(j10);
            this.f116398a.setCrc(value);
        } else {
            if (this.f116398a.getCrc() != value) {
                throw new ZipException("bad CRC checksum for entry " + this.f116398a.getName() + ": " + Long.toHexString(this.f116398a.getCrc()) + " instead of " + Long.toHexString(value));
            }
            if (this.f116398a.getSize() != this.f116405h - this.f116406i) {
                throw new ZipException("bad size for entry " + this.f116398a.getName() + ": " + this.f116398a.getSize() + " instead of " + (this.f116405h - this.f116406i));
            }
        }
        RandomAccessFile randomAccessFile = this.f116414q;
        if (randomAccessFile != null) {
            long filePointer = randomAccessFile.getFilePointer();
            this.f116414q.seek(this.f116407j);
            z(new i(this.f116398a.getCrc()).a(), 0, 4);
            z(new i(this.f116398a.getCompressedSize()).a(), 0, 4);
            z(new i(this.f116398a.getSize()).a(), 0, 4);
            this.f116414q.seek(filePointer);
        }
        v(this.f116398a);
        this.f116398a = null;
    }

    protected final void c() throws IOException {
        Deflater deflater = this.f116412o;
        byte[] bArr = this.f116413p;
        int iDeflate = deflater.deflate(bArr, 0, bArr.length);
        if (iDeflate > 0) {
            z(this.f116413p, 0, iDeflate);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        d();
        RandomAccessFile randomAccessFile = this.f116414q;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
        OutputStream outputStream = ((FilterOutputStream) this).out;
        if (outputStream != null) {
            outputStream.close();
        }
    }

    public void d() throws IOException {
        b();
        this.f116408k = new i(this.f116405h);
        for (int i10 = 0; i10 < this.f116403f.size(); i10++) {
            u((f) this.f116403f.elementAt(i10));
        }
        this.f116409l = new i(this.f116405h - this.f116408k.b());
        t();
        this.f116410m.clear();
        this.f116403f.removeAllElements();
    }

    protected byte[] e(String str) throws ZipException {
        String str2 = this.f116411n;
        if (str2 == null) {
            return str.getBytes();
        }
        try {
            return str.getBytes(str2);
        } catch (UnsupportedEncodingException e10) {
            throw new ZipException(e10.getMessage());
        }
    }

    public String f() {
        return this.f116411n;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        OutputStream outputStream = ((FilterOutputStream) this).out;
        if (outputStream != null) {
            outputStream.flush();
        }
    }

    public boolean g() {
        return this.f116414q != null;
    }

    public void h(f fVar) throws IOException {
        b();
        this.f116398a = fVar;
        this.f116403f.addElement(fVar);
        if (this.f116398a.getMethod() == -1) {
            this.f116398a.setMethod(this.f116402e);
        }
        if (this.f116398a.getTime() == -1) {
            this.f116398a.setTime(System.currentTimeMillis());
        }
        if (this.f116398a.getMethod() == 0 && this.f116414q == null) {
            if (this.f116398a.getSize() == -1) {
                throw new ZipException("uncompressed size is required for STORED method when not writing to a file");
            }
            if (this.f116398a.getCrc() == -1) {
                throw new ZipException("crc checksum is required for STORED method when not writing to a file");
            }
            f fVar2 = this.f116398a;
            fVar2.m(fVar2.getSize());
        }
        if (this.f116398a.getMethod() == 8 && this.f116401d) {
            this.f116412o.setLevel(this.f116400c);
            this.f116401d = false;
        }
        x(this.f116398a);
    }

    public void i(String str) {
        this.f116399b = str;
    }

    public void k(String str) {
        this.f116411n = str;
    }

    public void o(int i10) {
        this.f116401d = this.f116400c != i10;
        this.f116400c = i10;
    }

    public void p(int i10) {
        this.f116402e = i10;
    }

    protected void t() throws IOException {
        z(f116396y.a(), 0, 4);
        byte[] bArr = f116389r;
        y(bArr);
        z(bArr, 0, bArr.length);
        byte[] bArrA = new k(this.f116403f.size()).a();
        z(bArrA, 0, 2);
        z(bArrA, 0, 2);
        z(this.f116409l.a(), 0, 4);
        z(this.f116408k.a(), 0, 4);
        byte[] bArrE = e(this.f116399b);
        z(new k(bArrE.length).a(), 0, 2);
        z(bArrE, 0, bArrE.length);
    }

    protected void u(f fVar) throws IOException {
        z(f116395x.a(), 0, 4);
        this.f116405h += 4;
        z(new k((fVar.h() << 8) | 20).a(), 0, 2);
        this.f116405h += 2;
        if (fVar.getMethod() == 8 && this.f116414q == null) {
            z(new k(20).a(), 0, 2);
            z(new k(8).a(), 0, 2);
        } else {
            z(new k(10).a(), 0, 2);
            y(f116389r);
        }
        this.f116405h += 4;
        z(new k(fVar.getMethod()).a(), 0, 2);
        this.f116405h += 2;
        z(r(new Date(fVar.getTime())).a(), 0, 4);
        this.f116405h += 4;
        z(new i(fVar.getCrc()).a(), 0, 4);
        z(new i(fVar.getCompressedSize()).a(), 0, 4);
        z(new i(fVar.getSize()).a(), 0, 4);
        this.f116405h += 12;
        byte[] bArrE = e(fVar.getName());
        z(new k(bArrE.length).a(), 0, 2);
        this.f116405h += 2;
        byte[] bArrC = fVar.c();
        z(new k(bArrC.length).a(), 0, 2);
        this.f116405h += 2;
        String comment = fVar.getComment();
        if (comment == null) {
            comment = "";
        }
        byte[] bArrE2 = e(comment);
        z(new k(bArrE2.length).a(), 0, 2);
        this.f116405h += 2;
        y(f116389r);
        this.f116405h += 2;
        z(new k(fVar.f()).a(), 0, 2);
        this.f116405h += 2;
        z(new i(fVar.d()).a(), 0, 4);
        this.f116405h += 4;
        z(((i) this.f116410m.get(fVar)).a(), 0, 4);
        this.f116405h += 4;
        z(bArrE, 0, bArrE.length);
        this.f116405h += (long) bArrE.length;
        z(bArrC, 0, bArrC.length);
        this.f116405h += (long) bArrC.length;
        z(bArrE2, 0, bArrE2.length);
        this.f116405h += (long) bArrE2.length;
    }

    protected void v(f fVar) throws IOException {
        if (fVar.getMethod() == 8 && this.f116414q == null) {
            z(f116394w.a(), 0, 4);
            z(new i(this.f116398a.getCrc()).a(), 0, 4);
            z(new i(this.f116398a.getCompressedSize()).a(), 0, 4);
            z(new i(this.f116398a.getSize()).a(), 0, 4);
            this.f116405h += 16;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f116398a.getMethod() != 8) {
            z(bArr, i10, i11);
            this.f116405h += (long) i11;
        } else if (i11 > 0 && !this.f116412o.finished()) {
            this.f116412o.setInput(bArr, i10, i11);
            while (!this.f116412o.needsInput()) {
                c();
            }
        }
        this.f116404g.update(bArr, i10, i11);
    }

    protected void x(f fVar) throws IOException {
        this.f116410m.put(fVar, new i(this.f116405h));
        z(f116393v.a(), 0, 4);
        this.f116405h += 4;
        if (fVar.getMethod() == 8 && this.f116414q == null) {
            z(new k(20).a(), 0, 2);
            z(new k(8).a(), 0, 2);
        } else {
            z(new k(10).a(), 0, 2);
            y(f116389r);
        }
        this.f116405h += 4;
        z(new k(fVar.getMethod()).a(), 0, 2);
        this.f116405h += 2;
        z(r(new Date(fVar.getTime())).a(), 0, 4);
        long j10 = this.f116405h + 4;
        this.f116405h = j10;
        this.f116407j = j10;
        if (fVar.getMethod() == 8 || this.f116414q != null) {
            byte[] bArr = f116390s;
            y(bArr);
            z(bArr, 0, bArr.length);
            z(bArr, 0, bArr.length);
        } else {
            z(new i(fVar.getCrc()).a(), 0, 4);
            z(new i(fVar.getSize()).a(), 0, 4);
            z(new i(fVar.getSize()).a(), 0, 4);
        }
        this.f116405h += 12;
        byte[] bArrE = e(fVar.getName());
        z(new k(bArrE.length).a(), 0, 2);
        this.f116405h += 2;
        byte[] bArrG = fVar.g();
        z(new k(bArrG.length).a(), 0, 2);
        this.f116405h += 2;
        z(bArrE, 0, bArrE.length);
        this.f116405h += (long) bArrE.length;
        z(bArrG, 0, bArrG.length);
        long length = this.f116405h + ((long) bArrG.length);
        this.f116405h = length;
        this.f116406i = length;
    }

    protected final void y(byte[] bArr) throws IOException {
        z(bArr, 0, bArr.length);
    }

    protected final void z(byte[] bArr, int i10, int i11) throws IOException {
        RandomAccessFile randomAccessFile = this.f116414q;
        if (randomAccessFile != null) {
            randomAccessFile.write(bArr, i10, i11);
        } else {
            ((FilterOutputStream) this).out.write(bArr, i10, i11);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i10) throws IOException {
        write(new byte[]{(byte) (i10 & 255)}, 0, 1);
    }

    public j(File file) throws IOException {
        super(null);
        this.f116399b = "";
        this.f116400c = -1;
        this.f116401d = false;
        this.f116402e = 8;
        this.f116403f = new Vector();
        this.f116404g = new CRC32();
        this.f116405h = 0L;
        this.f116406i = 0L;
        this.f116407j = 0L;
        this.f116408k = new i(0L);
        this.f116409l = new i(0L);
        this.f116410m = new Hashtable();
        this.f116411n = null;
        this.f116412o = new Deflater(-1, true);
        this.f116413p = new byte[512];
        this.f116414q = null;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            this.f116414q = randomAccessFile;
            randomAccessFile.setLength(0L);
        } catch (IOException unused) {
            RandomAccessFile randomAccessFile2 = this.f116414q;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (IOException unused2) {
                }
                this.f116414q = null;
            }
            ((FilterOutputStream) this).out = new FileOutputStream(file);
        }
    }
}