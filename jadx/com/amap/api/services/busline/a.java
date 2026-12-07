package com.amap.api.services.busline;

/* JADX INFO: compiled from: BusLineQuery.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f71795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f71796b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private EnumC0714a f71799e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f71797c = 20;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f71798d = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f71800f = "base";

    /* JADX INFO: renamed from: com.amap.api.services.busline.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BusLineQuery.java */
    public enum EnumC0714a {
        BY_LINE_ID,
        BY_LINE_NAME
    }

    public a(String str, EnumC0714a enumC0714a, String str2) {
        this.f71795a = str;
        this.f71799e = enumC0714a;
        this.f71796b = str2;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a clone() {
        a aVar = new a(this.f71795a, this.f71799e, this.f71796b);
        aVar.k(this.f71798d);
        aVar.f71797c = this.f71797c;
        aVar.f71800f = this.f71800f;
        return aVar;
    }

    public EnumC0714a b() {
        return this.f71799e;
    }

    public String c() {
        return this.f71796b;
    }

    public String d() {
        return this.f71800f;
    }

    public int e() {
        return this.f71798d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f71799e != aVar.f71799e) {
            return false;
        }
        String str = this.f71796b;
        if (str == null) {
            if (aVar.f71796b != null) {
                return false;
            }
        } else if (!str.equals(aVar.f71796b)) {
            return false;
        }
        if (this.f71798d != aVar.f71798d || this.f71797c != aVar.f71797c) {
            return false;
        }
        String str2 = this.f71795a;
        if (str2 == null) {
            if (aVar.f71795a != null) {
                return false;
            }
        } else if (!str2.equals(aVar.f71795a)) {
            return false;
        }
        String str3 = this.f71800f;
        if (str3 == null) {
            if (aVar.f71800f != null) {
                return false;
            }
        } else if (!str3.equals(aVar.f71800f)) {
            return false;
        }
        return true;
    }

    public int f() {
        return this.f71797c;
    }

    public String g() {
        return this.f71795a;
    }

    public void h(EnumC0714a enumC0714a) {
        this.f71799e = enumC0714a;
    }

    public int hashCode() {
        EnumC0714a enumC0714a = this.f71799e;
        int iHashCode = ((enumC0714a == null ? 0 : enumC0714a.hashCode()) + 31) * 31;
        String str = this.f71796b;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f71798d) * 31) + this.f71797c) * 31;
        String str2 = this.f71795a;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f71800f;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public void i(String str) {
        this.f71796b = str;
    }

    public void j(String str) {
        this.f71800f = str;
    }

    public void k(int i10) {
        if (i10 <= 0) {
            i10 = 1;
        }
        this.f71798d = i10;
    }

    public void l(int i10) {
        this.f71797c = i10;
    }

    public void m(String str) {
        this.f71795a = str;
    }

    public boolean n(a aVar) {
        if (this == aVar) {
            return true;
        }
        if (aVar == null) {
            return false;
        }
        if (this.f71795a == null) {
            if (aVar.g() != null) {
                return false;
            }
        } else if (!aVar.g().equals(this.f71795a)) {
            return false;
        }
        if (this.f71796b == null) {
            if (aVar.c() != null) {
                return false;
            }
        } else if (!aVar.c().equals(this.f71796b)) {
            return false;
        }
        return this.f71797c == aVar.f() && aVar.b().compareTo(this.f71799e) == 0;
    }
}