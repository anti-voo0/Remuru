package com.qiniu.android.storage.serverConfig;

import com.qiniu.android.utils.d;
import com.qiniu.android.utils.z;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ServerConfig.java */
/* JADX INFO: loaded from: classes5.dex */
public class a implements d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f94209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f94210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONObject f94211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e f94212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f94213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C1022a f94214f;

    /* JADX INFO: renamed from: com.qiniu.android.storage.serverConfig.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ServerConfig.java */
    public static class C1022a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Boolean f94215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Boolean f94216b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f94217c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String[] f94218d;

        C1022a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            if (jSONObject.opt("override_default") != null) {
                this.f94215a = Boolean.valueOf(jSONObject.optBoolean("override_default"));
            }
            if (jSONObject.opt("enabled") != null) {
                this.f94216b = Boolean.valueOf(jSONObject.optBoolean("enabled"));
            }
            if (jSONObject.opt("timeout_ms") != null) {
                this.f94217c = Integer.valueOf(jSONObject.optInt("timeout_ms"));
            }
            if (jSONObject.opt("urls") != null) {
                try {
                    JSONArray jSONArray = jSONObject.getJSONArray("urls");
                    String[] strArr = new String[jSONArray.length()];
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        strArr[i10] = jSONArray.getString(i10);
                    }
                    this.f94218d = strArr;
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }

        public Boolean a() {
            return this.f94216b;
        }

        public Boolean b() {
            return this.f94215a;
        }

        public Integer c() {
            return this.f94217c;
        }

        public String[] d() {
            return this.f94218d;
        }
    }

    /* JADX INFO: compiled from: ServerConfig.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Boolean f94219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f94220b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f94221c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f f94222d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d f94223e;

        b(JSONObject jSONObject) {
            this.f94221c = false;
            if (jSONObject == null) {
                return;
            }
            if (jSONObject.opt("enabled") != null) {
                this.f94219a = Boolean.valueOf(jSONObject.optBoolean("enabled"));
            }
            this.f94220b = jSONObject.optLong("clear_id");
            this.f94221c = jSONObject.optBoolean("clear_cache", false);
            this.f94222d = new f(jSONObject.optJSONObject("udp"));
            this.f94223e = new d(jSONObject.optJSONObject("doh"));
        }

        public boolean a() {
            return this.f94221c;
        }

        public long b() {
            return this.f94220b;
        }

        public d c() {
            return this.f94223e;
        }

        public Boolean d() {
            return this.f94219a;
        }

        public f e() {
            return this.f94222d;
        }
    }

    /* JADX INFO: compiled from: ServerConfig.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f94224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String[] f94225b;

        c(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.f94224a = jSONObject.optBoolean("override_default");
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ips");
            jSONArrayOptJSONArray = jSONArrayOptJSONArray == null ? jSONObject.optJSONArray("urls") : jSONArrayOptJSONArray;
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i10, null);
                    if (strOptString != null) {
                        arrayList.add(strOptString);
                    }
                }
            }
            this.f94225b = (String[]) arrayList.toArray(new String[0]);
        }

        public boolean a() {
            return this.f94224a;
        }

        public String[] b() {
            return this.f94225b;
        }
    }

    /* JADX INFO: compiled from: ServerConfig.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Boolean f94226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c f94227b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f94228c;

        d(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            if (jSONObject.opt("enabled") != null) {
                this.f94226a = Boolean.valueOf(jSONObject.optBoolean("enabled"));
            }
            this.f94227b = new c(jSONObject.optJSONObject("ipv4"));
            this.f94228c = new c(jSONObject.optJSONObject("ipv6"));
        }

        public Boolean a() {
            return this.f94226a;
        }

        public c b() {
            return this.f94227b;
        }

        public c c() {
            return this.f94228c;
        }
    }

    /* JADX INFO: compiled from: ServerConfig.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f94229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f94230b;

        e(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.f94229a = jSONObject.optLong("clear_id");
            this.f94230b = jSONObject.optBoolean("clear_cache", false);
        }

        public boolean a() {
            return this.f94230b;
        }

        public long b() {
            return this.f94229a;
        }
    }

    /* JADX INFO: compiled from: ServerConfig.java */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Boolean f94231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c f94232b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f94233c;

        f(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            if (jSONObject.opt("enabled") != null) {
                this.f94231a = Boolean.valueOf(jSONObject.optBoolean("enabled"));
            }
            this.f94232b = new c(jSONObject.optJSONObject("ipv4"));
            this.f94233c = new c(jSONObject.optJSONObject("ipv6"));
        }

        public Boolean a() {
            return this.f94231a;
        }

        public c b() {
            return this.f94232b;
        }

        public c c() {
            return this.f94233c;
        }
    }

    public a(JSONObject jSONObject) {
        this.f94210b = 10L;
        if (jSONObject == null) {
            return;
        }
        this.f94211c = jSONObject;
        this.f94210b = jSONObject.optLong("ttl", 300L);
        if (jSONObject.opt("timestamp") != null) {
            this.f94209a = jSONObject.optLong("timestamp");
        }
        if (this.f94209a == 0) {
            long jB = z.b();
            this.f94209a = jB;
            try {
                jSONObject.putOpt("timestamp", Long.valueOf(jB));
            } catch (JSONException unused) {
            }
        }
        this.f94213e = new b(jSONObject.optJSONObject("dns"));
        this.f94212d = new e(jSONObject.optJSONObject("region"));
        this.f94214f = new C1022a(jSONObject.optJSONObject("connection_check"));
        if (this.f94210b < 10) {
            this.f94210b = 10L;
        }
    }

    @Override // com.qiniu.android.utils.d.c
    public JSONObject a() {
        return this.f94211c;
    }

    public C1022a b() {
        return this.f94214f;
    }

    public b c() {
        return this.f94213e;
    }

    public JSONObject d() {
        return a();
    }

    public e e() {
        return this.f94212d;
    }

    public boolean f() {
        return z.b() < this.f94209a + this.f94210b;
    }
}