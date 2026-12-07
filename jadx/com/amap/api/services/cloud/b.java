package com.amap.api.services.cloud;

import android.content.Context;
import com.amap.api.col.s.d3;
import com.amap.api.col.s.u3;
import com.amap.api.col.s.x;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: CloudSearch.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private t4.c f71838a;

    /* JADX INFO: compiled from: CloudSearch.java */
    public interface a {
        void a(CloudItemDetail cloudItemDetail, int i10);

        void b(com.amap.api.services.cloud.a aVar, int i10);
    }

    public b(Context context) {
        if (this.f71838a == null) {
            try {
                this.f71838a = new x(context);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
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

    public void b(C0715b c0715b) {
        t4.c cVar = this.f71838a;
        if (cVar != null) {
            cVar.a(c0715b);
        }
    }

    public void c(String str, String str2) {
        t4.c cVar = this.f71838a;
        if (cVar != null) {
            cVar.b(str, str2);
        }
    }

    public void d(a aVar) {
        t4.c cVar = this.f71838a;
        if (cVar != null) {
            cVar.c(aVar);
        }
    }

    /* JADX INFO: compiled from: CloudSearch.java */
    public static class c implements Cloneable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f71847h = "Bound";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final String f71848i = "Polygon";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final String f71849j = "Rectangle";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final String f71850k = "Local";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private LatLonPoint f71851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private LatLonPoint f71852b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f71853c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private LatLonPoint f71854d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f71855e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<LatLonPoint> f71856f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f71857g;

        public c(LatLonPoint latLonPoint, int i10) {
            this.f71855e = "Bound";
            this.f71853c = i10;
            this.f71854d = latLonPoint;
        }

        private List<LatLonPoint> a() {
            if (this.f71856f == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (LatLonPoint latLonPoint : this.f71856f) {
                arrayList.add(new LatLonPoint(latLonPoint.b(), latLonPoint.c()));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e10) {
                e10.printStackTrace();
            }
            return h().equals("Bound") ? new c(this.f71854d, this.f71853c) : h().equals("Polygon") ? new c(a()) : h().equals("Local") ? new c(this.f71857g) : new c(this.f71851a, this.f71852b);
        }

        public LatLonPoint c() {
            return this.f71854d;
        }

        public String d() {
            return this.f71857g;
        }

        public LatLonPoint e() {
            return this.f71851a;
        }

        public boolean equals(Object obj) {
            if (obj != null && (obj instanceof c)) {
                c cVar = (c) obj;
                if (h().equalsIgnoreCase(cVar.h())) {
                    if (h().equals("Bound")) {
                        if (cVar.f71854d.equals(this.f71854d) && cVar.f71853c == this.f71853c) {
                            return true;
                        }
                    } else if (h().equals("Polygon")) {
                        List<LatLonPoint> list = cVar.f71856f;
                        List<LatLonPoint> list2 = this.f71856f;
                        if (list == null && list2 == null) {
                            return true;
                        }
                        if (list != null && list2 != null && list.size() == list2.size()) {
                            int size = list.size();
                            for (int i10 = 0; i10 < size; i10++) {
                                if (list.get(i10).equals(list2.get(i10))) {
                                }
                            }
                            return true;
                        }
                    } else {
                        if (h().equals("Local")) {
                            return cVar.f71857g.equals(this.f71857g);
                        }
                        if (cVar.f71851a.equals(this.f71851a) && cVar.f71852b.equals(this.f71852b)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        public List<LatLonPoint> f() {
            return this.f71856f;
        }

        public int g() {
            return this.f71853c;
        }

        public String h() {
            return this.f71855e;
        }

        public int hashCode() {
            LatLonPoint latLonPoint = this.f71854d;
            int iHashCode = ((latLonPoint == null ? 0 : latLonPoint.hashCode()) + 31) * 31;
            LatLonPoint latLonPoint2 = this.f71851a;
            int iHashCode2 = (iHashCode + (latLonPoint2 == null ? 0 : latLonPoint2.hashCode())) * 31;
            LatLonPoint latLonPoint3 = this.f71852b;
            int iHashCode3 = (iHashCode2 + (latLonPoint3 == null ? 0 : latLonPoint3.hashCode())) * 31;
            List<LatLonPoint> list = this.f71856f;
            int iHashCode4 = (((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + this.f71853c) * 31;
            String str = this.f71855e;
            int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f71857g;
            return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
        }

        public LatLonPoint i() {
            return this.f71852b;
        }

        public c(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
            this.f71855e = "Rectangle";
            this.f71851a = latLonPoint;
            this.f71852b = latLonPoint2;
            if (latLonPoint == null || latLonPoint2 == null || latLonPoint.b() >= this.f71852b.b() || this.f71851a.c() >= this.f71852b.c()) {
                new IllegalArgumentException("invalid rect ").printStackTrace();
            }
        }

        public c(List<LatLonPoint> list) {
            this.f71855e = "Polygon";
            this.f71856f = list;
        }

        public c(String str) {
            this.f71855e = "Local";
            this.f71857g = str;
        }
    }

    /* JADX INFO: compiled from: CloudSearch.java */
    public static class d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f71858d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f71859e = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f71860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f71861b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f71862c;

        public d(String str, boolean z10) {
            this.f71860a = 0;
            this.f71861b = str;
            this.f71862c = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f71862c != dVar.f71862c) {
                return false;
            }
            String str = this.f71861b;
            if (str == null) {
                if (dVar.f71861b != null) {
                    return false;
                }
            } else if (!str.equals(dVar.f71861b)) {
                return false;
            }
            return this.f71860a == dVar.f71860a;
        }

        public int hashCode() {
            int i10 = ((this.f71862c ? 1231 : 1237) + 31) * 31;
            String str = this.f71861b;
            return ((i10 + (str == null ? 0 : str.hashCode())) * 31) + this.f71860a;
        }

        public String toString() {
            if (!d3.i(this.f71861b)) {
                return this.f71862c ? android.support.v4.media.c.a(new StringBuilder(), this.f71861b, ":asc") : android.support.v4.media.c.a(new StringBuilder(), this.f71861b, ":desc");
            }
            int i10 = this.f71860a;
            return i10 == 0 ? "_weight:desc" : i10 == 1 ? "_distance:asc" : "";
        }

        public d(int i10) {
            this.f71862c = true;
            this.f71860a = i10;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.services.cloud.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CloudSearch.java */
    public static class C0715b implements Cloneable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f71839a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f71842d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private c f71843e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private d f71844f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f71840b = 1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f71841c = 20;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ArrayList<u3> f71845g = new ArrayList<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private List<String> f71846h = new ArrayList();

        public C0715b(String str, String str2, c cVar) throws AMapException {
            if (d3.i(str) || cVar == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            this.f71842d = str;
            this.f71839a = str2;
            this.f71843e = cVar;
        }

        public void a(String str, String str2, String str3) {
            this.f71845g.add(new u3(str, str2, str3));
        }

        public void b(String str, String str2) {
            if (str == null || str2 == null) {
                return;
            }
            this.f71846h.add(str.concat(str2));
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public C0715b clone() {
            C0715b c0715b;
            AMapException e10;
            ArrayList<u3> arrayList;
            try {
                super.clone();
            } catch (CloneNotSupportedException e11) {
                e11.printStackTrace();
            }
            ArrayList arrayList2 = null;
            try {
                c0715b = new C0715b(this.f71842d, this.f71839a, this.f71843e);
                try {
                    c0715b.f71840b = this.f71840b;
                    c0715b.o(this.f71841c);
                    c0715b.f71844f = j();
                    if (this.f71845g == null) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList<>();
                        arrayList.addAll(this.f71845g);
                    }
                    c0715b.f71845g = arrayList;
                    if (this.f71846h != null) {
                        arrayList2 = new ArrayList();
                        arrayList2.addAll(this.f71846h);
                    }
                    c0715b.f71846h = arrayList2;
                } catch (AMapException e12) {
                    e10 = e12;
                    e10.printStackTrace();
                }
            } catch (AMapException e13) {
                c0715b = null;
                e10 = e13;
            }
            return c0715b == null ? new C0715b() : c0715b;
        }

        public c d() {
            return this.f71843e;
        }

        public String e() {
            StringBuffer stringBuffer = new StringBuffer();
            try {
                int size = this.f71845g.size();
                for (int i10 = 0; i10 < size; i10++) {
                    u3 u3Var = this.f71845g.get(i10);
                    stringBuffer.append(u3Var.a());
                    stringBuffer.append(">=");
                    stringBuffer.append(u3Var.b());
                    stringBuffer.append("&&");
                    stringBuffer.append(u3Var.a());
                    stringBuffer.append("<=");
                    stringBuffer.append(u3Var.c());
                    if (i10 != size - 1) {
                        stringBuffer.append("&&");
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return stringBuffer.toString();
        }

        public boolean equals(Object obj) {
            if (obj != null && (obj instanceof C0715b)) {
                if (obj == this) {
                    return true;
                }
                C0715b c0715b = (C0715b) obj;
                if (l(c0715b) && c0715b.f71840b == this.f71840b) {
                    return true;
                }
            }
            return false;
        }

        public String f() {
            StringBuffer stringBuffer = new StringBuffer();
            try {
                int size = this.f71846h.size();
                for (int i10 = 0; i10 < size; i10++) {
                    stringBuffer.append(this.f71846h.get(i10));
                    if (i10 != size - 1) {
                        stringBuffer.append("&&");
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return stringBuffer.toString();
        }

        public int g() {
            return this.f71840b;
        }

        public int h() {
            return this.f71841c;
        }

        public int hashCode() {
            ArrayList<u3> arrayList = this.f71845g;
            int iHashCode = ((arrayList == null ? 0 : arrayList.hashCode()) + 31) * 31;
            List<String> list = this.f71846h;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            c cVar = this.f71843e;
            int iHashCode3 = (((((iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31) + this.f71840b) * 31) + this.f71841c) * 31;
            String str = this.f71839a;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            d dVar = this.f71844f;
            int iHashCode5 = (iHashCode4 + (dVar == null ? 0 : dVar.hashCode())) * 31;
            String str2 = this.f71842d;
            return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
        }

        public String i() {
            return this.f71839a;
        }

        public d j() {
            return this.f71844f;
        }

        public String k() {
            return this.f71842d;
        }

        public boolean l(C0715b c0715b) {
            if (c0715b != null) {
                if (c0715b != this) {
                    if (b.a(c0715b.f71839a, this.f71839a) && b.a(c0715b.k(), k()) && b.a(c0715b.f(), f()) && b.a(c0715b.e(), e()) && c0715b.f71841c == this.f71841c) {
                        c cVarD = c0715b.d();
                        c cVarD2 = d();
                        if ((cVarD == null && cVarD2 == null) ? true : (cVarD == null || cVarD2 == null) ? false : cVarD.equals(cVarD2)) {
                            d dVarJ = c0715b.j();
                            d dVarJ2 = j();
                            if ((dVarJ == null && dVarJ2 == null) ? true : (dVarJ == null || dVarJ2 == null) ? false : dVarJ.equals(dVarJ2)) {
                            }
                        }
                    }
                }
                return true;
            }
            return false;
        }

        public void m(c cVar) {
            this.f71843e = cVar;
        }

        public void n(int i10) {
            this.f71840b = i10;
        }

        public void o(int i10) {
            if (i10 <= 0) {
                this.f71841c = 20;
            } else if (i10 > 100) {
                this.f71841c = 100;
            } else {
                this.f71841c = i10;
            }
        }

        public void p(d dVar) {
            this.f71844f = dVar;
        }

        public void q(String str) {
            this.f71842d = str;
        }

        private C0715b() {
        }
    }
}