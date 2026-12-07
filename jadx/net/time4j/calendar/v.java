package net.time4j.calendar;

import net.time4j.engine.ChronoException;

/* JADX INFO: compiled from: HijriAdjustment.java */
/* JADX INFO: loaded from: classes7.dex */
public final class v implements net.time4j.engine.q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f113399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f113400b;

    private v(String str, int i10) {
        if (i10 < -3 || i10 > 3) {
            throw new ChronoException(android.support.v4.media.a.a("Day adjustment out of range -3 <= x <= 3: ", i10));
        }
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Empty variant.");
        }
        this.f113400b = i10;
        this.f113399a = str;
    }

    static v a(String str) {
        int iIndexOf = str.indexOf(58);
        if (iIndexOf == -1) {
            return new v(str, 0);
        }
        try {
            return new v(str.substring(0, iIndexOf), Integer.parseInt(str.substring(iIndexOf + 1)));
        } catch (NumberFormatException unused) {
            throw new ChronoException("Invalid day adjustment: ".concat(str));
        }
    }

    public static v d(String str, int i10) {
        int iIndexOf = str.indexOf(58);
        return iIndexOf == -1 ? new v(str, i10) : new v(str.substring(0, iIndexOf), i10);
    }

    public static v e(net.time4j.engine.q0 q0Var, int i10) {
        return d(q0Var.t(), i10);
    }

    public static v f(int i10) {
        return new v("islamic-umalqura", i10);
    }

    String b() {
        return this.f113399a;
    }

    public int c() {
        return this.f113400b;
    }

    @Override // net.time4j.engine.q0
    public String t() {
        if (this.f113400b == 0) {
            return this.f113399a;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f113399a);
        sb2.append(':');
        if (this.f113400b > 0) {
            sb2.append('+');
        }
        sb2.append(this.f113400b);
        return sb2.toString();
    }
}