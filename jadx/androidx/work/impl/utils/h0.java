package androidx.work.impl.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.c1;
import androidx.lifecycle.d2;
import androidx.work.impl.WorkDatabase;

/* JADX INFO: compiled from: PreferenceUtils.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public class h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f65768b = "INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f65769c = "CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f65770d = "androidx.work.util.preferences";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f65771e = "last_cancel_all_time_ms";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f65772f = "reschedule_needed";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f65773g = "last_force_stop_ms";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WorkDatabase f65774a;

    public h0(@androidx.annotation.o0 WorkDatabase workDatabase) {
        this.f65774a = workDatabase;
    }

    public static void f(@androidx.annotation.o0 Context context, @androidx.annotation.o0 v3.d sqLiteDatabase) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long j10 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
            long j11 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
            sqLiteDatabase.u0();
            try {
                sqLiteDatabase.f3("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j10)});
                sqLiteDatabase.f3("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j11)});
                sharedPreferences.edit().clear().apply();
                sqLiteDatabase.d3();
            } finally {
                sqLiteDatabase.l3();
            }
        }
    }

    public long b() {
        Long lC = this.f65774a.t0().c("last_cancel_all_time_ms");
        if (lC != null) {
            return lC.longValue();
        }
        return 0L;
    }

    @androidx.annotation.o0
    public androidx.lifecycle.v0<Long> c() {
        return d2.i(this.f65774a.t0().a("last_cancel_all_time_ms"), new g0());
    }

    public long d() {
        Long lC = this.f65774a.t0().c("last_force_stop_ms");
        if (lC != null) {
            return lC.longValue();
        }
        return 0L;
    }

    public boolean e() {
        Long lC = this.f65774a.t0().c("reschedule_needed");
        return lC != null && lC.longValue() == 1;
    }

    public void g(final long timeMillis) {
        this.f65774a.t0().b(new androidx.work.impl.model.d("last_cancel_all_time_ms", Long.valueOf(timeMillis)));
    }

    public void h(long lastForceStopTimeMillis) {
        this.f65774a.t0().b(new androidx.work.impl.model.d("last_force_stop_ms", Long.valueOf(lastForceStopTimeMillis)));
    }

    public void i(boolean needsReschedule) {
        this.f65774a.t0().b(new androidx.work.impl.model.d("reschedule_needed", needsReschedule));
    }
}