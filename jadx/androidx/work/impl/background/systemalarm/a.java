package androidx.work.impl.background.systemalarm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.work.d0;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.l;
import androidx.work.impl.model.m;
import androidx.work.impl.model.o;
import androidx.work.impl.model.p;

/* JADX INFO: compiled from: Alarms.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f65107a = d0.i("Alarms");

    private a() {
    }

    public static void a(@o0 Context context, @o0 WorkDatabase workDatabase, @o0 p id2) {
        m mVarV0 = workDatabase.v0();
        l lVarE = mVarV0.e(id2);
        if (lVarE != null) {
            b(context, id2, lVarE.f65591c);
            d0 d0VarE = d0.e();
            id2.toString();
            d0VarE.getClass();
            mVarV0.c(id2);
        }
    }

    private static void b(@o0 Context context, @o0 p id2, int alarmId) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, alarmId, b.b(context, id2), 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        d0 d0VarE = d0.e();
        id2.toString();
        d0VarE.getClass();
        alarmManager.cancel(service);
    }

    public static void c(@o0 Context context, @o0 WorkDatabase workDatabase, @o0 p id2, long triggerAtMillis) {
        m mVarV0 = workDatabase.v0();
        l lVarE = mVarV0.e(id2);
        if (lVarE != null) {
            b(context, id2, lVarE.f65591c);
            d(context, id2, lVarE.f65591c, triggerAtMillis);
        } else {
            int iC = new androidx.work.impl.utils.p(workDatabase).c();
            mVarV0.d(o.a(id2, iC));
            d(context, id2, iC, triggerAtMillis);
        }
    }

    private static void d(@o0 Context context, @o0 p id2, int alarmId, long triggerAtMillis) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, alarmId, b.b(context, id2), 201326592);
        if (alarmManager != null) {
            alarmManager.setExact(0, triggerAtMillis, service);
        }
    }
}