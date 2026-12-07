package com.google.crypto.tink;

import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.l5;
import com.google.crypto.tink.proto.q5;
import com.google.crypto.tink.proto.r5;
import com.google.crypto.tink.proto.v2;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.file.Path;

/* JADX INFO: compiled from: JsonKeysetReader.java */
/* JADX INFO: loaded from: classes5.dex */
public final class v0 implements h1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Charset f88054c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f88055d = 4294967295L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f88056e = -2147483648L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f88057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f88058b = false;

    private v0(InputStream inputStream) {
        this.f88057a = inputStream;
    }

    private v2 b(JsonObject json) throws IOException {
        l(json);
        byte[] bArrJ = this.f88058b ? com.google.crypto.tink.subtle.g.j(json.get("encryptedKeyset").getAsString()) : com.google.crypto.tink.subtle.g.a(json.get("encryptedKeyset").getAsString());
        if (!json.has("keysetInfo")) {
            v2.b bVarZ9 = v2.Z9();
            bVarZ9.t9(com.google.crypto.tink.shaded.protobuf.u.w(bArrJ));
            return (v2) bVarZ9.build();
        }
        v2.b bVarZ92 = v2.Z9();
        bVarZ92.t9(com.google.crypto.tink.shaded.protobuf.u.w(bArrJ));
        bVarZ92.v9(k(json.getAsJsonObject("keysetInfo")));
        return (v2) bVarZ92.build();
    }

    private static int c(JsonElement element) throws IOException {
        if (!element.isJsonPrimitive()) {
            throw new IOException("invalid key id: not a JSON primitive");
        }
        if (!element.getAsJsonPrimitive().isNumber()) {
            throw new IOException("invalid key id: not a JSON number");
        }
        try {
            long jA = com.google.crypto.tink.internal.k.a(element.getAsJsonPrimitive().getAsNumber());
            if (jA > 4294967295L || jA < -2147483648L) {
                throw new IOException("invalid key id");
            }
            return (int) jA;
        } catch (NumberFormatException e10) {
            throw new IOException(e10);
        }
    }

    private static j5.c d(String type) {
        type.getClass();
        switch (type) {
            case "REMOTE":
                return j5.c.REMOTE;
            case "SYMMETRIC":
                return j5.c.SYMMETRIC;
            case "ASYMMETRIC_PRIVATE":
                return j5.c.ASYMMETRIC_PRIVATE;
            case "ASYMMETRIC_PUBLIC":
                return j5.c.ASYMMETRIC_PUBLIC;
            default:
                throw new JsonParseException("unknown key material type: ".concat(type));
        }
    }

    private static e6 e(String type) {
        type.getClass();
        switch (type) {
            case "LEGACY":
                return e6.LEGACY;
            case "RAW":
                return e6.RAW;
            case "TINK":
                return e6.TINK;
            case "CRUNCHY":
                return e6.CRUNCHY;
            default:
                throw new JsonParseException("unknown output prefix type: ".concat(type));
        }
    }

    private static l5 f(String status) {
        status.getClass();
        switch (status) {
            case "ENABLED":
                return l5.ENABLED;
            case "DESTROYED":
                return l5.DESTROYED;
            case "DISABLED":
                return l5.DISABLED;
            default:
                throw new JsonParseException("unknown status: ".concat(status));
        }
    }

    private j5 g(JsonObject json) {
        if (!json.has("typeUrl") || !json.has("value") || !json.has("keyMaterialType")) {
            throw new JsonParseException("invalid keyData");
        }
        byte[] bArrJ = this.f88058b ? com.google.crypto.tink.subtle.g.j(json.get("value").getAsString()) : com.google.crypto.tink.subtle.g.a(json.get("value").getAsString());
        j5.b bVarCa = j5.ca();
        bVarCa.v9(json.get("typeUrl").getAsString());
        bVarCa.x9(com.google.crypto.tink.shaded.protobuf.u.w(bArrJ));
        bVarCa.t9(d(json.get("keyMaterialType").getAsString()));
        return (j5) bVarCa.build();
    }

    private q5.c h(JsonObject json) throws IOException {
        if (!json.has("keyData") || !json.has("status") || !json.has("keyId") || !json.has("outputPrefixType")) {
            throw new JsonParseException("invalid key");
        }
        JsonElement jsonElement = json.get("keyData");
        if (!jsonElement.isJsonObject()) {
            throw new JsonParseException("invalid key: keyData must be an object");
        }
        q5.c.a aVarHa = q5.c.ha();
        aVarHa.A9(f(json.get("status").getAsString()));
        aVarHa.x9(c(json.get("keyId")));
        aVarHa.y9(e(json.get("outputPrefixType").getAsString()));
        aVarHa.w9(g(jsonElement.getAsJsonObject()));
        return (q5.c) aVarHa.build();
    }

    private static r5.c i(JsonObject json) throws IOException {
        r5.c.a aVarGa = r5.c.ga();
        aVarGa.x9(f(json.get("status").getAsString()));
        aVarGa.u9(c(json.get("keyId")));
        aVarGa.v9(e(json.get("outputPrefixType").getAsString()));
        aVarGa.z9(json.get("typeUrl").getAsString());
        return (r5.c) aVarGa.build();
    }

    private q5 j(JsonObject json) throws IOException {
        if (!json.has("key")) {
            throw new JsonParseException("invalid keyset: no key");
        }
        JsonElement jsonElement = json.get("key");
        if (!jsonElement.isJsonArray()) {
            throw new JsonParseException("invalid keyset: key must be an array");
        }
        JsonArray asJsonArray = jsonElement.getAsJsonArray();
        if (asJsonArray.size() == 0) {
            throw new JsonParseException("invalid keyset: key is empty");
        }
        q5.b bVarHa = q5.ha();
        if (json.has("primaryKeyId")) {
            bVarHa.A9(c(json.get("primaryKeyId")));
        }
        for (int i10 = 0; i10 < asJsonArray.size(); i10++) {
            bVarHa.u9(h(asJsonArray.get(i10).getAsJsonObject()));
        }
        return (q5) bVarHa.build();
    }

    private static r5 k(JsonObject json) throws IOException {
        r5.b bVarHa = r5.ha();
        if (json.has("primaryKeyId")) {
            bVarHa.A9(c(json.get("primaryKeyId")));
        }
        if (json.has("keyInfo")) {
            JsonArray asJsonArray = json.getAsJsonArray("keyInfo");
            for (int i10 = 0; i10 < asJsonArray.size(); i10++) {
                bVarHa.u9(i(asJsonArray.get(i10).getAsJsonObject()));
            }
        }
        return (r5) bVarHa.build();
    }

    private static void l(JsonObject json) {
        if (!json.has("encryptedKeyset")) {
            throw new JsonParseException("invalid encrypted keyset");
        }
    }

    @Deprecated
    public static v0 m(final byte[] bytes) {
        return new v0(new ByteArrayInputStream(bytes));
    }

    @y5.l(imports = {"com.google.crypto.tink.JsonKeysetReader", "java.io.FileInputStream"}, replacement = "JsonKeysetReader.withInputStream(new FileInputStream(file))")
    @Deprecated
    public static v0 n(File file) throws IOException {
        return new v0(new FileInputStream(file));
    }

    public static v0 o(InputStream input) throws IOException {
        return new v0(input);
    }

    @y5.l(imports = {"com.google.crypto.tink.JsonKeysetReader"}, replacement = "JsonKeysetReader.withString(input.toString())")
    @Deprecated
    public static v0 p(Object input) {
        return s(input.toString());
    }

    @y5.l(imports = {"com.google.crypto.tink.JsonKeysetReader", "java.io.File", "java.io.FileInputStream"}, replacement = "JsonKeysetReader.withInputStream(new FileInputStream(new File(path)))")
    @Deprecated
    public static v0 q(String path) throws IOException {
        return new v0(new FileInputStream(new File(path)));
    }

    @y5.l(imports = {"com.google.crypto.tink.JsonKeysetReader", "java.io.FileInputStream"}, replacement = "JsonKeysetReader.withInputStream(new FileInputStream(path.toFile()))")
    @Deprecated
    public static v0 r(Path path) throws IOException {
        return new v0(new FileInputStream(path.toFile()));
    }

    public static v0 s(String input) {
        return new v0(new ByteArrayInputStream(input.getBytes(f88054c)));
    }

    @Override // com.google.crypto.tink.h1
    public v2 a() throws IOException {
        try {
            try {
                return b(com.google.crypto.tink.internal.k.c(new String(b2.c(this.f88057a), f88054c)).getAsJsonObject());
            } finally {
                InputStream inputStream = this.f88057a;
                if (inputStream != null) {
                    inputStream.close();
                }
            }
        } catch (JsonParseException | IllegalStateException e10) {
            throw new IOException(e10);
        }
    }

    @Override // com.google.crypto.tink.h1
    public q5 read() throws IOException {
        try {
            try {
                return j(com.google.crypto.tink.internal.k.c(new String(b2.c(this.f88057a), f88054c)).getAsJsonObject());
            } finally {
                InputStream inputStream = this.f88057a;
                if (inputStream != null) {
                    inputStream.close();
                }
            }
        } catch (JsonParseException | IllegalStateException e10) {
            throw new IOException(e10);
        }
    }

    @y5.a
    public v0 t() {
        this.f88058b = true;
        return this;
    }
}