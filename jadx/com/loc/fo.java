package com.loc;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.loc.bu;
import java.net.URL;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AMapDnsManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class fo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f92369a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f92370b = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static fo f92371e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Context f92378j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f92379k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f92372c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f92373d = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<String> f92374f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ev f92375g = new ev();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ev f92376h = new ev();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f92377i = 120000;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f92380l = false;

    private fo(Context context) {
        this.f92378j = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ev b(int i10) {
        return i10 == f92370b ? this.f92376h : this.f92375g;
    }

    private static String c(int i10) {
        return i10 == f92370b ? "last_ip_6" : "last_ip_4";
    }

    private void d(int i10) {
        if (b(i10).d()) {
            SharedPreferences.Editor editorA = gc.a(this.f92378j, "cbG9jaXA");
            gc.a(editorA, c(i10));
            gc.a(editorA);
            b(i10).a(false);
        }
    }

    private String e(int i10) {
        String str;
        int i11 = 0;
        b(false, i10);
        String[] strArrA = b(i10).a();
        if (strArrA == null || strArrA.length <= 0) {
            g(i10);
            return b(i10).b();
        }
        int length = strArrA.length;
        while (true) {
            if (i11 >= length) {
                str = null;
                break;
            }
            str = strArrA[i11];
            if (!this.f92374f.contains(str)) {
                break;
            }
            i11++;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        b(i10).a(str);
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(int i10) {
        if (b(i10).a() == null || b(i10).a().length <= 0) {
            return;
        }
        String str = b(i10).a()[0];
        if (str.equals(this.f92379k) || this.f92374f.contains(str)) {
            return;
        }
        this.f92379k = str;
        SharedPreferences.Editor editorA = gc.a(this.f92378j, "cbG9jaXA");
        gc.a(editorA, c(i10), str);
        gc.a(editorA);
    }

    private void g(int i10) {
        String strA = gc.a(this.f92378j, "cbG9jaXA", c(i10), (String) null);
        if (TextUtils.isEmpty(strA) || this.f92374f.contains(strA)) {
            return;
        }
        b(i10).a(strA);
        b(i10).b(strA);
        b(i10).a(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001a A[Catch: all -> 0x000f, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:12:0x0012, B:14:0x001a, B:23:0x0034, B:25:0x004e, B:26:0x0083), top: B:31:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004e A[Catch: all -> 0x000f, LOOP:0: B:24:0x004c->B:25:0x004e, LOOP_END, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:12:0x0012, B:14:0x001a, B:23:0x0034, B:25:0x004e, B:26:0x0083), top: B:31:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized void b(boolean z10, final int i10) {
        if (z10) {
            if (this.f92372c != 0) {
            }
            this.f92372c = System.currentTimeMillis();
            this.f92380l = true;
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            StringBuffer stringBuffer = new StringBuffer();
            while (i < r1) {
            }
            ct.a().b(new cu() { // from class: com.loc.fo.1
                @Override // com.loc.cu
                public final void a() {
                    int i11;
                    StringBuilder sb2 = new StringBuilder("http://");
                    sb2.append(fu.r());
                    sb2.append("?host=dualstack-a.apilocate.amap.com&query=");
                    sb2.append(i10 == fo.f92370b ? 6 : 4);
                    String string = sb2.toString();
                    fp fpVar = new fp();
                    fpVar.b(string);
                    fpVar.c(string);
                    fpVar.a(bu.a.SINGLE);
                    fpVar.a(bu.c.HTTP);
                    try {
                        bp.a();
                        JSONObject jSONObject = new JSONObject(new String(bp.a(fpVar).f91808a));
                        String[] strArrB = fo.b(jSONObject.optJSONArray("ips"), fo.f92369a);
                        if (strArrB != null && strArrB.length > 0 && !fo.b(strArrB, fo.this.b(fo.f92369a).a())) {
                            fo.this.b(fo.f92369a).a(strArrB);
                            fo.this.f(fo.f92369a);
                        }
                        String[] strArrB2 = fo.b(jSONObject.optJSONArray("ipsv6"), fo.f92370b);
                        if (strArrB2 != null && strArrB2.length > 0 && !fo.b(strArrB2, fo.this.b(fo.f92370b).a())) {
                            fo.this.b(fo.f92370b).a(strArrB2);
                            fo.this.f(fo.f92370b);
                        }
                        if ((jSONObject.has("ips") || jSONObject.has("ipsv6")) && jSONObject.has("ttl") && (i11 = jSONObject.getInt("ttl")) > 30) {
                            fo.this.f92377i = i11 * 1000;
                        }
                    } catch (Throwable th) {
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("key", "dnsError");
                            jSONObject2.put("reason", th.getMessage());
                        } catch (Throwable unused) {
                        }
                        gb.a(fo.this.f92378j, "O018", jSONObject2);
                    }
                }
            });
            return;
        }
        if (!fu.p() && this.f92380l) {
            return;
        }
        if (this.f92372c != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j10 = this.f92372c;
            if (jCurrentTimeMillis - j10 < this.f92377i) {
                return;
            }
            if (jCurrentTimeMillis - j10 < 60000) {
                return;
            }
        }
        this.f92372c = System.currentTimeMillis();
        this.f92380l = true;
        StackTraceElement[] stackTrace2 = Thread.currentThread().getStackTrace();
        StringBuffer stringBuffer2 = new StringBuffer();
        for (StackTraceElement stackTraceElement : stackTrace2) {
            stringBuffer2.append(stackTraceElement.getClassName() + "(" + stackTraceElement.getMethodName() + ":" + stackTraceElement.getLineNumber() + "),");
        }
        ct.a().b(new cu() { // from class: com.loc.fo.1
            @Override // com.loc.cu
            public final void a() {
                int i11;
                StringBuilder sb2 = new StringBuilder("http://");
                sb2.append(fu.r());
                sb2.append("?host=dualstack-a.apilocate.amap.com&query=");
                sb2.append(i10 == fo.f92370b ? 6 : 4);
                String string = sb2.toString();
                fp fpVar = new fp();
                fpVar.b(string);
                fpVar.c(string);
                fpVar.a(bu.a.SINGLE);
                fpVar.a(bu.c.HTTP);
                try {
                    bp.a();
                    JSONObject jSONObject = new JSONObject(new String(bp.a(fpVar).f91808a));
                    String[] strArrB = fo.b(jSONObject.optJSONArray("ips"), fo.f92369a);
                    if (strArrB != null && strArrB.length > 0 && !fo.b(strArrB, fo.this.b(fo.f92369a).a())) {
                        fo.this.b(fo.f92369a).a(strArrB);
                        fo.this.f(fo.f92369a);
                    }
                    String[] strArrB2 = fo.b(jSONObject.optJSONArray("ipsv6"), fo.f92370b);
                    if (strArrB2 != null && strArrB2.length > 0 && !fo.b(strArrB2, fo.this.b(fo.f92370b).a())) {
                        fo.this.b(fo.f92370b).a(strArrB2);
                        fo.this.f(fo.f92370b);
                    }
                    if ((jSONObject.has("ips") || jSONObject.has("ipsv6")) && jSONObject.has("ttl") && (i11 = jSONObject.getInt("ttl")) > 30) {
                        fo.this.f92377i = i11 * 1000;
                    }
                } catch (Throwable th) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("key", "dnsError");
                        jSONObject2.put("reason", th.getMessage());
                    } catch (Throwable unused) {
                    }
                    gb.a(fo.this.f92378j, "O018", jSONObject2);
                }
            }
        });
        return;
    }

    public static synchronized fo a(Context context) {
        try {
            if (f92371e == null) {
                f92371e = new fo(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f92371e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr.length == 0 || strArr2 == null || strArr2.length == 0 || strArr.length != strArr2.length) {
            return false;
        }
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (!strArr[i10].equals(strArr2[i10])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String[] b(JSONArray jSONArray, int i10) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return new String[0];
        }
        int length = jSONArray.length();
        String[] strArr = new String[length];
        for (int i11 = 0; i11 < length; i11++) {
            String string = jSONArray.getString(i11);
            if (!TextUtils.isEmpty(string)) {
                if (i10 == f92370b) {
                    string = android.support.v4.media.d.a("[", string, "]");
                }
                strArr[i11] = string;
            }
        }
        return strArr;
    }

    public final String a(fr frVar, int i10) {
        try {
            if (fu.q() && frVar != null) {
                String strB = frVar.b();
                String host = new URL(strB).getHost();
                if (!"http://abroad.apilocate.amap.com/mobile/binary".equals(strB) && !"abroad.apilocate.amap.com".equals(host)) {
                    String str = "apilocate.amap.com".equalsIgnoreCase(host) ? "httpdns.apilocate.amap.com" : host;
                    if (!n.g(str)) {
                        return null;
                    }
                    String strE = e(i10);
                    if (!TextUtils.isEmpty(strE)) {
                        frVar.d(strB.replace(host, strE));
                        frVar.a().put("host", str);
                        frVar.e(str);
                        frVar.a(i10 == f92370b);
                        return strE;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public final void a(int i10) {
        if (b(i10).e()) {
            d(i10);
            return;
        }
        this.f92374f.add(b(i10).b());
        d(i10);
        b(true, i10);
    }

    public final void a(boolean z10, int i10) {
        b(i10).b(z10);
        if (z10) {
            String strC = b(i10).c();
            String strB = b(i10).b();
            if (TextUtils.isEmpty(strB) || strB.equals(strC)) {
                return;
            }
            SharedPreferences.Editor editorA = gc.a(this.f92378j, "cbG9jaXA");
            gc.a(editorA, c(i10), strB);
            gc.a(editorA);
        }
    }
}