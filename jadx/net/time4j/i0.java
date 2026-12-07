package net.time4j;

import androidx.datastore.preferences.protobuf.m2;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: compiled from: OldApiTimezone.java */
/* JADX INFO: loaded from: classes7.dex */
final class i0 extends TimeZone {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ boolean f113982a = false;
    private static final long serialVersionUID = -6919910650419401271L;
    private final net.time4j.tz.l tz;

    i0(net.time4j.tz.l lVar) {
        this.tz = lVar;
        setID(lVar.G().b());
    }

    net.time4j.tz.l a() {
        return this.tz;
    }

    public boolean equals(Object obj) {
        if (obj instanceof i0) {
            return this.tz.equals(((i0) obj).tz);
        }
        return false;
    }

    @Override // java.util.TimeZone
    public int getDSTSavings() {
        int i10;
        net.time4j.tz.m mVarF = this.tz.F();
        if (mVarF != null) {
            List<net.time4j.tz.q> listA = mVarF.a();
            i10 = Integer.MIN_VALUE;
            for (int size = listA.size() - 1; size >= 0; size--) {
                int iD = listA.get(size).d();
                if (i10 == Integer.MIN_VALUE) {
                    i10 = iD;
                } else if (i10 != iD) {
                    return Math.max(i10, iD) * 1000;
                }
            }
        } else {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 == Integer.MIN_VALUE) {
            return 0;
        }
        return i10 * 1000;
    }

    @Override // java.util.TimeZone
    public int getOffset(long j10) {
        return this.tz.I(x0.f114465c.b(Long.valueOf(j10))).m() * 1000;
    }

    @Override // java.util.TimeZone
    public int getRawOffset() {
        return this.tz.N(w0.c()).m() * 1000;
    }

    @Override // java.util.TimeZone
    public boolean hasSameRules(TimeZone timeZone) {
        if (this == timeZone) {
            return true;
        }
        if (timeZone instanceof i0) {
            return this.tz.F().equals(((i0) timeZone).tz.F());
        }
        return false;
    }

    public int hashCode() {
        return this.tz.hashCode();
    }

    @Override // java.util.TimeZone
    public boolean inDaylightTime(Date date) {
        return this.tz.T(x0.f114464b.b(date));
    }

    @Override // java.util.TimeZone
    public void setRawOffset(int i10) {
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        m2.a(i0.class, sb2, "@");
        sb2.append(this.tz.toString());
        return sb2.toString();
    }

    @Override // java.util.TimeZone
    public boolean useDaylightTime() {
        net.time4j.tz.m mVarF;
        if (this.tz.U() || (mVarF = this.tz.F()) == null) {
            return false;
        }
        List<net.time4j.tz.q> listA = mVarF.a();
        int i10 = Integer.MIN_VALUE;
        for (int size = listA.size() - 1; size >= 0; size--) {
            int iD = listA.get(size).d();
            if (i10 == Integer.MIN_VALUE) {
                i10 = iD;
            } else if (i10 != iD) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.TimeZone
    public int getOffset(int i10, int i11, int i12, int i13, int i14, int i15) {
        if (i15 >= 0 && i15 < 86400000) {
            if (i10 == 0) {
                i11 = 1 - i11;
            } else {
                if (i10 != 1) {
                    throw new IllegalArgumentException(android.support.v4.media.a.a("Unknown era: ", i10));
                }
                if (i14 < 1 || i14 > 7) {
                    throw new IllegalArgumentException(android.support.v4.media.a.a("Day-of-week out of range: ", i14));
                }
            }
            return this.tz.H(l0.x1(i11, i12 + 1, i13), (net.time4j.base.g) m0.d1().S(i15, j.MILLIS)).m() * 1000;
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Milliseconds out of range: ", i15));
    }
}