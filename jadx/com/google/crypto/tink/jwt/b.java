package com.google.crypto.tink.jwt;

import com.google.crypto.tink.f1;
import com.google.crypto.tink.jwt.a1;
import com.google.crypto.tink.jwt.c;
import com.google.crypto.tink.jwt.g1;
import com.google.crypto.tink.jwt.l;
import com.google.crypto.tink.jwt.p1;
import com.google.crypto.tink.jwt.r0;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import java.util.Optional;

/* JADX INFO: compiled from: JwkSetConverter.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    private b() {
    }

    private static byte[] a(BigInteger n10) {
        return n10.equals(BigInteger.ZERO) ? new byte[]{0} : com.google.crypto.tink.internal.a.d(n10);
    }

    @com.google.crypto.tink.a
    private static JsonObject b(l key) throws GeneralSecurityException {
        String str;
        String str2;
        int i10;
        c.b bVarD = key.g().d();
        if (bVarD.equals(c.b.f86078c)) {
            str = "ES256";
            str2 = "P-256";
            i10 = 32;
        } else if (bVarD.equals(c.b.f86079d)) {
            str = "ES384";
            str2 = "P-384";
            i10 = 48;
        } else {
            if (!bVarD.equals(c.b.f86080e)) {
                throw new GeneralSecurityException("unknown algorithm");
            }
            str = "ES512";
            str2 = "P-521";
            i10 = 66;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("kty", "EC");
        jsonObject.addProperty("crv", str2);
        BigInteger affineX = key.i().getAffineX();
        BigInteger affineY = key.i().getAffineY();
        jsonObject.addProperty("x", com.google.crypto.tink.subtle.g.k(com.google.crypto.tink.internal.a.c(affineX, i10)));
        jsonObject.addProperty("y", com.google.crypto.tink.subtle.g.h(com.google.crypto.tink.internal.a.c(affineY, i10), 11));
        jsonObject.addProperty("use", "sig");
        jsonObject.addProperty("alg", str);
        JsonArray jsonArray = new JsonArray();
        jsonArray.add("verify");
        jsonObject.add("key_ops", jsonArray);
        Optional<String> optionalD = key.d();
        if (optionalD.isPresent()) {
            jsonObject.addProperty("kid", optionalD.get());
        }
        return jsonObject;
    }

    @com.google.crypto.tink.a
    private static JsonObject c(a1 key) throws GeneralSecurityException {
        String strA = key.i().d().a();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("kty", "RSA");
        jsonObject.addProperty("n", com.google.crypto.tink.subtle.g.k(a(key.g())));
        jsonObject.addProperty("e", com.google.crypto.tink.subtle.g.h(a(key.i().g()), 11));
        jsonObject.addProperty("use", "sig");
        jsonObject.addProperty("alg", strA);
        JsonArray jsonArray = new JsonArray();
        jsonArray.add("verify");
        jsonObject.add("key_ops", jsonArray);
        Optional optionalD = key.d();
        if (optionalD.isPresent()) {
            jsonObject.addProperty("kid", (String) optionalD.get());
        }
        return jsonObject;
    }

    @com.google.crypto.tink.a
    private static JsonObject d(p1 key) throws GeneralSecurityException {
        String strA = key.i().d().a();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("kty", "RSA");
        jsonObject.addProperty("n", com.google.crypto.tink.subtle.g.k(a(key.g())));
        jsonObject.addProperty("e", com.google.crypto.tink.subtle.g.h(a(key.i().g()), 11));
        jsonObject.addProperty("use", "sig");
        jsonObject.addProperty("alg", strA);
        JsonArray jsonArray = new JsonArray();
        jsonArray.add("verify");
        jsonObject.add("key_ops", jsonArray);
        Optional<String> optionalD = key.d();
        if (optionalD.isPresent()) {
            jsonObject.addProperty("kid", optionalD.get());
        }
        return jsonObject;
    }

    @com.google.crypto.tink.a
    private static l e(JsonObject jsonKey) throws GeneralSecurityException {
        c.b bVar;
        String strK = k(jsonKey, "alg");
        strK.getClass();
        switch (strK) {
            case "ES256":
                h(jsonKey, "crv", "P-256");
                bVar = c.b.f86078c;
                break;
            case "ES384":
                h(jsonKey, "crv", "P-384");
                bVar = c.b.f86079d;
                break;
            case "ES512":
                h(jsonKey, "crv", "P-521");
                bVar = c.b.f86080e;
                break;
            default:
                throw new GeneralSecurityException("Unknown Ecdsa Algorithm: " + k(jsonKey, "alg"));
        }
        if (jsonKey.has("d")) {
            throw new UnsupportedOperationException("importing ECDSA private keys is not implemented");
        }
        h(jsonKey, "kty", "EC");
        o(jsonKey);
        n(jsonKey);
        ECPoint eCPoint = new ECPoint(new BigInteger(1, com.google.crypto.tink.subtle.g.j(k(jsonKey, "x"))), new BigInteger(1, com.google.crypto.tink.subtle.g.b(k(jsonKey, "y"), 11)));
        if (!jsonKey.has("kid")) {
            l.b bVarF = l.f();
            c.C0911c c0911cC = c.c();
            c0911cC.f86083a = Optional.of(c.d.f86086c);
            c0911cC.f86084b = Optional.of(bVar);
            bVarF.e(c0911cC.a());
            bVarF.f(eCPoint);
            return bVarF.a();
        }
        l.b bVarF2 = l.f();
        c.C0911c c0911cC2 = c.c();
        c0911cC2.f86083a = Optional.of(c.d.f86087d);
        c0911cC2.f86084b = Optional.of(bVar);
        bVarF2.e(c0911cC2.a());
        bVarF2.f(eCPoint);
        bVarF2.c(k(jsonKey, "kid"));
        return bVarF2.a();
    }

    @com.google.crypto.tink.a
    private static a1 f(JsonObject jsonKey) throws GeneralSecurityException {
        r0.b bVar;
        String strK = k(jsonKey, "alg");
        strK.getClass();
        switch (strK) {
            case "RS256":
                bVar = r0.b.f86230b;
                break;
            case "RS384":
                bVar = r0.b.f86231c;
                break;
            case "RS512":
                bVar = r0.b.f86232d;
                break;
            default:
                throw new GeneralSecurityException("Unknown Rsa Algorithm: " + k(jsonKey, "alg"));
        }
        if (jsonKey.has("p") || jsonKey.has("q") || jsonKey.has("dp") || jsonKey.has("dq") || jsonKey.has("d") || jsonKey.has("qi")) {
            throw new UnsupportedOperationException("importing RSA private keys is not implemented");
        }
        h(jsonKey, "kty", "RSA");
        o(jsonKey);
        n(jsonKey);
        BigInteger bigInteger = new BigInteger(1, com.google.crypto.tink.subtle.g.j(k(jsonKey, "e")));
        BigInteger bigInteger2 = new BigInteger(1, com.google.crypto.tink.subtle.g.b(k(jsonKey, "n"), 11));
        if (!jsonKey.has("kid")) {
            a1.b bVarF = a1.f();
            r0.c cVarC = r0.c();
            cVarC.d(bigInteger2.bitLength());
            cVarC.f86237b = Optional.of(bigInteger);
            cVarC.f86239d = Optional.of(bVar);
            cVarC.f86238c = Optional.of(r0.d.f86241c);
            bVarF.f(cVarC.a());
            bVarF.e(bigInteger2);
            return bVarF.a();
        }
        a1.b bVarF2 = a1.f();
        r0.c cVarC2 = r0.c();
        cVarC2.d(bigInteger2.bitLength());
        cVarC2.f86237b = Optional.of(bigInteger);
        cVarC2.f86239d = Optional.of(bVar);
        cVarC2.f86238c = Optional.of(r0.d.f86242d);
        bVarF2.f(cVarC2.a());
        bVarF2.e(bigInteger2);
        bVarF2.c(k(jsonKey, "kid"));
        return bVarF2.a();
    }

    @com.google.crypto.tink.a
    private static p1 g(JsonObject jsonKey) throws GeneralSecurityException {
        g1.b bVar;
        String strK = k(jsonKey, "alg");
        strK.getClass();
        switch (strK) {
            case "PS256":
                bVar = g1.b.f86115b;
                break;
            case "PS384":
                bVar = g1.b.f86116c;
                break;
            case "PS512":
                bVar = g1.b.f86117d;
                break;
            default:
                throw new GeneralSecurityException("Unknown Rsa Algorithm: " + k(jsonKey, "alg"));
        }
        if (jsonKey.has("p") || jsonKey.has("q") || jsonKey.has("dq") || jsonKey.has("dq") || jsonKey.has("d") || jsonKey.has("qi")) {
            throw new UnsupportedOperationException("importing RSA private keys is not implemented");
        }
        h(jsonKey, "kty", "RSA");
        o(jsonKey);
        n(jsonKey);
        BigInteger bigInteger = new BigInteger(1, com.google.crypto.tink.subtle.g.j(k(jsonKey, "e")));
        BigInteger bigInteger2 = new BigInteger(1, com.google.crypto.tink.subtle.g.b(k(jsonKey, "n"), 11));
        if (!jsonKey.has("kid")) {
            p1.b bVarF = p1.f();
            g1.c cVarC = g1.c();
            cVarC.d(bigInteger2.bitLength());
            cVarC.f86122b = Optional.of(bigInteger);
            cVarC.f86124d = Optional.of(bVar);
            cVarC.f86123c = Optional.of(g1.d.f86126c);
            bVarF.f(cVarC.a());
            bVarF.e(bigInteger2);
            return bVarF.a();
        }
        p1.b bVarF2 = p1.f();
        g1.c cVarC2 = g1.c();
        cVarC2.d(bigInteger2.bitLength());
        cVarC2.f86122b = Optional.of(bigInteger);
        cVarC2.f86124d = Optional.of(bVar);
        cVarC2.f86123c = Optional.of(g1.d.f86127d);
        bVarF2.f(cVarC2.a());
        bVarF2.e(bigInteger2);
        bVarF2.c(k(jsonKey, "kid"));
        return bVarF2.a();
    }

    private static void h(JsonObject obj, String name, String expectedValue) throws GeneralSecurityException {
        String strK = k(obj, name);
        if (!strK.equals(expectedValue)) {
            throw new GeneralSecurityException(androidx.camera.core.impl.utils.m.a("unexpected ", name, " value: ", strK));
        }
    }

    @y5.l(imports = {"com.google.crypto.tink.jwt.JwkSetConverter"}, replacement = "JwkSetConverter.fromPublicKeysetHandle(handle)")
    @Deprecated
    public static String i(com.google.crypto.tink.f1 handle, com.google.crypto.tink.tinkkey.a keyAccess) throws GeneralSecurityException, IOException {
        return j(handle);
    }

    public static String j(com.google.crypto.tink.f1 handle) throws GeneralSecurityException, IOException {
        com.google.crypto.tink.f1 f1VarD = com.google.crypto.tink.f1.I(handle).d();
        JsonArray jsonArray = new JsonArray();
        for (int i10 = 0; i10 < f1VarD.size(); i10++) {
            f1.c cVarA = f1VarD.a(i10);
            if (cVarA.getStatus() == com.google.crypto.tink.a1.f85207b) {
                com.google.crypto.tink.x0 key = cVarA.getKey();
                if (key instanceof l) {
                    jsonArray.add(b((l) key));
                } else if (key instanceof a1) {
                    jsonArray.add(c((a1) key));
                } else {
                    if (!(key instanceof p1)) {
                        throw new GeneralSecurityException("unsupported key with parameters " + key.c());
                    }
                    jsonArray.add(d((p1) key));
                }
            }
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("keys", jsonArray);
        return jsonObject.toString();
    }

    private static String k(JsonObject obj, String name) throws GeneralSecurityException {
        if (!obj.has(name)) {
            throw new GeneralSecurityException(androidx.camera.core.k.a(name, " not found"));
        }
        if (obj.get(name).isJsonPrimitive() && obj.get(name).getAsJsonPrimitive().isString()) {
            return obj.get(name).getAsString();
        }
        throw new GeneralSecurityException(androidx.camera.core.k.a(name, " is not a string"));
    }

    @y5.l(imports = {"com.google.crypto.tink.jwt.JwkSetConverter"}, replacement = "JwkSetConverter.toPublicKeysetHandle(jwkSet)")
    @Deprecated
    public static com.google.crypto.tink.f1 l(String jwkSet, com.google.crypto.tink.tinkkey.a keyAccess) throws GeneralSecurityException, IOException {
        return m(jwkSet);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007e A[SYNTHETIC] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Unknown Source)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static com.google.crypto.tink.f1 m(java.lang.String r8) throws java.io.IOException, java.security.GeneralSecurityException {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.jwt.b.m(java.lang.String):com.google.crypto.tink.f1");
    }

    private static void n(JsonObject jsonKey) throws GeneralSecurityException {
        if (jsonKey.has("key_ops")) {
            if (!jsonKey.get("key_ops").isJsonArray()) {
                throw new GeneralSecurityException("key_ops is not an array");
            }
            JsonArray asJsonArray = jsonKey.get("key_ops").getAsJsonArray();
            if (asJsonArray.size() != 1) {
                throw new GeneralSecurityException("key_ops must contain exactly one element");
            }
            if (!asJsonArray.get(0).isJsonPrimitive() || !asJsonArray.get(0).getAsJsonPrimitive().isString()) {
                throw new GeneralSecurityException("key_ops is not a string");
            }
            if (asJsonArray.get(0).getAsString().equals("verify")) {
                return;
            }
            throw new GeneralSecurityException("unexpected keyOps value: " + asJsonArray.get(0).getAsString());
        }
    }

    private static void o(JsonObject jsonKey) throws GeneralSecurityException {
        if (jsonKey.has("use")) {
            h(jsonKey, "use", "sig");
        }
    }
}