package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbtt {
    private static final Logger zza = Logger.getLogger(zzbtt.class.getName());

    private zzbtt() {
    }

    public static Object zza(String str) throws IOException {
        JsonReader jsonReader = new JsonReader(new StringReader(str));
        try {
            Object objZzb = zzb(jsonReader);
            try {
                jsonReader.close();
                return objZzb;
            } catch (IOException e10) {
                zza.logp(Level.WARNING, "io.grpc.internal.JsonParser", "parse", "Failed to close", (Throwable) e10);
                return objZzb;
            }
        } finally {
        }
    }

    private static Object zzb(JsonReader jsonReader) throws IOException {
        j0.h0(jsonReader.hasNext(), "unexpected end of JSON");
        switch (zzbts.zza[jsonReader.peek().ordinal()]) {
            case 1:
                jsonReader.beginArray();
                ArrayList arrayList = new ArrayList();
                while (jsonReader.hasNext()) {
                    arrayList.add(zzb(jsonReader));
                }
                j0.h0(jsonReader.peek() == JsonToken.END_ARRAY, "Bad token: ".concat(String.valueOf(jsonReader.getPath())));
                jsonReader.endArray();
                return Collections.unmodifiableList(arrayList);
            case 2:
                jsonReader.beginObject();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    j0.u(!linkedHashMap.containsKey(strNextName), "Duplicate key found: %s", strNextName);
                    linkedHashMap.put(strNextName, zzb(jsonReader));
                }
                j0.h0(jsonReader.peek() == JsonToken.END_OBJECT, "Bad token: ".concat(String.valueOf(jsonReader.getPath())));
                jsonReader.endObject();
                return Collections.unmodifiableMap(linkedHashMap);
            case 3:
                return jsonReader.nextString();
            case 4:
                return Double.valueOf(jsonReader.nextDouble());
            case 5:
                return Boolean.valueOf(jsonReader.nextBoolean());
            case 6:
                jsonReader.nextNull();
                return null;
            default:
                throw new IllegalStateException("Bad token: ".concat(String.valueOf(jsonReader.getPath())));
        }
    }
}