package net.time4j.engine;

import java.io.Serializable;
import java.lang.Comparable;
import java.util.Locale;
import net.time4j.engine.j0;

/* JADX INFO: compiled from: BasicElement.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class e<V extends Comparable<V>> implements q<V>, Serializable {
    private final int hash;
    private final int identity;
    private final String name;

    protected e(String str) {
        if (str.trim().isEmpty()) {
            throw new IllegalArgumentException("Element name is empty or contains only white space.");
        }
        this.name = str;
        int iHashCode = str.hashCode();
        this.hash = iHashCode;
        if (!K()) {
            iHashCode = -1;
        } else if (iHashCode == -1) {
            iHashCode = ~iHashCode;
        }
        this.identity = iHashCode;
    }

    protected boolean A(e<?> eVar) {
        return true;
    }

    protected q<?> C() {
        return null;
    }

    protected String D(x<?> xVar) {
        if (!net.time4j.base.f.class.isAssignableFrom(xVar.D())) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder("Accessing the local element [");
        sb2.append(this.name);
        sb2.append("] from a global type requires a timezone.\n- Try to apply a zonal query like \"");
        return android.support.v4.media.c.a(sb2, this.name, ".atUTC()\".\n- Or try to first convert the global type to a zonal timestamp: \"moment.toZonalTimestamp(...)\".\n- If used in formatting then consider \"ChronoFormatter.withTimezone(TZID)\".");
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: F0 */
    public int compare(p pVar, p pVar2) {
        return ((Comparable) pVar.v(this)).compareTo(pVar2.v(this));
    }

    public boolean H() {
        return true;
    }

    protected boolean K() {
        return this instanceof j0.e;
    }

    @Override // net.time4j.engine.q
    public String S(Locale locale) {
        return this.name;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            e<?> eVar = (e) obj;
            int i10 = this.identity;
            if (i10 == eVar.identity && (i10 != -1 || (this.name.equals(eVar.name) && A(eVar)))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.hash;
    }

    @Override // net.time4j.engine.q
    public char l() {
        return (char) 0;
    }

    @Override // net.time4j.engine.q
    public final String name() {
        return this.name;
    }

    public String toString() {
        String name = getClass().getName();
        StringBuilder sb2 = new StringBuilder(name.length() + 32);
        sb2.append(name);
        sb2.append('@');
        sb2.append(this.name);
        return sb2.toString();
    }

    @Override // net.time4j.engine.q
    public boolean x() {
        return false;
    }

    protected <T extends r<T>> a0<T, V> y(x<T> xVar) {
        return null;
    }
}