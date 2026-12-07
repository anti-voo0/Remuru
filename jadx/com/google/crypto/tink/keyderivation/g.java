package com.google.crypto.tink.keyderivation;

import com.google.crypto.tink.o1;
import com.google.crypto.tink.prf.g0;
import java.security.GeneralSecurityException;
import java.util.Objects;
import tb.h;
import y5.j;

/* JADX INFO: compiled from: PrfBasedKeyDerivationParameters.java */
/* JADX INFO: loaded from: classes5.dex */
@j
public final class g extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g0 f86343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o1 f86344b;

    /* JADX INFO: compiled from: PrfBasedKeyDerivationParameters.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @h
        private g0 f86345a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @h
        private o1 f86346b = null;

        public g a() throws GeneralSecurityException {
            g0 g0Var = this.f86345a;
            if (g0Var == null) {
                throw new GeneralSecurityException("PrfParameters must be set.");
            }
            o1 o1Var = this.f86346b;
            if (o1Var != null) {
                return new g(g0Var, o1Var);
            }
            throw new GeneralSecurityException("DerivedKeyParameters must be set.");
        }

        @y5.a
        public b b(o1 derivedKeyParameters) {
            this.f86346b = derivedKeyParameters;
            return this;
        }

        @y5.a
        public b c(g0 prfParameters) {
            this.f86345a = prfParameters;
            return this;
        }
    }

    private g(g0 prfParameters, o1 derivedKeyParameters) {
        this.f86343a = prfParameters;
        this.f86344b = derivedKeyParameters;
    }

    public static b c() {
        return new b();
    }

    @Override // com.google.crypto.tink.keyderivation.c
    public o1 b() {
        return this.f86344b;
    }

    public g0 d() {
        return this.f86343a;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof g)) {
            return false;
        }
        g gVar = (g) o10;
        return gVar.f86343a.equals(this.f86343a) && gVar.f86344b.equals(this.f86344b);
    }

    public int hashCode() {
        return Objects.hash(g.class, this.f86343a, this.f86344b);
    }

    public String toString() {
        return String.format("PrfBasedKeyDerivationParameters(%s, %s)", this.f86343a, this.f86344b);
    }
}