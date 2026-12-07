package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import androidx.annotation.b1;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.compose.material3.internal.j1;
import androidx.core.content.h0;
import java.util.Calendar;

/* JADX INFO: compiled from: TwilightManager.java */
/* JADX INFO: loaded from: classes.dex */
class z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f1836d = "TwilightManager";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f1837e = 6;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f1838f = 22;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static z f1839g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LocationManager f1841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f1842c = new a();

    /* JADX INFO: compiled from: TwilightManager.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f1843a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f1844b;

        a() {
        }
    }

    @m1
    z(@o0 Context context, @o0 LocationManager locationManager) {
        this.f1840a = context;
        this.f1841b = locationManager;
    }

    static z a(@o0 Context context) {
        if (f1839g == null) {
            Context applicationContext = context.getApplicationContext();
            f1839g = new z(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f1839g;
    }

    @SuppressLint({"MissingPermission"})
    private Location b() {
        Location locationC = h0.d(this.f1840a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        Location locationC2 = h0.d(this.f1840a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        return (locationC2 == null || locationC == null) ? locationC2 != null ? locationC2 : locationC : locationC2.getTime() > locationC.getTime() ? locationC2 : locationC;
    }

    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    private Location c(String str) {
        try {
            if (this.f1841b.isProviderEnabled(str)) {
                return this.f1841b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private boolean e() {
        return this.f1842c.f1844b > System.currentTimeMillis();
    }

    @m1
    static void f(z zVar) {
        f1839g = zVar;
    }

    private void g(@o0 Location location) {
        long j10;
        a aVar = this.f1842c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        y yVarB = y.b();
        yVarB.a(jCurrentTimeMillis - j1.f23309b, location.getLatitude(), location.getLongitude());
        yVarB.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z10 = yVarB.f1835c == 1;
        long j11 = yVarB.f1834b;
        long j12 = yVarB.f1833a;
        yVarB.a(jCurrentTimeMillis + j1.f23309b, location.getLatitude(), location.getLongitude());
        long j13 = yVarB.f1834b;
        if (j11 == -1 || j12 == -1) {
            j10 = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis > j12) {
                j11 = j13;
            } else if (jCurrentTimeMillis > j11) {
                j11 = j12;
            }
            j10 = j11 + 60000;
        }
        aVar.f1843a = z10;
        aVar.f1844b = j10;
    }

    boolean d() {
        a aVar = this.f1842c;
        if (e()) {
            return aVar.f1843a;
        }
        Location locationB = b();
        if (locationB != null) {
            g(locationB);
            return aVar.f1843a;
        }
        int i10 = Calendar.getInstance().get(11);
        return i10 < 6 || i10 >= 22;
    }
}