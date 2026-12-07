package net.time4j.history;

/* JADX INFO: compiled from: HistoricDate.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h implements Comparable<h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f113938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f113939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f113940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f113941d;

    h(j jVar, int i10, int i11, int i12) {
        this.f113938a = jVar;
        this.f113939b = i10;
        this.f113940c = i11;
        this.f113941d = i12;
    }

    public static h g(j jVar, int i10, int i11, int i12) {
        return h(jVar, i10, i11, i12, p.DUAL_DATING, o.f113967d);
    }

    public static h h(j jVar, int i10, int i11, int i12, p pVar, o oVar) {
        j jVar2;
        int i13;
        int i14;
        if (jVar == null) {
            throw new NullPointerException("Missing historic era.");
        }
        if (i12 < 1 || i12 > 31) {
            throw new IllegalArgumentException("Day of month out of range: " + i(jVar, i10, i11, i12));
        }
        if (i11 < 1 || i11 > 12) {
            throw new IllegalArgumentException("Month out of range: " + i(jVar, i10, i11, i12));
        }
        if (jVar == j.BYZANTINE) {
            if (i10 < 0 || (i10 == 0 && i11 < 9)) {
                throw new IllegalArgumentException("Before creation of the world: " + i(jVar, i10, i11, i12));
            }
        } else if (i10 < 1) {
            throw new IllegalArgumentException("Year of era must be positive: " + i(jVar, i10, i11, i12));
        }
        if (pVar.equals(p.DUAL_DATING)) {
            jVar2 = jVar;
            i13 = i11;
            i14 = i12;
        } else {
            jVar2 = jVar;
            i13 = i11;
            i14 = i12;
            i10 = oVar.f(jVar, i10).c(pVar == p.AFTER_NEW_YEAR, oVar, jVar2, i10, i13, i14);
        }
        return new h(jVar2, i10, i13, i14);
    }

    private static String i(j jVar, int i10, int i11, int i12) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(jVar);
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        String strValueOf = String.valueOf(i10);
        for (int length = 4 - strValueOf.length(); length > 0; length--) {
            sb2.append('0');
        }
        sb2.append(strValueOf);
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        if (i11 < 10) {
            sb2.append('0');
        }
        sb2.append(i11);
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        if (i12 < 10) {
            sb2.append('0');
        }
        sb2.append(i12);
        return sb2.toString();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(h hVar) {
        int iA = this.f113938a.a(this.f113939b);
        int iA2 = hVar.f113938a.a(hVar.f113939b);
        if (iA < iA2) {
            return -1;
        }
        if (iA > iA2) {
            return 1;
        }
        int i10 = this.f113940c - hVar.f113940c;
        if (i10 == 0) {
            i10 = this.f113941d - hVar.f113941d;
        }
        if (i10 < 0) {
            return -1;
        }
        return i10 > 0 ? 1 : 0;
    }

    public int b() {
        return this.f113941d;
    }

    public j c() {
        return this.f113938a;
    }

    public int d() {
        return this.f113940c;
    }

    public int e() {
        return this.f113939b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f113938a == hVar.f113938a && this.f113939b == hVar.f113939b && this.f113940c == hVar.f113940c && this.f113941d == hVar.f113941d) {
                return true;
            }
        }
        return false;
    }

    public int f(o oVar) {
        return oVar.c(this);
    }

    public int hashCode() {
        int i10 = (this.f113940c * 32) + (this.f113939b * 1000) + this.f113941d;
        return this.f113938a == j.AD ? i10 : -i10;
    }

    public String toString() {
        return i(this.f113938a, this.f113939b, this.f113940c, this.f113941d);
    }
}