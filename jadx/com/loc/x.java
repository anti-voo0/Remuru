package com.loc;

import android.text.TextUtils;

/* JADX INFO: compiled from: SDKInfo.java */
/* JADX INFO: loaded from: classes5.dex */
@bb(a = "a")
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @bc(a = "a1", b = 6)
    private String f92824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @bc(a = "a2", b = 6)
    private String f92825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @bc(a = "a6", b = 2)
    private int f92826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @bc(a = "a3", b = 6)
    private String f92827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @bc(a = "a4", b = 6)
    private String f92828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @bc(a = "a5", b = 6)
    private String f92829f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f92830g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f92831h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f92832i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f92833j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f92834k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String[] f92835l;

    /* JADX INFO: compiled from: SDKInfo.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f92836a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f92837b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f92838c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f92839d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f92840e = true;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f92841f = "standard";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String[] f92842g = null;

        public a(String str, String str2, String str3) {
            this.f92836a = str2;
            this.f92837b = str2;
            this.f92839d = str3;
            this.f92838c = str;
        }

        public final a a(String str) {
            this.f92837b = str;
            return this;
        }

        public final a a(String[] strArr) {
            if (strArr != null) {
                this.f92842g = (String[]) strArr.clone();
            }
            return this;
        }

        public final x a() throws l {
            if (this.f92842g != null) {
                return new x(this, (byte) 0);
            }
            throw new l("sdk packages is null");
        }
    }

    private x() {
        this.f92826c = 1;
        this.f92835l = null;
    }

    public final String a() {
        if (TextUtils.isEmpty(this.f92833j) && !TextUtils.isEmpty(this.f92824a)) {
            this.f92833j = y.c(this.f92824a);
        }
        return this.f92833j;
    }

    public final String b() {
        return this.f92830g;
    }

    public final String c() {
        if (TextUtils.isEmpty(this.f92831h) && !TextUtils.isEmpty(this.f92825b)) {
            this.f92831h = y.c(this.f92825b);
        }
        return this.f92831h;
    }

    public final String d() {
        if (TextUtils.isEmpty(this.f92834k) && !TextUtils.isEmpty(this.f92829f)) {
            this.f92834k = y.c(this.f92829f);
        }
        if (TextUtils.isEmpty(this.f92834k)) {
            this.f92834k = "standard";
        }
        return this.f92834k;
    }

    public final boolean e() {
        return this.f92826c == 1;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (x.class != obj.getClass()) {
            return false;
        }
        try {
            if (this.f92833j.equals(((x) obj).f92833j) && this.f92830g.equals(((x) obj).f92830g)) {
                if (this.f92831h.equals(((x) obj).f92831h)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public final String[] f() {
        String[] strArr = this.f92835l;
        if ((strArr == null || strArr.length == 0) && !TextUtils.isEmpty(this.f92828e)) {
            this.f92835l = a(y.c(this.f92828e));
        }
        return (String[]) this.f92835l.clone();
    }

    private x(a aVar) {
        this.f92826c = 1;
        this.f92835l = null;
        this.f92830g = aVar.f92836a;
        this.f92831h = aVar.f92837b;
        this.f92833j = aVar.f92838c;
        this.f92832i = aVar.f92839d;
        this.f92826c = aVar.f92840e ? 1 : 0;
        this.f92834k = aVar.f92841f;
        this.f92835l = aVar.f92842g;
        this.f92825b = y.b(this.f92831h);
        this.f92824a = y.b(this.f92833j);
        this.f92827d = y.b(this.f92832i);
        this.f92828e = y.b(a(this.f92835l));
        this.f92829f = y.b(this.f92834k);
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

    /* synthetic */ x(a aVar, byte b10) {
        this(aVar);
    }

    public final void a(boolean z10) {
        this.f92826c = z10 ? 1 : 0;
    }

    private static String[] a(String str) {
        try {
            return str.split(";");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}