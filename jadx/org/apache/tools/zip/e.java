package org.apache.tools.zip;

/* JADX INFO: compiled from: UnrecognizedExtraField.java */
/* JADX INFO: loaded from: classes7.dex */
public class e implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k f116361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f116362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f116363c;

    @Override // org.apache.tools.zip.g
    public byte[] a() {
        byte[] bArr = this.f116363c;
        return bArr != null ? bArr : d();
    }

    @Override // org.apache.tools.zip.g
    public k b() {
        return new k(this.f116362b.length);
    }

    @Override // org.apache.tools.zip.g
    public k c() {
        return this.f116361a;
    }

    @Override // org.apache.tools.zip.g
    public byte[] d() {
        return this.f116362b;
    }

    @Override // org.apache.tools.zip.g
    public k e() {
        byte[] bArr = this.f116363c;
        return bArr != null ? new k(bArr.length) : b();
    }

    @Override // org.apache.tools.zip.g
    public void f(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        i(bArr2);
    }

    public void g(byte[] bArr) {
        this.f116363c = bArr;
    }

    public void h(k kVar) {
        this.f116361a = kVar;
    }

    public void i(byte[] bArr) {
        this.f116362b = bArr;
    }
}