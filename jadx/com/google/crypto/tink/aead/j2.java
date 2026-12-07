package com.google.crypto.tink.aead;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: XAesGcmParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class j2 extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f85411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f85412b;

    /* JADX INFO: compiled from: XAesGcmParameters.java */
    @y5.j
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f85413b = new a("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f85414c = new a("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85415a;

        private a(String name) {
            this.f85415a = name;
        }

        public String toString() {
            return this.f85415a;
        }
    }

    private j2(a variant, int saltSizeBytes) {
        this.f85411a = variant;
        this.f85412b = saltSizeBytes;
    }

    public static j2 b(a variant, int saltSizeBytes) throws GeneralSecurityException {
        if (saltSizeBytes < 8 || saltSizeBytes > 12) {
            throw new GeneralSecurityException("Salt size must be between 8 and 12 bytes");
        }
        return new j2(variant, saltSizeBytes);
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return this.f85411a != a.f85414c;
    }

    public int c() {
        return this.f85412b;
    }

    public a d() {
        return this.f85411a;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof j2)) {
            return false;
        }
        j2 j2Var = (j2) o10;
        return j2Var.f85411a == this.f85411a && j2Var.f85412b == this.f85412b;
    }

    public int hashCode() {
        return Objects.hash(j2.class, this.f85411a, Integer.valueOf(this.f85412b));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("X-AES-GCM Parameters (variant: ");
        sb2.append(this.f85411a);
        sb2.append("salt_size_bytes: ");
        return android.support.v4.media.b.a(sb2, this.f85412b, ")");
    }
}