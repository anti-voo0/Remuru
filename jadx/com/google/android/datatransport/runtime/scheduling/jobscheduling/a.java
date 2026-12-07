package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
import androidx.annotation.m1;

/* JADX INFO: compiled from: AlarmManagerScheduler.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f77577f = "AlarmManagerScheduler";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f77578g = "attemptNumber";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final String f77579h = "backendName";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final String f77580i = "priority";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final String f77581j = "extras";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f77582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.scheduling.persistence.d f77583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AlarmManager f77584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f77585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.time.a f77586e;

    public a(Context context, com.google.android.datatransport.runtime.scheduling.persistence.d dVar, com.google.android.datatransport.runtime.time.a aVar, g gVar) {
        this(context, dVar, (AlarmManager) context.getSystemService("alarm"), aVar, gVar);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.y
    public void a(com.google.android.datatransport.runtime.s sVar, int i10, boolean z10) {
        Uri.Builder builder = new Uri.Builder();
        builder.appendQueryParameter("backendName", sVar.b());
        builder.appendQueryParameter("priority", String.valueOf(j5.a.a(sVar.d())));
        if (sVar.c() != null) {
            builder.appendQueryParameter("extras", Base64.encodeToString(sVar.c(), 0));
        }
        Intent intent = new Intent(this.f77582a, (Class<?>) AlarmManagerSchedulerBroadcastReceiver.class);
        intent.setData(builder.build());
        intent.putExtra("attemptNumber", i10);
        if (!z10 && c(intent)) {
            g5.a.c("AlarmManagerScheduler", "Upload for context %s is already scheduled. Returning...", sVar);
            return;
        }
        long jC3 = this.f77583b.C3(sVar);
        long jH = this.f77585d.h(sVar.d(), jC3, i10);
        g5.a.e("AlarmManagerScheduler", "Scheduling upload for context %s in %dms(Backend next call timestamp %d). Attempt %d", sVar, Long.valueOf(jH), Long.valueOf(jC3), Integer.valueOf(i10));
        this.f77584c.set(3, this.f77586e.a() + jH, PendingIntent.getBroadcast(this.f77582a, 0, intent, 67108864));
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.y
    public void b(com.google.android.datatransport.runtime.s sVar, int i10) {
        a(sVar, i10, false);
    }

    @m1
    boolean c(Intent intent) {
        return PendingIntent.getBroadcast(this.f77582a, 0, intent, 603979776) != null;
    }

    @m1
    a(Context context, com.google.android.datatransport.runtime.scheduling.persistence.d dVar, AlarmManager alarmManager, com.google.android.datatransport.runtime.time.a aVar, g gVar) {
        this.f77582a = context;
        this.f77583b = dVar;
        this.f77584c = alarmManager;
        this.f77586e = aVar;
        this.f77585d = gVar;
    }
}