package androidx.core.location;

import android.location.GnssStatus;
import android.os.Build;
import androidx.annotation.c1;
import androidx.annotation.x0;

/* JADX INFO: compiled from: GnssStatusWrapper.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY})
@x0(24)
class b extends androidx.core.location.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final GnssStatus f43061i;

    /* JADX INFO: compiled from: GnssStatusWrapper.java */
    @x0(26)
    static class a {
        private a() {
        }

        static float a(GnssStatus gnssStatus, int i10) {
            return gnssStatus.getCarrierFrequencyHz(i10);
        }

        static boolean b(GnssStatus gnssStatus, int i10) {
            return gnssStatus.hasCarrierFrequencyHz(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.location.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GnssStatusWrapper.java */
    @x0(30)
    static class C0343b {
        private C0343b() {
        }

        static float a(GnssStatus gnssStatus, int i10) {
            return gnssStatus.getBasebandCn0DbHz(i10);
        }

        static boolean b(GnssStatus gnssStatus, int i10) {
            return gnssStatus.hasBasebandCn0DbHz(i10);
        }
    }

    b(Object obj) {
        GnssStatus gnssStatus = (GnssStatus) obj;
        gnssStatus.getClass();
        this.f43061i = gnssStatus;
    }

    @Override // androidx.core.location.a
    public float a(int i10) {
        return this.f43061i.getAzimuthDegrees(i10);
    }

    @Override // androidx.core.location.a
    public float b(int i10) {
        if (Build.VERSION.SDK_INT >= 30) {
            return C0343b.a(this.f43061i, i10);
        }
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.location.a
    public float c(int i10) {
        return this.f43061i.getCarrierFrequencyHz(i10);
    }

    @Override // androidx.core.location.a
    public float d(int i10) {
        return this.f43061i.getCn0DbHz(i10);
    }

    @Override // androidx.core.location.a
    public int e(int i10) {
        return this.f43061i.getConstellationType(i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return this.f43061i.equals(((b) obj).f43061i);
        }
        return false;
    }

    @Override // androidx.core.location.a
    public float f(int i10) {
        return this.f43061i.getElevationDegrees(i10);
    }

    @Override // androidx.core.location.a
    public int g() {
        return this.f43061i.getSatelliteCount();
    }

    @Override // androidx.core.location.a
    public int h(int i10) {
        return this.f43061i.getSvid(i10);
    }

    public int hashCode() {
        return this.f43061i.hashCode();
    }

    @Override // androidx.core.location.a
    public boolean i(int i10) {
        return this.f43061i.hasAlmanacData(i10);
    }

    @Override // androidx.core.location.a
    public boolean j(int i10) {
        if (Build.VERSION.SDK_INT >= 30) {
            return C0343b.b(this.f43061i, i10);
        }
        return false;
    }

    @Override // androidx.core.location.a
    public boolean k(int i10) {
        return this.f43061i.hasCarrierFrequencyHz(i10);
    }

    @Override // androidx.core.location.a
    public boolean l(int i10) {
        return this.f43061i.hasEphemerisData(i10);
    }

    @Override // androidx.core.location.a
    public boolean m(int i10) {
        return this.f43061i.usedInFix(i10);
    }
}