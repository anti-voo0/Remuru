package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import com.google.firebase.crashlytics.internal.model.g0;
import java.util.Arrays;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_FilesPayload_File.java */
/* JADX INFO: loaded from: classes5.dex */
final class h extends g0.e.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f88998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f88999b;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_FilesPayload_File.java */
    static final class b extends g0.e.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f89000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f89001b;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.e.b.a
        public g0.e.b a() {
            byte[] bArr;
            String str = this.f89000a;
            if (str != null && (bArr = this.f89001b) != null) {
                return new h(str, bArr);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f89000a == null) {
                sb2.append(" filename");
            }
            if (this.f89001b == null) {
                sb2.append(" contents");
            }
            throw new IllegalStateException(c.a("Missing required properties:", sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.e.b.a
        public g0.e.b.a b(byte[] bArr) {
            if (bArr == null) {
                throw new NullPointerException("Null contents");
            }
            this.f89001b = bArr;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.e.b.a
        public g0.e.b.a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null filename");
            }
            this.f89000a = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.e.b
    @o0
    public byte[] b() {
        return this.f88999b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.e.b
    @o0
    public String c() {
        return this.f88998a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.e.b)) {
            return false;
        }
        g0.e.b bVar = (g0.e.b) obj;
        if (this.f88998a.equals(bVar.c())) {
            return Arrays.equals(this.f88999b, bVar instanceof h ? ((h) bVar).f88999b : bVar.b());
        }
        return false;
    }

    public int hashCode() {
        return ((this.f88998a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f88999b);
    }

    public String toString() {
        return "File{filename=" + this.f88998a + ", contents=" + Arrays.toString(this.f88999b) + "}";
    }

    private h(String str, byte[] bArr) {
        this.f88998a = str;
        this.f88999b = bArr;
    }
}