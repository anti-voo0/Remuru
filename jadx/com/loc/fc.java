package com.loc;

/* JADX INFO: compiled from: Cgi.java */
/* JADX INFO: loaded from: classes5.dex */
public final class fc {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f92264l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f92266n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f92253a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f92254b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f92255c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f92256d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f92257e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f92258f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f92259g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f92260h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f92261i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f92262j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f92263k = -113;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public short f92265m = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f92267o = 32767;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f92268p = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f92269q = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f92270r = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f92271s = 99;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f92272t = 0;

    public fc(int i10, boolean z10) {
        this.f92264l = i10;
        this.f92266n = z10;
    }

    private String e() {
        return this.f92264l + "#" + this.f92253a + "#" + this.f92254b + "#0#" + a();
    }

    private String f() {
        return this.f92264l + "#" + this.f92260h + "#" + this.f92261i + "#" + this.f92262j;
    }

    public final long a() {
        return this.f92264l == 5 ? this.f92257e : this.f92256d;
    }

    public final String b() {
        int i10 = this.f92264l;
        if (i10 != 1) {
            if (i10 == 2) {
                return f();
            }
            if (i10 != 3 && i10 != 4 && i10 != 5) {
                return null;
            }
        }
        return e();
    }

    public final String c() {
        String strB = b();
        if (strB == null || strB.length() <= 0) {
            return "";
        }
        return (this.f92270r ? 1 : 0) + "#" + strB;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final fc clone() {
        fc fcVar = new fc(this.f92264l, this.f92266n);
        fcVar.f92253a = this.f92253a;
        fcVar.f92254b = this.f92254b;
        fcVar.f92255c = this.f92255c;
        fcVar.f92256d = this.f92256d;
        fcVar.f92257e = this.f92257e;
        fcVar.f92258f = this.f92258f;
        fcVar.f92259g = this.f92259g;
        fcVar.f92260h = this.f92260h;
        fcVar.f92261i = this.f92261i;
        fcVar.f92262j = this.f92262j;
        fcVar.f92263k = this.f92263k;
        fcVar.f92265m = this.f92265m;
        fcVar.f92267o = this.f92267o;
        fcVar.f92268p = this.f92268p;
        fcVar.f92269q = this.f92269q;
        fcVar.f92270r = this.f92270r;
        fcVar.f92271s = this.f92271s;
        fcVar.f92272t = this.f92272t;
        return fcVar;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof fc)) {
            fc fcVar = (fc) obj;
            int i10 = fcVar.f92264l;
            if (i10 != 1) {
                return i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 == 5 && this.f92264l == 5 && fcVar.f92255c == this.f92255c && fcVar.f92257e == this.f92257e && fcVar.f92269q == this.f92269q : this.f92264l == 4 && fcVar.f92255c == this.f92255c && fcVar.f92256d == this.f92256d && fcVar.f92254b == this.f92254b : this.f92264l == 3 && fcVar.f92255c == this.f92255c && fcVar.f92256d == this.f92256d && fcVar.f92254b == this.f92254b : this.f92264l == 2 && fcVar.f92262j == this.f92262j && fcVar.f92261i == this.f92261i && fcVar.f92260h == this.f92260h;
            }
            if (this.f92264l == 1 && fcVar.f92255c == this.f92255c && fcVar.f92256d == this.f92256d && fcVar.f92254b == this.f92254b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode;
        int i10;
        int iHashCode2 = String.valueOf(this.f92264l).hashCode();
        if (this.f92264l == 2) {
            iHashCode = String.valueOf(this.f92261i).hashCode() + String.valueOf(this.f92262j).hashCode();
            i10 = this.f92260h;
        } else {
            iHashCode = String.valueOf(this.f92256d).hashCode() + String.valueOf(this.f92255c).hashCode();
            i10 = this.f92254b;
        }
        return String.valueOf(i10).hashCode() + iHashCode + iHashCode2;
    }
}