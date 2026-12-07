package com.google.crypto.tink.aead;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: AesGcmSivParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class r0 extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f85502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f85503b;

    /* JADX INFO: compiled from: AesGcmSivParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private Integer f85504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c f85505b;

        public r0 a() throws GeneralSecurityException {
            Integer num = this.f85504a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f85505b != null) {
                return new r0(num.intValue(), this.f85505b);
            }
            throw new GeneralSecurityException("Variant is not set");
        }

        @y5.a
        public b b(int keySizeBytes) throws GeneralSecurityException {
            if (keySizeBytes != 16 && keySizeBytes != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(keySizeBytes)));
            }
            this.f85504a = Integer.valueOf(keySizeBytes);
            return this;
        }

        @y5.a
        public b c(c variant) {
            this.f85505b = variant;
            return this;
        }

        private b() {
            this.f85504a = null;
            this.f85505b = c.f85508d;
        }
    }

    /* JADX INFO: compiled from: AesGcmSivParameters.java */
    @y5.j
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f85506b = new c("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f85507c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f85508d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85509a;

        private c(String name) {
            this.f85509a = name;
        }

        public String toString() {
            return this.f85509a;
        }
    }

    public static b b() {
        return new b();
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return this.f85503b != c.f85508d;
    }

    public int c() {
        return this.f85502a;
    }

    public c d() {
        return this.f85503b;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) o10;
        return r0Var.f85502a == this.f85502a && r0Var.f85503b == this.f85503b;
    }

    public int hashCode() {
        return Objects.hash(r0.class, Integer.valueOf(this.f85502a), this.f85503b);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AesGcmSiv Parameters (variant: ");
        sb2.append(this.f85503b);
        sb2.append(", ");
        return android.support.v4.media.b.a(sb2, this.f85502a, "-byte key)");
    }

    private r0(int keySizeBytes, c variant) {
        this.f85502a = keySizeBytes;
        this.f85503b = variant;
    }
}