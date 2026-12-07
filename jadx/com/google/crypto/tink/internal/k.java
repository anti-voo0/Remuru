package com.google.crypto.tink.internal;

import androidx.camera.camera2.internal.q2;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.StringReader;
import java.math.BigDecimal;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: JsonParser.java */
/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f85972a = new b();

    /* JADX INFO: compiled from: JsonParser.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85973a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f85973a = iArr;
            try {
                iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85973a[JsonToken.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85973a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85973a[JsonToken.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f85973a[JsonToken.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f85973a[JsonToken.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: JsonParser.java */
    private static final class b extends TypeAdapter<JsonElement> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final int f85974a = 100;

        private b() {
        }

        private JsonElement readTerminal(JsonReader in, JsonToken peeked) throws IOException {
            int i10 = a.f85973a[peeked.ordinal()];
            if (i10 == 3) {
                String strNextString = in.nextString();
                if (k.b(strNextString)) {
                    return new JsonPrimitive(strNextString);
                }
                throw new IOException("illegal characters in string");
            }
            if (i10 == 4) {
                return new JsonPrimitive(new c(in.nextString()));
            }
            if (i10 == 5) {
                return new JsonPrimitive(Boolean.valueOf(in.nextBoolean()));
            }
            if (i10 == 6) {
                in.nextNull();
                return JsonNull.INSTANCE;
            }
            throw new IllegalStateException("Unexpected token: " + peeked);
        }

        @tb.h
        private JsonElement tryBeginNesting(JsonReader in, JsonToken peeked) throws IOException {
            int i10 = a.f85973a[peeked.ordinal()];
            if (i10 == 1) {
                in.beginArray();
                return new JsonArray();
            }
            if (i10 != 2) {
                return null;
            }
            in.beginObject();
            return new JsonObject();
        }

        @Override // com.google.gson.TypeAdapter
        public /* bridge */ /* synthetic */ void write(JsonWriter out, JsonElement value) throws IOException {
            write2(out, value);
            throw null;
        }

        b(a aVar) {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public JsonElement read2(JsonReader in) throws IOException {
            String strNextName;
            JsonToken jsonTokenPeek = in.peek();
            JsonElement jsonElementTryBeginNesting = tryBeginNesting(in, jsonTokenPeek);
            if (jsonElementTryBeginNesting == null) {
                return readTerminal(in, jsonTokenPeek);
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            while (true) {
                if (in.hasNext()) {
                    if (jsonElementTryBeginNesting instanceof JsonObject) {
                        strNextName = in.nextName();
                        if (!k.b(strNextName)) {
                            throw new IOException("illegal characters in string");
                        }
                    } else {
                        strNextName = null;
                    }
                    JsonToken jsonTokenPeek2 = in.peek();
                    JsonElement jsonElementTryBeginNesting2 = tryBeginNesting(in, jsonTokenPeek2);
                    boolean z10 = jsonElementTryBeginNesting2 != null;
                    if (jsonElementTryBeginNesting2 == null) {
                        jsonElementTryBeginNesting2 = readTerminal(in, jsonTokenPeek2);
                    }
                    if (jsonElementTryBeginNesting instanceof JsonArray) {
                        ((JsonArray) jsonElementTryBeginNesting).add(jsonElementTryBeginNesting2);
                    } else {
                        JsonObject jsonObject = (JsonObject) jsonElementTryBeginNesting;
                        if (jsonObject.has(strNextName)) {
                            throw new IOException(q2.a("duplicate key: ", strNextName));
                        }
                        jsonObject.add(strNextName, jsonElementTryBeginNesting2);
                    }
                    if (z10) {
                        arrayDeque.addLast(jsonElementTryBeginNesting);
                        if (arrayDeque.size() > 100) {
                            throw new IOException("too many recursions");
                        }
                        jsonElementTryBeginNesting = jsonElementTryBeginNesting2;
                    } else {
                        continue;
                    }
                } else {
                    if (jsonElementTryBeginNesting instanceof JsonArray) {
                        in.endArray();
                    } else {
                        in.endObject();
                    }
                    if (arrayDeque.isEmpty()) {
                        return jsonElementTryBeginNesting;
                    }
                    jsonElementTryBeginNesting = (JsonElement) arrayDeque.removeLast();
                }
            }
        }

        /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
        public void write2(JsonWriter out, JsonElement value) {
            throw new UnsupportedOperationException("write is not supported");
        }
    }

    /* JADX INFO: compiled from: JsonParser.java */
    private static final class c extends Number {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85975a;

        public c(String value) {
            this.f85975a = value;
        }

        private void a(ObjectInputStream in) throws NotSerializableException {
            throw new NotSerializableException("serialization is not supported");
        }

        private Object b() throws NotSerializableException {
            throw new NotSerializableException("serialization is not supported");
        }

        @Override // java.lang.Number
        public double doubleValue() {
            return Double.parseDouble(this.f85975a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return this.f85975a.equals(((c) obj).f85975a);
            }
            return false;
        }

        @Override // java.lang.Number
        public float floatValue() {
            return Float.parseFloat(this.f85975a);
        }

        public int hashCode() {
            return this.f85975a.hashCode();
        }

        @Override // java.lang.Number
        public int intValue() {
            try {
                try {
                    return Integer.parseInt(this.f85975a);
                } catch (NumberFormatException unused) {
                    return (int) Long.parseLong(this.f85975a);
                }
            } catch (NumberFormatException unused2) {
                return new BigDecimal(this.f85975a).intValue();
            }
        }

        @Override // java.lang.Number
        public long longValue() {
            try {
                return Long.parseLong(this.f85975a);
            } catch (NumberFormatException unused) {
                return new BigDecimal(this.f85975a).longValue();
            }
        }

        public String toString() {
            return this.f85975a;
        }
    }

    private k() {
    }

    public static long a(Number number) {
        if (number instanceof c) {
            return Long.parseLong(number.toString());
        }
        throw new IllegalArgumentException("does not contain a parsed number.");
    }

    public static boolean b(String s10) {
        int length = s10.length();
        int i10 = 0;
        while (i10 != length) {
            char cCharAt = s10.charAt(i10);
            int i11 = i10 + 1;
            if (!Character.isSurrogate(cCharAt)) {
                i10 = i11;
            } else {
                if (Character.isLowSurrogate(cCharAt) || i11 == length || !Character.isLowSurrogate(s10.charAt(i11))) {
                    return false;
                }
                i10 += 2;
            }
        }
        return true;
    }

    public static JsonElement c(String json) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(json));
            jsonReader.setLenient(false);
            return f85972a.read2(jsonReader);
        } catch (NumberFormatException e10) {
            throw new IOException(e10);
        }
    }
}