package net.time4j.calendar.astro;

/* JADX INFO: compiled from: Twilight.java */
/* JADX INFO: loaded from: classes7.dex */
public enum m {
    BLUE_HOUR(4.0d),
    CIVIL(6.0d),
    NAUTICAL(12.0d),
    ASTRONOMICAL(18.0d);

    private final transient double angle;

    m(double d10) {
        this.angle = d10;
    }

    double a() {
        return this.angle;
    }
}