package com.google.android.datatransport;

import androidx.annotation.q0;
import com.google.android.datatransport.g;
import java.util.Arrays;

/* JADX INFO: compiled from: AutoValue_EventContext.java */
/* JADX INFO: loaded from: classes3.dex */
final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f77219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f77220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f77221c;

    /* JADX INFO: renamed from: com.google.android.datatransport.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_EventContext.java */
    static final class C0811b extends g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f77222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f77223b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private byte[] f77224c;

        C0811b() {
        }

        @Override // com.google.android.datatransport.g.a
        public g a() {
            return new b(this.f77222a, this.f77223b, this.f77224c);
        }

        @Override // com.google.android.datatransport.g.a
        public g.a b(byte[] bArr) {
            this.f77223b = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.g.a
        public g.a c(byte[] bArr) {
            this.f77224c = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.g.a
        public g.a d(String str) {
            this.f77222a = str;
            return this;
        }
    }

    @Override // com.google.android.datatransport.g
    @q0
    public byte[] b() {
        return this.f77220b;
    }

    @Override // com.google.android.datatransport.g
    @q0
    public byte[] c() {
        return this.f77221c;
    }

    @Override // com.google.android.datatransport.g
    @q0
    public String d() {
        return this.f77219a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        String str = this.f77219a;
        if (str == null) {
            if (gVar.d() != null) {
                return false;
            }
        } else if (!str.equals(gVar.d())) {
            return false;
        }
        boolean z10 = gVar instanceof b;
        if (Arrays.equals(this.f77220b, z10 ? ((b) gVar).f77220b : gVar.b())) {
            return Arrays.equals(this.f77221c, z10 ? ((b) gVar).f77221c : gVar.c());
        }
        return false;
    }

    public int hashCode() {
        String str = this.f77219a;
        return (((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f77220b)) * 1000003) ^ Arrays.hashCode(this.f77221c);
    }

    public String toString() {
        return "EventContext{pseudonymousId=" + this.f77219a + ", experimentIdsClear=" + Arrays.toString(this.f77220b) + ", experimentIdsEncrypted=" + Arrays.toString(this.f77221c) + "}";
    }

    private b(@q0 String str, @q0 byte[] bArr, @q0 byte[] bArr2) {
        this.f77219a = str;
        this.f77220b = bArr;
        this.f77221c = bArr2;
    }
}