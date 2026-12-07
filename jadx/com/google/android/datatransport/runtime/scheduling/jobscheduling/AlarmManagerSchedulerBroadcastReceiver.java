package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.google.android.datatransport.runtime.s;

/* JADX INFO: loaded from: classes3.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    public static /* synthetic */ void a() {
    }

    private static /* synthetic */ void b() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i10 = intent.getExtras().getInt("attemptNumber");
        com.google.android.datatransport.runtime.x.f(context);
        s.a aVarA = com.google.android.datatransport.runtime.s.a();
        aVarA.b(queryParameter);
        aVarA.d(j5.a.b(iIntValue));
        if (queryParameter2 != null) {
            aVarA.c(Base64.decode(queryParameter2, 0));
        }
        com.google.android.datatransport.runtime.x.c().e().m(aVarA.a(), i10, new b());
    }
}