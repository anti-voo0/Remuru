package net.time4j.tz;

import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: PlatformTimezone.java */
/* JADX INFO: loaded from: classes7.dex */
final class h extends l {
    private static final long serialVersionUID = -8432968264242113551L;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final k f114298id;
    private final boolean strict;
    private final TimeZone tz;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final transient p f114299z;

    h() {
        this.f114298id = null;
        this.tz = null;
        this.strict = false;
        this.f114299z = null;
    }

    static TimeZone i0(String str) {
        if (str.equals("Z")) {
            return TimeZone.getTimeZone("GMT+00:00");
        }
        if (str.startsWith("UTC")) {
            return TimeZone.getTimeZone("GMT" + str.substring(3));
        }
        if (!str.startsWith("UT")) {
            return TimeZone.getTimeZone(str);
        }
        return TimeZone.getTimeZone("GMT" + str.substring(2));
    }

    private static p j0(int i10) {
        return p.s(net.time4j.base.c.a(i10, 1000));
    }

    private Object readResolve() {
        k kVar = this.f114298id;
        return kVar == null ? new h() : new h(kVar, this.tz, this.strict);
    }

    @Override // net.time4j.tz.l
    public p B(net.time4j.base.f fVar) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(this.f114298id == null ? TimeZone.getDefault() : this.tz);
        gregorianCalendar.setTimeInMillis(fVar.j() * 1000);
        return j0(gregorianCalendar.get(16));
    }

    @Override // net.time4j.tz.l
    public String D(d dVar, Locale locale) {
        return (this.f114298id == null ? TimeZone.getDefault() : this.tz).getDisplayName(dVar.b(), !dVar.a() ? 1 : 0, locale);
    }

    @Override // net.time4j.tz.l
    public m F() {
        p pVar = this.f114299z;
        if (pVar == null) {
            return null;
        }
        pVar.getClass();
        return j.i0(pVar);
    }

    @Override // net.time4j.tz.l
    public k G() {
        k kVar = this.f114298id;
        return kVar == null ? new e(TimeZone.getDefault().getID()) : kVar;
    }

    @Override // net.time4j.tz.l
    public p H(net.time4j.base.a aVar, net.time4j.base.g gVar) {
        int i10;
        int i11;
        int i12;
        p pVar = this.f114299z;
        if (pVar != null) {
            return pVar;
        }
        int iL = aVar.l();
        int iU = aVar.u();
        int iW = aVar.w();
        if (gVar.b() == 24) {
            long jL = net.time4j.base.b.l(net.time4j.base.c.f(net.time4j.base.b.k(aVar), 1L));
            i10 = (int) (jL & 255);
            iU = net.time4j.base.b.h(jL);
            iL = (int) (jL >> 32);
        } else {
            i10 = iW;
        }
        if (iL > 0) {
            i12 = iL;
            i11 = 1;
        } else {
            i11 = 0;
            i12 = 1 - iL;
        }
        int iC = net.time4j.base.b.c(iL, iU, i10) + 1;
        return j0((this.f114298id == null ? TimeZone.getDefault() : this.tz).getOffset(i11, i12, iU - 1, i10, iC == 8 ? 1 : iC, gVar.b() != 24 ? ((gVar.q() + (gVar.c() * 60) + (gVar.b() * 3600)) * 1000) + (gVar.a() / 1000000) : 0));
    }

    @Override // net.time4j.tz.l
    public p I(net.time4j.base.f fVar) {
        TimeZone timeZone;
        if (this.f114298id == null) {
            timeZone = TimeZone.getDefault();
        } else {
            p pVar = this.f114299z;
            if (pVar != null) {
                return pVar;
            }
            timeZone = this.tz;
        }
        return j0(timeZone.getOffset(fVar.j() * 1000));
    }

    @Override // net.time4j.tz.l
    public p N(net.time4j.base.f fVar) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(this.f114298id == null ? TimeZone.getDefault() : this.tz);
        gregorianCalendar.setTimeInMillis(fVar.j() * 1000);
        return j0(gregorianCalendar.get(15));
    }

    @Override // net.time4j.tz.l
    public o O() {
        return this.strict ? l.f114307e : l.f114306d;
    }

    @Override // net.time4j.tz.l
    public boolean T(net.time4j.base.f fVar) {
        if (this.f114299z != null) {
            return false;
        }
        return (this.f114298id == null ? TimeZone.getDefault() : this.tz).inDaylightTime(new Date(fVar.j() * 1000));
    }

    @Override // net.time4j.tz.l
    public boolean U() {
        return this.f114299z != null;
    }

    @Override // net.time4j.tz.l
    public boolean V(net.time4j.base.a aVar, net.time4j.base.g gVar) {
        if (this.f114299z != null) {
            return false;
        }
        int iL = aVar.l();
        int iU = aVar.u();
        int iW = aVar.w();
        int iB = gVar.b();
        int iC = gVar.c();
        int iQ = gVar.q();
        int iA = gVar.a() / 1000000;
        GregorianCalendar gregorianCalendar = new GregorianCalendar(this.f114298id == null ? TimeZone.getDefault() : this.tz);
        gregorianCalendar.set(14, iA);
        gregorianCalendar.set(iL, iU - 1, iW, iB, iC, iQ);
        return (gregorianCalendar.get(1) == iL && gregorianCalendar.get(2) + 1 == iU && gregorianCalendar.get(5) == iW && gregorianCalendar.get(11) == iB && gregorianCalendar.get(12) == iC && gregorianCalendar.get(13) == iQ && gregorianCalendar.get(14) == iA) ? false : true;
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f114298id == null) {
                return hVar.f114298id == null;
            }
            if (this.tz.equals(hVar.tz) && this.strict == hVar.strict) {
                p pVar = this.f114299z;
                return pVar == null ? hVar.f114299z == null : pVar.equals(hVar.f114299z);
            }
        }
        return false;
    }

    @Override // net.time4j.tz.l
    public l h0(o oVar) {
        if (this.f114298id == null || O() == oVar) {
            return this;
        }
        if (oVar == l.f114306d) {
            return new h(this.f114298id, this.tz, false);
        }
        if (oVar == l.f114307e) {
            return new h(this.f114298id, this.tz, true);
        }
        throw new UnsupportedOperationException(oVar.toString());
    }

    public int hashCode() {
        if (this.f114298id == null) {
            return 0;
        }
        return this.tz.hashCode();
    }

    boolean k0() {
        return (this.f114298id == null ? TimeZone.getDefault() : this.tz).getID().equals("GMT");
    }

    public String toString() {
        TimeZone timeZone = this.f114298id == null ? TimeZone.getDefault() : this.tz;
        StringBuilder sb2 = new StringBuilder(256);
        sb2.append('[');
        sb2.append(h.class.getName());
        sb2.append(':');
        sb2.append(timeZone);
        sb2.append(']');
        return sb2.toString();
    }

    h(k kVar) {
        this(kVar, TimeZone.getDefault(), false);
    }

    h(k kVar, String str) {
        this(kVar, i0(str), false);
    }

    private h(k kVar, TimeZone timeZone, boolean z10) {
        this.f114298id = kVar;
        TimeZone timeZone2 = (TimeZone) timeZone.clone();
        this.tz = timeZone2;
        this.strict = z10;
        if (timeZone2.useDaylightTime()) {
            this.f114299z = null;
            return;
        }
        String id2 = timeZone2.getID();
        if (!id2.startsWith("GMT") && !id2.startsWith("Etc/") && !id2.equals("Greenwich") && !id2.equals("UCT") && !id2.equals("UTC") && !id2.equals("Universal") && !id2.equals("Zulu")) {
            this.f114299z = null;
        } else {
            this.f114299z = j0(timeZone2.getOffset(System.currentTimeMillis()));
        }
    }
}