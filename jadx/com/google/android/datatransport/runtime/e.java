package com.google.android.datatransport.runtime;

import androidx.annotation.c1;
import androidx.annotation.q0;
import com.google.android.datatransport.runtime.s;
import java.util.Arrays;

/* JADX INFO: compiled from: AutoValue_TransportContext.java */
/* JADX INFO: loaded from: classes3.dex */
final class e extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f77490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f77491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.datatransport.h f77492c;

    /* JADX INFO: compiled from: AutoValue_TransportContext.java */
    static final class b extends s.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f77493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f77494b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.google.android.datatransport.h f77495c;

        b() {
        }

        @Override // com.google.android.datatransport.runtime.s.a
        public s a() {
            String strA = this.f77493a == null ? " backendName" : "";
            if (this.f77495c == null) {
                strA = androidx.camera.core.k.a(strA, " priority");
            }
            if (strA.isEmpty()) {
                return new e(this.f77493a, this.f77494b, this.f77495c);
            }
            throw new IllegalStateException("Missing required properties:".concat(strA));
        }

        @Override // com.google.android.datatransport.runtime.s.a
        public s.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f77493a = str;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.s.a
        public s.a c(@q0 byte[] bArr) {
            this.f77494b = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.s.a
        public s.a d(com.google.android.datatransport.h hVar) {
            if (hVar == null) {
                throw new NullPointerException("Null priority");
            }
            this.f77495c = hVar;
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.s
    public String b() {
        return this.f77490a;
    }

    @Override // com.google.android.datatransport.runtime.s
    @q0
    public byte[] c() {
        return this.f77491b;
    }

    @Override // com.google.android.datatransport.runtime.s
    @c1({c1.a.LIBRARY_GROUP})
    public com.google.android.datatransport.h d() {
        return this.f77492c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        if (this.f77490a.equals(sVar.b())) {
            return Arrays.equals(this.f77491b, sVar instanceof e ? ((e) sVar).f77491b : sVar.c()) && this.f77492c.equals(sVar.d());
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f77490a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f77491b)) * 1000003) ^ this.f77492c.hashCode();
    }

    private e(String str, @q0 byte[] bArr, com.google.android.datatransport.h hVar) {
        this.f77490a = str;
        this.f77491b = bArr;
        this.f77492c = hVar;
    }
}