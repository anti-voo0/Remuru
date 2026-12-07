package net.time4j.calendar.hindu;

import androidx.camera.camera2.internal.q2;
import java.io.Serializable;
import java.util.Locale;
import net.time4j.calendar.b0;
import net.time4j.engine.o;
import net.time4j.format.m;
import net.time4j.format.x;

/* JADX INFO: compiled from: HinduMonth.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g extends h implements Comparable<g>, o<d>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final net.time4j.engine.c<Boolean> f113266c = net.time4j.format.a.e("RASI_NAMES", Boolean.class);
    private final boolean leap;
    private final b0 value;

    private g(b0 b0Var, boolean z10) {
        if (b0Var == null) {
            throw new NullPointerException("Missing Indian month.");
        }
        this.value = b0Var;
        this.leap = z10;
    }

    private static String c(Locale locale) {
        return android.support.v4.media.c.a(new StringBuilder(), net.time4j.format.b.d("hindu", locale).o().get("adhika"), " ");
    }

    public static g i(b0 b0Var) {
        return new g(b0Var, false);
    }

    public static g j(int i10) {
        return new g(b0.f(i10), false);
    }

    public static g k(int i10) {
        return new g(b0.f(i10 != 12 ? 1 + i10 : 1), false);
    }

    @Override // net.time4j.calendar.hindu.h
    public boolean a() {
        return this.leap;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(g gVar) {
        int iCompareTo = this.value.compareTo(gVar.value);
        return iCompareTo == 0 ? this.leap ? gVar.leap ? 0 : -1 : gVar.leap ? 1 : 0 : iCompareTo;
    }

    public String d(Locale locale) {
        return e(locale, x.WIDE, m.FORMAT);
    }

    public String e(Locale locale, x xVar, m mVar) {
        String strG = net.time4j.format.b.d("indian", locale).n(xVar, mVar).g(this.value);
        return this.leap ? android.support.v4.media.c.a(new StringBuilder(), c(locale), strG) : strG;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.value == gVar.value && this.leap == gVar.leap) {
                return true;
            }
        }
        return false;
    }

    public int f() {
        if (this.value == b0.CHAITRA) {
            return 12;
        }
        return r0.c() - 1;
    }

    public String g(Locale locale) {
        String strG = net.time4j.format.b.d("hindu", locale).p("R", b0.class, new String[0]).g(b0.f(f()));
        return this.leap ? android.support.v4.media.c.a(new StringBuilder(), c(locale), strG) : strG;
    }

    public b0 h() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode() + (this.leap ? 12 : 0);
    }

    @Override // net.time4j.engine.o
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public boolean test(d dVar) {
        return equals(dVar.E0());
    }

    public g m() {
        return this.leap ? this : new g(this.value, true);
    }

    public String toString() {
        String string = this.value.toString();
        return this.leap ? q2.a("*", string) : string;
    }
}