package com.qiniu.android.http.networkStatus;

import com.qiniu.android.utils.d;
import com.qiniu.android.utils.z;
import org.json.JSONObject;

/* JADX INFO: compiled from: NetworkStatusManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f93805b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final int f93806c = 600;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f93807a;

    /* JADX INFO: renamed from: com.qiniu.android.http.networkStatus.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NetworkStatusManager.java */
    public static class C1009a implements d.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f93808a;

        @Override // com.qiniu.android.utils.d.c
        public JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("speed", this.f93808a);
            } catch (Exception unused) {
            }
            return jSONObject;
        }

        public int c() {
            return this.f93808a;
        }

        public void d(int i10) {
            this.f93808a = i10;
        }

        private C1009a() {
            this.f93808a = 600;
        }

        public C1009a(JSONObject jSONObject) {
            this.f93808a = 600;
            if (jSONObject == null) {
                return;
            }
            try {
                this.f93808a = jSONObject.getInt("speed");
            } catch (Exception unused) {
            }
        }
    }

    private a() {
        d.b bVar = new d.b(C1009a.class);
        bVar.c("v2");
        bVar.b(10);
        this.f93807a = bVar.a();
    }

    public static a a() {
        return f93805b;
    }

    @Deprecated
    public static String c(String str, String str2) {
        return z.m(str2, str);
    }

    public static String d(String str, String str2, String str3) {
        return z.n(str, str3, str2);
    }

    public C1009a b(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        d.c cVarD = this.f93807a.d(str);
        return cVarD instanceof C1009a ? (C1009a) cVarD : new C1009a();
    }

    public void e(String str, int i10) {
        if (str == null || str.isEmpty()) {
            return;
        }
        C1009a c1009a = new C1009a();
        c1009a.f93808a = i10;
        this.f93807a.c(str, c1009a, false);
    }
}