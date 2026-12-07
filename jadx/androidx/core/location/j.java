package androidx.core.location;

import android.annotation.SuppressLint;
import android.location.GnssMeasurementsEvent;
import android.location.GnssStatus;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.LocationRequest;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.b1;
import androidx.annotation.x0;
import androidx.collection.o3;
import androidx.core.location.a;
import androidx.core.location.e0;
import androidx.core.location.j;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.function.Consumer;

/* JADX INFO: compiled from: LocationManagerCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f43123a = 30000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f43124b = 10000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f43125c = 5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Field f43126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Class<?> f43127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Method f43128f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Method f43129g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.b0("sLocationListeners")
    static final WeakHashMap<l, WeakReference<m>> f43130h = new WeakHashMap<>();

    /* JADX INFO: compiled from: LocationManagerCompat.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Class<?> f43131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Method f43132b;

        private a() {
        }

        @SuppressLint({"BanUncheckedReflection"})
        static boolean a(LocationManager locationManager, String str, e0 e0Var, androidx.core.location.f fVar, Looper looper) {
            try {
                if (f43131a == null) {
                    f43131a = Class.forName("android.location.LocationRequest");
                }
                if (f43132b == null) {
                    Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", f43131a, LocationListener.class, Looper.class);
                    f43132b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                LocationRequest locationRequestI = e0Var.i(str);
                if (locationRequestI == null) {
                    return false;
                }
                f43132b.invoke(locationManager, locationRequestI, fVar, looper);
                return true;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
                return false;
            }
        }

        @SuppressLint({"BanUncheckedReflection"})
        @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        static boolean b(LocationManager locationManager, String str, e0 e0Var, m mVar) {
            try {
                if (f43131a == null) {
                    f43131a = Class.forName("android.location.LocationRequest");
                }
                if (f43132b == null) {
                    Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", f43131a, LocationListener.class, Looper.class);
                    f43132b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                LocationRequest locationRequestI = e0Var.i(str);
                if (locationRequestI == null) {
                    return false;
                }
                synchronized (j.f43130h) {
                    f43132b.invoke(locationManager, locationRequestI, mVar, Looper.getMainLooper());
                    j.o(locationManager, mVar);
                }
                return true;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: LocationManagerCompat.java */
    @x0(24)
    static class b {
        private b() {
        }

        @b1("android.permission.ACCESS_FINE_LOCATION")
        static boolean a(LocationManager locationManager, GnssMeasurementsEvent.Callback callback) {
            return locationManager.registerGnssMeasurementsCallback(callback);
        }

        @b1("android.permission.ACCESS_FINE_LOCATION")
        static boolean b(LocationManager locationManager, GnssMeasurementsEvent.Callback callback, Handler handler) {
            return locationManager.registerGnssMeasurementsCallback(callback, handler);
        }

        @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        static boolean c(LocationManager locationManager, Handler handler, Executor executor, a.AbstractC0342a abstractC0342a) {
            androidx.core.util.t.a(handler != null);
            o3<Object, Object> o3Var = g.f43141a;
            synchronized (o3Var) {
                try {
                    n nVar = (n) o3Var.get(abstractC0342a);
                    if (nVar == null) {
                        nVar = new n(abstractC0342a);
                    } else {
                        nVar.f();
                    }
                    nVar.e(executor);
                    if (!locationManager.registerGnssStatusCallback(nVar, handler)) {
                        return false;
                    }
                    o3Var.put(abstractC0342a, nVar);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        static void d(LocationManager locationManager, GnssMeasurementsEvent.Callback callback) {
            locationManager.unregisterGnssMeasurementsCallback(callback);
        }

        static void e(LocationManager locationManager, Object obj) {
            if (obj instanceof n) {
                ((n) obj).f();
            }
            locationManager.unregisterGnssStatusCallback((GnssStatus.Callback) obj);
        }
    }

    /* JADX INFO: compiled from: LocationManagerCompat.java */
    @x0(28)
    private static class c {
        private c() {
        }

        static String a(LocationManager locationManager) {
            return locationManager.getGnssHardwareModelName();
        }

        static int b(LocationManager locationManager) {
            return locationManager.getGnssYearOfHardware();
        }

        static boolean c(LocationManager locationManager) {
            return locationManager.isLocationEnabled();
        }
    }

    /* JADX INFO: compiled from: LocationManagerCompat.java */
    @x0(30)
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Class<?> f43133a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Method f43134b;

        private d() {
        }

        @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        static void a(LocationManager locationManager, String str, CancellationSignal cancellationSignal, Executor executor, final androidx.core.util.e<Location> eVar) {
            Objects.requireNonNull(eVar);
            locationManager.getCurrentLocation(str, cancellationSignal, executor, new Consumer() { // from class: androidx.core.location.k
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    eVar.accept((Location) obj);
                }
            });
        }

        @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        public static boolean b(LocationManager locationManager, Handler handler, Executor executor, a.AbstractC0342a abstractC0342a) {
            o3<Object, Object> o3Var = g.f43141a;
            synchronized (o3Var) {
                try {
                    i iVar = (i) o3Var.get(abstractC0342a);
                    if (iVar == null) {
                        iVar = new i(abstractC0342a);
                    }
                    if (!locationManager.registerGnssStatusCallback(executor, iVar)) {
                        return false;
                    }
                    o3Var.put(abstractC0342a, iVar);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public static boolean c(LocationManager locationManager, String str, e0 e0Var, Executor executor, androidx.core.location.f fVar) {
            if (Build.VERSION.SDK_INT < 30) {
                return false;
            }
            try {
                if (f43133a == null) {
                    f43133a = Class.forName("android.location.LocationRequest");
                }
                if (f43134b == null) {
                    Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", f43133a, Executor.class, LocationListener.class);
                    f43134b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                LocationRequest locationRequestI = e0Var.i(str);
                if (locationRequestI == null) {
                    return false;
                }
                f43134b.invoke(locationManager, locationRequestI, executor, fVar);
                return true;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: LocationManagerCompat.java */
    @x0(31)
    private static class e {
        private e() {
        }

        static boolean a(LocationManager locationManager, String str) {
            return locationManager.hasProvider(str);
        }

        @b1("android.permission.ACCESS_FINE_LOCATION")
        static boolean b(LocationManager locationManager, Executor executor, GnssMeasurementsEvent.Callback callback) {
            return locationManager.registerGnssMeasurementsCallback(executor, callback);
        }

        @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        static void c(LocationManager locationManager, String str, LocationRequest locationRequest, Executor executor, LocationListener locationListener) {
            locationManager.requestLocationUpdates(str, locationRequest, executor, locationListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LocationManagerCompat.java */
    static final class f implements LocationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LocationManager f43135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f43136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f43137c = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private androidx.core.util.e<Location> f43138d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @androidx.annotation.b0("this")
        private boolean f43139e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Runnable f43140f;

        f(LocationManager locationManager, Executor executor, androidx.core.util.e<Location> eVar) {
            this.f43135a = locationManager;
            this.f43136b = executor;
            this.f43138d = eVar;
        }

        public static /* synthetic */ void a(f fVar) {
            fVar.f43140f = null;
            fVar.onLocationChanged((Location) null);
        }

        @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        private void d() {
            this.f43138d = null;
            this.f43135a.removeUpdates(this);
            Runnable runnable = this.f43140f;
            if (runnable != null) {
                this.f43137c.removeCallbacks(runnable);
                this.f43140f = null;
            }
        }

        @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        public void c() {
            synchronized (this) {
                try {
                    if (this.f43139e) {
                        return;
                    }
                    this.f43139e = true;
                    d();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @SuppressLint({"MissingPermission"})
        public void e(long j10) {
            synchronized (this) {
                try {
                    if (this.f43139e) {
                        return;
                    }
                    Runnable runnable = new Runnable() { // from class: androidx.core.location.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            j.f.a(this.f43157a);
                        }
                    };
                    this.f43140f = runnable;
                    this.f43137c.postDelayed(runnable, j10);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.location.LocationListener
        @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        public void onLocationChanged(final Location location) {
            synchronized (this) {
                try {
                    if (this.f43139e) {
                        return;
                    }
                    this.f43139e = true;
                    final androidx.core.util.e<Location> eVar = this.f43138d;
                    this.f43136b.execute(new Runnable() { // from class: androidx.core.location.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            eVar.accept(location);
                        }
                    });
                    d();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.location.LocationListener
        @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        public void onProviderDisabled(String str) {
            onLocationChanged((Location) null);
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i10, Bundle bundle) {
        }
    }

    /* JADX INFO: compiled from: LocationManagerCompat.java */
    private static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.b0("sGnssStatusListeners")
        static final o3<Object, Object> f43141a = new o3<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.b0("sGnssMeasurementListeners")
        static final o3<GnssMeasurementsEvent.Callback, GnssMeasurementsEvent.Callback> f43142b = new o3<>();

        private g() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LocationManagerCompat.java */
    @x0(24)
    static class h extends GnssMeasurementsEvent.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final GnssMeasurementsEvent.Callback f43143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile Executor f43144b;

        h(GnssMeasurementsEvent.Callback callback, Executor executor) {
            this.f43143a = callback;
            this.f43144b = executor;
        }

        public static /* synthetic */ void a(h hVar, Executor executor, GnssMeasurementsEvent gnssMeasurementsEvent) {
            if (hVar.f43144b != executor) {
                return;
            }
            hVar.f43143a.onGnssMeasurementsReceived(gnssMeasurementsEvent);
        }

        public static /* synthetic */ void b(h hVar, Executor executor, int i10) {
            if (hVar.f43144b != executor) {
                return;
            }
            hVar.f43143a.onStatusChanged(i10);
        }

        public void c() {
            this.f43144b = null;
        }

        @Override // android.location.GnssMeasurementsEvent.Callback
        public void onGnssMeasurementsReceived(final GnssMeasurementsEvent gnssMeasurementsEvent) {
            final Executor executor = this.f43144b;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: androidx.core.location.n
                @Override // java.lang.Runnable
                public final void run() {
                    j.h.a(this.f43160a, executor, gnssMeasurementsEvent);
                }
            });
        }

        @Override // android.location.GnssMeasurementsEvent.Callback
        public void onStatusChanged(final int i10) {
            final Executor executor = this.f43144b;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: androidx.core.location.o
                @Override // java.lang.Runnable
                public final void run() {
                    j.h.b(this.f43163a, executor, i10);
                }
            });
        }
    }

    /* JADX INFO: compiled from: LocationManagerCompat.java */
    @x0(30)
    private static class i extends GnssStatus.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a.AbstractC0342a f43145a;

        i(a.AbstractC0342a abstractC0342a) {
            androidx.core.util.t.b(abstractC0342a != null, "invalid null callback");
            this.f43145a = abstractC0342a;
        }

        @Override // android.location.GnssStatus.Callback
        public void onFirstFix(int i10) {
            this.f43145a.getClass();
        }

        @Override // android.location.GnssStatus.Callback
        public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
            a.AbstractC0342a abstractC0342a = this.f43145a;
            new androidx.core.location.b(gnssStatus);
            abstractC0342a.getClass();
        }

        @Override // android.location.GnssStatus.Callback
        public void onStarted() {
            this.f43145a.getClass();
        }

        @Override // android.location.GnssStatus.Callback
        public void onStopped() {
            this.f43145a.getClass();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.core.location.j$j, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LocationManagerCompat.java */
    static class C0345j implements GpsStatus.Listener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LocationManager f43146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final a.AbstractC0342a f43147b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile Executor f43148c;

        C0345j(LocationManager locationManager, a.AbstractC0342a abstractC0342a) {
            androidx.core.util.t.b(abstractC0342a != null, "invalid null callback");
            this.f43146a = locationManager;
            this.f43147b = abstractC0342a;
        }

        public static /* synthetic */ void a(C0345j c0345j, Executor executor) {
            if (c0345j.f43148c != executor) {
                return;
            }
            c0345j.f43147b.getClass();
        }

        public static /* synthetic */ void b(C0345j c0345j, Executor executor) {
            if (c0345j.f43148c != executor) {
                return;
            }
            c0345j.f43147b.getClass();
        }

        public static /* synthetic */ void c(C0345j c0345j, Executor executor, int i10) {
            if (c0345j.f43148c != executor) {
                return;
            }
            c0345j.f43147b.getClass();
        }

        public static /* synthetic */ void d(C0345j c0345j, Executor executor, androidx.core.location.a aVar) {
            if (c0345j.f43148c != executor) {
                return;
            }
            c0345j.f43147b.getClass();
        }

        public void e(Executor executor) {
            androidx.core.util.t.o(this.f43148c == null, null);
            this.f43148c = executor;
        }

        public void f() {
            this.f43148c = null;
        }

        @Override // android.location.GpsStatus.Listener
        @b1("android.permission.ACCESS_FINE_LOCATION")
        public void onGpsStatusChanged(int i10) {
            GpsStatus gpsStatus;
            final Executor executor = this.f43148c;
            if (executor == null) {
                return;
            }
            if (i10 == 1) {
                executor.execute(new Runnable() { // from class: androidx.core.location.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.C0345j.b(this.f43166a, executor);
                    }
                });
                return;
            }
            if (i10 == 2) {
                executor.execute(new Runnable() { // from class: androidx.core.location.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.C0345j.a(this.f43168a, executor);
                    }
                });
                return;
            }
            if (i10 != 3) {
                if (i10 == 4 && (gpsStatus = this.f43146a.getGpsStatus(null)) != null) {
                    final androidx.core.location.c cVar = new androidx.core.location.c(gpsStatus);
                    executor.execute(new Runnable() { // from class: androidx.core.location.s
                        @Override // java.lang.Runnable
                        public final void run() {
                            j.C0345j.d(this.f43173a, executor, cVar);
                        }
                    });
                    return;
                }
                return;
            }
            GpsStatus gpsStatus2 = this.f43146a.getGpsStatus(null);
            if (gpsStatus2 != null) {
                final int timeToFirstFix = gpsStatus2.getTimeToFirstFix();
                executor.execute(new Runnable() { // from class: androidx.core.location.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.C0345j.c(this.f43170a, executor, timeToFirstFix);
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: LocationManagerCompat.java */
    private static final class k implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f43149a;

        k(Handler handler) {
            handler.getClass();
            this.f43149a = handler;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (Looper.myLooper() == this.f43149a.getLooper()) {
                runnable.run();
                return;
            }
            Handler handler = this.f43149a;
            runnable.getClass();
            if (handler.post(runnable)) {
                return;
            }
            throw new RejectedExecutionException(this.f43149a + " is shutting down");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LocationManagerCompat.java */
    static class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f43150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final androidx.core.location.f f43151b;

        l(String str, androidx.core.location.f fVar) {
            androidx.core.util.o.e(str, "invalid null provider");
            this.f43150a = str;
            androidx.core.util.o.e(fVar, "invalid null listener");
            this.f43151b = fVar;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return this.f43150a.equals(lVar.f43150a) && this.f43151b.equals(lVar.f43151b);
        }

        public int hashCode() {
            return Objects.hash(this.f43150a, this.f43151b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LocationManagerCompat.java */
    @x0(24)
    static class n extends GnssStatus.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a.AbstractC0342a f43154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile Executor f43155b;

        n(a.AbstractC0342a abstractC0342a) {
            androidx.core.util.t.b(abstractC0342a != null, "invalid null callback");
            this.f43154a = abstractC0342a;
        }

        public static /* synthetic */ void a(n nVar, Executor executor) {
            if (nVar.f43155b != executor) {
                return;
            }
            nVar.f43154a.getClass();
        }

        public static /* synthetic */ void b(n nVar, Executor executor, int i10) {
            if (nVar.f43155b != executor) {
                return;
            }
            nVar.f43154a.getClass();
        }

        public static /* synthetic */ void c(n nVar, Executor executor) {
            if (nVar.f43155b != executor) {
                return;
            }
            nVar.f43154a.getClass();
        }

        public static void d(n nVar, Executor executor, GnssStatus gnssStatus) {
            if (nVar.f43155b != executor) {
                return;
            }
            a.AbstractC0342a abstractC0342a = nVar.f43154a;
            new androidx.core.location.b(gnssStatus);
            abstractC0342a.getClass();
        }

        public void e(Executor executor) {
            androidx.core.util.t.b(executor != null, "invalid null executor");
            androidx.core.util.t.o(this.f43155b == null, null);
            this.f43155b = executor;
        }

        public void f() {
            this.f43155b = null;
        }

        @Override // android.location.GnssStatus.Callback
        public void onFirstFix(final int i10) {
            final Executor executor = this.f43155b;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: androidx.core.location.z
                @Override // java.lang.Runnable
                public final void run() {
                    j.n.b(this.f43190a, executor, i10);
                }
            });
        }

        @Override // android.location.GnssStatus.Callback
        public void onSatelliteStatusChanged(final GnssStatus gnssStatus) {
            final Executor executor = this.f43155b;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: androidx.core.location.a0
                @Override // java.lang.Runnable
                public final void run() {
                    j.n.d(this.f43058a, executor, gnssStatus);
                }
            });
        }

        @Override // android.location.GnssStatus.Callback
        public void onStarted() {
            final Executor executor = this.f43155b;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: androidx.core.location.c0
                @Override // java.lang.Runnable
                public final void run() {
                    j.n.c(this.f43080a, executor);
                }
            });
        }

        @Override // android.location.GnssStatus.Callback
        public void onStopped() {
            final Executor executor = this.f43155b;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: androidx.core.location.b0
                @Override // java.lang.Runnable
                public final void run() {
                    j.n.a(this.f43062a, executor);
                }
            });
        }
    }

    private j() {
    }

    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public static void c(LocationManager locationManager, String str, CancellationSignal cancellationSignal, Executor executor, final androidx.core.util.e<Location> eVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.a(locationManager, str, cancellationSignal, executor, eVar);
            return;
        }
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
        }
        final Location lastKnownLocation = locationManager.getLastKnownLocation(str);
        if (lastKnownLocation != null && SystemClock.elapsedRealtime() - androidx.core.location.d.c(lastKnownLocation) < 10000) {
            executor.execute(new Runnable() { // from class: androidx.core.location.g
                @Override // java.lang.Runnable
                public final void run() {
                    eVar.accept(lastKnownLocation);
                }
            });
            return;
        }
        final f fVar = new f(locationManager, executor, eVar);
        locationManager.requestLocationUpdates(str, 0L, 0.0f, fVar, Looper.getMainLooper());
        if (cancellationSignal != null) {
            cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: androidx.core.location.h
                @Override // android.os.CancellationSignal.OnCancelListener
                public final void onCancel() {
                    fVar.c();
                }
            });
        }
        fVar.e(30000L);
    }

    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    @Deprecated
    public static void d(LocationManager locationManager, String str, androidx.core.os.f fVar, Executor executor, androidx.core.util.e<Location> eVar) {
        c(locationManager, str, fVar != null ? (CancellationSignal) fVar.b() : null, executor, eVar);
    }

    public static String e(LocationManager locationManager) {
        if (Build.VERSION.SDK_INT >= 28) {
            return c.a(locationManager);
        }
        return null;
    }

    public static int f(LocationManager locationManager) {
        if (Build.VERSION.SDK_INT >= 28) {
            return c.b(locationManager);
        }
        return 0;
    }

    public static boolean g(LocationManager locationManager, String str) {
        if (Build.VERSION.SDK_INT >= 31) {
            return e.a(locationManager, str);
        }
        if (locationManager.getAllProviders().contains(str)) {
            return true;
        }
        return locationManager.getProvider(str) != null;
    }

    public static boolean h(LocationManager locationManager) {
        return Build.VERSION.SDK_INT >= 28 ? c.c(locationManager) : locationManager.isProviderEnabled("network") || locationManager.isProviderEnabled("gps");
    }

    @b1("android.permission.ACCESS_FINE_LOCATION")
    @x0(24)
    public static boolean i(LocationManager locationManager, GnssMeasurementsEvent.Callback callback, Handler handler) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 > 30) {
            return locationManager.registerGnssMeasurementsCallback(callback, handler);
        }
        if (i10 == 30) {
            return k(locationManager, androidx.core.os.j.a(handler), callback);
        }
        o3<GnssMeasurementsEvent.Callback, GnssMeasurementsEvent.Callback> o3Var = g.f43142b;
        synchronized (o3Var) {
            try {
                s(locationManager, callback);
                if (!locationManager.registerGnssMeasurementsCallback(callback, handler)) {
                    return false;
                }
                o3Var.put(callback, callback);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @b1("android.permission.ACCESS_FINE_LOCATION")
    @x0(24)
    public static boolean j(LocationManager locationManager, Executor executor, GnssMeasurementsEvent.Callback callback) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 > 30) {
            return e.b(locationManager, executor, callback);
        }
        if (i10 == 30) {
            return k(locationManager, executor, callback);
        }
        o3<GnssMeasurementsEvent.Callback, GnssMeasurementsEvent.Callback> o3Var = g.f43142b;
        synchronized (o3Var) {
            try {
                h hVar = new h(callback, executor);
                s(locationManager, callback);
                if (!locationManager.registerGnssMeasurementsCallback(hVar)) {
                    return false;
                }
                o3Var.put(callback, hVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @x0(30)
    private static boolean k(LocationManager locationManager, Executor executor, GnssMeasurementsEvent.Callback callback) {
        if (Build.VERSION.SDK_INT != 30) {
            throw new IllegalStateException();
        }
        try {
            if (f43127e == null) {
                f43127e = Class.forName("android.location.GnssRequest$Builder");
            }
            if (f43128f == null) {
                Method declaredMethod = f43127e.getDeclaredMethod("build", null);
                f43128f = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            if (f43129g == null) {
                Method declaredMethod2 = LocationManager.class.getDeclaredMethod("registerGnssMeasurementsCallback", Class.forName("android.location.GnssRequest"), Executor.class, GnssMeasurementsEvent.Callback.class);
                f43129g = declaredMethod2;
                declaredMethod2.setAccessible(true);
            }
            Object objInvoke = f43129g.invoke(locationManager, f43128f.invoke(f43127e.getDeclaredConstructor(null).newInstance(null), null), executor, callback);
            if (objInvoke != null) {
                if (((Boolean) objInvoke).booleanValue()) {
                    return true;
                }
            }
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
        }
        return false;
    }

    @b1("android.permission.ACCESS_FINE_LOCATION")
    private static boolean l(LocationManager locationManager, Handler handler, Executor executor, a.AbstractC0342a abstractC0342a) {
        return Build.VERSION.SDK_INT >= 30 ? d.b(locationManager, handler, executor, abstractC0342a) : b.c(locationManager, handler, executor, abstractC0342a);
    }

    @b1("android.permission.ACCESS_FINE_LOCATION")
    public static boolean m(LocationManager locationManager, a.AbstractC0342a abstractC0342a, Handler handler) {
        return Build.VERSION.SDK_INT >= 30 ? n(locationManager, androidx.core.os.j.a(handler), abstractC0342a) : n(locationManager, new k(handler), abstractC0342a);
    }

    @b1("android.permission.ACCESS_FINE_LOCATION")
    public static boolean n(LocationManager locationManager, Executor executor, a.AbstractC0342a abstractC0342a) {
        if (Build.VERSION.SDK_INT >= 30) {
            return l(locationManager, null, executor, abstractC0342a);
        }
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        return l(locationManager, new Handler(looperMyLooper), executor, abstractC0342a);
    }

    @androidx.annotation.b0("sLocationListeners")
    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    static void o(LocationManager locationManager, m mVar) {
        WeakReference<m> weakReferencePut = f43130h.put(mVar.g(), new WeakReference<>(mVar));
        m mVar2 = weakReferencePut != null ? weakReferencePut.get() : null;
        if (mVar2 != null) {
            mVar2.h();
            locationManager.removeUpdates(mVar2);
        }
    }

    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public static void p(LocationManager locationManager, androidx.core.location.f fVar) {
        WeakHashMap<l, WeakReference<m>> weakHashMap = f43130h;
        synchronized (weakHashMap) {
            try {
                Iterator<WeakReference<m>> it = weakHashMap.values().iterator();
                ArrayList arrayList = null;
                while (it.hasNext()) {
                    m mVar = it.next().get();
                    if (mVar != null) {
                        l lVarG = mVar.g();
                        if (lVarG.f43151b == fVar) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(lVarG);
                            mVar.h();
                            locationManager.removeUpdates(mVar);
                        }
                    }
                }
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        f43130h.remove((l) obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        locationManager.removeUpdates(fVar);
    }

    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public static void q(LocationManager locationManager, String str, e0 e0Var, androidx.core.location.f fVar, Looper looper) {
        if (Build.VERSION.SDK_INT >= 31) {
            e0Var.getClass();
            e.c(locationManager, str, e0.b.a(e0Var), androidx.core.os.j.a(new Handler(looper)), fVar);
        } else {
            if (a.a(locationManager, str, e0Var, fVar, looper)) {
                return;
            }
            locationManager.requestLocationUpdates(str, e0Var.f43099b, e0Var.f43103f, fVar, looper);
        }
    }

    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public static void r(LocationManager locationManager, String str, e0 e0Var, Executor executor, androidx.core.location.f fVar) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            e0Var.getClass();
            e.c(locationManager, str, e0.b.a(e0Var), executor, fVar);
        } else if (i10 < 30 || !d.c(locationManager, str, e0Var, executor, fVar)) {
            m mVar = new m(new l(str, fVar), executor);
            if (a.b(locationManager, str, e0Var, mVar)) {
                return;
            }
            synchronized (f43130h) {
                locationManager.requestLocationUpdates(str, e0Var.f43099b, e0Var.f43103f, mVar, Looper.getMainLooper());
                o(locationManager, mVar);
            }
        }
    }

    @x0(24)
    public static void s(LocationManager locationManager, GnssMeasurementsEvent.Callback callback) {
        if (Build.VERSION.SDK_INT >= 30) {
            locationManager.unregisterGnssMeasurementsCallback(callback);
            return;
        }
        o3<GnssMeasurementsEvent.Callback, GnssMeasurementsEvent.Callback> o3Var = g.f43142b;
        synchronized (o3Var) {
            try {
                GnssMeasurementsEvent.Callback callback2 = (GnssMeasurementsEvent.Callback) o3Var.remove(callback);
                if (callback2 != null) {
                    if (callback2 instanceof h) {
                        ((h) callback2).c();
                    }
                    locationManager.unregisterGnssMeasurementsCallback(callback2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void t(LocationManager locationManager, a.AbstractC0342a abstractC0342a) {
        o3<Object, Object> o3Var = g.f43141a;
        synchronized (o3Var) {
            try {
                Object objRemove = o3Var.remove(abstractC0342a);
                if (objRemove != null) {
                    b.e(locationManager, objRemove);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LocationManagerCompat.java */
    static class m implements LocationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile l f43152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f43153b;

        m(l lVar, Executor executor) {
            this.f43152a = lVar;
            this.f43153b = executor;
        }

        public static /* synthetic */ void a(m mVar, String str) {
            l lVar = mVar.f43152a;
            if (lVar == null) {
                return;
            }
            lVar.f43151b.getClass();
        }

        public static /* synthetic */ void b(m mVar, String str, int i10, Bundle bundle) {
            l lVar = mVar.f43152a;
            if (lVar == null) {
                return;
            }
            lVar.f43151b.getClass();
        }

        public static /* synthetic */ void c(m mVar, Location location) {
            l lVar = mVar.f43152a;
            if (lVar == null) {
                return;
            }
            lVar.f43151b.onLocationChanged(location);
        }

        public static /* synthetic */ void d(m mVar, List list) {
            l lVar = mVar.f43152a;
            if (lVar == null) {
                return;
            }
            lVar.f43151b.onLocationChanged(list);
        }

        public static /* synthetic */ void e(m mVar, String str) {
            l lVar = mVar.f43152a;
            if (lVar == null) {
                return;
            }
            lVar.f43151b.getClass();
        }

        public static /* synthetic */ void f(m mVar, int i10) {
            l lVar = mVar.f43152a;
            if (lVar == null) {
                return;
            }
            lVar.f43151b.getClass();
        }

        public l g() {
            l lVar = this.f43152a;
            lVar.getClass();
            return lVar;
        }

        public void h() {
            this.f43152a = null;
        }

        @Override // android.location.LocationListener
        public void onFlushComplete(final int i10) {
            if (this.f43152a == null) {
                return;
            }
            this.f43153b.execute(new Runnable() { // from class: androidx.core.location.x
                @Override // java.lang.Runnable
                public final void run() {
                    j.m.f(this.f43184a, i10);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(final Location location) {
            if (this.f43152a == null) {
                return;
            }
            this.f43153b.execute(new Runnable() { // from class: androidx.core.location.w
                @Override // java.lang.Runnable
                public final void run() {
                    j.m.c(this.f43182a, location);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(final String str) {
            if (this.f43152a == null) {
                return;
            }
            this.f43153b.execute(new Runnable() { // from class: androidx.core.location.u
                @Override // java.lang.Runnable
                public final void run() {
                    j.m.e(this.f43178a, str);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(final String str) {
            if (this.f43152a == null) {
                return;
            }
            this.f43153b.execute(new Runnable() { // from class: androidx.core.location.t
                @Override // java.lang.Runnable
                public final void run() {
                    j.m.a(this.f43176a, str);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(final String str, final int i10, final Bundle bundle) {
            if (this.f43152a == null) {
                return;
            }
            this.f43153b.execute(new Runnable() { // from class: androidx.core.location.y
                @Override // java.lang.Runnable
                public final void run() {
                    j.m.b(this.f43186a, str, i10, bundle);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(final List<Location> list) {
            if (this.f43152a == null) {
                return;
            }
            this.f43153b.execute(new Runnable() { // from class: androidx.core.location.v
                @Override // java.lang.Runnable
                public final void run() {
                    j.m.d(this.f43180a, list);
                }
            });
        }
    }
}