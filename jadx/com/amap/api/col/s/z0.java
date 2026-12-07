package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.col.s.o0;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NetReuestParam.java */
/* JADX INFO: loaded from: classes3.dex */
public final class z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f71636b = u0.u("SRFZHZUVZT3BOa0ZiemZRQQ");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f71637c = u0.u("FbGJzX3Nkaw");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f71638d = u0.u("SWjJuYVh2eEMwSzVmNklFSmh0UXpVb2xtOVM4eU9Ua3E");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f71639e = u0.u("FQU5EU0RLMTA");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f71640f = u0.u("FMTAw");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f71641g = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f71642a = "";

    /* JADX INFO: compiled from: NetReuestParam.java */
    static class a implements o0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private z0 f71643a = new z0();

        a() {
        }

        @Override // com.amap.api.col.s.o0.c
        public final b2 a(byte[] bArr, Map<String, String> map) {
            return new u1(bArr, map);
        }

        @Override // com.amap.api.col.s.o0.c
        public final Map<String, String> b() {
            return this.f71643a.d();
        }

        @Override // com.amap.api.col.s.o0.c
        public final String a() {
            return z0.e();
        }

        @Override // com.amap.api.col.s.o0.c
        public final String a(Context context, String str) {
            return z0.b(context, str);
        }

        @Override // com.amap.api.col.s.o0.c
        public final String a(String str, String str2, String str3, String str4) {
            return this.f71643a.c(str, str2, str3, str4);
        }
    }

    public static o0.c a() {
        return new a();
    }

    public static String b(Context context, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt(u0.u("UY29kZQ")) != 1) {
                return "";
            }
            String strOptString = new JSONObject(jSONObject.optString(u0.u("FZGF0YQ"))).optString(u0.u("FYWRpdQ"));
            if (TextUtils.isEmpty(strOptString)) {
                return "";
            }
            a1.b(strOptString);
            v0.a(context).b(strOptString);
            return strOptString;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public static String e() {
        return a1.a();
    }

    private String f() {
        if (!TextUtils.isEmpty(this.f71642a)) {
            return this.f71642a;
        }
        String strA = p0.a("TUpJaVFGNk5LXHtSX1ZwQlRiV1VVZmtYWU1haV1hYWHCiXJtZcKLdmp8wpFewo1/wphwwoFzZmR8aWp6X2k6XsKDwoF+WGbChGdAScKLwoVXfmNxYEvCjcKLSG7CjGNvwoZtVFZ7WMKXYMKfwo5dZcKHfzZXUG85X0hNOVJrb2U8ZlJGW8KCe8KOV8KQWllrcGrCjcKIT25lUHPCicKGVsKKeG5fwp56XsKbc8KJbUVYR0pqU09gfE5/WT5YeHNAwoDCh1Z4V8KQT3JQYmxQbcKYwpFxdG/Ci3rCmMKQwop+YVbCmWFxwpxBdW07Zjp/ODlAbcKEY1pQwoJowohbV1VmV1laWmtcYGbClXfCk2NvesKdwohdWFnCol/CjWTCmMKicG1ENnAvPFtpcXtfclhfXsKAwolgRWNbS29OwpFafV3CkMKLTcKCwolrU3DCmGnCmX9wdsKPcXDCg3LCnFpGcDVTeTxNWW07bXJePVRfQn3ChGNraFhbwpNcwpXChMKNaFVjeVF8wojChm9YbmvChGDCmHvChGVQWjo0Z3o9djleOztWcVxSfWE9woLChkZdcGTCgVzCjMKUVE12wpV5bcKVwprCnntZworCgsKfwpHCksKnwpHClURURW9YaDtwXU1bck5YX3hSVFZUYlxKWFlua1xeYm9jU8KDa3ZrwpZ5am9Za3jCknR3fA");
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
        this.f71642a = string2;
        return string2;
    }

    public final String c(String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(u0.u("LdGlk"), str);
            jSONObject.put(u0.u("FZGl1"), str2);
            jSONObject.put(u0.u("AZGl1Mg"), str3);
            jSONObject.put(u0.u("EZGl1Mw"), str4);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        String string = jSONObject.toString();
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        String strB = d1.b();
        if (!TextUtils.isEmpty(strB)) {
            String strA = x0.a(l1.a((string + "\u0000").getBytes(), strB.getBytes()));
            if (!TextUtils.isEmpty(strA)) {
                try {
                    return u0.u("Fa2V5PQ") + URLEncoder.encode(x0.a(b1.b(strB.getBytes("utf-8"), b1.a(f())))) + u0.u("SJmRhdGE9") + URLEncoder.encode(strA);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
        return null;
    }

    public final synchronized Map<String, String> d() {
        if (f71641g) {
            return null;
        }
        f71641g = true;
        HashMap map = new HashMap();
        map.put(u0.u("FZW50"), u0.u("FMg"));
        StringBuilder sb2 = new StringBuilder();
        sb2.append(u0.u("SY2hhbm5lbD0"));
        String str = f71637c;
        sb2.append(str);
        sb2.append(u0.u("SJmRpdj0"));
        String str2 = f71639e;
        sb2.append(str2);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(str2);
        stringBuffer.append(u0.u("FQA"));
        stringBuffer.append(f71638d);
        String strA = s0.a(stringBuffer.toString());
        sb2.append(u0.u("FJnNpZ249"));
        sb2.append(strA.toUpperCase(Locale.US));
        sb2.append(u0.u("SJm91dHB1dD1qc29u").concat("\u0000"));
        map.put(u0.u("FaW4"), x0.a(l1.a(sb2.toString().getBytes(), f71636b.getBytes())));
        map.put(u0.u("Sa2V5dA"), f71640f);
        return map;
    }
}