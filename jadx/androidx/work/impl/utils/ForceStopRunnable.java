package androidx.work.impl.utils;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.work.impl.WorkDatabase;
import androidx.work.z0;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public class ForceStopRunnable implements Runnable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @m1
    static final int f65706g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f65707h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f65708i = 300;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f65710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.work.impl.c1 f65711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h0 f65712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f65713d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @m1
    static final String f65705f = "ACTION_FORCE_STOP_RESCHEDULE";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f65704e = androidx.work.d0.i("ForceStopRunnable");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f65709j = TimeUnit.DAYS.toMillis(3650);

    @c1({c1.a.LIBRARY_GROUP})
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f65714a = androidx.work.d0.i("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(@androidx.annotation.o0 Context context, @androidx.annotation.q0 Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            androidx.work.d0.e().getClass();
            ForceStopRunnable.g(context);
        }
    }

    public ForceStopRunnable(@androidx.annotation.o0 Context context, @androidx.annotation.o0 androidx.work.impl.c1 workManager) {
        this.f65710a = context.getApplicationContext();
        this.f65711b = workManager;
        this.f65712c = workManager.P();
    }

    @m1
    static Intent c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    private static PendingIntent d(Context context, int flags) {
        return PendingIntent.getBroadcast(context, -1, c(context), flags);
    }

    @SuppressLint({"ClassVerificationFailure"})
    static void g(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntentD = d(context, Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728);
        long jCurrentTimeMillis = System.currentTimeMillis() + f65709j;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, pendingIntentD);
        }
    }

    @m1
    public boolean a() {
        boolean zI = androidx.work.impl.background.systemjob.l.i(this.f65710a, this.f65711b.U());
        WorkDatabase workDatabaseU = this.f65711b.U();
        androidx.work.impl.model.y yVarY0 = workDatabaseU.y0();
        androidx.work.impl.model.u uVarX0 = workDatabaseU.x0();
        workDatabaseU.j();
        try {
            List<androidx.work.impl.model.x> listO = yVarY0.O();
            boolean zIsEmpty = ((ArrayList) listO).isEmpty();
            if (!zIsEmpty) {
                ArrayList arrayList = (ArrayList) listO;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    androidx.work.impl.model.x xVar = (androidx.work.impl.model.x) obj;
                    yVarY0.q(z0.c.ENQUEUED, xVar.f65617a);
                    yVarY0.a(xVar.f65617a, z0.f65978p);
                    yVarY0.J(xVar.f65617a, -1L);
                }
            }
            uVarX0.j();
            workDatabaseU.n0();
            workDatabaseU.t();
            return !zIsEmpty || zI;
        } catch (Throwable th) {
            workDatabaseU.t();
            throw th;
        }
    }

    @m1
    public void b() {
        boolean zA = a();
        if (h()) {
            androidx.work.d0.e().getClass();
            this.f65711b.Z();
            this.f65711b.P().i(false);
        } else if (e()) {
            androidx.work.d0.e().getClass();
            this.f65711b.Z();
            this.f65712c.h(this.f65711b.o().a().currentTimeMillis());
        } else if (zA) {
            androidx.work.d0.e().getClass();
            androidx.work.impl.y.f(this.f65711b.o(), this.f65711b.U(), this.f65711b.S());
        }
    }

    @SuppressLint({"ClassVerificationFailure"})
    @m1
    public boolean e() {
        try {
            int i10 = Build.VERSION.SDK_INT;
            PendingIntent pendingIntentD = d(this.f65710a, i10 >= 31 ? 570425344 : 536870912);
            if (i10 >= 30) {
                if (pendingIntentD != null) {
                    pendingIntentD.cancel();
                }
                List historicalProcessExitReasons = ((ActivityManager) this.f65710a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    long jD = this.f65712c.d();
                    for (int i11 = 0; i11 < historicalProcessExitReasons.size(); i11++) {
                        ApplicationExitInfo applicationExitInfoA = k.a(historicalProcessExitReasons.get(i11));
                        if (applicationExitInfoA.getReason() == 10 && applicationExitInfoA.getTimestamp() >= jD) {
                            return true;
                        }
                    }
                }
            } else if (pendingIntentD == null) {
                g(this.f65710a);
                return true;
            }
            return false;
        } catch (IllegalArgumentException | SecurityException unused) {
            androidx.work.d0.e().getClass();
            return true;
        }
    }

    @m1
    public boolean f() {
        androidx.work.c cVarO = this.f65711b.o();
        if (TextUtils.isEmpty(cVarO.c())) {
            androidx.work.d0.e().getClass();
            return true;
        }
        boolean zB = i0.b(this.f65710a, cVarO);
        androidx.work.d0.e().getClass();
        return zB;
    }

    @m1
    public boolean h() {
        return this.f65711b.P().e();
    }

    @m1
    public void i(long duration) {
        try {
            Thread.sleep(duration);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (f()) {
                while (true) {
                    try {
                        androidx.work.impl.k0.d(this.f65710a);
                        androidx.work.d0.e().getClass();
                        try {
                            b();
                            break;
                        } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e10) {
                            int i10 = this.f65713d + 1;
                            this.f65713d = i10;
                            if (i10 >= 3) {
                                String str = androidx.core.os.t0.a(this.f65710a) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                                androidx.work.d0.e().getClass();
                                IllegalStateException illegalStateException = new IllegalStateException(str, e10);
                                androidx.core.util.e eVarE = this.f65711b.o().e();
                                if (eVarE == null) {
                                    throw illegalStateException;
                                }
                                androidx.work.d0.e().getClass();
                                eVarE.accept(illegalStateException);
                            } else {
                                androidx.work.d0.e().getClass();
                                i(((long) this.f65713d) * 300);
                            }
                        }
                        androidx.work.d0.e().getClass();
                        i(((long) this.f65713d) * 300);
                    } catch (SQLiteException e11) {
                        androidx.work.d0.e().getClass();
                        IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e11);
                        androidx.core.util.e eVarE2 = this.f65711b.o().e();
                        if (eVarE2 == null) {
                            throw illegalStateException2;
                        }
                        eVarE2.accept(illegalStateException2);
                    }
                }
            }
        } finally {
            this.f65711b.Y();
        }
    }
}