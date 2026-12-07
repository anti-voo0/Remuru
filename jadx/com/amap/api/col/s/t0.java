package com.amap.api.col.s;

import android.text.TextUtils;

/* JADX INFO: compiled from: SDKInfo.java */
/* JADX INFO: loaded from: classes3.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f71440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f71441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f71442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f71443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f71444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f71445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f71446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f71447h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f71448i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f71449j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f71450k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String[] f71451l;

    /* JADX INFO: compiled from: SDKInfo.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f71452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f71453b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f71454c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f71455d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f71456e = true;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f71457f = "standard";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String[] f71458g = null;

        public a(String str, String str2, String str3) {
            this.f71452a = str2;
            this.f71453b = str2;
            this.f71455d = str3;
            this.f71454c = str;
        }

        public final a a(String str) {
            this.f71453b = str;
            return this;
        }

        public final a b(boolean z10) {
            this.f71456e = z10;
            return this;
        }

        public final a c(String[] strArr) {
            if (strArr != null) {
                this.f71458g = (String[]) strArr.clone();
            }
            return this;
        }

        public final t0 d() throws bh {
            if (this.f71458g != null) {
                return new t0(this, (byte) 0);
            }
            throw new bh("sdk packages is null");
        }
    }

    /* synthetic */ t0(a aVar, byte b10) {
        this(aVar);
    }

    private static String a(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            for (String str : strArr) {
                sb2.append(str);
                sb2.append(";");
            }
            return sb2.toString();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private static String[] c(String str) {
        try {
            return str.split(";");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public final void b() {
        this.f71442c = 1;
    }

    public final String d() {
        if (TextUtils.isEmpty(this.f71449j) && !TextUtils.isEmpty(this.f71440a)) {
            this.f71449j = u0.u(this.f71440a);
        }
        return this.f71449j;
    }

    public final String e() {
        return this.f71446g;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (t0.class != obj.getClass()) {
            return false;
        }
        try {
            if (this.f71449j.equals(((t0) obj).f71449j) && this.f71446g.equals(((t0) obj).f71446g)) {
                if (this.f71447h.equals(((t0) obj).f71447h)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public final String f() {
        if (TextUtils.isEmpty(this.f71447h) && !TextUtils.isEmpty(this.f71441b)) {
            this.f71447h = u0.u(this.f71441b);
        }
        return this.f71447h;
    }

    public final String g() {
        if (TextUtils.isEmpty(this.f71450k) && !TextUtils.isEmpty(this.f71445f)) {
            this.f71450k = u0.u(this.f71445f);
        }
        if (TextUtils.isEmpty(this.f71450k)) {
            this.f71450k = "standard";
        }
        return this.f71450k;
    }

    public final boolean h() {
        return this.f71442c == 1;
    }

    public final String[] i() {
        String[] strArr = this.f71451l;
        if ((strArr == null || strArr.length == 0) && !TextUtils.isEmpty(this.f71444e)) {
            this.f71451l = c(u0.u(this.f71444e));
        }
        return (String[]) this.f71451l.clone();
    }

    private t0() {
        this.f71442c = 1;
        this.f71451l = null;
    }

    private t0(a aVar) {
        this.f71442c = 1;
        this.f71451l = null;
        this.f71446g = aVar.f71452a;
        this.f71447h = aVar.f71453b;
        this.f71449j = aVar.f71454c;
        this.f71448i = aVar.f71455d;
        this.f71442c = aVar.f71456e ? 1 : 0;
        this.f71450k = aVar.f71457f;
        this.f71451l = aVar.f71458g;
        this.f71441b = u0.r(this.f71447h);
        this.f71440a = u0.r(this.f71449j);
        this.f71443d = u0.r(this.f71448i);
        this.f71444e = u0.r(a(this.f71451l));
        this.f71445f = u0.r(this.f71450k);
    }
}