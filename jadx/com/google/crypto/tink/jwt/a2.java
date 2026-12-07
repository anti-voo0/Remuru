package com.google.crypto.tink.jwt;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/* JADX INFO: compiled from: RawJwt.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class a2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f86069c = 253402300799L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JsonObject f86070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Optional<String> f86071b;

    /* JADX INFO: compiled from: RawJwt.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Optional<String> f86072a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f86073b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final JsonObject f86074c;

        private void u(String name, Instant value) {
            long epochSecond = value.getEpochSecond();
            if (epochSecond > a2.f86069c || epochSecond < 0) {
                throw new IllegalArgumentException(android.support.v4.media.d.a("timestamp of claim ", name, " is out of range"));
            }
            this.f86074c.add(name, new JsonPrimitive(Long.valueOf(epochSecond)));
        }

        @y5.a
        public b d(String value) {
            JsonArray jsonArray;
            if (!com.google.crypto.tink.internal.k.b(value)) {
                throw new IllegalArgumentException("invalid string");
            }
            if (this.f86074c.has("aud")) {
                JsonElement jsonElement = this.f86074c.get("aud");
                if (!jsonElement.isJsonArray()) {
                    throw new IllegalArgumentException("addAudience can't be used together with setAudience");
                }
                jsonArray = jsonElement.getAsJsonArray();
            } else {
                jsonArray = new JsonArray();
            }
            jsonArray.add(value);
            this.f86074c.add("aud", jsonArray);
            return this;
        }

        @y5.a
        public b e(String name, boolean value) {
            k0.b(name);
            this.f86074c.add(name, new JsonPrimitive(Boolean.valueOf(value)));
            return this;
        }

        @y5.a
        public b f(String name, String encodedJsonArray) throws JwtInvalidException {
            k0.b(name);
            this.f86074c.add(name, com.google.crypto.tink.jwt.a.c(encodedJsonArray));
            return this;
        }

        @y5.a
        public b g(String name, String encodedJsonObject) throws JwtInvalidException {
            k0.b(name);
            this.f86074c.add(name, com.google.crypto.tink.jwt.a.b(encodedJsonObject));
            return this;
        }

        @y5.a
        public b h(String name) {
            k0.b(name);
            this.f86074c.add(name, JsonNull.INSTANCE);
            return this;
        }

        @y5.a
        public b i(String name, double value) {
            k0.b(name);
            this.f86074c.add(name, new JsonPrimitive(Double.valueOf(value)));
            return this;
        }

        @y5.a
        public b j(String name, long value) {
            k0.b(name);
            this.f86074c.add(name, new JsonPrimitive(Long.valueOf(value)));
            return this;
        }

        @y5.a
        public b k(String name, String value) {
            if (!com.google.crypto.tink.internal.k.b(value)) {
                throw new IllegalArgumentException();
            }
            k0.b(name);
            this.f86074c.add(name, new JsonPrimitive(value));
            return this;
        }

        public a2 l() {
            return new a2(this);
        }

        @y5.a
        public b m(String value) {
            if (this.f86074c.has("aud") && this.f86074c.get("aud").isJsonArray()) {
                throw new IllegalArgumentException("setAudience can't be used together with setAudiences or addAudience");
            }
            if (!com.google.crypto.tink.internal.k.b(value)) {
                throw new IllegalArgumentException("invalid string");
            }
            this.f86074c.add("aud", new JsonPrimitive(value));
            return this;
        }

        @y5.a
        public b n(List<String> values) {
            if (this.f86074c.has("aud") && !this.f86074c.get("aud").isJsonArray()) {
                throw new IllegalArgumentException("setAudiences can't be used together with setAudience");
            }
            if (values.isEmpty()) {
                throw new IllegalArgumentException("audiences must not be empty");
            }
            JsonArray jsonArray = new JsonArray();
            for (String str : values) {
                if (!com.google.crypto.tink.internal.k.b(str)) {
                    throw new IllegalArgumentException("invalid string");
                }
                jsonArray.add(str);
            }
            this.f86074c.add("aud", jsonArray);
            return this;
        }

        @y5.a
        public b o(Instant value) {
            u("exp", value);
            return this;
        }

        @y5.a
        public b p(Instant value) {
            u("iat", value);
            return this;
        }

        @y5.a
        public b q(String value) {
            if (!com.google.crypto.tink.internal.k.b(value)) {
                throw new IllegalArgumentException();
            }
            this.f86074c.add("iss", new JsonPrimitive(value));
            return this;
        }

        @y5.a
        public b r(String value) {
            if (!com.google.crypto.tink.internal.k.b(value)) {
                throw new IllegalArgumentException();
            }
            this.f86074c.add("jti", new JsonPrimitive(value));
            return this;
        }

        @y5.a
        public b s(Instant value) {
            u("nbf", value);
            return this;
        }

        @y5.a
        public b t(String value) {
            if (!com.google.crypto.tink.internal.k.b(value)) {
                throw new IllegalArgumentException();
            }
            this.f86074c.add("sub", new JsonPrimitive(value));
            return this;
        }

        @y5.a
        public b v(String value) {
            this.f86072a = Optional.of(value);
            return this;
        }

        @y5.a
        public b w() {
            this.f86073b = true;
            return this;
        }

        private b() {
            this.f86072a = Optional.empty();
            this.f86073b = false;
            this.f86074c = new JsonObject();
        }
    }

    public static b G() {
        return new b();
    }

    private void H() throws JwtInvalidException {
        if (this.f86070a.has("aud")) {
            if (!(this.f86070a.get("aud").isJsonPrimitive() && this.f86070a.get("aud").getAsJsonPrimitive().isString()) && c().size() < 1) {
                throw new JwtInvalidException("invalid JWT payload: claim aud is present but empty.");
            }
        }
    }

    private void I(String name) throws JwtInvalidException {
        if (this.f86070a.has(name)) {
            if (!this.f86070a.get(name).isJsonPrimitive() || !this.f86070a.get(name).getAsJsonPrimitive().isString()) {
                throw new JwtInvalidException(android.support.v4.media.d.a("invalid JWT payload: claim ", name, " is not a string."));
            }
        }
    }

    private void J(String name) throws JwtInvalidException {
        if (this.f86070a.has(name)) {
            if (!this.f86070a.get(name).isJsonPrimitive() || !this.f86070a.get(name).getAsJsonPrimitive().isNumber()) {
                throw new JwtInvalidException(android.support.v4.media.d.a("invalid JWT payload: claim ", name, " is not a number."));
            }
            double asDouble = this.f86070a.get(name).getAsJsonPrimitive().getAsDouble();
            if (asDouble > 2.53402300799E11d || asDouble < 0.0d) {
                throw new JwtInvalidException(android.support.v4.media.d.a("invalid JWT payload: claim ", name, " has an invalid timestamp"));
            }
        }
    }

    static a2 b(Optional<String> typeHeader, String jsonPayload) throws JwtInvalidException {
        return new a2(typeHeader, jsonPayload);
    }

    private Instant f(String name) throws JwtInvalidException {
        if (!this.f86070a.has(name)) {
            throw new JwtInvalidException(android.support.v4.media.d.a("claim ", name, " does not exist"));
        }
        if (!this.f86070a.get(name).isJsonPrimitive() || !this.f86070a.get(name).getAsJsonPrimitive().isNumber()) {
            throw new JwtInvalidException(android.support.v4.media.d.a("claim ", name, " is not a timestamp"));
        }
        try {
            return Instant.ofEpochMilli((long) (this.f86070a.get(name).getAsJsonPrimitive().getAsDouble() * 1000.0d));
        } catch (NumberFormatException e10) {
            throw new JwtInvalidException("claim " + name + " is not a timestamp: " + e10);
        }
    }

    private String p(String name) throws JwtInvalidException {
        if (!this.f86070a.has(name)) {
            throw new JwtInvalidException(android.support.v4.media.d.a("claim ", name, " does not exist"));
        }
        if (this.f86070a.get(name).isJsonPrimitive() && this.f86070a.get(name).getAsJsonPrimitive().isString()) {
            return this.f86070a.get(name).getAsString();
        }
        throw new JwtInvalidException(android.support.v4.media.d.a("claim ", name, " is not a string"));
    }

    boolean A() {
        return this.f86070a.has("nbf");
    }

    boolean B(String name) {
        k0.b(name);
        return this.f86070a.has(name) && this.f86070a.get(name).isJsonPrimitive() && this.f86070a.get(name).getAsJsonPrimitive().isNumber();
    }

    boolean C(String name) {
        k0.b(name);
        return this.f86070a.has(name) && this.f86070a.get(name).isJsonPrimitive() && this.f86070a.get(name).getAsJsonPrimitive().isString();
    }

    boolean D() {
        return this.f86070a.has("sub");
    }

    boolean E() {
        return this.f86071b.isPresent();
    }

    boolean F(String name) {
        k0.b(name);
        try {
            return JsonNull.INSTANCE.equals(this.f86070a.get(name));
        } catch (JsonParseException unused) {
            return false;
        }
    }

    Set<String> a() {
        HashSet hashSet = new HashSet();
        for (String str : this.f86070a.keySet()) {
            if (!k0.a(str)) {
                hashSet.add(str);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    List<String> c() throws JwtInvalidException {
        if (!s()) {
            throw new JwtInvalidException("claim aud does not exist");
        }
        JsonElement jsonElement = this.f86070a.get("aud");
        if (jsonElement.isJsonPrimitive()) {
            if (jsonElement.getAsJsonPrimitive().isString()) {
                return Collections.unmodifiableList(Arrays.asList(jsonElement.getAsString()));
            }
            throw new JwtInvalidException(String.format("invalid audience: got %s; want a string", jsonElement));
        }
        if (!jsonElement.isJsonArray()) {
            throw new JwtInvalidException("claim aud is not a string or a JSON array");
        }
        JsonArray asJsonArray = jsonElement.getAsJsonArray();
        ArrayList arrayList = new ArrayList(asJsonArray.size());
        for (int i10 = 0; i10 < asJsonArray.size(); i10++) {
            if (!asJsonArray.get(i10).isJsonPrimitive() || !asJsonArray.get(i10).getAsJsonPrimitive().isString()) {
                throw new JwtInvalidException(String.format("invalid audience: got %s; want a string", asJsonArray.get(i10)));
            }
            arrayList.add(asJsonArray.get(i10).getAsString());
        }
        return Collections.unmodifiableList(arrayList);
    }

    Boolean d(String name) throws JwtInvalidException {
        k0.b(name);
        if (!this.f86070a.has(name)) {
            throw new JwtInvalidException(android.support.v4.media.d.a("claim ", name, " does not exist"));
        }
        if (this.f86070a.get(name).isJsonPrimitive() && this.f86070a.get(name).getAsJsonPrimitive().isBoolean()) {
            return Boolean.valueOf(this.f86070a.get(name).getAsBoolean());
        }
        throw new JwtInvalidException(android.support.v4.media.d.a("claim ", name, " is not a boolean"));
    }

    Instant e() throws JwtInvalidException {
        return f("exp");
    }

    Instant g() throws JwtInvalidException {
        return f("iat");
    }

    String h() throws JwtInvalidException {
        return p("iss");
    }

    String i(String name) throws JwtInvalidException {
        k0.b(name);
        if (!this.f86070a.has(name)) {
            throw new JwtInvalidException(android.support.v4.media.d.a("claim ", name, " does not exist"));
        }
        if (this.f86070a.get(name).isJsonArray()) {
            return this.f86070a.get(name).getAsJsonArray().toString();
        }
        throw new JwtInvalidException(android.support.v4.media.d.a("claim ", name, " is not a JSON array"));
    }

    String j(String name) throws JwtInvalidException {
        k0.b(name);
        if (!this.f86070a.has(name)) {
            throw new JwtInvalidException(android.support.v4.media.d.a("claim ", name, " does not exist"));
        }
        if (this.f86070a.get(name).isJsonObject()) {
            return this.f86070a.get(name).getAsJsonObject().toString();
        }
        throw new JwtInvalidException(android.support.v4.media.d.a("claim ", name, " is not a JSON object"));
    }

    public String k() {
        return this.f86070a.toString();
    }

    String l() throws JwtInvalidException {
        return p("jti");
    }

    Instant m() throws JwtInvalidException {
        return f("nbf");
    }

    Double n(String name) throws JwtInvalidException {
        k0.b(name);
        if (!this.f86070a.has(name)) {
            throw new JwtInvalidException(android.support.v4.media.d.a("claim ", name, " does not exist"));
        }
        if (this.f86070a.get(name).isJsonPrimitive() && this.f86070a.get(name).getAsJsonPrimitive().isNumber()) {
            return Double.valueOf(this.f86070a.get(name).getAsDouble());
        }
        throw new JwtInvalidException(android.support.v4.media.d.a("claim ", name, " is not a number"));
    }

    String o(String name) throws JwtInvalidException {
        k0.b(name);
        return p(name);
    }

    String q() throws JwtInvalidException {
        return p("sub");
    }

    String r() throws JwtInvalidException {
        if (this.f86071b.isPresent()) {
            return this.f86071b.get();
        }
        throw new JwtInvalidException("type header is not set");
    }

    boolean s() {
        return this.f86070a.has("aud");
    }

    boolean t(String name) {
        k0.b(name);
        return this.f86070a.has(name) && this.f86070a.get(name).isJsonPrimitive() && this.f86070a.get(name).getAsJsonPrimitive().isBoolean();
    }

    public String toString() {
        JsonObject jsonObject = new JsonObject();
        if (this.f86071b.isPresent()) {
            jsonObject.add("typ", new JsonPrimitive(this.f86071b.get()));
        }
        return jsonObject + "." + this.f86070a;
    }

    boolean u() {
        return this.f86070a.has("exp");
    }

    boolean v() {
        return this.f86070a.has("iat");
    }

    boolean w() {
        return this.f86070a.has("iss");
    }

    boolean x(String name) {
        k0.b(name);
        return this.f86070a.has(name) && this.f86070a.get(name).isJsonArray();
    }

    boolean y(String name) {
        k0.b(name);
        return this.f86070a.has(name) && this.f86070a.get(name).isJsonObject();
    }

    boolean z() {
        return this.f86070a.has("jti");
    }

    private a2(b builder) {
        if (!builder.f86074c.has("exp") && !builder.f86073b) {
            throw new IllegalArgumentException("neither setExpiration() nor withoutExpiration() was called");
        }
        if (builder.f86074c.has("exp") && builder.f86073b) {
            throw new IllegalArgumentException("setExpiration() and withoutExpiration() must not be called together");
        }
        this.f86071b = builder.f86072a;
        this.f86070a = builder.f86074c.deepCopy();
    }

    private a2(Optional<String> typeHeader, String jsonPayload) throws JwtInvalidException {
        this.f86071b = typeHeader;
        this.f86070a = com.google.crypto.tink.jwt.a.b(jsonPayload);
        I("iss");
        I("sub");
        I("jti");
        J("exp");
        J("nbf");
        J("iat");
        H();
    }
}