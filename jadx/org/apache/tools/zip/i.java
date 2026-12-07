package org.apache.tools.zip;

import androidx.core.view.u0;

/* JADX INFO: compiled from: ZipLong.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f116388a;

    public i(long j10) {
        this.f116388a = j10;
    }

    public byte[] a() {
        long j10 = this.f116388a;
        return new byte[]{(byte) (255 & j10), (byte) ((65280 & j10) >> 8), (byte) ((16711680 & j10) >> 16), (byte) ((j10 & 4278190080L) >> 24)};
    }

    public long b() {
        return this.f116388a;
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof i) && this.f116388a == ((i) obj).f116388a;
    }

    public int hashCode() {
        return (int) this.f116388a;
    }

    public i(byte[] bArr) {
        this(bArr, 0);
    }

    public i(byte[] bArr, int i10) {
        long j10 = ((long) (bArr[i10 + 3] << com.google.common.base.c.B)) & 4278190080L;
        this.f116388a = j10;
        long j11 = j10 + ((long) ((bArr[i10 + 2] << com.google.common.base.c.f81827r) & 16711680));
        this.f116388a = j11;
        long j12 = j11 + ((long) ((bArr[i10 + 1] << 8) & u0.f44268f));
        this.f116388a = j12;
        this.f116388a = j12 + ((long) (bArr[i10] & 255));
    }
}