package com.amap.api.services.nearby;

import android.content.Context;
import com.amap.api.col.s.d3;
import com.amap.api.col.s.e0;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.tencent.mmkv.MMKV;
import t4.h;

/* JADX INFO: compiled from: NearbySearch.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f72075b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f72076c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static b f72077d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f72078a;

    /* JADX INFO: compiled from: NearbySearch.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f72079a;

        static {
            int[] iArr = new int[com.amap.api.services.nearby.c.values().length];
            f72079a = iArr;
            try {
                iArr[com.amap.api.services.nearby.c.DISTANCE_SEARCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f72079a[com.amap.api.services.nearby.c.DRIVING_DISTANCE_SEARCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.amap.api.services.nearby.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NearbySearch.java */
    public interface InterfaceC0718b {
        void a(int i10);

        void b(d dVar, int i10);

        void c(int i10);
    }

    /* JADX INFO: compiled from: NearbySearch.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private LatLonPoint f72080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.amap.api.services.nearby.c f72081b = com.amap.api.services.nearby.c.DISTANCE_SEARCH;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f72082c = 1000;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f72083d = AMapException.f71874h3;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f72084e = 1;

        public LatLonPoint a() {
            return this.f72080a;
        }

        public int b() {
            return this.f72084e;
        }

        public int c() {
            return this.f72082c;
        }

        public int d() {
            return this.f72083d;
        }

        public int e() {
            int i10 = a.f72079a[this.f72081b.ordinal()];
            return (i10 == 1 || i10 != 2) ? 0 : 1;
        }

        public void f(LatLonPoint latLonPoint) {
            this.f72080a = latLonPoint;
        }

        public void g(int i10) {
            if (i10 == 0 || i10 == 1) {
                this.f72084e = i10;
            } else {
                this.f72084e = 1;
            }
        }

        public void h(int i10) {
            if (i10 > 10000) {
                i10 = 10000;
            }
            this.f72082c = i10;
        }

        /* JADX WARN: Removed duplicated region for block: B:4:0x0003 A[PHI: r0
          0x0003: PHI (r0v2 int) = (r0v0 int), (r0v1 int) binds: [B:3:0x0001, B:6:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void i(int i10) {
            int i11 = 5;
            if (i10 < 5) {
                i10 = i11;
            } else {
                i11 = MMKV.f95338p;
                if (i10 > 86400) {
                }
            }
            this.f72083d = i10;
        }

        public void j(com.amap.api.services.nearby.c cVar) {
            this.f72081b = cVar;
        }
    }

    private b(Context context) {
        if (this.f72078a == null) {
            try {
                this.f72078a = new e0(context);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public static synchronized void c() {
        try {
            b bVar = f72077d;
            if (bVar != null) {
                try {
                    h hVar = bVar.f72078a;
                    if (hVar != null) {
                        hVar.destroy();
                    }
                    bVar.f72078a = null;
                } catch (Throwable th) {
                    d3.h(th, "NearbySearch", "destryoy");
                }
            }
            f72077d = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized b d(Context context) {
        try {
            if (f72077d == null) {
                f72077d = new b(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f72077d;
    }

    public synchronized void a(InterfaceC0718b interfaceC0718b) {
        h hVar = this.f72078a;
        if (hVar != null) {
            hVar.b(interfaceC0718b);
        }
    }

    public void b() {
        h hVar = this.f72078a;
        if (hVar != null) {
            hVar.f();
        }
    }

    public synchronized void e(InterfaceC0718b interfaceC0718b) {
        h hVar = this.f72078a;
        if (hVar != null) {
            hVar.e(interfaceC0718b);
        }
    }

    public d f(c cVar) throws AMapException {
        h hVar = this.f72078a;
        if (hVar != null) {
            return hVar.g(cVar);
        }
        return null;
    }

    public void g(c cVar) {
        h hVar = this.f72078a;
        if (hVar != null) {
            hVar.i(cVar);
        }
    }

    public void h(String str) {
        h hVar = this.f72078a;
        if (hVar != null) {
            hVar.c(str);
        }
    }

    public synchronized void i(f fVar, int i10) {
        h hVar = this.f72078a;
        if (hVar != null) {
            hVar.d(fVar, i10);
        }
    }

    public synchronized void j() {
        h hVar = this.f72078a;
        if (hVar != null) {
            hVar.a();
        }
    }

    public void k(e eVar) {
        h hVar = this.f72078a;
        if (hVar != null) {
            hVar.h(eVar);
        }
    }
}