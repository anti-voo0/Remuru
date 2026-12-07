package com.amap.api.services.busline;

import com.amap.api.col.s.d3;

/* JADX INFO: compiled from: BusStationQuery.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f71810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f71811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f71812c = 20;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f71813d = 1;

    public d(String str, String str2) {
        this.f71810a = str;
        this.f71811b = str2;
        if (d3.i(str)) {
            new IllegalArgumentException("Empty query").printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public d clone() {
        d dVar = new d(this.f71810a, this.f71811b);
        dVar.g(this.f71813d);
        dVar.f71812c = this.f71812c;
        return dVar;
    }

    public String b() {
        return this.f71811b;
    }

    public int c() {
        return this.f71813d;
    }

    public int d() {
        return this.f71812c;
    }

    public String e() {
        return this.f71810a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        String str = this.f71811b;
        if (str == null) {
            if (dVar.f71811b != null) {
                return false;
            }
        } else if (!str.equals(dVar.f71811b)) {
            return false;
        }
        if (this.f71813d != dVar.f71813d || this.f71812c != dVar.f71812c) {
            return false;
        }
        String str2 = this.f71810a;
        if (str2 == null) {
            if (dVar.f71810a != null) {
                return false;
            }
        } else if (!str2.equals(dVar.f71810a)) {
            return false;
        }
        return true;
    }

    public void f(String str) {
        this.f71811b = str;
    }

    public void g(int i10) {
        if (i10 <= 0) {
            i10 = 1;
        }
        this.f71813d = i10;
    }

    public void h(int i10) {
        this.f71812c = i10;
    }

    public int hashCode() {
        String str = this.f71811b;
        int iHashCode = ((((((str == null ? 0 : str.hashCode()) + 31) * 31) + this.f71813d) * 31) + this.f71812c) * 31;
        String str2 = this.f71810a;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public void i(String str) {
        this.f71810a = str;
    }

    public boolean j(d dVar) {
        if (this == dVar) {
            return true;
        }
        if (dVar == null) {
            return false;
        }
        String str = this.f71811b;
        if (str == null) {
            if (dVar.f71811b != null) {
                return false;
            }
        } else if (!str.equals(dVar.f71811b)) {
            return false;
        }
        if (this.f71812c != dVar.f71812c) {
            return false;
        }
        String str2 = this.f71810a;
        if (str2 == null) {
            if (dVar.f71810a != null) {
                return false;
            }
        } else if (!str2.equals(dVar.f71810a)) {
            return false;
        }
        return true;
    }
}