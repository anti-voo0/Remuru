package com.google.crypto.tink.signature;

import java.util.Objects;

/* JADX INFO: compiled from: Ed25519Parameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f87357a;

    /* JADX INFO: compiled from: Ed25519Parameters.java */
    @y5.j
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f87358b = new a("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f87359c = new a("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f87360d = new a("LEGACY");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f87361e = new a("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f87362a;

        private a(String name) {
            this.f87362a = name;
        }

        public String toString() {
            return this.f87362a;
        }
    }

    private i(a variant) {
        this.f87357a = variant;
    }

    public static i b() {
        return new i(a.f87361e);
    }

    public static i c(a variant) {
        return new i(variant);
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return this.f87357a != a.f87361e;
    }

    public a d() {
        return this.f87357a;
    }

    public boolean equals(Object o10) {
        return (o10 instanceof i) && ((i) o10).f87357a == this.f87357a;
    }

    public int hashCode() {
        return Objects.hash(i.class, this.f87357a);
    }

    public String toString() {
        return "Ed25519 Parameters (variant: " + this.f87357a + ")";
    }
}