package org.apache.tools.zip;

import java.util.zip.CRC32;
import java.util.zip.ZipException;

/* JADX INFO: compiled from: AsiExtraField.java */
/* JADX INFO: loaded from: classes7.dex */
public class a implements g, d, Cloneable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final k f116342g = new k(30062);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f116343a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f116344b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f116345c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f116346d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f116347e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CRC32 f116348f = new CRC32();

    @Override // org.apache.tools.zip.g
    public byte[] a() {
        return d();
    }

    @Override // org.apache.tools.zip.g
    public k b() {
        return new k(h().getBytes().length + 14);
    }

    @Override // org.apache.tools.zip.g
    public k c() {
        return f116342g;
    }

    @Override // org.apache.tools.zip.g
    public byte[] d() {
        int iB = b().b();
        int i10 = iB - 4;
        byte[] bArr = new byte[i10];
        System.arraycopy(new k(i()).a(), 0, bArr, 0, 2);
        byte[] bytes = h().getBytes();
        System.arraycopy(new i(bytes.length).a(), 0, bArr, 2, 4);
        System.arraycopy(new k(k()).a(), 0, bArr, 6, 2);
        System.arraycopy(new k(g()).a(), 0, bArr, 8, 2);
        System.arraycopy(bytes, 0, bArr, 10, bytes.length);
        this.f116348f.reset();
        this.f116348f.update(bArr);
        byte[] bArr2 = new byte[iB];
        System.arraycopy(new i(this.f116348f.getValue()).a(), 0, bArr2, 0, 4);
        System.arraycopy(bArr, 0, bArr2, 4, i10);
        return bArr2;
    }

    @Override // org.apache.tools.zip.g
    public k e() {
        return b();
    }

    @Override // org.apache.tools.zip.g
    public void f(byte[] bArr, int i10, int i11) throws ZipException {
        long jB = new i(bArr, i10).b();
        int i12 = i11 - 4;
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, i10 + 4, bArr2, 0, i12);
        this.f116348f.reset();
        this.f116348f.update(bArr2);
        long value = this.f116348f.getValue();
        if (jB != value) {
            throw new ZipException("bad CRC checksum " + Long.toHexString(jB) + " instead of " + Long.toHexString(value));
        }
        int iB = new k(bArr2, 0).b();
        int iB2 = (int) new i(bArr2, 2).b();
        byte[] bArr3 = new byte[iB2];
        this.f116344b = new k(bArr2, 6).b();
        this.f116345c = new k(bArr2, 8).b();
        if (iB2 == 0) {
            this.f116346d = "";
        } else {
            System.arraycopy(bArr2, 10, bArr3, 0, iB2);
            this.f116346d = new String(bArr3);
        }
        n((iB & 16384) != 0);
        q(iB);
    }

    public int g() {
        return this.f116345c;
    }

    public String h() {
        return this.f116346d;
    }

    public int i() {
        return this.f116343a;
    }

    protected int j(int i10) {
        return (i10 & d.f116354h2) | (m() ? d.f116355i2 : l() ? 16384 : 32768);
    }

    public int k() {
        return this.f116344b;
    }

    public boolean l() {
        return this.f116347e && !m();
    }

    public boolean m() {
        return h().length() != 0;
    }

    public void n(boolean z10) {
        this.f116347e = z10;
        this.f116343a = j(this.f116343a);
    }

    public void o(int i10) {
        this.f116345c = i10;
    }

    public void p(String str) {
        this.f116346d = str;
        this.f116343a = j(this.f116343a);
    }

    public void q(int i10) {
        this.f116343a = j(i10);
    }

    public void r(int i10) {
        this.f116344b = i10;
    }
}