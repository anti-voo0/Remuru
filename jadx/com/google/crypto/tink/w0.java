package com.google.crypto.tink;

import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.q5;
import com.google.crypto.tink.proto.r5;
import com.google.crypto.tink.proto.v2;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.util.Iterator;

/* JADX INFO: compiled from: JsonKeysetWriter.java */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class w0 implements i1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Charset f88059b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f88060a;

    private w0(OutputStream stream) {
        this.f88060a = stream;
    }

    private JsonObject c(v2 keyset) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("encryptedKeyset", com.google.crypto.tink.subtle.g.e(keyset.i4().v0()));
        jsonObject.add("keysetInfo", h(keyset.V3()));
        return jsonObject;
    }

    private JsonObject d(j5 keyData) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("typeUrl", keyData.r());
        jsonObject.addProperty("value", com.google.crypto.tink.subtle.g.e(keyData.getValue().v0()));
        jsonObject.addProperty("keyMaterialType", keyData.h6().name());
        return jsonObject;
    }

    private JsonObject e(q5.c key) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("keyData", d(key.w7()));
        jsonObject.addProperty("status", key.getStatus().name());
        jsonObject.addProperty("keyId", Long.valueOf(((long) key.E1()) & 4294967295L));
        jsonObject.addProperty("outputPrefixType", key.e0().name());
        return jsonObject;
    }

    private JsonObject f(q5 keyset) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("primaryKeyId", Long.valueOf(((long) keyset.h2()) & 4294967295L));
        JsonArray jsonArray = new JsonArray();
        Iterator it = keyset.b7().iterator();
        while (it.hasNext()) {
            jsonArray.add(e((q5.c) it.next()));
        }
        jsonObject.add("key", jsonArray);
        return jsonObject;
    }

    private JsonObject g(r5.c keyInfo) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("typeUrl", keyInfo.r());
        jsonObject.addProperty("status", keyInfo.getStatus().name());
        jsonObject.addProperty("keyId", Long.valueOf(((long) keyInfo.E1()) & 4294967295L));
        jsonObject.addProperty("outputPrefixType", keyInfo.e0().name());
        return jsonObject;
    }

    private JsonObject h(r5 keysetInfo) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("primaryKeyId", Long.valueOf(((long) keysetInfo.h2()) & 4294967295L));
        JsonArray jsonArray = new JsonArray();
        Iterator<r5.c> it = keysetInfo.H7().iterator();
        while (it.hasNext()) {
            jsonArray.add(g(it.next()));
        }
        jsonObject.add("keyInfo", jsonArray);
        return jsonObject;
    }

    private long i(int x10) {
        return ((long) x10) & 4294967295L;
    }

    @y5.l(imports = {"com.google.crypto.tink.JsonKeysetWriter", "java.io.FileOutputStream"}, replacement = "JsonKeysetWriter.withOutputStream(new FileOutputStream(file))")
    @Deprecated
    public static i1 j(File file) throws IOException {
        return new w0(new FileOutputStream(file));
    }

    public static i1 k(OutputStream stream) {
        return new w0(stream);
    }

    @y5.l(imports = {"com.google.crypto.tink.JsonKeysetWriter", "java.io.File", "java.io.FileOutputStream"}, replacement = "JsonKeysetWriter.withOutputStream(new FileOutputStream(new File(path)))")
    @Deprecated
    public static i1 l(String path) throws IOException {
        return new w0(new FileOutputStream(new File(path)));
    }

    @y5.l(imports = {"com.google.crypto.tink.JsonKeysetWriter", "java.io.FileOutputStream"}, replacement = "JsonKeysetWriter.withOutputStream(new FileOutputStream(path.toFile()))")
    @Deprecated
    public static i1 m(Path path) throws IOException {
        return new w0(new FileOutputStream(path.toFile()));
    }

    @Override // com.google.crypto.tink.i1
    public void a(q5 keyset) throws IOException {
        try {
            try {
                OutputStream outputStream = this.f88060a;
                String string = f(keyset).toString();
                Charset charset = f88059b;
                outputStream.write(string.getBytes(charset));
                this.f88060a.write(System.lineSeparator().getBytes(charset));
            } catch (JsonParseException e10) {
                throw new IOException(e10);
            }
        } finally {
            this.f88060a.close();
        }
    }

    @Override // com.google.crypto.tink.i1
    public void b(v2 keyset) throws IOException {
        OutputStream outputStream = this.f88060a;
        String string = c(keyset).toString();
        Charset charset = f88059b;
        outputStream.write(string.getBytes(charset));
        this.f88060a.write(System.lineSeparator().getBytes(charset));
        this.f88060a.close();
    }
}