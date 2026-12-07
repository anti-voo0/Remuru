package com.google.android.datatransport.cct.internal;

import androidx.annotation.q0;
import com.google.android.datatransport.cct.internal.q;
import java.util.Arrays;

/* JADX INFO: compiled from: AutoValue_ExperimentIds.java */
/* JADX INFO: loaded from: classes3.dex */
final class g extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f77354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f77355b;

    /* JADX INFO: compiled from: AutoValue_ExperimentIds.java */
    static final class b extends q.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private byte[] f77356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f77357b;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        public q a() {
            return new g(this.f77356a, this.f77357b);
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        public q.a b(@q0 byte[] bArr) {
            this.f77356a = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        public q.a c(@q0 byte[] bArr) {
            this.f77357b = bArr;
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.q
    @q0
    public byte[] b() {
        return this.f77354a;
    }

    @Override // com.google.android.datatransport.cct.internal.q
    @q0
    public byte[] c() {
        return this.f77355b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        boolean z10 = qVar instanceof g;
        if (Arrays.equals(this.f77354a, z10 ? ((g) qVar).f77354a : qVar.b())) {
            return Arrays.equals(this.f77355b, z10 ? ((g) qVar).f77355b : qVar.c());
        }
        return false;
    }

    public int hashCode() {
        return ((Arrays.hashCode(this.f77354a) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f77355b);
    }

    public String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f77354a) + ", encryptedBlob=" + Arrays.toString(this.f77355b) + "}";
    }

    private g(@q0 byte[] bArr, @q0 byte[] bArr2) {
        this.f77354a = bArr;
        this.f77355b = bArr2;
    }
}