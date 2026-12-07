package com.google.crypto.tink.jwt;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.IOException;

/* JADX INFO: compiled from: JsonUtil.java */
/* JADX INFO: loaded from: classes5.dex */
final class a {
    private a() {
    }

    static boolean a(String s10) {
        return com.google.crypto.tink.internal.k.b(s10);
    }

    static JsonObject b(String jsonString) throws JwtInvalidException {
        try {
            return com.google.crypto.tink.internal.k.c(jsonString).getAsJsonObject();
        } catch (JsonParseException | IOException | IllegalStateException e10) {
            throw new JwtInvalidException("invalid JSON: " + e10);
        }
    }

    static JsonArray c(String jsonString) throws JwtInvalidException {
        try {
            return com.google.crypto.tink.internal.k.c(jsonString).getAsJsonArray();
        } catch (JsonParseException | IOException | IllegalStateException e10) {
            throw new JwtInvalidException("invalid JSON: " + e10);
        }
    }
}