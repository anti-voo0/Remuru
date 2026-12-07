package com.google.android.datatransport.runtime;

import androidx.annotation.o0;
import java.util.Arrays;

/* JADX INFO: compiled from: EncodedPayload.java */
/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.datatransport.e f77547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f77548b;

    public j(@o0 com.google.android.datatransport.e eVar, @o0 byte[] bArr) {
        if (eVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f77547a = eVar;
        this.f77548b = bArr;
    }

    public byte[] a() {
        return this.f77548b;
    }

    public com.google.android.datatransport.e b() {
        return this.f77547a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (this.f77547a.equals(jVar.f77547a)) {
            return Arrays.equals(this.f77548b, jVar.f77548b);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f77547a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f77548b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f77547a + ", bytes=[...]}";
    }
}