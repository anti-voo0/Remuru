package com.qiniu.android.http.request;

import androidx.camera.camera2.internal.q2;
import com.amap.api.col.s.b0;
import com.qiniu.android.http.request.a;
import com.qiniu.android.storage.a0;
import com.qiniu.android.storage.c;
import com.qiniu.android.utils.x;
import com.qiniu.android.utils.z;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: RequestTransaction.java */
/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.qiniu.android.storage.c f93867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0 f93868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f93869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.qiniu.android.storage.t f93870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f93871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.qiniu.android.http.request.h f93872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.qiniu.android.http.request.i f93873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.qiniu.android.http.request.a f93874h;

    /* JADX INFO: compiled from: RequestTransaction.java */
    class a implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f93875a;

        a(w wVar) {
            this.f93875a = wVar;
        }

        @Override // com.qiniu.android.http.request.a.b
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) {
            g.this.b(eVar, bVar, jSONObject, this.f93875a);
        }
    }

    /* JADX INFO: compiled from: RequestTransaction.java */
    class b implements i8.c {
        b() {
        }

        @Override // i8.c
        public boolean a(com.qiniu.android.http.e eVar, JSONObject jSONObject) {
            return !eVar.s();
        }
    }

    /* JADX INFO: compiled from: RequestTransaction.java */
    class c implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f93878a;

        c(w wVar) {
            this.f93878a = wVar;
        }

        @Override // com.qiniu.android.http.request.a.b
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) {
            this.f93878a.a(eVar, bVar, jSONObject);
        }
    }

    /* JADX INFO: compiled from: RequestTransaction.java */
    class d implements i8.c {
        d() {
        }

        @Override // i8.c
        public boolean a(com.qiniu.android.http.e eVar, JSONObject jSONObject) {
            String string;
            if (jSONObject == null) {
                return true;
            }
            String string2 = null;
            try {
                string = jSONObject.getString("etag");
                try {
                    string2 = jSONObject.getString("md5");
                } catch (JSONException unused) {
                }
            } catch (JSONException unused2) {
                string = null;
            }
            return !eVar.s() || string == null || string2 == null;
        }
    }

    /* JADX INFO: compiled from: RequestTransaction.java */
    class e implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f93881a;

        e(w wVar) {
            this.f93881a = wVar;
        }

        @Override // com.qiniu.android.http.request.a.b
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) {
            this.f93881a.a(eVar, bVar, jSONObject);
        }
    }

    /* JADX INFO: compiled from: RequestTransaction.java */
    class f implements i8.c {
        f() {
        }

        @Override // i8.c
        public boolean a(com.qiniu.android.http.e eVar, JSONObject jSONObject) {
            return !eVar.s();
        }
    }

    /* JADX INFO: renamed from: com.qiniu.android.http.request.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RequestTransaction.java */
    class C1013g implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f93884a;

        C1013g(w wVar) {
            this.f93884a = wVar;
        }

        @Override // com.qiniu.android.http.request.a.b
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) {
            this.f93884a.a(eVar, bVar, jSONObject);
        }
    }

    /* JADX INFO: compiled from: RequestTransaction.java */
    class h implements i8.c {
        h() {
        }

        @Override // i8.c
        public boolean a(com.qiniu.android.http.e eVar, JSONObject jSONObject) {
            return !eVar.s();
        }
    }

    /* JADX INFO: compiled from: RequestTransaction.java */
    class i implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f93887a;

        i(w wVar) {
            this.f93887a = wVar;
        }

        @Override // com.qiniu.android.http.request.a.b
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) {
            g.this.b(eVar, bVar, jSONObject, this.f93887a);
        }
    }

    /* JADX INFO: compiled from: RequestTransaction.java */
    class j implements i8.c {
        j() {
        }

        @Override // i8.c
        public boolean a(com.qiniu.android.http.e eVar, JSONObject jSONObject) {
            return !eVar.s();
        }
    }

    /* JADX INFO: compiled from: RequestTransaction.java */
    class k implements i8.c {
        k() {
        }

        @Override // i8.c
        public boolean a(com.qiniu.android.http.e eVar, JSONObject jSONObject) {
            return !eVar.s();
        }
    }

    /* JADX INFO: compiled from: RequestTransaction.java */
    class l implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f93891a;

        l(w wVar) {
            this.f93891a = wVar;
        }

        @Override // com.qiniu.android.http.request.a.b
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) {
            g.this.b(eVar, bVar, jSONObject, this.f93891a);
        }
    }

    /* JADX INFO: compiled from: RequestTransaction.java */
    class m implements i8.c {
        m() {
        }

        @Override // i8.c
        public boolean a(com.qiniu.android.http.e eVar, JSONObject jSONObject) {
            return !eVar.s();
        }
    }

    /* JADX INFO: compiled from: RequestTransaction.java */
    class n implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f93894a;

        n(w wVar) {
            this.f93894a = wVar;
        }

        @Override // com.qiniu.android.http.request.a.b
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) {
            g.this.b(eVar, bVar, jSONObject, this.f93894a);
        }
    }

    /* JADX INFO: compiled from: RequestTransaction.java */
    class o implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f93896a;

        o(w wVar) {
            this.f93896a = wVar;
        }

        @Override // com.qiniu.android.http.request.a.b
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) {
            g.this.b(eVar, bVar, jSONObject, this.f93896a);
        }
    }

    /* JADX INFO: compiled from: RequestTransaction.java */
    class p implements i8.c {
        p() {
        }

        @Override // i8.c
        public boolean a(com.qiniu.android.http.e eVar, JSONObject jSONObject) {
            return !eVar.s();
        }
    }

    /* JADX INFO: compiled from: RequestTransaction.java */
    class q implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f93899a;

        q(w wVar) {
            this.f93899a = wVar;
        }

        @Override // com.qiniu.android.http.request.a.b
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) {
            g.this.b(eVar, bVar, jSONObject, this.f93899a);
        }
    }

    /* JADX INFO: compiled from: RequestTransaction.java */
    class r implements i8.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f93901a;

        r(String str) {
            this.f93901a = str;
        }

        @Override // i8.c
        public boolean a(com.qiniu.android.http.e eVar, JSONObject jSONObject) {
            String string;
            if (jSONObject == null) {
                return true;
            }
            String strValueOf = null;
            try {
                string = jSONObject.getString("ctx");
                try {
                    strValueOf = String.valueOf(jSONObject.getLong("crc32"));
                } catch (JSONException unused) {
                }
            } catch (JSONException unused2) {
                string = null;
            }
            return !eVar.s() || string == null || strValueOf == null || !this.f93901a.equals(strValueOf);
        }
    }

    /* JADX INFO: compiled from: RequestTransaction.java */
    class s implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f93903a;

        s(w wVar) {
            this.f93903a = wVar;
        }

        @Override // com.qiniu.android.http.request.a.b
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) {
            g.this.b(eVar, bVar, jSONObject, this.f93903a);
        }
    }

    /* JADX INFO: compiled from: RequestTransaction.java */
    class t implements i8.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f93905a;

        t(String str) {
            this.f93905a = str;
        }

        @Override // i8.c
        public boolean a(com.qiniu.android.http.e eVar, JSONObject jSONObject) {
            String string;
            if (jSONObject == null) {
                return true;
            }
            String strValueOf = null;
            try {
                string = jSONObject.getString("ctx");
                try {
                    strValueOf = String.valueOf(jSONObject.getLong("crc32"));
                } catch (JSONException unused) {
                }
            } catch (JSONException unused2) {
                string = null;
            }
            return !eVar.s() || string == null || strValueOf == null || !this.f93905a.equals(strValueOf);
        }
    }

    /* JADX INFO: compiled from: RequestTransaction.java */
    class u implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f93907a;

        u(w wVar) {
            this.f93907a = wVar;
        }

        @Override // com.qiniu.android.http.request.a.b
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) {
            g.this.b(eVar, bVar, jSONObject, this.f93907a);
        }
    }

    /* JADX INFO: compiled from: RequestTransaction.java */
    class v implements i8.c {
        v() {
        }

        @Override // i8.c
        public boolean a(com.qiniu.android.http.e eVar, JSONObject jSONObject) {
            return !eVar.s();
        }
    }

    /* JADX INFO: compiled from: RequestTransaction.java */
    public interface w {
        void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject);
    }

    public g(List<String> list, com.qiniu.android.storage.t tVar) {
        this(new c.b().w(), a0.a(), list, (String) null, (String) null, tVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject, w wVar) {
        this.f93872f = null;
        this.f93874h = null;
        if (wVar != null) {
            wVar.a(eVar, bVar, jSONObject);
        }
    }

    private void d(com.qiniu.android.http.request.d dVar, com.qiniu.android.http.request.d dVar2) {
        com.qiniu.android.http.request.i iVar = new com.qiniu.android.http.request.i();
        this.f93873g = iVar;
        com.qiniu.android.storage.c cVar = this.f93867a;
        iVar.e((cVar == null || cVar.f94075s == null) ? false : true);
        com.qiniu.android.http.request.h hVar = new com.qiniu.android.http.request.h();
        this.f93872f = hVar;
        hVar.f93925e = dVar.a().e();
        this.f93872f.f93926f = dVar2.a().e();
        com.qiniu.android.http.request.h hVar2 = this.f93872f;
        com.qiniu.android.storage.t tVar = this.f93870d;
        hVar2.f93922b = tVar != null ? tVar.f94257c : "";
        hVar2.f93923c = this.f93869c;
        this.f93874h = new com.qiniu.android.http.request.a(this.f93867a, this.f93868b, tVar, dVar2, hVar2, this.f93873g);
    }

    private String j(String str) {
        return str == null ? "~" : str.equals("") ? "" : x.b(str);
    }

    public void c(boolean z10, String str, String str2, List<Map<String, Object>> list, w wVar) {
        this.f93872f.f93921a = "complete_part";
        if (list == null || list.size() == 0) {
            com.qiniu.android.http.e eVarI = com.qiniu.android.http.e.i(-4, "partInfoArray");
            if (wVar != null) {
                wVar.a(eVarI, null, eVarI.f93768l);
                return;
            }
            return;
        }
        String str3 = this.f93870d.f94255a;
        if (str3 == null) {
            str3 = "";
        }
        HashMap mapA = b0.a("Authorization", String.format("UpToken %s", str3), "Content-Type", "application/octet-stream");
        mapA.put("User-Agent", this.f93871e);
        String strA = androidx.camera.core.impl.utils.i.a("/buckets/" + this.f93870d.f94257c, "/objects/" + j(this.f93869c), q2.a("/uploads/", str2));
        HashMap map = new HashMap();
        JSONArray jSONArray = new JSONArray();
        for (int i10 = 0; i10 < list.size(); i10++) {
            jSONArray.put(new JSONObject(list.get(i10)));
        }
        map.put("parts", jSONArray);
        if (str != null) {
            map.put("fname", str);
        }
        String str4 = this.f93868b.f94038c;
        if (str4 != null) {
            map.put("mimeType", str4);
        }
        if (this.f93868b.f94036a != null) {
            map.put("customVars", new JSONObject(this.f93868b.f94036a));
        }
        if (this.f93868b.f94037b != null) {
            map.put("metaData", new JSONObject(this.f93868b.f94037b));
        }
        this.f93874h.k(strA, z10, new JSONObject(map).toString().getBytes(), mapA, new f(), null, new C1013g(wVar));
    }

    public void e(boolean z10, w wVar) {
        this.f93872f.f93921a = "init_parts";
        String str = this.f93870d.f94255a;
        if (str == null) {
            str = "";
        }
        HashMap mapA = b0.a("Authorization", String.format("UpToken %s", str), "Content-Type", "application/octet-stream");
        mapA.put("User-Agent", this.f93871e);
        this.f93874h.k(androidx.camera.core.impl.utils.i.a("/buckets/" + this.f93870d.f94257c, "/objects/" + j(this.f93869c), "/uploads"), z10, null, mapA, new b(), null, new c(wVar));
    }

    public void f(long j10, long j11, byte[] bArr, boolean z10, i8.b bVar, w wVar) {
        com.qiniu.android.http.request.h hVar = this.f93872f;
        hVar.f93921a = "mkblk";
        hVar.f93924d = Long.valueOf(j10);
        String str = this.f93870d.f94255a;
        if (str == null) {
            str = "";
        }
        HashMap mapA = b0.a("Authorization", String.format("UpToken %s", str), "Content-Type", "application/octet-stream");
        mapA.put("User-Agent", this.f93871e);
        this.f93874h.k("/mkblk/" + j11, z10, bArr, mapA, new r("" + com.qiniu.android.utils.h.b(bArr, 0, bArr.length)), bVar, new s(wVar));
    }

    public void g(long j10, String str, String[] strArr, boolean z10, w wVar) {
        this.f93872f.f93921a = "mkfile";
        if (strArr == null) {
            com.qiniu.android.http.e eVarI = com.qiniu.android.http.e.i(-4, "invalid blockContexts");
            b(eVarI, null, eVarI.f93768l, wVar);
            return;
        }
        String str2 = this.f93870d.f94255a;
        if (str2 == null) {
            str2 = "";
        }
        HashMap mapA = b0.a("Authorization", String.format("UpToken %s", str2), "Content-Type", "application/octet-stream");
        mapA.put("User-Agent", this.f93871e);
        String strA = androidx.compose.ui.input.pointer.v.a("/mkfile/", j10, String.format("/mimeType/%s", x.b(this.f93868b.f94038c)));
        String str3 = this.f93869c;
        if (str3 != null) {
            strA = androidx.camera.core.k.a(strA, String.format("/key/%s", x.b(str3)));
        }
        Map<String, String> map = this.f93868b.f94036a;
        if (map != null) {
            for (String str4 : map.keySet()) {
                String str5 = this.f93868b.f94036a.get(str4);
                if (str5 != null) {
                    StringBuilder sbA = androidx.appcompat.view.g.a("/", str4, "/");
                    sbA.append(x.b(str5));
                    strA = androidx.camera.core.k.a(strA, sbA.toString());
                }
            }
        }
        Map<String, String> map2 = this.f93868b.f94037b;
        if (map2 != null) {
            for (String str6 : map2.keySet()) {
                String str7 = this.f93868b.f94037b.get(str6);
                if (str7 != null) {
                    StringBuilder sbA2 = androidx.appcompat.view.g.a("/", str6, "/");
                    sbA2.append(x.b(str7));
                    strA = androidx.camera.core.k.a(strA, sbA2.toString());
                }
            }
        }
        this.f93874h.k(androidx.camera.core.k.a(strA, String.format("/fname/%s", x.b(str))), z10, com.qiniu.android.utils.w.e(strArr, ",").getBytes(), mapA, new v(), null, new a(wVar));
    }

    public void h(boolean z10, w wVar) {
        this.f93872f.f93921a = "uc_query";
        k kVar = new k();
        HashMap map = new HashMap();
        map.put("User-Agent", this.f93871e);
        com.qiniu.android.storage.t tVar = this.f93870d;
        this.f93874h.h(String.format("/v4/query?ak=%s&bucket=%s&sdk_version=%s&sdk_name=%s", tVar.f94256b, tVar.f94257c, "8.8.0", "Android"), z10, map, kVar, new o(wVar));
    }

    public void i(byte[] bArr, String str, boolean z10, w wVar) {
        this.f93872f.f93921a = "uplog";
        String str2 = this.f93870d.f94255a;
        if (str2 == null) {
            str2 = "";
        }
        HashMap mapA = b0.a("Authorization", String.format("UpToken %s", str2), "Content-Type", "text/plain");
        mapA.put("User-Agent", this.f93871e);
        if (str != null) {
            mapA.put("X-Log-Client-Id", str);
        }
        this.f93874h.k("/log/4?compressed=gzip", z10, com.qiniu.android.utils.k.c(bArr), mapA, new h(), null, new i(wVar));
    }

    public void k(boolean z10, w wVar) {
        this.f93872f.f93921a = "server_config";
        HashMap map = new HashMap();
        map.put("User-Agent", this.f93871e);
        j jVar = new j();
        this.f93874h.k(String.format("/v1/sdk/config?sdk_name=%s&sdk_version=%s", "Android", "8.8.0"), z10, null, map, jVar, null, new l(wVar));
    }

    public void l(boolean z10, w wVar) {
        this.f93872f.f93921a = "server_user_config";
        HashMap map = new HashMap();
        map.put("User-Agent", this.f93871e);
        m mVar = new m();
        this.f93874h.k(String.format("/v1/sdk/config/user?ak=%s&sdk_name=%s&sdk_version=%s", this.f93870d.f94256b, "Android", "8.8.0"), z10, null, map, mVar, null, new n(wVar));
    }

    public void m(String str, long j10, byte[] bArr, long j11, boolean z10, i8.b bVar, w wVar) {
        com.qiniu.android.http.request.h hVar = this.f93872f;
        hVar.f93921a = "bput";
        hVar.f93924d = Long.valueOf(j10 + j11);
        String str2 = this.f93870d.f94255a;
        if (str2 == null) {
            str2 = "";
        }
        HashMap mapA = b0.a("Authorization", String.format("UpToken %s", str2), "Content-Type", "application/octet-stream");
        mapA.put("User-Agent", this.f93871e);
        String str3 = String.format("/bput/%s/%s", str, j11 + "");
        StringBuilder sb2 = new StringBuilder("");
        sb2.append(com.qiniu.android.utils.h.b(bArr, 0, bArr.length));
        this.f93874h.k(str3, z10, bArr, mapA, new t(sb2.toString()), bVar, new u(wVar));
    }

    public void n(byte[] bArr, String str, boolean z10, i8.b bVar, w wVar) {
        this.f93872f.f93921a = "form";
        HashMap map = new HashMap();
        Map<String, String> map2 = this.f93868b.f94036a;
        if (map2 != null) {
            map.putAll(map2);
        }
        Map<String, String> map3 = this.f93868b.f94037b;
        if (map3 != null) {
            map.putAll(map3);
        }
        String str2 = this.f93869c;
        if (str2 != null && str2.length() > 0) {
            map.put("key", this.f93869c);
        }
        String str3 = this.f93870d.f94255a;
        if (str3 == null) {
            str3 = "";
        }
        map.put("token", str3);
        if (this.f93868b.f94039d) {
            map.put("crc32", String.valueOf(com.qiniu.android.utils.h.b(bArr, 0, bArr.length)));
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str4 : map.keySet()) {
            String str5 = (String) map.get(str4);
            sb2.append(String.format("--%s\r\n%s; name=\"%s\"\r\n\r\n", "werghnvt54wef654rjuhgb56trtg34tweuyrgf", "Content-Disposition: form-data", str4));
            sb2.append(String.format("%s\r\n", str5));
        }
        String str6 = String.format("--%s\r\n%s; name=\"%s\"; filename=\"%s\"\nContent-Type:%s\r\n\r\n", "werghnvt54wef654rjuhgb56trtg34tweuyrgf", "Content-Disposition: form-data", "file", z.f(str), this.f93868b.f94038c);
        String str7 = String.format("\r\n--%s--\r\n", "werghnvt54wef654rjuhgb56trtg34tweuyrgf");
        byte[] bytes = sb2.toString().getBytes();
        byte[] bytes2 = str6.getBytes();
        byte[] bytes3 = str7.getBytes();
        int length = bytes.length + bytes2.length + bArr.length + bytes3.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
        System.arraycopy(bytes2, 0, bArr2, bytes.length, bytes2.length);
        System.arraycopy(bArr, 0, bArr2, bytes.length + bytes2.length, bArr.length);
        System.arraycopy(bytes3, 0, bArr2, bytes.length + bytes2.length + bArr.length, bytes3.length);
        HashMap map4 = new HashMap();
        map4.put("Content-Type", "multipart/form-data; boundary=werghnvt54wef654rjuhgb56trtg34tweuyrgf");
        map4.put("Content-Length", String.valueOf(length));
        map4.put("User-Agent", this.f93871e);
        this.f93874h.k(null, z10, bArr2, map4, new p(), bVar, new q(wVar));
    }

    public void o(boolean z10, String str, int i10, byte[] bArr, i8.b bVar, w wVar) {
        String strA;
        this.f93872f.f93921a = "upload_part";
        String str2 = this.f93870d.f94255a;
        if (str2 == null) {
            str2 = "";
        }
        HashMap mapA = b0.a("Authorization", String.format("UpToken %s", str2), "Content-Type", "application/octet-stream");
        mapA.put("User-Agent", this.f93871e);
        if (this.f93868b.f94039d && (strA = com.qiniu.android.utils.r.a(bArr)) != null) {
            mapA.put("Content-MD5", strA);
        }
        this.f93874h.l(("/buckets/" + this.f93870d.f94257c) + ("/objects/" + j(this.f93869c)) + q2.a("/uploads/", str) + android.support.v4.media.a.a("/", i10), z10, bArr, mapA, new d(), bVar, new e(wVar));
    }

    public g(List<String> list, String str, com.qiniu.android.storage.t tVar) {
        this(new c.b().w(), a0.a(), list, str, (String) null, tVar);
    }

    public g(com.qiniu.android.storage.c cVar, a0 a0Var, List<String> list, String str, String str2, com.qiniu.android.storage.t tVar) {
        this(cVar, a0Var, str2, tVar);
        com.qiniu.android.http.serverRegion.b bVar = new com.qiniu.android.http.serverRegion.b(cVar);
        bVar.b(com.qiniu.android.common.g.d(null, list, null, str));
        d(bVar, bVar);
    }

    public g(com.qiniu.android.storage.c cVar, a0 a0Var, com.qiniu.android.http.request.d dVar, com.qiniu.android.http.request.d dVar2, String str, com.qiniu.android.storage.t tVar) {
        this(cVar, a0Var, str, tVar);
        d(dVar, dVar2);
    }

    private g(com.qiniu.android.storage.c cVar, a0 a0Var, String str, com.qiniu.android.storage.t tVar) {
        String str2;
        this.f93867a = cVar;
        this.f93868b = a0Var;
        this.f93869c = str;
        this.f93870d = tVar;
        this.f93871e = com.qiniu.android.http.g.d().b((tVar == null || (str2 = tVar.f94256b) == null) ? "" : str2);
    }
}