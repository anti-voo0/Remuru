package com.google.crypto.tink.jwt;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.temporal.TemporalAmount;
import java.util.ArrayList;
import java.util.Optional;

/* JADX INFO: compiled from: JwtValidator.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class z1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Duration f86317k = Duration.ofMinutes(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Optional<String> f86318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f86319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Optional<String> f86320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f86321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Optional<String> f86322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f86323f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f86324g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f86325h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Clock f86326i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Duration f86327j;

    /* JADX INFO: compiled from: JwtValidator.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Optional<String> f86328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f86329b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Optional<String> f86330c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f86331d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Optional<String> f86332e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f86333f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f86334g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f86335h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Clock f86336i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Duration f86337j;

        @y5.a
        public b k() {
            this.f86334g = true;
            return this;
        }

        public z1 l() {
            if (this.f86329b && this.f86328a.isPresent()) {
                throw new IllegalArgumentException("ignoreTypeHeader() and expectedTypeHeader() cannot be used together.");
            }
            if (this.f86331d && this.f86330c.isPresent()) {
                throw new IllegalArgumentException("ignoreIssuer() and expectedIssuer() cannot be used together.");
            }
            if (this.f86333f && this.f86332e.isPresent()) {
                throw new IllegalArgumentException("ignoreAudiences() and expectedAudience() cannot be used together.");
            }
            return new z1(this);
        }

        @y5.a
        public b m(String value) {
            if (value == null) {
                throw new NullPointerException("audience cannot be null");
            }
            this.f86332e = Optional.of(value);
            return this;
        }

        @y5.a
        public b n() {
            this.f86335h = true;
            return this;
        }

        @y5.a
        public b o(String value) {
            if (value == null) {
                throw new NullPointerException("issuer cannot be null");
            }
            this.f86330c = Optional.of(value);
            return this;
        }

        @y5.a
        public b p(String value) {
            if (value == null) {
                throw new NullPointerException("typ header cannot be null");
            }
            this.f86328a = Optional.of(value);
            return this;
        }

        @y5.a
        public b q() {
            this.f86333f = true;
            return this;
        }

        @y5.a
        public b r() {
            this.f86331d = true;
            return this;
        }

        @y5.a
        public b s() {
            this.f86329b = true;
            return this;
        }

        @y5.a
        public b t(Clock clock) {
            if (clock == null) {
                throw new NullPointerException("clock cannot be null");
            }
            this.f86336i = clock;
            return this;
        }

        @y5.a
        public b u(Duration clockSkew) {
            if (clockSkew.compareTo(z1.f86317k) > 0) {
                throw new IllegalArgumentException("Clock skew too large, max is 10 minutes");
            }
            this.f86337j = clockSkew;
            return this;
        }

        private b() {
            this.f86336i = Clock.systemUTC();
            this.f86337j = Duration.ZERO;
            this.f86328a = Optional.empty();
            this.f86329b = false;
            this.f86330c = Optional.empty();
            this.f86331d = false;
            this.f86332e = Optional.empty();
            this.f86333f = false;
            this.f86334g = false;
            this.f86335h = false;
        }
    }

    public static b b() {
        return new b();
    }

    private void d(a2 target) throws JwtInvalidException {
        if (this.f86322e.isPresent()) {
            if (!target.s() || !target.c().contains(this.f86322e.get())) {
                throw new JwtInvalidException(String.format("invalid JWT; missing expected audience %s.", this.f86322e.get()));
            }
        } else if (target.s() && !this.f86323f) {
            throw new JwtInvalidException("invalid JWT; token has audience set, but validator not.");
        }
    }

    private void e(a2 target) throws JwtInvalidException {
        if (!this.f86320c.isPresent()) {
            if (target.w() && !this.f86321d) {
                throw new JwtInvalidException("invalid JWT; token has issuer set, but validator not.");
            }
        } else {
            if (!target.w()) {
                throw new JwtInvalidException(String.format("invalid JWT; missing expected issuer %s.", this.f86320c.get()));
            }
            if (!target.h().equals(this.f86320c.get())) {
                throw new JwtInvalidException(String.format("invalid JWT; expected issuer %s, but got %s", this.f86320c.get(), target.h()));
            }
        }
    }

    private void f(a2 target) throws JwtInvalidException {
        Instant instant = this.f86326i.instant();
        if (!target.u() && !this.f86324g) {
            throw new JwtInvalidException("token does not have an expiration set");
        }
        if (target.u() && !target.e().isAfter(instant.minus((TemporalAmount) this.f86327j))) {
            throw new JwtInvalidException("token has expired since " + target.e());
        }
        if (target.A() && target.m().isAfter(instant.plus((TemporalAmount) this.f86327j))) {
            throw new JwtInvalidException("token cannot be used before " + target.m());
        }
        if (this.f86325h) {
            if (!target.v()) {
                throw new JwtInvalidException("token does not have an iat claim");
            }
            if (target.g().isAfter(instant.plus((TemporalAmount) this.f86327j))) {
                throw new JwtInvalidException("token has a invalid iat claim in the future: " + target.g());
            }
        }
    }

    private void g(a2 target) throws JwtInvalidException {
        if (!this.f86318a.isPresent()) {
            if (target.E() && !this.f86319b) {
                throw new JwtInvalidException("invalid JWT; token has type header set, but validator not.");
            }
        } else {
            if (!target.E()) {
                throw new JwtInvalidException(String.format("invalid JWT; missing expected type header %s.", this.f86318a.get()));
            }
            if (!target.r().equals(this.f86318a.get())) {
                throw new JwtInvalidException(String.format("invalid JWT; expected type header %s, but got %s", this.f86318a.get(), target.r()));
            }
        }
    }

    b2 c(a2 target) throws JwtInvalidException {
        f(target);
        g(target);
        e(target);
        d(target);
        return new b2(target);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.f86318a.isPresent()) {
            arrayList.add("expectedTypeHeader=" + this.f86318a.get());
        }
        if (this.f86319b) {
            arrayList.add("ignoreTypeHeader");
        }
        if (this.f86320c.isPresent()) {
            arrayList.add("expectedIssuer=" + this.f86320c.get());
        }
        if (this.f86321d) {
            arrayList.add("ignoreIssuer");
        }
        if (this.f86322e.isPresent()) {
            arrayList.add("expectedAudience=" + this.f86322e.get());
        }
        if (this.f86323f) {
            arrayList.add("ignoreAudiences");
        }
        if (this.f86324g) {
            arrayList.add("allowMissingExpiration");
        }
        if (this.f86325h) {
            arrayList.add("expectIssuedInThePast");
        }
        if (!this.f86327j.isZero()) {
            arrayList.add("clockSkew=" + this.f86327j);
        }
        StringBuilder sb2 = new StringBuilder("JwtValidator{");
        int size = arrayList.size();
        String str = "";
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            sb2.append(str);
            sb2.append((String) obj);
            str = ",";
        }
        sb2.append("}");
        return sb2.toString();
    }

    private z1(b builder) {
        this.f86318a = builder.f86328a;
        this.f86319b = builder.f86329b;
        this.f86320c = builder.f86330c;
        this.f86321d = builder.f86331d;
        this.f86322e = builder.f86332e;
        this.f86323f = builder.f86333f;
        this.f86324g = builder.f86334g;
        this.f86325h = builder.f86335h;
        this.f86326i = builder.f86336i;
        this.f86327j = builder.f86337j;
    }
}