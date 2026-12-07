package androidx.core.location;

import android.location.GpsSatellite;
import android.location.GpsStatus;
import androidx.annotation.c1;
import java.util.Iterator;

/* JADX INFO: compiled from: GpsStatusWrapper.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY})
class c extends a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f43064n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f43065o = 32;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f43066p = 33;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f43067q = 64;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f43068r = -87;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f43069s = 64;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f43070t = 24;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f43071u = 193;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f43072v = 200;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f43073w = 200;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f43074x = 35;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final GpsStatus f43075i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.b0("mWrapped")
    private int f43076j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.b0("mWrapped")
    private Iterator<GpsSatellite> f43077k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.b0("mWrapped")
    private int f43078l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.b0("mWrapped")
    private GpsSatellite f43079m;

    c(GpsStatus gpsStatus) {
        gpsStatus.getClass();
        this.f43075i = gpsStatus;
        this.f43076j = -1;
        this.f43077k = gpsStatus.getSatellites().iterator();
        this.f43078l = -1;
        this.f43079m = null;
    }

    private static int p(int i10) {
        if (i10 > 0 && i10 <= 32) {
            return 1;
        }
        if (i10 >= 33 && i10 <= 64) {
            return 2;
        }
        if (i10 > 64 && i10 <= 88) {
            return 3;
        }
        if (i10 <= 200 || i10 > 235) {
            return (i10 < 193 || i10 > 200) ? 0 : 4;
        }
        return 5;
    }

    private GpsSatellite q(int i10) {
        GpsSatellite gpsSatellite;
        synchronized (this.f43075i) {
            try {
                if (i10 < this.f43078l) {
                    this.f43077k = this.f43075i.getSatellites().iterator();
                    this.f43078l = -1;
                }
                while (true) {
                    int i11 = this.f43078l;
                    if (i11 >= i10) {
                        break;
                    }
                    this.f43078l = i11 + 1;
                    if (!this.f43077k.hasNext()) {
                        this.f43079m = null;
                        break;
                    }
                    this.f43079m = this.f43077k.next();
                }
                gpsSatellite = this.f43079m;
            } catch (Throwable th) {
                throw th;
            }
        }
        gpsSatellite.getClass();
        return gpsSatellite;
    }

    private static int r(int i10) {
        int iP = p(i10);
        return iP != 2 ? iP != 3 ? iP != 5 ? i10 : i10 - 200 : i10 - 64 : i10 + 87;
    }

    @Override // androidx.core.location.a
    public float a(int i10) {
        return q(i10).getAzimuth();
    }

    @Override // androidx.core.location.a
    public float b(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.location.a
    public float c(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.location.a
    public float d(int i10) {
        return q(i10).getSnr();
    }

    @Override // androidx.core.location.a
    public int e(int i10) {
        return p(q(i10).getPrn());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return this.f43075i.equals(((c) obj).f43075i);
        }
        return false;
    }

    @Override // androidx.core.location.a
    public float f(int i10) {
        return q(i10).getElevation();
    }

    @Override // androidx.core.location.a
    public int g() {
        int i10;
        synchronized (this.f43075i) {
            try {
                if (this.f43076j == -1) {
                    for (GpsSatellite gpsSatellite : this.f43075i.getSatellites()) {
                        this.f43076j++;
                    }
                    this.f43076j++;
                }
                i10 = this.f43076j;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i10;
    }

    @Override // androidx.core.location.a
    public int h(int i10) {
        return r(q(i10).getPrn());
    }

    public int hashCode() {
        return this.f43075i.hashCode();
    }

    @Override // androidx.core.location.a
    public boolean i(int i10) {
        return q(i10).hasAlmanac();
    }

    @Override // androidx.core.location.a
    public boolean j(int i10) {
        return false;
    }

    @Override // androidx.core.location.a
    public boolean k(int i10) {
        return false;
    }

    @Override // androidx.core.location.a
    public boolean l(int i10) {
        return q(i10).hasEphemeris();
    }

    @Override // androidx.core.location.a
    public boolean m(int i10) {
        return q(i10).usedInFix();
    }
}