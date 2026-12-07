package com.amap.api.col.s;

import java.util.HashMap;

/* JADX INFO: compiled from: RequestCacheControl.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile e f70980b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<String, f> f70981a = new HashMap<>();

    /* JADX INFO: compiled from: RequestCacheControl.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f70982a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f70983b = 86400;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f70984c = 10;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private double f70985d = 0.0d;

        a() {
        }

        public final void a(double d10) {
            this.f70985d = d10;
        }

        public final void b(int i10) {
            this.f70984c = i10;
        }

        public final void c(long j10) {
            this.f70983b = j10;
        }

        public final void d(boolean z10) {
            this.f70982a = z10;
        }

        public final boolean e() {
            return this.f70982a;
        }

        public final long f() {
            return this.f70983b;
        }

        public final int g() {
            return this.f70984c;
        }

        public final double h() {
            return this.f70985d;
        }
    }

    /* JADX INFO: compiled from: RequestCacheControl.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f70986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f70987b;

        b() {
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                String str = this.f70986a;
                if (str == null) {
                    return bVar.f70986a == null && this.f70987b == bVar.f70987b;
                }
                if (str.equals(bVar.f70986a) && this.f70987b == bVar.f70987b) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            String str = this.f70986a;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            Object obj = this.f70987b;
            return iHashCode + (obj != null ? obj.hashCode() : 0);
        }
    }

    /* JADX INFO: compiled from: RequestCacheControl.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f70988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f70989b;

        public c(Object obj, boolean z10) {
            this.f70988a = obj;
            this.f70989b = z10;
        }
    }

    public static e b() {
        if (f70980b == null) {
            synchronized (e.class) {
                try {
                    if (f70980b == null) {
                        f70980b = new e();
                    }
                } finally {
                }
            }
        }
        return f70980b;
    }

    public final c a(b bVar) {
        c cVarA;
        if (bVar == null) {
            return null;
        }
        for (f fVar : this.f70981a.values()) {
            if (fVar != null && (cVarA = fVar.a(bVar)) != null) {
                return cVarA;
            }
        }
        return null;
    }

    public final synchronized f c(String str) {
        return this.f70981a.get(str);
    }

    public final void d(a aVar) {
        if (aVar == null) {
            return;
        }
        for (f fVar : this.f70981a.values()) {
            if (fVar != null) {
                fVar.c(aVar);
            }
        }
    }

    public final void e(b bVar, Object obj) {
        for (f fVar : this.f70981a.values()) {
            if (fVar != null) {
                fVar.d(bVar, obj);
            }
        }
    }

    public final void f(String str, a aVar) {
        f fVar;
        if (str == null || aVar == null || (fVar = this.f70981a.get(str)) == null) {
            return;
        }
        fVar.c(aVar);
    }

    public final synchronized void g(String str, f fVar) {
        this.f70981a.put(str, fVar);
    }

    public final boolean h(b bVar) {
        if (bVar == null) {
            return false;
        }
        for (f fVar : this.f70981a.values()) {
            if (fVar != null && fVar.h(bVar)) {
                return true;
            }
        }
        return false;
    }
}