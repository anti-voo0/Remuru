package com.google.crypto.tink.daead;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: AesSivParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f85590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f85591b;

    /* JADX INFO: compiled from: AesSivParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private Integer f85592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c f85593b;

        public h a() throws GeneralSecurityException {
            Integer num = this.f85592a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f85593b != null) {
                return new h(num.intValue(), this.f85593b);
            }
            throw new GeneralSecurityException("Variant is not set");
        }

        @y5.a
        public b b(int keySizeBytes) throws GeneralSecurityException {
            if (keySizeBytes != 32 && keySizeBytes != 48 && keySizeBytes != 64) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 32-byte, 48-byte and 64-byte AES-SIV keys are supported", Integer.valueOf(keySizeBytes)));
            }
            this.f85592a = Integer.valueOf(keySizeBytes);
            return this;
        }

        @y5.a
        public b c(c variant) {
            this.f85593b = variant;
            return this;
        }

        private b() {
            this.f85592a = null;
            this.f85593b = c.f85596d;
        }
    }

    /* JADX INFO: compiled from: AesSivParameters.java */
    @y5.j
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f85594b = new c("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f85595c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f85596d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85597a;

        private c(String name) {
            this.f85597a = name;
        }

        public String toString() {
            return this.f85597a;
        }
    }

    private h(int keySizeBytes, c variant) {
        this.f85590a = keySizeBytes;
        this.f85591b = variant;
    }

    public static b b() {
        return new b();
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return this.f85591b != c.f85596d;
    }

    public int c() {
        return this.f85590a;
    }

    public c d() {
        return this.f85591b;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof h)) {
            return false;
        }
        h hVar = (h) o10;
        return hVar.f85590a == this.f85590a && hVar.f85591b == this.f85591b;
    }

    public int hashCode() {
        return Objects.hash(h.class, Integer.valueOf(this.f85590a), this.f85591b);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AesSiv Parameters (variant: ");
        sb2.append(this.f85591b);
        sb2.append(", ");
        return android.support.v4.media.b.a(sb2, this.f85590a, "-byte key)");
    }
}