package androidx.media3.exoplayer.upstream.contentsteering;

import android.net.Uri;
import android.util.JsonReader;
import android.util.JsonToken;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.upstream.contentsteering.a;
import androidx.media3.exoplayer.upstream.p;
import com.google.common.collect.k6;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: SteeringManifestParser.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class d implements p.a<androidx.media3.exoplayer.upstream.contentsteering.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f54120a = "VERSION";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f54121b = "TTL";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f54122c = "RELOAD-URI";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f54123d = "PATHWAY-PRIORITY";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f54124e = "PATHWAY-CLONES";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f54125f = "BASE-ID";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f54126g = "ID";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f54127h = "URI-REPLACEMENT";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f54128i = "HOST";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f54129j = "PARAMS";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f54130k = "PER-VARIANT-URIS";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f54131l = "PER-RENDITION-URIS";

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SteeringManifestParser.java */
    interface a<T> {
        T a(String str);
    }

    public static /* synthetic */ String b(String str) {
        return str;
    }

    private static <T> void d(JsonReader jsonReader, a<T> aVar, Map<String, T> map) throws IOException {
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                map.put(strNextName, aVar.a(jsonReader.nextString()));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
    }

    private static a.C0451a e(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        String strNextString = null;
        String strNextString2 = null;
        a.b bVarH = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("BASE-ID") && jsonReader.peek().equals(JsonToken.STRING)) {
                strNextString = jsonReader.nextString();
            } else if (strNextName.equals("ID") && jsonReader.peek().equals(JsonToken.STRING)) {
                strNextString2 = jsonReader.nextString();
            } else if (strNextName.equals("URI-REPLACEMENT") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                bVarH = h(jsonReader);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (strNextString == null) {
            throw ParserException.d("BASE-ID field is missing in a PATHWAY-CLONE object", null);
        }
        if (strNextString2 == null) {
            throw ParserException.d("ID field is missing in a PATHWAY-CLONE object", null);
        }
        if (bVarH != null) {
            return new a.C0451a(strNextString, strNextString2, bVarH);
        }
        throw ParserException.d("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object", null);
    }

    private static void f(JsonReader jsonReader, k6.a<a.C0451a> aVar) throws IOException {
        jsonReader.beginArray();
        boolean z10 = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                aVar.j(e(jsonReader));
                z10 = true;
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!z10) {
            throw ParserException.d("The PATHWAY-CLONES array is present but empty", null);
        }
    }

    private static void g(JsonReader jsonReader, k6.a<String> aVar) throws IOException {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String strNextString = jsonReader.nextString();
                if (!hashSet.add(strNextString)) {
                    throw ParserException.d("The pathway ID (" + strNextString + ") appears more than once in the PATHWAY-PRIORITY array", null);
                }
                aVar.j(strNextString);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (hashSet.isEmpty()) {
            throw ParserException.d("The PATHWAY-PRIORITY array is present but empty", null);
        }
    }

    private static a.b h(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        String strNextString = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("HOST") && jsonReader.peek().equals(JsonToken.STRING)) {
                strNextString = jsonReader.nextString();
                if (strNextString.isEmpty()) {
                    throw ParserException.d("The HOST string is present but empty", null);
                }
            } else if (strNextName.equals("PARAMS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                d(jsonReader, new b(), map);
            } else if (strNextName.equals("PER-VARIANT-URIS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                d(jsonReader, new c(), map2);
            } else if (strNextName.equals("PER-RENDITION-URIS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                d(jsonReader, new c(), map3);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return new a.b(strNextString, map, map2, map3);
    }

    @Override // androidx.media3.exoplayer.upstream.p.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public androidx.media3.exoplayer.upstream.contentsteering.a a(Uri uri, InputStream inputStream) throws IOException {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream));
        try {
            if (!jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                throw ParserException.d("Steering manifest JSON should be an object at root", null);
            }
            k6.a aVar = new k6.a();
            k6.a aVar2 = new k6.a();
            jsonReader.beginObject();
            Uri uri2 = null;
            int iNextInt = 1;
            long jNextInt = -9223372036854775807L;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (strNextName.equals("VERSION") && jsonReader.peek().equals(JsonToken.NUMBER)) {
                    iNextInt = jsonReader.nextInt();
                } else if (strNextName.equals("TTL") && jsonReader.peek().equals(JsonToken.NUMBER)) {
                    jNextInt = ((long) jsonReader.nextInt()) * 1000;
                } else if (strNextName.equals("RELOAD-URI") && jsonReader.peek().equals(JsonToken.STRING)) {
                    uri2 = Uri.parse(jsonReader.nextString());
                } else if (strNextName.equals("PATHWAY-PRIORITY") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                    g(jsonReader, aVar);
                } else if (strNextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                    f(jsonReader, aVar2);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            k6 k6VarE = aVar.e();
            if (k6VarE.isEmpty()) {
                throw ParserException.d("PATHWAY-PRIORITY field is missing", null);
            }
            androidx.media3.exoplayer.upstream.contentsteering.a aVar3 = new androidx.media3.exoplayer.upstream.contentsteering.a(iNextInt, jNextInt, uri2, k6VarE, aVar2.e());
            jsonReader.close();
            return aVar3;
        } catch (Throwable th) {
            try {
                jsonReader.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }
}