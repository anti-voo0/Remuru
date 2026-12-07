package com.google.crypto.tink.aead;

import java.util.Objects;

/* JADX INFO: compiled from: XChaCha20Poly1305Parameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class r2 extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f85510a;

    /* JADX INFO: compiled from: XChaCha20Poly1305Parameters.java */
    @y5.j
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f85511b = new a("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f85512c = new a("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f85513d = new a("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85514a;

        private a(String name) {
            this.f85514a = name;
        }

        public String toString() {
            return this.f85514a;
        }
    }

    private r2(a variant) {
        this.f85510a = variant;
    }

    public static r2 b() {
        return new r2(a.f85513d);
    }

    public static r2 c(a variant) {
        return new r2(variant);
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return this.f85510a != a.f85513d;
    }

    public a d() {
        return this.f85510a;
    }

    public boolean equals(Object o10) {
        return (o10 instanceof r2) && ((r2) o10).f85510a == this.f85510a;
    }

    public int hashCode() {
        return Objects.hash(r2.class, this.f85510a);
    }

    public String toString() {
        return "XChaCha20Poly1305 Parameters (variant: " + this.f85510a + ")";
    }
}