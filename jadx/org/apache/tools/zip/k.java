package org.apache.tools.zip;

import androidx.core.view.u0;

/* JADX INFO: compiled from: ZipShort.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f116415a;

    public k(int i10) {
        this.f116415a = i10;
    }

    public byte[] a() {
        int i10 = this.f116415a;
        return new byte[]{(byte) (i10 & 255), (byte) ((i10 & u0.f44268f) >> 8)};
    }

    public int b() {
        return this.f116415a;
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof k) && this.f116415a == ((k) obj).f116415a;
    }

    public int hashCode() {
        return this.f116415a;
    }

    public k(byte[] bArr) {
        this(bArr, 0);
    }

    public k(byte[] bArr, int i10) {
        int i11 = (bArr[i10 + 1] << 8) & u0.f44268f;
        this.f116415a = i11;
        this.f116415a = i11 + (bArr[i10] & 255);
    }
}