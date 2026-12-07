package androidx.core.location;

import android.annotation.SuppressLint;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.w0;
import androidx.annotation.x0;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: LocationCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f43082a = "mockLocation";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f43083b = "verticalAccuracy";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f43084c = "speedAccuracy";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f43085d = "bearingAccuracy";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f43086e = "androidx.core.location.extra.MSL_ALTITUDE";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f43087f = "androidx.core.location.extra.MSL_ALTITUDE_ACCURACY";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Method f43088g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Field f43089h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Integer f43090i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Integer f43091j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Integer f43092k;

    /* JADX INFO: compiled from: LocationCompat.java */
    @x0(26)
    private static class a {
        private a() {
        }

        static float a(Location location) {
            return location.getBearingAccuracyDegrees();
        }

        static float b(Location location) {
            return location.getSpeedAccuracyMetersPerSecond();
        }

        static float c(Location location) {
            return location.getVerticalAccuracyMeters();
        }

        static boolean d(Location location) {
            return location.hasBearingAccuracy();
        }

        static boolean e(Location location) {
            return location.hasSpeedAccuracy();
        }

        static boolean f(Location location) {
            return location.hasVerticalAccuracy();
        }

        static void g(Location location) {
            try {
                d.e().setByte(location, (byte) (d.e().getByte(location) & (~d.f())));
            } catch (IllegalAccessException e10) {
                IllegalAccessError illegalAccessError = new IllegalAccessError();
                illegalAccessError.initCause(e10);
                throw illegalAccessError;
            } catch (NoSuchFieldException e11) {
                NoSuchFieldError noSuchFieldError = new NoSuchFieldError();
                noSuchFieldError.initCause(e11);
                throw noSuchFieldError;
            }
        }

        static void h(Location location) {
            try {
                d.e().setByte(location, (byte) (d.e().getByte(location) & (~d.g())));
            } catch (IllegalAccessException e10) {
                IllegalAccessError illegalAccessError = new IllegalAccessError();
                illegalAccessError.initCause(e10);
                throw illegalAccessError;
            } catch (NoSuchFieldException e11) {
                NoSuchFieldError noSuchFieldError = new NoSuchFieldError();
                noSuchFieldError.initCause(e11);
                throw noSuchFieldError;
            }
        }

        static void i(Location location) {
            try {
                d.e().setByte(location, (byte) (d.e().getByte(location) & (~d.h())));
            } catch (IllegalAccessException | NoSuchFieldException e10) {
                IllegalAccessError illegalAccessError = new IllegalAccessError();
                illegalAccessError.initCause(e10);
                throw illegalAccessError;
            }
        }

        static void j(Location location, float f10) {
            location.setBearingAccuracyDegrees(f10);
        }

        static void k(Location location, float f10) {
            location.setSpeedAccuracyMetersPerSecond(f10);
        }

        static void l(Location location, float f10) {
            location.setVerticalAccuracyMeters(f10);
        }
    }

    /* JADX INFO: compiled from: LocationCompat.java */
    @x0(28)
    private static class b {
        private b() {
        }

        static void a(Location location) {
            if (location.hasBearingAccuracy()) {
                String provider = location.getProvider();
                long time = location.getTime();
                long elapsedRealtimeNanos = location.getElapsedRealtimeNanos();
                double latitude = location.getLatitude();
                double longitude = location.getLongitude();
                boolean zHasAltitude = location.hasAltitude();
                double altitude = location.getAltitude();
                boolean zHasSpeed = location.hasSpeed();
                float speed = location.getSpeed();
                boolean zHasBearing = location.hasBearing();
                float bearing = location.getBearing();
                boolean zHasAccuracy = location.hasAccuracy();
                float accuracy = location.getAccuracy();
                boolean zHasVerticalAccuracy = location.hasVerticalAccuracy();
                float verticalAccuracyMeters = location.getVerticalAccuracyMeters();
                boolean zHasSpeedAccuracy = location.hasSpeedAccuracy();
                float speedAccuracyMetersPerSecond = location.getSpeedAccuracyMetersPerSecond();
                Bundle extras = location.getExtras();
                location.reset();
                location.setProvider(provider);
                location.setTime(time);
                location.setElapsedRealtimeNanos(elapsedRealtimeNanos);
                location.setLatitude(latitude);
                location.setLongitude(longitude);
                if (zHasAltitude) {
                    location.setAltitude(altitude);
                }
                if (zHasSpeed) {
                    location.setSpeed(speed);
                }
                if (zHasBearing) {
                    location.setBearing(bearing);
                }
                if (zHasAccuracy) {
                    location.setAccuracy(accuracy);
                }
                if (zHasVerticalAccuracy) {
                    location.setVerticalAccuracyMeters(verticalAccuracyMeters);
                }
                if (zHasSpeedAccuracy) {
                    location.setBearingAccuracyDegrees(speedAccuracyMetersPerSecond);
                }
                if (extras != null) {
                    location.setExtras(extras);
                }
            }
        }

        static void b(Location location) {
            if (location.hasSpeedAccuracy()) {
                String provider = location.getProvider();
                long time = location.getTime();
                long elapsedRealtimeNanos = location.getElapsedRealtimeNanos();
                double latitude = location.getLatitude();
                double longitude = location.getLongitude();
                boolean zHasAltitude = location.hasAltitude();
                double altitude = location.getAltitude();
                boolean zHasSpeed = location.hasSpeed();
                float speed = location.getSpeed();
                boolean zHasBearing = location.hasBearing();
                float bearing = location.getBearing();
                boolean zHasAccuracy = location.hasAccuracy();
                float accuracy = location.getAccuracy();
                boolean zHasVerticalAccuracy = location.hasVerticalAccuracy();
                float verticalAccuracyMeters = location.getVerticalAccuracyMeters();
                boolean zHasBearingAccuracy = location.hasBearingAccuracy();
                float bearingAccuracyDegrees = location.getBearingAccuracyDegrees();
                Bundle extras = location.getExtras();
                location.reset();
                location.setProvider(provider);
                location.setTime(time);
                location.setElapsedRealtimeNanos(elapsedRealtimeNanos);
                location.setLatitude(latitude);
                location.setLongitude(longitude);
                if (zHasAltitude) {
                    location.setAltitude(altitude);
                }
                if (zHasSpeed) {
                    location.setSpeed(speed);
                }
                if (zHasBearing) {
                    location.setBearing(bearing);
                }
                if (zHasAccuracy) {
                    location.setAccuracy(accuracy);
                }
                if (zHasVerticalAccuracy) {
                    location.setVerticalAccuracyMeters(verticalAccuracyMeters);
                }
                if (zHasBearingAccuracy) {
                    location.setBearingAccuracyDegrees(bearingAccuracyDegrees);
                }
                if (extras != null) {
                    location.setExtras(extras);
                }
            }
        }

        static void c(Location location) {
            if (location.hasVerticalAccuracy()) {
                String provider = location.getProvider();
                long time = location.getTime();
                long elapsedRealtimeNanos = location.getElapsedRealtimeNanos();
                double latitude = location.getLatitude();
                double longitude = location.getLongitude();
                boolean zHasAltitude = location.hasAltitude();
                double altitude = location.getAltitude();
                boolean zHasSpeed = location.hasSpeed();
                float speed = location.getSpeed();
                boolean zHasBearing = location.hasBearing();
                float bearing = location.getBearing();
                boolean zHasAccuracy = location.hasAccuracy();
                float accuracy = location.getAccuracy();
                boolean zHasSpeedAccuracy = location.hasSpeedAccuracy();
                float speedAccuracyMetersPerSecond = location.getSpeedAccuracyMetersPerSecond();
                boolean zHasBearingAccuracy = location.hasBearingAccuracy();
                float bearingAccuracyDegrees = location.getBearingAccuracyDegrees();
                Bundle extras = location.getExtras();
                location.reset();
                location.setProvider(provider);
                location.setTime(time);
                location.setElapsedRealtimeNanos(elapsedRealtimeNanos);
                location.setLatitude(latitude);
                location.setLongitude(longitude);
                if (zHasAltitude) {
                    location.setAltitude(altitude);
                }
                if (zHasSpeed) {
                    location.setSpeed(speed);
                }
                if (zHasBearing) {
                    location.setBearing(bearing);
                }
                if (zHasAccuracy) {
                    location.setAccuracy(accuracy);
                }
                if (zHasSpeedAccuracy) {
                    location.setSpeedAccuracyMetersPerSecond(speedAccuracyMetersPerSecond);
                }
                if (zHasBearingAccuracy) {
                    location.setBearingAccuracyDegrees(bearingAccuracyDegrees);
                }
                if (extras != null) {
                    location.setExtras(extras);
                }
            }
        }
    }

    /* JADX INFO: compiled from: LocationCompat.java */
    @x0(29)
    private static class c {
        private c() {
        }

        static void a(Location location) {
            if (location.hasBearingAccuracy()) {
                double elapsedRealtimeUncertaintyNanos = location.getElapsedRealtimeUncertaintyNanos();
                b.a(location);
                location.setElapsedRealtimeUncertaintyNanos(elapsedRealtimeUncertaintyNanos);
            }
        }

        static void b(Location location) {
            if (location.hasSpeedAccuracy()) {
                double elapsedRealtimeUncertaintyNanos = location.getElapsedRealtimeUncertaintyNanos();
                b.b(location);
                location.setElapsedRealtimeUncertaintyNanos(elapsedRealtimeUncertaintyNanos);
            }
        }

        static void c(Location location) {
            if (location.hasVerticalAccuracy()) {
                double elapsedRealtimeUncertaintyNanos = location.getElapsedRealtimeUncertaintyNanos();
                b.c(location);
                location.setElapsedRealtimeUncertaintyNanos(elapsedRealtimeUncertaintyNanos);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.core.location.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LocationCompat.java */
    @x0(31)
    static class C0344d {
        private C0344d() {
        }

        static boolean a(Location location) {
            return location.isMock();
        }
    }

    /* JADX INFO: compiled from: LocationCompat.java */
    @x0(33)
    private static class e {
        private e() {
        }

        static void a(Location location) {
            location.removeBearingAccuracy();
        }

        static void b(Location location) {
            location.removeSpeedAccuracy();
        }

        static void c(Location location) {
            location.removeVerticalAccuracy();
        }
    }

    /* JADX INFO: compiled from: LocationCompat.java */
    @x0(34)
    private static class f {
        private f() {
        }

        static float a(Location location) {
            return location.getMslAltitudeAccuracyMeters();
        }

        static double b(Location location) {
            return location.getMslAltitudeMeters();
        }

        static boolean c(Location location) {
            return location.hasMslAltitude();
        }

        static boolean d(Location location) {
            return location.hasMslAltitudeAccuracy();
        }

        static void e(Location location) {
            location.removeMslAltitude();
        }

        static void f(Location location) {
            location.removeMslAltitudeAccuracy();
        }

        static void g(Location location, float f10) {
            location.setMslAltitudeAccuracyMeters(f10);
        }

        static void h(Location location, double d10) {
            location.setMslAltitudeMeters(d10);
        }
    }

    private d() {
    }

    public static void A(Location location, float f10) {
        location.setBearingAccuracyDegrees(f10);
    }

    @SuppressLint({"BanUncheckedReflection"})
    public static void B(Location location, boolean z10) {
        try {
            l().invoke(location, Boolean.valueOf(z10));
        } catch (IllegalAccessException e10) {
            IllegalAccessError illegalAccessError = new IllegalAccessError();
            illegalAccessError.initCause(e10);
            throw illegalAccessError;
        } catch (NoSuchMethodException e11) {
            NoSuchMethodError noSuchMethodError = new NoSuchMethodError();
            noSuchMethodError.initCause(e11);
            throw noSuchMethodError;
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(e12);
        }
    }

    public static void C(Location location, @androidx.annotation.x(from = 0.0d) float f10) {
        if (Build.VERSION.SDK_INT >= 34) {
            f.g(location, f10);
        } else {
            k(location).putFloat("androidx.core.location.extra.MSL_ALTITUDE_ACCURACY", f10);
        }
    }

    public static void D(Location location, double d10) {
        if (Build.VERSION.SDK_INT >= 34) {
            f.h(location, d10);
        } else {
            k(location).putDouble("androidx.core.location.extra.MSL_ALTITUDE", d10);
        }
    }

    public static void E(Location location, float f10) {
        location.setSpeedAccuracyMetersPerSecond(f10);
    }

    public static void F(Location location, float f10) {
        location.setVerticalAccuracyMeters(f10);
    }

    private static boolean a(Location location, String str) {
        Bundle extras = location.getExtras();
        return extras != null && extras.containsKey(str);
    }

    public static float b(Location location) {
        return location.getBearingAccuracyDegrees();
    }

    public static long c(Location location) {
        return TimeUnit.NANOSECONDS.toMillis(location.getElapsedRealtimeNanos());
    }

    @w0(expression = "location.getElapsedRealtimeNanos()")
    @Deprecated
    public static long d(Location location) {
        return location.getElapsedRealtimeNanos();
    }

    @SuppressLint({"BlockedPrivateApi"})
    static Field e() throws NoSuchFieldException {
        if (f43089h == null) {
            Field declaredField = Location.class.getDeclaredField("mFieldsMask");
            f43089h = declaredField;
            declaredField.setAccessible(true);
        }
        return f43089h;
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    static int f() throws IllegalAccessException, NoSuchFieldException {
        if (f43091j == null) {
            Field declaredField = Location.class.getDeclaredField("HAS_BEARING_ACCURACY_MASK");
            declaredField.setAccessible(true);
            f43091j = Integer.valueOf(declaredField.getInt(null));
        }
        return f43091j.intValue();
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    static int g() throws IllegalAccessException, NoSuchFieldException {
        if (f43090i == null) {
            Field declaredField = Location.class.getDeclaredField("HAS_SPEED_ACCURACY_MASK");
            declaredField.setAccessible(true);
            f43090i = Integer.valueOf(declaredField.getInt(null));
        }
        return f43090i.intValue();
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    static int h() throws IllegalAccessException, NoSuchFieldException {
        if (f43092k == null) {
            Field declaredField = Location.class.getDeclaredField("HAS_VERTICAL_ACCURACY_MASK");
            declaredField.setAccessible(true);
            f43092k = Integer.valueOf(declaredField.getInt(null));
        }
        return f43092k.intValue();
    }

    @androidx.annotation.x(from = 0.0d)
    public static float i(Location location) {
        return Build.VERSION.SDK_INT >= 34 ? f.a(location) : k(location).getFloat("androidx.core.location.extra.MSL_ALTITUDE_ACCURACY");
    }

    public static double j(Location location) {
        return Build.VERSION.SDK_INT >= 34 ? f.b(location) : k(location).getDouble("androidx.core.location.extra.MSL_ALTITUDE");
    }

    private static Bundle k(Location location) {
        Bundle extras = location.getExtras();
        if (extras != null) {
            return extras;
        }
        location.setExtras(new Bundle());
        return location.getExtras();
    }

    private static Method l() throws NoSuchMethodException {
        if (f43088g == null) {
            Method declaredMethod = Location.class.getDeclaredMethod("setIsFromMockProvider", Boolean.TYPE);
            f43088g = declaredMethod;
            declaredMethod.setAccessible(true);
        }
        return f43088g;
    }

    public static float m(Location location) {
        return location.getSpeedAccuracyMetersPerSecond();
    }

    public static float n(Location location) {
        return location.getVerticalAccuracyMeters();
    }

    public static boolean o(Location location) {
        return location.hasBearingAccuracy();
    }

    public static boolean p(Location location) {
        return Build.VERSION.SDK_INT >= 34 ? f.c(location) : a(location, "androidx.core.location.extra.MSL_ALTITUDE");
    }

    public static boolean q(Location location) {
        return Build.VERSION.SDK_INT >= 34 ? f.d(location) : a(location, "androidx.core.location.extra.MSL_ALTITUDE_ACCURACY");
    }

    public static boolean r(Location location) {
        return location.hasSpeedAccuracy();
    }

    public static boolean s(Location location) {
        return location.hasVerticalAccuracy();
    }

    public static boolean t(Location location) {
        return Build.VERSION.SDK_INT >= 31 ? C0344d.a(location) : location.isFromMockProvider();
    }

    public static void u(Location location) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            e.a(location);
            return;
        }
        if (i10 >= 29) {
            c.a(location);
        } else if (i10 >= 28) {
            b.a(location);
        } else {
            a.g(location);
        }
    }

    private static void v(Location location, String str) {
        Bundle extras = location.getExtras();
        if (extras != null) {
            extras.remove(str);
            if (extras.isEmpty()) {
                location.setExtras(null);
            }
        }
    }

    public static void w(Location location) {
        if (Build.VERSION.SDK_INT >= 34) {
            f.e(location);
        } else {
            v(location, "androidx.core.location.extra.MSL_ALTITUDE");
        }
    }

    public static void x(Location location) {
        if (Build.VERSION.SDK_INT >= 34) {
            f.f(location);
        } else {
            v(location, "androidx.core.location.extra.MSL_ALTITUDE_ACCURACY");
        }
    }

    public static void y(Location location) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            e.b(location);
            return;
        }
        if (i10 >= 29) {
            c.b(location);
        } else if (i10 >= 28) {
            b.b(location);
        } else {
            a.h(location);
        }
    }

    public static void z(Location location) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            e.c(location);
            return;
        }
        if (i10 >= 29) {
            c.c(location);
        } else if (i10 >= 28) {
            b.c(location);
        } else {
            a.i(location);
        }
    }
}