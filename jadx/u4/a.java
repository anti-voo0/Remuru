package u4;

import android.content.Context;
import com.amap.api.col.s.i0;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.LatLonSharePoint;
import com.amap.api.services.core.PoiItem;
import t4.l;

/* JADX INFO: compiled from: ShareSearch.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f118884b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f118885c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f118886d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f118887e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f118888f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f118889g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f118890h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f118891i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f118892j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f118893k = 3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f118894l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f118895m = 5;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f118896n = 6;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f118897o = 7;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f118898p = 8;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f118899q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f118900r = 1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f118901s = 2;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f118902t = 3;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f118903u = 4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f118904v = 5;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f118905w = 6;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f118906x = 7;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f118907y = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l f118908a;

    /* JADX INFO: renamed from: u4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ShareSearch.java */
    public interface InterfaceC1317a {
        void a(String str, int i10);

        void b(String str, int i10);

        void c(String str, int i10);

        void d(String str, int i10);

        void e(String str, int i10);

        void f(String str, int i10);
    }

    /* JADX INFO: compiled from: ShareSearch.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f118909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f118910b;

        public b(d dVar, int i10) {
            this.f118909a = dVar;
            this.f118910b = i10;
        }

        public int a() {
            return this.f118910b;
        }

        public d b() {
            return this.f118909a;
        }
    }

    /* JADX INFO: compiled from: ShareSearch.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f118911a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f118912b;

        public c(d dVar, int i10) {
            this.f118911a = dVar;
            this.f118912b = i10;
        }

        public int a() {
            return this.f118912b;
        }

        public d b() {
            return this.f118911a;
        }
    }

    /* JADX INFO: compiled from: ShareSearch.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private LatLonPoint f118913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private LatLonPoint f118914b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f118915c = "起点";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f118916d = "终点";

        public d(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
            this.f118913a = latLonPoint;
            this.f118914b = latLonPoint2;
        }

        public LatLonPoint a() {
            return this.f118913a;
        }

        public String b() {
            return this.f118915c;
        }

        public LatLonPoint c() {
            return this.f118914b;
        }

        public String d() {
            return this.f118916d;
        }

        public void e(String str) {
            this.f118915c = str;
        }

        public void f(String str) {
            this.f118916d = str;
        }
    }

    /* JADX INFO: compiled from: ShareSearch.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f118917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f118918b;

        public e(d dVar, int i10) {
            this.f118917a = dVar;
            this.f118918b = i10;
        }

        public d a() {
            return this.f118917a;
        }

        public int b() {
            return this.f118918b;
        }
    }

    /* JADX INFO: compiled from: ShareSearch.java */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f118919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f118920b;

        public f(d dVar, int i10) {
            this.f118919a = dVar;
            this.f118920b = i10;
        }

        public d a() {
            return this.f118919a;
        }

        public int b() {
            return this.f118920b;
        }
    }

    public a(Context context) {
        if (this.f118908a == null) {
            try {
                this.f118908a = new i0(context);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public String a(b bVar) throws AMapException {
        l lVar = this.f118908a;
        if (lVar == null) {
            return null;
        }
        lVar.l(bVar);
        return null;
    }

    public void b(b bVar) {
        l lVar = this.f118908a;
        if (lVar != null) {
            lVar.k(bVar);
        }
    }

    public String c(c cVar) throws AMapException {
        l lVar = this.f118908a;
        if (lVar == null) {
            return null;
        }
        lVar.i(cVar);
        return null;
    }

    public void d(c cVar) {
        l lVar = this.f118908a;
        if (lVar != null) {
            lVar.e(cVar);
        }
    }

    public String e(LatLonSharePoint latLonSharePoint) throws AMapException {
        l lVar = this.f118908a;
        if (lVar == null) {
            return null;
        }
        lVar.h(latLonSharePoint);
        return null;
    }

    public void f(LatLonSharePoint latLonSharePoint) {
        l lVar = this.f118908a;
        if (lVar != null) {
            lVar.j(latLonSharePoint);
        }
    }

    public String g(e eVar) throws AMapException {
        l lVar = this.f118908a;
        if (lVar == null) {
            return null;
        }
        lVar.d(eVar);
        return null;
    }

    public void h(e eVar) {
        l lVar = this.f118908a;
        if (lVar != null) {
            lVar.a(eVar);
        }
    }

    public String i(PoiItem poiItem) throws AMapException {
        l lVar = this.f118908a;
        if (lVar == null) {
            return null;
        }
        lVar.m(poiItem);
        return null;
    }

    public void j(PoiItem poiItem) {
        l lVar = this.f118908a;
        if (lVar != null) {
            lVar.g(poiItem);
        }
    }

    public String k(f fVar) throws AMapException {
        l lVar = this.f118908a;
        if (lVar == null) {
            return null;
        }
        lVar.f(fVar);
        return null;
    }

    public void l(f fVar) {
        l lVar = this.f118908a;
        if (lVar != null) {
            lVar.b(fVar);
        }
    }

    public void m(InterfaceC1317a interfaceC1317a) {
        l lVar = this.f118908a;
        if (lVar != null) {
            lVar.c(interfaceC1317a);
        }
    }
}