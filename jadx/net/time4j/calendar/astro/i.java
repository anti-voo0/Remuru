package net.time4j.calendar.astro;

/* JADX INFO: compiled from: SkyPosition.java */
/* JADX INFO: loaded from: classes7.dex */
final class i implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f113052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f113053b;

    i(double d10, double d11) {
        if (!Double.isNaN(d10) && !Double.isInfinite(d10) && !Double.isNaN(d11) && !Double.isInfinite(d11)) {
            this.f113052a = d10;
            this.f113053b = d11;
        } else {
            throw new IllegalArgumentException("Not finite: " + d10 + "/" + d11);
        }
    }

    @Override // net.time4j.calendar.astro.c
    public double a() {
        return this.f113052a;
    }

    @Override // net.time4j.calendar.astro.c
    public double b() {
        return this.f113053b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f113052a == iVar.f113052a && this.f113053b == iVar.f113053b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (a.c(this.f113053b) * 37) + a.c(this.f113052a);
    }

    public String toString() {
        return "RA/Dec=[" + this.f113052a + ',' + this.f113053b + ']';
    }
}