package com.amap.api.services.poisearch;

import android.content.Context;
import com.amap.api.col.s.d3;
import com.amap.api.col.s.f0;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import java.util.List;
import t4.i;

/* JADX INFO: compiled from: PoiSearch.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f72112b = "en";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f72113c = "zh-CN";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f72114d = "all";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f72115e = "base";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f72116a;

    /* JADX INFO: compiled from: PoiSearch.java */
    public interface a {
        void a(com.amap.api.services.poisearch.a aVar, int i10);

        void b(PoiItem poiItem, int i10);
    }

    /* JADX INFO: renamed from: com.amap.api.services.poisearch.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PoiSearch.java */
    public static class C0719b implements Cloneable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f72117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f72118b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f72119c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f72120d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f72121e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f72122f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f72123g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f72124h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f72125i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f72126j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private LatLonPoint f72127k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f72128l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f72129m;

        public C0719b(String str, String str2) {
            this(str, str2, null);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0719b clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e10) {
                d3.h(e10, "PoiSearch", "queryclone");
            }
            C0719b c0719b = new C0719b(this.f72117a, this.f72118b, this.f72119c);
            c0719b.v(this.f72120d);
            c0719b.w(this.f72121e);
            c0719b.x(this.f72122f);
            c0719b.f72123g = this.f72123g;
            c0719b.f72124h = this.f72124h;
            c0719b.f72125i = this.f72125i;
            c0719b.f72127k = this.f72127k;
            c0719b.f72126j = this.f72126j;
            c0719b.f72128l = this.f72128l;
            c0719b.f72129m = this.f72129m;
            return c0719b;
        }

        public String b() {
            return this.f72125i;
        }

        public String c() {
            String str = this.f72118b;
            return (str == null || str.equals("00") || this.f72118b.equals("00|")) ? "" : this.f72118b;
        }

        public String d() {
            return this.f72119c;
        }

        public boolean e() {
            return this.f72123g;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0719b c0719b = (C0719b) obj;
            String str = this.f72118b;
            if (str == null) {
                if (c0719b.f72118b != null) {
                    return false;
                }
            } else if (!str.equals(c0719b.f72118b)) {
                return false;
            }
            String str2 = this.f72119c;
            if (str2 == null) {
                if (c0719b.f72119c != null) {
                    return false;
                }
            } else if (!str2.equals(c0719b.f72119c)) {
                return false;
            }
            String str3 = this.f72122f;
            if (str3 == null) {
                if (c0719b.f72122f != null) {
                    return false;
                }
            } else if (!str3.equals(c0719b.f72122f)) {
                return false;
            }
            if (this.f72120d != c0719b.f72120d || this.f72121e != c0719b.f72121e) {
                return false;
            }
            String str4 = this.f72117a;
            if (str4 == null) {
                if (c0719b.f72117a != null) {
                    return false;
                }
            } else if (!str4.equals(c0719b.f72117a)) {
                return false;
            }
            String str5 = this.f72125i;
            if (str5 == null) {
                if (c0719b.f72125i != null) {
                    return false;
                }
            } else if (!str5.equals(c0719b.f72125i)) {
                return false;
            }
            if (this.f72123g != c0719b.f72123g || this.f72124h != c0719b.f72124h || this.f72128l != c0719b.f72128l) {
                return false;
            }
            String str6 = this.f72129m;
            if (str6 == null) {
                if (c0719b.f72129m != null) {
                    return false;
                }
            } else if (!str6.equals(c0719b.f72129m)) {
                return false;
            }
            return true;
        }

        public String f() {
            return this.f72129m;
        }

        public LatLonPoint g() {
            return this.f72127k;
        }

        public int h() {
            return this.f72120d;
        }

        public int hashCode() {
            String str = this.f72118b;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            String str2 = this.f72119c;
            int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.f72123g ? 1231 : 1237)) * 31) + (this.f72124h ? 1231 : 1237)) * 31;
            String str3 = this.f72122f;
            int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f72120d) * 31) + this.f72121e) * 31;
            String str4 = this.f72117a;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.f72125i;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        public int i() {
            return this.f72121e;
        }

        protected String j() {
            return this.f72122f;
        }

        public String k() {
            return this.f72117a;
        }

        public boolean l() {
            return this.f72126j;
        }

        public boolean m() {
            return this.f72124h;
        }

        public boolean n() {
            return this.f72128l;
        }

        public boolean o(C0719b c0719b) {
            if (c0719b == null) {
                return false;
            }
            if (c0719b == this) {
                return true;
            }
            return b.a(c0719b.f72117a, this.f72117a) && b.a(c0719b.f72118b, this.f72118b) && b.a(c0719b.f72122f, this.f72122f) && b.a(c0719b.f72119c, this.f72119c) && b.a(c0719b.f72129m, this.f72129m) && b.a(c0719b.f72125i, this.f72125i) && c0719b.f72123g == this.f72123g && c0719b.f72121e == this.f72121e && c0719b.f72126j == this.f72126j && c0719b.f72128l == this.f72128l;
        }

        public void p(boolean z10) {
            this.f72124h = z10;
        }

        public void q(String str) {
            this.f72125i = str;
        }

        public void r(boolean z10) {
            this.f72123g = z10;
        }

        public void s(boolean z10) {
            this.f72126j = z10;
        }

        public void t(String str) {
            this.f72129m = str;
        }

        public void u(LatLonPoint latLonPoint) {
            this.f72127k = latLonPoint;
        }

        public void v(int i10) {
            if (i10 <= 0) {
                i10 = 1;
            }
            this.f72120d = i10;
        }

        public void w(int i10) {
            if (i10 <= 0) {
                this.f72121e = 20;
            } else if (i10 > 30) {
                this.f72121e = 30;
            } else {
                this.f72121e = i10;
            }
        }

        public void x(String str) {
            if ("en".equals(str)) {
                this.f72122f = "en";
            } else {
                this.f72122f = "zh-CN";
            }
        }

        public void y(boolean z10) {
            this.f72128l = z10;
        }

        public C0719b(String str, String str2, String str3) {
            this.f72120d = 1;
            this.f72121e = 20;
            this.f72122f = "zh-CN";
            this.f72123g = false;
            this.f72124h = false;
            this.f72126j = true;
            this.f72128l = true;
            this.f72129m = "base";
            this.f72117a = str;
            this.f72118b = str2;
            this.f72119c = str3;
        }
    }

    public b(Context context, C0719b c0719b) {
        this.f72116a = null;
        try {
            this.f72116a = new f0(context, c0719b);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    static /* synthetic */ boolean a(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }

    public c b() {
        i iVar = this.f72116a;
        if (iVar != null) {
            return iVar.d();
        }
        return null;
    }

    public String c() {
        i iVar = this.f72116a;
        if (iVar != null) {
            return iVar.j();
        }
        return null;
    }

    public C0719b d() {
        i iVar = this.f72116a;
        if (iVar != null) {
            return iVar.a();
        }
        return null;
    }

    public com.amap.api.services.poisearch.a e() throws AMapException {
        i iVar = this.f72116a;
        if (iVar != null) {
            return iVar.b();
        }
        return null;
    }

    public void f() {
        i iVar = this.f72116a;
        if (iVar != null) {
            iVar.g();
        }
    }

    public PoiItem g(String str) throws AMapException {
        i iVar = this.f72116a;
        if (iVar != null) {
            return iVar.k(str);
        }
        return null;
    }

    public void h(String str) {
        i iVar = this.f72116a;
        if (iVar != null) {
            iVar.c(str);
        }
    }

    public void i(c cVar) {
        i iVar = this.f72116a;
        if (iVar != null) {
            iVar.i(cVar);
        }
    }

    public void j(String str) {
        i iVar = this.f72116a;
        if (iVar != null) {
            iVar.f(str);
        }
    }

    public void k(a aVar) {
        i iVar = this.f72116a;
        if (iVar != null) {
            iVar.e(aVar);
        }
    }

    public void l(C0719b c0719b) {
        i iVar = this.f72116a;
        if (iVar != null) {
            iVar.h(c0719b);
        }
    }

    /* JADX INFO: compiled from: PoiSearch.java */
    public static class c implements Cloneable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f72130h = "Bound";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final String f72131i = "Polygon";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final String f72132j = "Rectangle";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final String f72133k = "Ellipse";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private LatLonPoint f72134a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private LatLonPoint f72135b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f72136c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private LatLonPoint f72137d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f72138e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f72139f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private List<LatLonPoint> f72140g;

        public c(LatLonPoint latLonPoint, int i10) {
            this.f72139f = true;
            this.f72138e = "Bound";
            this.f72136c = i10;
            this.f72137d = latLonPoint;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e10) {
                d3.h(e10, "PoiSearch", "SearchBoundClone");
            }
            return new c(this.f72134a, this.f72135b, this.f72136c, this.f72137d, this.f72138e, this.f72140g, this.f72139f);
        }

        public LatLonPoint b() {
            return this.f72137d;
        }

        public LatLonPoint c() {
            return this.f72134a;
        }

        public List<LatLonPoint> d() {
            return this.f72140g;
        }

        public int e() {
            return this.f72136c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            LatLonPoint latLonPoint = this.f72137d;
            if (latLonPoint == null) {
                if (cVar.f72137d != null) {
                    return false;
                }
            } else if (!latLonPoint.equals(cVar.f72137d)) {
                return false;
            }
            if (this.f72139f != cVar.f72139f) {
                return false;
            }
            LatLonPoint latLonPoint2 = this.f72134a;
            if (latLonPoint2 == null) {
                if (cVar.f72134a != null) {
                    return false;
                }
            } else if (!latLonPoint2.equals(cVar.f72134a)) {
                return false;
            }
            LatLonPoint latLonPoint3 = this.f72135b;
            if (latLonPoint3 == null) {
                if (cVar.f72135b != null) {
                    return false;
                }
            } else if (!latLonPoint3.equals(cVar.f72135b)) {
                return false;
            }
            List<LatLonPoint> list = this.f72140g;
            if (list == null) {
                if (cVar.f72140g != null) {
                    return false;
                }
            } else if (!list.equals(cVar.f72140g)) {
                return false;
            }
            if (this.f72136c != cVar.f72136c) {
                return false;
            }
            String str = this.f72138e;
            if (str == null) {
                if (cVar.f72138e != null) {
                    return false;
                }
            } else if (!str.equals(cVar.f72138e)) {
                return false;
            }
            return true;
        }

        public String f() {
            return this.f72138e;
        }

        public LatLonPoint g() {
            return this.f72135b;
        }

        public boolean h() {
            return this.f72139f;
        }

        public int hashCode() {
            LatLonPoint latLonPoint = this.f72137d;
            int iHashCode = ((((latLonPoint == null ? 0 : latLonPoint.hashCode()) + 31) * 31) + (this.f72139f ? 1231 : 1237)) * 31;
            LatLonPoint latLonPoint2 = this.f72134a;
            int iHashCode2 = (iHashCode + (latLonPoint2 == null ? 0 : latLonPoint2.hashCode())) * 31;
            LatLonPoint latLonPoint3 = this.f72135b;
            int iHashCode3 = (iHashCode2 + (latLonPoint3 == null ? 0 : latLonPoint3.hashCode())) * 31;
            List<LatLonPoint> list = this.f72140g;
            int iHashCode4 = (((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + this.f72136c) * 31;
            String str = this.f72138e;
            return iHashCode4 + (str != null ? str.hashCode() : 0);
        }

        public c(LatLonPoint latLonPoint, int i10, boolean z10) {
            this.f72138e = "Bound";
            this.f72136c = i10;
            this.f72137d = latLonPoint;
            this.f72139f = z10;
        }

        public c(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
            this.f72136c = 1500;
            this.f72139f = true;
            this.f72138e = "Rectangle";
            this.f72134a = latLonPoint;
            this.f72135b = latLonPoint2;
            if (latLonPoint.b() >= this.f72135b.b() || this.f72134a.c() >= this.f72135b.c()) {
                new IllegalArgumentException("invalid rect ").printStackTrace();
            }
            this.f72137d = new LatLonPoint((this.f72135b.b() + this.f72134a.b()) / 2.0d, (this.f72135b.c() + this.f72134a.c()) / 2.0d);
        }

        public c(List<LatLonPoint> list) {
            this.f72136c = 1500;
            this.f72139f = true;
            this.f72138e = "Polygon";
            this.f72140g = list;
        }

        private c(LatLonPoint latLonPoint, LatLonPoint latLonPoint2, int i10, LatLonPoint latLonPoint3, String str, List<LatLonPoint> list, boolean z10) {
            this.f72134a = latLonPoint;
            this.f72135b = latLonPoint2;
            this.f72136c = i10;
            this.f72137d = latLonPoint3;
            this.f72138e = str;
            this.f72140g = list;
            this.f72139f = z10;
        }
    }
}