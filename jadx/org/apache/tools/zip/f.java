package org.apache.tools.zip;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.NoSuchElementException;
import java.util.Vector;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;

/* JADX INFO: compiled from: ZipEntry.java */
/* JADX INFO: loaded from: classes7.dex */
public class f extends ZipEntry implements Cloneable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f116364g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f116365h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Method f116366i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Object f116367j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static boolean f116368k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f116369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f116370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f116371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Vector f116372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f116373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Long f116374f;

    public f(String str) {
        super(str);
        this.f116369a = 0;
        this.f116370b = 0;
        this.f116371c = 0L;
        this.f116372d = new Vector();
        this.f116373e = null;
        this.f116374f = null;
    }

    private static void b() {
        if (f116368k) {
            return;
        }
        synchronized (f116367j) {
            f116368k = true;
            try {
                f116366i = ZipEntry.class.getMethod("setCompressedSize", Long.TYPE);
            } catch (NoSuchMethodException unused) {
            }
        }
    }

    private static boolean j() {
        b();
        return f116366i != null;
    }

    private static void k(f fVar, long j10) {
        try {
            f116366i.invoke(fVar, new Long(j10));
        } catch (InvocationTargetException e10) {
            throw new RuntimeException("Exception setting the compressed size of " + fVar + ": " + e10.getTargetException().getMessage());
        } catch (Throwable th) {
            throw new RuntimeException("Exception setting the compressed size of " + fVar + ": " + th.getMessage());
        }
    }

    public void a(g gVar) {
        k kVarC = gVar.c();
        boolean z10 = false;
        for (int i10 = 0; !z10 && i10 < this.f116372d.size(); i10++) {
            if (((g) this.f116372d.elementAt(i10)).c().equals(kVarC)) {
                this.f116372d.setElementAt(gVar, i10);
                z10 = true;
            }
        }
        if (!z10) {
            this.f116372d.addElement(gVar);
        }
        o();
    }

    public byte[] c() {
        return b.b(e());
    }

    @Override // java.util.zip.ZipEntry
    public Object clone() {
        try {
            f fVar = (f) super.clone();
            fVar.r(getName());
            fVar.setComment(getComment());
            fVar.setMethod(getMethod());
            fVar.setTime(getTime());
            long size = getSize();
            if (size > 0) {
                fVar.setSize(size);
            }
            long compressedSize = getCompressedSize();
            if (compressedSize > 0) {
                fVar.m(compressedSize);
            }
            long crc = getCrc();
            if (crc > 0) {
                fVar.setCrc(crc);
            }
            fVar.f116372d = (Vector) this.f116372d.clone();
            fVar.q(f());
            fVar.n(d());
            fVar.p(e());
            return fVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    public long d() {
        return this.f116371c;
    }

    public g[] e() {
        g[] gVarArr = new g[this.f116372d.size()];
        this.f116372d.copyInto(gVarArr);
        return gVarArr;
    }

    public int f() {
        return this.f116369a;
    }

    public byte[] g() {
        byte[] extra = getExtra();
        return extra != null ? extra : new byte[0];
    }

    @Override // java.util.zip.ZipEntry
    public long getCompressedSize() {
        Long l10 = this.f116374f;
        return l10 != null ? l10.longValue() : super.getCompressedSize();
    }

    @Override // java.util.zip.ZipEntry
    public String getName() {
        String str = this.f116373e;
        return str == null ? super.getName() : str;
    }

    public int h() {
        return this.f116370b;
    }

    public int i() {
        return (int) ((d() >> 16) & 65535);
    }

    @Override // java.util.zip.ZipEntry
    public boolean isDirectory() {
        return getName().endsWith("/");
    }

    public void l(k kVar) {
        boolean z10 = false;
        for (int i10 = 0; !z10 && i10 < this.f116372d.size(); i10++) {
            if (((g) this.f116372d.elementAt(i10)).c().equals(kVar)) {
                this.f116372d.removeElementAt(i10);
                z10 = true;
            }
        }
        if (!z10) {
            throw new NoSuchElementException();
        }
        o();
    }

    public void m(long j10) {
        if (j()) {
            k(this, j10);
        } else {
            this.f116374f = new Long(j10);
        }
    }

    public void n(long j10) {
        this.f116371c = j10;
    }

    protected void o() {
        super.setExtra(b.c(e()));
    }

    public void p(g[] gVarArr) {
        this.f116372d.removeAllElements();
        for (g gVar : gVarArr) {
            this.f116372d.addElement(gVar);
        }
        o();
    }

    public void q(int i10) {
        this.f116369a = i10;
    }

    protected void r(String str) {
        this.f116373e = str;
    }

    protected void s(int i10) {
        this.f116370b = i10;
    }

    @Override // java.util.zip.ZipEntry
    public void setExtra(byte[] bArr) throws RuntimeException {
        try {
            p(b.d(bArr));
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage());
        }
    }

    public void t(int i10) {
        n(((i10 & 128) == 0 ? 1 : 0) | (i10 << 16) | (isDirectory() ? 16 : 0));
        this.f116370b = 3;
    }

    public f(ZipEntry zipEntry) throws ZipException {
        super(zipEntry.getName());
        this.f116369a = 0;
        this.f116370b = 0;
        this.f116371c = 0L;
        this.f116372d = new Vector();
        this.f116373e = null;
        this.f116374f = null;
        setComment(zipEntry.getComment());
        setMethod(zipEntry.getMethod());
        setTime(zipEntry.getTime());
        long size = zipEntry.getSize();
        if (size > 0) {
            setSize(size);
        }
        long compressedSize = zipEntry.getCompressedSize();
        if (compressedSize > 0) {
            m(compressedSize);
        }
        long crc = zipEntry.getCrc();
        if (crc > 0) {
            setCrc(crc);
        }
        byte[] extra = zipEntry.getExtra();
        if (extra != null) {
            p(b.d(extra));
        } else {
            o();
        }
    }

    public f(f fVar) throws ZipException {
        this((ZipEntry) fVar);
        q(fVar.f());
        n(fVar.d());
        p(fVar.e());
    }

    protected f() {
        super("");
        this.f116369a = 0;
        this.f116370b = 0;
        this.f116371c = 0L;
        this.f116372d = new Vector();
        this.f116373e = null;
        this.f116374f = null;
    }
}