package com.bumptech.glide.signature;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.bumptech.glide.load.f;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: MediaStoreSignature.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    private final String f76111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f76112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f76113e;

    public d(@q0 String str, long j10, int i10) {
        this.f76111c = str == null ? "" : str;
        this.f76112d = j10;
        this.f76113e = i10;
    }

    @Override // com.bumptech.glide.load.f
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f76112d == dVar.f76112d && this.f76113e == dVar.f76113e && this.f76111c.equals(dVar.f76111c);
    }

    @Override // com.bumptech.glide.load.f
    public int hashCode() {
        int iHashCode = this.f76111c.hashCode() * 31;
        long j10 = this.f76112d;
        return ((iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31) + this.f76113e;
    }

    @Override // com.bumptech.glide.load.f
    public void updateDiskCacheKey(@o0 MessageDigest messageDigest) {
        messageDigest.update(ByteBuffer.allocate(12).putLong(this.f76112d).putInt(this.f76113e).array());
        messageDigest.update(this.f76111c.getBytes(f.f75491b));
    }
}