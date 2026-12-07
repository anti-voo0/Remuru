package com.qiniu.android.storage;

import org.json.JSONObject;

/* JADX INFO: compiled from: UploadData.java */
/* JADX INFO: loaded from: classes5.dex */
class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long f94267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f94268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f94269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f94270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f94271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f94272f = b.NeedToCheck;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f94273g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    byte[] f94274h;

    /* JADX INFO: compiled from: UploadData.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f94275a;

        static {
            int[] iArr = new int[b.values().length];
            f94275a = iArr;
            try {
                iArr[b.NeedToCheck.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f94275a[b.WaitToUpload.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f94275a[b.Uploading.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f94275a[b.Complete.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: UploadData.java */
    enum b {
        NeedToCheck,
        WaitToUpload,
        Uploading,
        Complete;

        static int b(b bVar) {
            return bVar.ordinal();
        }

        private int d() {
            return ordinal();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b e(int i10) {
            b[] bVarArrValues = values();
            return (i10 < 0 || i10 >= bVarArrValues.length) ? NeedToCheck : bVarArrValues[i10];
        }
    }

    v(long j10, int i10, int i11) {
        this.f94273g = 0L;
        this.f94267a = j10;
        this.f94268b = i10;
        this.f94269c = i11;
        this.f94273g = 0L;
    }

    static v c(JSONObject jSONObject) throws Exception {
        if (jSONObject == null) {
            return null;
        }
        long j10 = jSONObject.getLong("offset");
        int i10 = jSONObject.getInt("size");
        int i11 = jSONObject.getInt("index");
        String strOptString = jSONObject.optString("etag");
        b bVarE = b.e(jSONObject.getInt("state"));
        String strOptString2 = jSONObject.optString("md5");
        v vVar = new v(j10, i10, i11);
        vVar.f94271e = strOptString;
        vVar.f94270d = strOptString2;
        vVar.f94272f = bVarE;
        vVar.f94273g = 0L;
        return vVar;
    }

    void a() {
        b bVar = this.f94272f;
        if ((bVar == b.WaitToUpload || bVar == b.Uploading) && this.f94274h == null) {
            this.f94272f = b.NeedToCheck;
        }
    }

    void b() {
        this.f94271e = null;
        this.f94270d = null;
        this.f94272f = b.NeedToCheck;
    }

    b d() {
        return this.f94272f;
    }

    boolean e() {
        return this.f94272f == b.Complete;
    }

    boolean f() {
        int i10 = a.f94275a[this.f94272f.ordinal()];
        return i10 == 1 || i10 == 2;
    }

    void g(long j10) {
        this.f94273g = j10;
    }

    JSONObject h() throws Exception {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("offset", Long.valueOf(this.f94267a));
        jSONObject.putOpt("size", Integer.valueOf(this.f94268b));
        jSONObject.putOpt("index", Integer.valueOf(this.f94269c));
        jSONObject.putOpt("etag", this.f94271e);
        jSONObject.putOpt("md5", this.f94270d);
        jSONObject.putOpt("state", Integer.valueOf(b.b(this.f94272f)));
        return jSONObject;
    }

    void i(b bVar) {
        int i10 = a.f94275a[bVar.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            this.f94273g = 0L;
            this.f94271e = null;
        } else if (i10 == 4) {
            this.f94274h = null;
        }
        this.f94272f = bVar;
    }

    long j() {
        return this.f94272f == b.Complete ? this.f94268b : this.f94273g;
    }
}