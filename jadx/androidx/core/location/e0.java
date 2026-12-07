package androidx.core.location;

import android.annotation.SuppressLint;
import android.location.LocationRequest;
import android.os.Build;
import androidx.annotation.c1;
import androidx.annotation.g0;
import androidx.annotation.x0;
import androidx.compose.material3.ob;
import androidx.core.util.j0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: LocationRequestCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f43093h = Long.MAX_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f43094i = 100;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f43095j = 102;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f43096k = 104;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f43097l = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f43098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f43099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f43100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f43101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f43102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final float f43103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final long f43104g;

    /* JADX INFO: compiled from: LocationRequestCompat.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Class<?> f43105a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Method f43106b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static Method f43107c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static Method f43108d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static Method f43109e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static Method f43110f;

        private a() {
        }

        @SuppressLint({"BanUncheckedReflection"})
        public static Object a(e0 e0Var, String str) {
            try {
                if (f43105a == null) {
                    f43105a = Class.forName("android.location.LocationRequest");
                }
                Method method = f43106b;
                Class cls = Long.TYPE;
                if (method == null) {
                    Method declaredMethod = f43105a.getDeclaredMethod("createFromDeprecatedProvider", String.class, cls, Float.TYPE, Boolean.TYPE);
                    f43106b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                Object objInvoke = f43106b.invoke(null, str, Long.valueOf(e0Var.f43099b), Float.valueOf(e0Var.f43103f), Boolean.FALSE);
                if (objInvoke == null) {
                    return null;
                }
                Method method2 = f43107c;
                Class cls2 = Integer.TYPE;
                if (method2 == null) {
                    Method declaredMethod2 = f43105a.getDeclaredMethod("setQuality", cls2);
                    f43107c = declaredMethod2;
                    declaredMethod2.setAccessible(true);
                }
                f43107c.invoke(objInvoke, Integer.valueOf(e0Var.f43098a));
                if (f43108d == null) {
                    Method declaredMethod3 = f43105a.getDeclaredMethod("setFastestInterval", cls);
                    f43108d = declaredMethod3;
                    declaredMethod3.setAccessible(true);
                }
                f43108d.invoke(objInvoke, Long.valueOf(e0Var.f()));
                if (e0Var.f43102e < Integer.MAX_VALUE) {
                    if (f43109e == null) {
                        Method declaredMethod4 = f43105a.getDeclaredMethod("setNumUpdates", cls2);
                        f43109e = declaredMethod4;
                        declaredMethod4.setAccessible(true);
                    }
                    f43109e.invoke(objInvoke, Integer.valueOf(e0Var.f43102e));
                }
                if (e0Var.f43101d < Long.MAX_VALUE) {
                    if (f43110f == null) {
                        Method declaredMethod5 = f43105a.getDeclaredMethod("setExpireIn", cls);
                        f43110f = declaredMethod5;
                        declaredMethod5.setAccessible(true);
                    }
                    f43110f.invoke(objInvoke, Long.valueOf(e0Var.f43101d));
                }
                return objInvoke;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LocationRequestCompat.java */
    @x0(31)
    static class b {
        private b() {
        }

        public static LocationRequest a(e0 e0Var) {
            return new LocationRequest.Builder(e0Var.f43099b).setQuality(e0Var.f43098a).setMinUpdateIntervalMillis(e0Var.f()).setDurationMillis(e0Var.f43101d).setMaxUpdates(e0Var.f43102e).setMinUpdateDistanceMeters(e0Var.f43103f).setMaxUpdateDelayMillis(e0Var.f43104g).build();
        }
    }

    /* JADX INFO: compiled from: LocationRequestCompat.java */
    @c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    e0(long j10, int i10, long j11, int i11, long j12, float f10, long j13) {
        this.f43099b = j10;
        this.f43098a = i10;
        this.f43100c = j12;
        this.f43101d = j11;
        this.f43102e = i11;
        this.f43103f = f10;
        this.f43104g = j13;
    }

    @g0(from = 1)
    public long a() {
        return this.f43101d;
    }

    @g0(from = 0)
    public long b() {
        return this.f43099b;
    }

    @g0(from = 0)
    public long c() {
        return this.f43104g;
    }

    @g0(from = 1, to = 2147483647L)
    public int d() {
        return this.f43102e;
    }

    @androidx.annotation.x(from = 0.0d, to = 3.4028234663852886E38d)
    public float e() {
        return this.f43103f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f43098a == e0Var.f43098a && this.f43099b == e0Var.f43099b && this.f43100c == e0Var.f43100c && this.f43101d == e0Var.f43101d && this.f43102e == e0Var.f43102e && Float.compare(e0Var.f43103f, this.f43103f) == 0 && this.f43104g == e0Var.f43104g;
    }

    @g0(from = 0)
    public long f() {
        long j10 = this.f43100c;
        return j10 == -1 ? this.f43099b : j10;
    }

    public int g() {
        return this.f43098a;
    }

    @x0(31)
    public LocationRequest h() {
        return b.a(this);
    }

    public int hashCode() {
        int i10 = this.f43098a * 31;
        long j10 = this.f43099b;
        int i11 = (i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f43100c;
        return i11 + ((int) (j11 ^ (j11 >>> 32)));
    }

    @SuppressLint({"NewApi"})
    public LocationRequest i(String str) {
        return Build.VERSION.SDK_INT >= 31 ? b.a(this) : d0.a(a.a(this, str));
    }

    public String toString() {
        StringBuilder sbA = ob.a("Request[");
        if (this.f43099b != Long.MAX_VALUE) {
            sbA.append("@");
            j0.e(this.f43099b, sbA);
            int i10 = this.f43098a;
            if (i10 == 100) {
                sbA.append(" HIGH_ACCURACY");
            } else if (i10 == 102) {
                sbA.append(" BALANCED");
            } else if (i10 == 104) {
                sbA.append(" LOW_POWER");
            }
        } else {
            sbA.append("PASSIVE");
        }
        if (this.f43101d != Long.MAX_VALUE) {
            sbA.append(", duration=");
            j0.e(this.f43101d, sbA);
        }
        if (this.f43102e != Integer.MAX_VALUE) {
            sbA.append(", maxUpdates=");
            sbA.append(this.f43102e);
        }
        long j10 = this.f43100c;
        if (j10 != -1 && j10 < this.f43099b) {
            sbA.append(", minUpdateInterval=");
            j0.e(this.f43100c, sbA);
        }
        if (this.f43103f > 0.0d) {
            sbA.append(", minUpdateDistance=");
            sbA.append(this.f43103f);
        }
        if (this.f43104g / 2 > this.f43099b) {
            sbA.append(", maxUpdateDelay=");
            j0.e(this.f43104g, sbA);
        }
        sbA.append(']');
        return sbA.toString();
    }

    /* JADX INFO: compiled from: LocationRequestCompat.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f43111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f43112b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f43113c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f43114d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f43115e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f43116f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f43117g;

        public c(long j10) {
            d(j10);
            this.f43112b = 102;
            this.f43113c = Long.MAX_VALUE;
            this.f43114d = Integer.MAX_VALUE;
            this.f43115e = -1L;
            this.f43116f = 0.0f;
            this.f43117g = 0L;
        }

        public e0 a() {
            androidx.core.util.t.o((this.f43111a == Long.MAX_VALUE && this.f43115e == -1) ? false : true, "passive location requests must have an explicit minimum update interval");
            long j10 = this.f43111a;
            return new e0(j10, this.f43112b, this.f43113c, this.f43114d, Math.min(this.f43115e, j10), this.f43116f, this.f43117g);
        }

        public c b() {
            this.f43115e = -1L;
            return this;
        }

        public c c(@g0(from = 1) long j10) {
            androidx.core.util.t.h(j10, 1L, Long.MAX_VALUE, "durationMillis");
            this.f43113c = j10;
            return this;
        }

        public c d(@g0(from = 0) long j10) {
            androidx.core.util.t.h(j10, 0L, Long.MAX_VALUE, "intervalMillis");
            this.f43111a = j10;
            return this;
        }

        public c e(@g0(from = 0) long j10) {
            this.f43117g = j10;
            androidx.core.util.t.h(j10, 0L, Long.MAX_VALUE, "maxUpdateDelayMillis");
            this.f43117g = j10;
            return this;
        }

        public c f(@g0(from = 1, to = 2147483647L) int i10) {
            androidx.core.util.t.g(i10, 1, Integer.MAX_VALUE, "maxUpdates");
            this.f43114d = i10;
            return this;
        }

        public c g(@androidx.annotation.x(from = 0.0d, to = 3.4028234663852886E38d) float f10) {
            this.f43116f = f10;
            androidx.core.util.t.f(f10, 0.0f, Float.MAX_VALUE, "minUpdateDistanceMeters");
            this.f43116f = f10;
            return this;
        }

        public c h(@g0(from = 0) long j10) {
            androidx.core.util.t.h(j10, 0L, Long.MAX_VALUE, "minUpdateIntervalMillis");
            this.f43115e = j10;
            return this;
        }

        public c i(int i10) {
            androidx.core.util.t.c(i10 == 104 || i10 == 102 || i10 == 100, "quality must be a defined QUALITY constant, not %d", Integer.valueOf(i10));
            this.f43112b = i10;
            return this;
        }

        public c(e0 e0Var) {
            this.f43111a = e0Var.f43099b;
            this.f43112b = e0Var.f43098a;
            this.f43113c = e0Var.f43101d;
            this.f43114d = e0Var.f43102e;
            this.f43115e = e0Var.f43100c;
            this.f43116f = e0Var.f43103f;
            this.f43117g = e0Var.f43104g;
        }
    }
}