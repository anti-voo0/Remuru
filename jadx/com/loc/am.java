package com.loc;

import android.content.Context;
import android.text.TextUtils;
import com.loc.p;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NetReuestParam.java */
/* JADX INFO: loaded from: classes5.dex */
public final class am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f91553a = y.c("SRFZHZUVZT3BOa0ZiemZRQQ");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f91554b = y.c("FbGJzX3Nkaw");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f91555c = y.c("SWjJuYVh2eEMwSzVmNklFSmh0UXpVb2xtOVM4eU9Ua3E");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f91556d = y.c("FQU5EU0RLMTA");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f91557e = y.c("FMTAw");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f91558f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f91559g = "";

    public static p.a a() {
        return new p.a() { // from class: com.loc.am.1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private am f91560a = new am();

            @Override // com.loc.p.a
            public final bu a(byte[] bArr, Map<String, String> map) {
                return new bo(bArr, map);
            }

            @Override // com.loc.p.a
            public final Map<String, String> b() {
                return this.f91560a.b();
            }

            @Override // com.loc.p.a
            public final String a() {
                return am.c();
            }

            @Override // com.loc.p.a
            public final String a(Context context, String str) {
                return am.a(context, str);
            }

            @Override // com.loc.p.a
            public final String a(String str, String str2, String str3, String str4) {
                return this.f91560a.a(str, str2, str3, str4);
            }
        };
    }

    public static String c() {
        return an.a();
    }

    private String d() {
        if (!TextUtils.isEmpty(this.f91559g)) {
            return this.f91559g;
        }
        String strA = q.a("TUpJaVFGNk5LXHtSX1ZwQlRiV1VVZmtYWU1haV1hYWHCiXJtZcKLdmp8wpFewo1/wphwwoFzZmR8aWp6X2k6XsKDwoF+WGbChGdAScKLwoVXfmNxYEvCjcKLSG7CjGNvwoZtVFZ7WMKXYMKfwo5dZcKHfzZXUG85X0hNOVJrb2U8ZlJGW8KCe8KOV8KQWllrcGrCjcKIT25lUHPCicKGVsKKeG5fwp56XsKbc8KJbUVYR0pqU09gfE5/WT5YeHNAwoDCh1Z4V8KQT3JQYmxQbcKYwpFxdG/Ci3rCmMKQwop+YVbCmWFxwpxBdW07Zjp/ODlAbcKEY1pQwoJowohbV1VmV1laWmtcYGbClXfCk2NvesKdwohdWFnCol/CjWTCmMKicG1ENnAvPFtpcXtfclhfXsKAwolgRWNbS29OwpFafV3CkMKLTcKCwolrU3DCmGnCmX9wdsKPcXDCg3LCnFpGcDVTeTxNWW07bXJePVRfQn3ChGNraFhbwpNcwpXChMKNaFVjeVF8wojChm9YbmvChGDCmHvChGVQWjo0Z3o9djleOztWcVxSfWE9woLChkZdcGTCgVzCjMKUVE12wpV5bcKVwprCnntZworCgsKfwpHCksKnwpHClURURW9YaDtwXU1bck5YX3hSVFZUYlxKWFlua1xeYm9jU8KDa3ZrwpZ5am9Za3jCknR3fA");
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < strA.length(); i10++) {
            stringBuffer.append((char) (strA.charAt(i10) - (i10 % 48)));
        }
        String string = stringBuffer.toString();
        StringBuffer stringBuffer2 = new StringBuffer();
        for (int i11 = 0; i11 < string.length() / 2; i11++) {
            stringBuffer2.append((char) ((string.charAt((string.length() - 1) - i11) + string.charAt(i11)) / 2));
        }
        String string2 = stringBuffer2.toString();
        this.f91559g = string2;
        return string2;
    }

    public final synchronized Map<String, String> b() {
        if (f91558f) {
            return null;
        }
        f91558f = true;
        HashMap map = new HashMap();
        map.put(y.c("FZW50"), y.c("FMg"));
        StringBuilder sb2 = new StringBuilder();
        sb2.append(y.c("SY2hhbm5lbD0"));
        String str = f91554b;
        sb2.append(str);
        sb2.append(y.c("SJmRpdj0"));
        String str2 = f91556d;
        sb2.append(str2);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(str2);
        stringBuffer.append(y.c("FQA"));
        stringBuffer.append(f91555c);
        String strA = ap.a(stringBuffer.toString());
        sb2.append(y.c("FJnNpZ249"));
        sb2.append(strA.toUpperCase(Locale.US));
        sb2.append(y.c("SJm91dHB1dD1qc29u") + "\u0000");
        map.put(y.c("FaW4"), ak.a(bl.a(sb2.toString().getBytes(), f91553a.getBytes())));
        map.put(y.c("Sa2V5dA"), f91557e);
        return map;
    }

    public static String a(Context context, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt(y.c("UY29kZQ")) != 1) {
                return "";
            }
            String strOptString = new JSONObject(jSONObject.optString(y.c("FZGF0YQ"))).optString(y.c("FYWRpdQ"));
            if (TextUtils.isEmpty(strOptString)) {
                return "";
            }
            an.a(strOptString);
            ai.a(context).a(strOptString);
            return strOptString;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public final String a(String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(y.c("LdGlk"), str);
            jSONObject.put(y.c("FZGl1"), str2);
            jSONObject.put(y.c("AZGl1Mg"), str3);
            jSONObject.put(y.c("EZGl1Mw"), str4);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        String string = jSONObject.toString();
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        String strA = ap.a();
        if (!TextUtils.isEmpty(strA)) {
            String strA2 = ak.a(bl.a((string + "\u0000").getBytes(), strA.getBytes()));
            if (!TextUtils.isEmpty(strA2)) {
                try {
                    return y.c("Fa2V5PQ") + URLEncoder.encode(ak.a(ao.a(strA.getBytes("utf-8"), ao.a(d())))) + y.c("SJmRhdGE9") + URLEncoder.encode(strA2);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
        return null;
    }
}