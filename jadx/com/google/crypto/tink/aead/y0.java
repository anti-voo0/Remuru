package com.google.crypto.tink.aead;

import java.util.Objects;

/* JADX INFO: compiled from: ChaCha20Poly1305Parameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class y0 extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f85551a;

    /* JADX INFO: compiled from: ChaCha20Poly1305Parameters.java */
    @y5.j
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f85552b = new a("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f85553c = new a("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f85554d = new a("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85555a;

        private a(String name) {
            this.f85555a = name;
        }

        public String toString() {
            return this.f85555a;
        }
    }

    private y0(a variant) {
        this.f85551a = variant;
    }

    public static y0 b() {
        return new y0(a.f85554d);
    }

    public static y0 c(a variant) {
        return new y0(variant);
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return this.f85551a != a.f85554d;
    }

    public a d() {
        return this.f85551a;
    }

    public boolean equals(Object o10) {
        return (o10 instanceof y0) && ((y0) o10).f85551a == this.f85551a;
    }

    public int hashCode() {
        return Objects.hash(y0.class, this.f85551a);
    }

    public String toString() {
        return "ChaCha20Poly1305 Parameters (variant: " + this.f85551a + ")";
    }
}