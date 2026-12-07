package com.google.crypto.tink.jwt;

import com.google.crypto.tink.proto.e6;
import com.google.gson.JsonObject;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Optional;

/* JADX INFO: compiled from: JwtFormat.java */
/* JADX INFO: loaded from: classes5.dex */
final class r {

    /* JADX INFO: compiled from: JwtFormat.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f86221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        byte[] f86222b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f86223c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f86224d;

        a(String unsignedCompact, byte[] signatureOrMac, String header, String payload) {
            this.f86221a = unsignedCompact;
            this.f86222b = signatureOrMac;
            this.f86223c = header;
            this.f86224d = payload;
        }
    }

    private r() {
    }

    static String a(String algorithm, Optional<String> typeHeader, Optional<String> kid) throws InvalidAlgorithmParameterException {
        q(algorithm);
        JsonObject jsonObject = new JsonObject();
        if (kid.isPresent()) {
            jsonObject.addProperty("kid", kid.get());
        }
        jsonObject.addProperty("alg", algorithm);
        if (typeHeader.isPresent()) {
            jsonObject.addProperty("typ", typeHeader.get());
        }
        return com.google.crypto.tink.subtle.g.k(jsonObject.toString().getBytes(com.google.crypto.tink.internal.w0.f86055a));
    }

    static String b(String unsignedCompact, byte[] signature) {
        StringBuilder sbA = androidx.camera.core.processing.util.e.a(unsignedCompact, ".");
        sbA.append(com.google.crypto.tink.subtle.g.k(signature));
        return sbA.toString();
    }

    static String c(String algorithm, Optional<String> kid, a2 rawJwt) throws JwtInvalidException, InvalidAlgorithmParameterException {
        String strK = rawJwt.k();
        return a(algorithm, rawJwt.E() ? Optional.of(rawJwt.r()) : Optional.empty(), kid) + "." + g(strK);
    }

    static String d(String headerStr) throws JwtInvalidException {
        byte[] bArrO = o(headerStr);
        u(bArrO);
        return new String(bArrO, com.google.crypto.tink.internal.w0.f86055a);
    }

    static String e(String payloadStr) throws JwtInvalidException {
        byte[] bArrO = o(payloadStr);
        u(bArrO);
        return new String(bArrO, com.google.crypto.tink.internal.w0.f86055a);
    }

    static byte[] f(String signatureStr) throws JwtInvalidException {
        return o(signatureStr);
    }

    static String g(String jsonPayload) {
        return com.google.crypto.tink.subtle.g.k(jsonPayload.getBytes(com.google.crypto.tink.internal.w0.f86055a));
    }

    static String h(byte[] signature) {
        return com.google.crypto.tink.subtle.g.k(signature);
    }

    static Optional<Integer> i(String kid) {
        byte[] bArrJ = com.google.crypto.tink.subtle.g.j(kid);
        return bArrJ.length != 4 ? Optional.empty() : Optional.of(Integer.valueOf(ByteBuffer.wrap(bArrJ).getInt()));
    }

    static Optional<String> j(int keyId, e6 prefix) throws JwtInvalidException {
        if (prefix == e6.RAW) {
            return Optional.empty();
        }
        if (prefix == e6.TINK) {
            return Optional.of(com.google.crypto.tink.subtle.g.k(ByteBuffer.allocate(4).putInt(keyId).array()));
        }
        throw new JwtInvalidException("unsupported output prefix type");
    }

    static String k(JsonObject header, String name) throws JwtInvalidException {
        if (!header.has(name)) {
            throw new JwtInvalidException(android.support.v4.media.d.a("header ", name, " does not exist"));
        }
        if (header.get(name).isJsonPrimitive() && header.get(name).getAsJsonPrimitive().isString()) {
            return header.get(name).getAsString();
        }
        throw new JwtInvalidException(android.support.v4.media.d.a("header ", name, " is not a string"));
    }

    static Optional<String> l(JsonObject header) throws JwtInvalidException {
        return header.has("typ") ? Optional.of(k(header, "typ")) : Optional.empty();
    }

    static boolean m(char c10) {
        if (c10 >= 'a' && c10 <= 'z') {
            return true;
        }
        if (c10 < 'A' || c10 > 'Z') {
            return (c10 >= '0' && c10 <= '9') || c10 == '-' || c10 == '_';
        }
        return true;
    }

    static a n(String signedCompact) throws JwtInvalidException {
        p(signedCompact);
        int iLastIndexOf = signedCompact.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            throw new JwtInvalidException("only tokens in JWS compact serialization format are supported");
        }
        String strSubstring = signedCompact.substring(0, iLastIndexOf);
        byte[] bArrO = o(signedCompact.substring(iLastIndexOf + 1));
        int iIndexOf = strSubstring.indexOf(46);
        if (iIndexOf < 0) {
            throw new JwtInvalidException("only tokens in JWS compact serialization format are supported");
        }
        String strSubstring2 = strSubstring.substring(0, iIndexOf);
        String strSubstring3 = strSubstring.substring(iIndexOf + 1);
        if (strSubstring3.indexOf(46) <= 0) {
            return new a(strSubstring, bArrO, d(strSubstring2), e(strSubstring3));
        }
        throw new JwtInvalidException("only tokens in JWS compact serialization format are supported");
    }

    static byte[] o(String encodedData) throws JwtInvalidException {
        for (int i10 = 0; i10 < encodedData.length(); i10++) {
            if (!m(encodedData.charAt(i10))) {
                throw new JwtInvalidException("invalid encoding");
            }
        }
        try {
            return com.google.crypto.tink.subtle.g.j(encodedData);
        } catch (IllegalArgumentException e10) {
            throw new JwtInvalidException("invalid encoding: " + e10);
        }
    }

    static void p(String data) throws JwtInvalidException {
        for (int i10 = 0; i10 < data.length(); i10++) {
            if ((data.charAt(i10) & 128) > 0) {
                throw new JwtInvalidException("Non ascii character");
            }
        }
    }

    private static void q(String algo) throws InvalidAlgorithmParameterException {
        algo.getClass();
        switch (algo) {
            case "ES256":
            case "ES384":
            case "ES512":
            case "HS256":
            case "HS384":
            case "HS512":
            case "PS256":
            case "PS384":
            case "PS512":
            case "RS256":
            case "RS384":
            case "RS512":
                return;
            default:
                throw new InvalidAlgorithmParameterException("invalid algorithm: ".concat(algo));
        }
    }

    static void r(JsonObject parsedHeader, String algorithmFromKey, Optional<String> kidFromKey, boolean allowKidAbsent) throws GeneralSecurityException {
        String strK = k(parsedHeader, "alg");
        if (!strK.equals(algorithmFromKey)) {
            throw new InvalidAlgorithmParameterException(String.format("invalid algorithm; expected %s, got %s", algorithmFromKey, strK));
        }
        if (parsedHeader.has("crit")) {
            throw new JwtInvalidException("all tokens with crit headers are rejected");
        }
        boolean zHas = parsedHeader.has("kid");
        if (zHas || !allowKidAbsent) {
            if (!zHas && !allowKidAbsent) {
                throw new JwtInvalidException("missing kid in header");
            }
            if (kidFromKey.isPresent() && !k(parsedHeader, "kid").equals(kidFromKey.get())) {
                throw new JwtInvalidException("invalid kid in header");
            }
        }
    }

    static void s(String expectedAlgorithm, Optional<String> tinkKid, Optional<String> customKid, JsonObject parsedHeader) throws JwtInvalidException, InvalidAlgorithmParameterException {
        q(expectedAlgorithm);
        String strK = k(parsedHeader, "alg");
        if (!strK.equals(expectedAlgorithm)) {
            throw new InvalidAlgorithmParameterException(String.format("invalid algorithm; expected %s, got %s", expectedAlgorithm, strK));
        }
        if (parsedHeader.has("crit")) {
            throw new JwtInvalidException("all tokens with crit headers are rejected");
        }
        if (tinkKid.isPresent() && customKid.isPresent()) {
            throw new JwtInvalidException("custom_kid can only be set for RAW keys.");
        }
        boolean zHas = parsedHeader.has("kid");
        if (tinkKid.isPresent()) {
            if (!zHas) {
                throw new JwtInvalidException("missing kid in header");
            }
            t(tinkKid.get(), parsedHeader);
        }
        if (customKid.isPresent() && zHas) {
            t(customKid.get(), parsedHeader);
        }
    }

    private static void t(String expectedKid, JsonObject parsedHeader) throws JwtInvalidException {
        if (!k(parsedHeader, "kid").equals(expectedKid)) {
            throw new JwtInvalidException("invalid kid in header");
        }
    }

    static void u(byte[] data) throws JwtInvalidException {
        try {
            com.google.crypto.tink.internal.w0.f86055a.newDecoder().decode(ByteBuffer.wrap(data));
        } catch (CharacterCodingException e10) {
            throw new JwtInvalidException(e10.getMessage());
        }
    }
}